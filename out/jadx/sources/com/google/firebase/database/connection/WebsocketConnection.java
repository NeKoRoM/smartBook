package com.google.firebase.database.connection;

import com.google.firebase.database.connection.util.StringListReader;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.tubesock.WebSocket;
import com.google.firebase.database.tubesock.WebSocketEventHandler;
import com.google.firebase.database.tubesock.WebSocketException;
import com.google.firebase.database.tubesock.WebSocketMessage;
import com.google.firebase.database.util.JsonMapper;
import java.io.EOFException;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes14.dex */
class WebsocketConnection {

    /* JADX INFO: renamed from: l */
    private static long f90230l;

    /* JADX INFO: renamed from: a */
    private WSClient f90231a;

    /* JADX INFO: renamed from: b */
    private boolean f90232b = false;

    /* JADX INFO: renamed from: c */
    private boolean f90233c = false;

    /* JADX INFO: renamed from: d */
    private long f90234d = 0;

    /* JADX INFO: renamed from: e */
    private StringListReader f90235e;

    /* JADX INFO: renamed from: f */
    private Delegate f90236f;

    /* JADX INFO: renamed from: g */
    private ScheduledFuture f90237g;

    /* JADX INFO: renamed from: h */
    private ScheduledFuture f90238h;

    /* JADX INFO: renamed from: i */
    private final ConnectionContext f90239i;

    /* JADX INFO: renamed from: j */
    private final ScheduledExecutorService f90240j;

    /* JADX INFO: renamed from: k */
    private final LogWrapper f90241k;

    /* JADX INFO: loaded from: classes10.dex */
    public interface Delegate {
        /* JADX INFO: renamed from: a */
        void mo83904a(Map map);

        /* JADX INFO: renamed from: b */
        void mo83905b(boolean z2);
    }

    /* JADX INFO: loaded from: classes12.dex */
    private interface WSClient {
        void close();

        void connect();

        void send(String str);
    }

    /* JADX INFO: loaded from: classes.dex */
    private class WSClientTubesock implements WSClient, WebSocketEventHandler {

        /* JADX INFO: renamed from: a */
        private WebSocket f90244a;

        private WSClientTubesock(WebSocket webSocket) {
            this.f90244a = webSocket;
            webSocket.m84909r(this);
        }

        /* JADX INFO: renamed from: e */
        private void m84086e() {
            this.f90244a.m84901c();
            try {
                this.f90244a.m84900b();
            } catch (InterruptedException e3) {
                WebsocketConnection.this.f90241k.m84762c("Interrupted while shutting down websocket threads", e3);
            }
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        /* JADX INFO: renamed from: a */
        public void mo84087a() {
            WebsocketConnection.this.f90240j.execute(new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.3
                @Override // java.lang.Runnable
                public void run() {
                    if (WebsocketConnection.this.f90241k.m84764f()) {
                        WebsocketConnection.this.f90241k.m84761b("closed", new Object[0]);
                    }
                    WebsocketConnection.this.m84078s();
                }
            });
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        /* JADX INFO: renamed from: b */
        public void mo84088b(WebSocketMessage webSocketMessage) {
            final String strM84917a = webSocketMessage.m84917a();
            if (WebsocketConnection.this.f90241k.m84764f()) {
                WebsocketConnection.this.f90241k.m84761b("ws message: " + strM84917a, new Object[0]);
            }
            WebsocketConnection.this.f90240j.execute(new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.2
                @Override // java.lang.Runnable
                public void run() {
                    WebsocketConnection.this.m84074o(strM84917a);
                }
            });
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        /* JADX INFO: renamed from: c */
        public void mo84089c(final WebSocketException webSocketException) {
            WebsocketConnection.this.f90240j.execute(new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.4
                @Override // java.lang.Runnable
                public void run() {
                    if (webSocketException.getCause() == null || !(webSocketException.getCause() instanceof EOFException)) {
                        WebsocketConnection.this.f90241k.m84760a("WebSocket error.", webSocketException, new Object[0]);
                    } else {
                        WebsocketConnection.this.f90241k.m84761b("WebSocket reached EOF.", new Object[0]);
                    }
                    WebsocketConnection.this.m84078s();
                }
            });
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void close() {
            this.f90244a.m84901c();
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void connect() {
            try {
                this.f90244a.m84902e();
            } catch (WebSocketException e3) {
                if (WebsocketConnection.this.f90241k.m84764f()) {
                    WebsocketConnection.this.f90241k.m84760a("Error connecting", e3, new Object[0]);
                }
                m84086e();
            }
        }

        @Override // com.google.firebase.database.tubesock.WebSocketEventHandler
        /* JADX INFO: renamed from: d */
        public void mo84090d() {
            WebsocketConnection.this.f90240j.execute(new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.WSClientTubesock.1
                @Override // java.lang.Runnable
                public void run() {
                    WebsocketConnection.this.f90238h.cancel(false);
                    WebsocketConnection.this.f90232b = true;
                    if (WebsocketConnection.this.f90241k.m84764f()) {
                        WebsocketConnection.this.f90241k.m84761b("websocket opened", new Object[0]);
                    }
                    WebsocketConnection.this.m84079u();
                }
            });
        }

        @Override // com.google.firebase.database.connection.WebsocketConnection.WSClient
        public void send(String str) {
            this.f90244a.m84908p(str);
        }
    }

    public WebsocketConnection(ConnectionContext connectionContext, HostInfo hostInfo, String str, String str2, Delegate delegate, String str3) {
        this.f90239i = connectionContext;
        this.f90240j = connectionContext.m83921e();
        this.f90236f = delegate;
        long j3 = f90230l;
        f90230l = 1 + j3;
        this.f90241k = new LogWrapper(connectionContext.m83922f(), "WebSocket", "ws_" + j3);
        this.f90231a = m84072m(hostInfo, str, str2, str3);
    }

    /* JADX INFO: renamed from: j */
    private void m84070j(String str) {
        this.f90235e.m84105a(str);
        long j3 = this.f90234d - 1;
        this.f90234d = j3;
        if (j3 == 0) {
            try {
                this.f90235e.m84106g();
                Map mapM84939a = JsonMapper.m84939a(this.f90235e.toString());
                this.f90235e = null;
                if (this.f90241k.m84764f()) {
                    this.f90241k.m84761b("handleIncomingFrame complete frame: " + mapM84939a, new Object[0]);
                }
                this.f90236f.mo83904a(mapM84939a);
            } catch (IOException e3) {
                this.f90241k.m84762c("Error parsing frame: " + this.f90235e.toString(), e3);
                m84082k();
                m84080w();
            } catch (ClassCastException e4) {
                this.f90241k.m84762c("Error parsing frame (cast error): " + this.f90235e.toString(), e4);
                m84082k();
                m84080w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m84071l() {
        if (this.f90232b || this.f90233c) {
            return;
        }
        if (this.f90241k.m84764f()) {
            this.f90241k.m84761b("timed out on connect", new Object[0]);
        }
        this.f90231a.close();
    }

    /* JADX INFO: renamed from: m */
    private WSClient m84072m(HostInfo hostInfo, String str, String str2, String str3) {
        if (str == null) {
            str = hostInfo.m83933b();
        }
        URI uriM83932a = HostInfo.m83932a(str, hostInfo.m83935d(), hostInfo.m83934c(), str3);
        HashMap map = new HashMap();
        map.put("User-Agent", this.f90239i.m83924h());
        map.put("X-Firebase-GMPID", this.f90239i.m83918b());
        map.put("X-Firebase-AppCheck", str2);
        return new WSClientTubesock(new WebSocket(this.f90239i, uriM83932a, null, map));
    }

    /* JADX INFO: renamed from: n */
    private String m84073n(String str) {
        if (str.length() <= 6) {
            try {
                int i3 = Integer.parseInt(str);
                if (i3 <= 0) {
                    return null;
                }
                m84075p(i3);
                return null;
            } catch (NumberFormatException unused) {
            }
        }
        m84075p(1);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m84074o(String str) {
        if (this.f90233c) {
            return;
        }
        m84079u();
        if (m84076q()) {
            m84070j(str);
            return;
        }
        String strM84073n = m84073n(str);
        if (strM84073n != null) {
            m84070j(strM84073n);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m84075p(int i3) {
        this.f90234d = i3;
        this.f90235e = new StringListReader();
        if (this.f90241k.m84764f()) {
            this.f90241k.m84761b("HandleNewFrameCount: " + this.f90234d, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m84076q() {
        return this.f90235e != null;
    }

    /* JADX INFO: renamed from: r */
    private Runnable m84077r() {
        return new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.2
            @Override // java.lang.Runnable
            public void run() {
                if (WebsocketConnection.this.f90231a != null) {
                    WebsocketConnection.this.f90231a.send("0");
                    WebsocketConnection.this.m84079u();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m84078s() {
        if (!this.f90233c) {
            if (this.f90241k.m84764f()) {
                this.f90241k.m84761b("closing itself", new Object[0]);
            }
            m84080w();
        }
        this.f90231a = null;
        ScheduledFuture scheduledFuture = this.f90237g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m84079u() {
        if (this.f90233c) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f90237g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (this.f90241k.m84764f()) {
                this.f90241k.m84761b("Reset keepAlive. Remaining: " + this.f90237g.getDelay(TimeUnit.MILLISECONDS), new Object[0]);
            }
        } else if (this.f90241k.m84764f()) {
            this.f90241k.m84761b("Reset keepAlive", new Object[0]);
        }
        this.f90237g = this.f90240j.schedule(m84077r(), 45000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: w */
    private void m84080w() {
        this.f90233c = true;
        this.f90236f.mo83905b(this.f90232b);
    }

    /* JADX INFO: renamed from: x */
    private static String[] m84081x(String str, int i3) {
        if (str.length() <= i3) {
            return new String[]{str};
        }
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 < str.length()) {
            int i5 = i4 + i3;
            arrayList.add(str.substring(i4, Math.min(i5, str.length())));
            i4 = i5;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: k */
    public void m84082k() {
        if (this.f90241k.m84764f()) {
            this.f90241k.m84761b("websocket is being closed", new Object[0]);
        }
        this.f90233c = true;
        this.f90231a.close();
        ScheduledFuture scheduledFuture = this.f90238h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture scheduledFuture2 = this.f90237g;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m84083t() {
        this.f90231a.connect();
        this.f90238h = this.f90240j.schedule(new Runnable() { // from class: com.google.firebase.database.connection.WebsocketConnection.1
            @Override // java.lang.Runnable
            public void run() {
                WebsocketConnection.this.m84071l();
            }
        }, 30000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: v */
    public void m84084v(Map map) {
        m84079u();
        try {
            String[] strArrM84081x = m84081x(JsonMapper.m84941c(map), Http2.INITIAL_MAX_FRAME_SIZE);
            if (strArrM84081x.length > 1) {
                this.f90231a.send("" + strArrM84081x.length);
            }
            for (String str : strArrM84081x) {
                this.f90231a.send(str);
            }
        } catch (IOException e3) {
            this.f90241k.m84762c("Failed to serialize message: " + map.toString(), e3);
            m84080w();
        }
    }

    /* JADX INFO: renamed from: y */
    public void m84085y() {
    }
}
