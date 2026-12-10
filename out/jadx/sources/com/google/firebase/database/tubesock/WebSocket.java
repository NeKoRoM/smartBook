package com.google.firebase.database.tubesock;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.logging.LogWrapper;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes14.dex */
public class WebSocket {

    /* JADX INFO: renamed from: l */
    private static final AtomicInteger f90870l = new AtomicInteger(0);

    /* JADX INFO: renamed from: m */
    private static final Charset f90871m = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: n */
    private static ThreadFactory f90872n = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: o */
    private static ThreadInitializer f90873o = new ThreadInitializer() { // from class: com.google.firebase.database.tubesock.WebSocket.1
        @Override // com.google.firebase.database.tubesock.ThreadInitializer
        /* JADX INFO: renamed from: a */
        public void mo84891a(Thread thread, String str) {
            thread.setName(str);
        }
    };

    /* JADX INFO: renamed from: a */
    private volatile State f90874a = State.NONE;

    /* JADX INFO: renamed from: b */
    private volatile Socket f90875b = null;

    /* JADX INFO: renamed from: c */
    private WebSocketEventHandler f90876c = null;

    /* JADX INFO: renamed from: d */
    private final URI f90877d;

    /* JADX INFO: renamed from: e */
    private final String f90878e;

    /* JADX INFO: renamed from: f */
    private final WebSocketReceiver f90879f;

    /* JADX INFO: renamed from: g */
    private final WebSocketWriter f90880g;

    /* JADX INFO: renamed from: h */
    private final WebSocketHandshake f90881h;

    /* JADX INFO: renamed from: i */
    private final LogWrapper f90882i;

    /* JADX INFO: renamed from: j */
    private final int f90883j;

    /* JADX INFO: renamed from: k */
    private final Thread f90884k;

    /* JADX INFO: renamed from: com.google.firebase.database.tubesock.WebSocket$3 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C120433 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90886a;

        static {
            int[] iArr = new int[State.values().length];
            f90886a = iArr;
            try {
                iArr[State.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90886a[State.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90886a[State.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90886a[State.DISCONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90886a[State.DISCONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private enum State {
        NONE,
        CONNECTING,
        CONNECTED,
        DISCONNECTING,
        DISCONNECTED
    }

    public WebSocket(ConnectionContext connectionContext, URI uri, String str, Map map) {
        int iIncrementAndGet = f90870l.incrementAndGet();
        this.f90883j = iIncrementAndGet;
        this.f90884k = m84896j().newThread(new Runnable() { // from class: com.google.firebase.database.tubesock.WebSocket.2
            @Override // java.lang.Runnable
            public void run() {
                WebSocket.this.m84897n();
            }
        });
        this.f90877d = uri;
        this.f90878e = connectionContext.m83923g();
        this.f90882i = new LogWrapper(connectionContext.m83922f(), "WebSocket", "sk_" + iIncrementAndGet);
        this.f90881h = new WebSocketHandshake(uri, str, map);
        this.f90879f = new WebSocketReceiver(this);
        this.f90880g = new WebSocketWriter(this, "TubeSock", iIncrementAndGet);
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m84893d() {
        if (this.f90874a == State.DISCONNECTED) {
            return;
        }
        this.f90879f.m84925h();
        this.f90880g.m84935i();
        if (this.f90875b != null) {
            try {
                this.f90875b.close();
            } catch (Exception e3) {
                this.f90876c.mo84089c(new WebSocketException("Failed to close", e3));
            }
        }
        this.f90874a = State.DISCONNECTED;
        this.f90876c.mo84087a();
    }

    /* JADX INFO: renamed from: f */
    private Socket m84894f() {
        String scheme = this.f90877d.getScheme();
        String host = this.f90877d.getHost();
        int port = this.f90877d.getPort();
        if (scheme != null && scheme.equals("ws")) {
            if (port == -1) {
                port = 80;
            }
            try {
                return new Socket(host, port);
            } catch (UnknownHostException e3) {
                throw new WebSocketException("unknown host: " + host, e3);
            } catch (IOException e4) {
                throw new WebSocketException("error while creating socket to " + this.f90877d, e4);
            }
        }
        if (scheme == null || !scheme.equals("wss")) {
            throw new WebSocketException("unsupported protocol: " + scheme);
        }
        if (port == -1) {
            port = 443;
        }
        SSLSessionCache sSLSessionCache = null;
        try {
            if (this.f90878e != null) {
                sSLSessionCache = new SSLSessionCache(new File(this.f90878e));
            }
        } catch (IOException e5) {
            this.f90882i.m84760a("Failed to initialize SSL session cache", e5, new Object[0]);
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLCertificateSocketFactory.getDefault(MBridgeCommon.DEFAULT_LOAD_TIMEOUT, sSLSessionCache).createSocket(host, port);
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSocket.getSession())) {
                return sSLSocket;
            }
            throw new WebSocketException("Error while verifying secure socket to " + this.f90877d);
        } catch (UnknownHostException e6) {
            throw new WebSocketException("unknown host: " + host, e6);
        } catch (IOException e7) {
            throw new WebSocketException("error while creating secure socket to " + this.f90877d, e7);
        }
    }

    /* JADX INFO: renamed from: i */
    static ThreadInitializer m84895i() {
        return f90873o;
    }

    /* JADX INFO: renamed from: j */
    static ThreadFactory m84896j() {
        return f90872n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m84897n() {
        try {
            try {
                Socket socketM84894f = m84894f();
                synchronized (this) {
                    this.f90875b = socketM84894f;
                    if (this.f90874a == State.DISCONNECTED) {
                        try {
                            this.f90875b.close();
                            this.f90875b = null;
                            m84901c();
                            return;
                        } catch (IOException e3) {
                            throw new RuntimeException(e3);
                        }
                    }
                    DataInputStream dataInputStream = new DataInputStream(socketM84894f.getInputStream());
                    OutputStream outputStream = socketM84894f.getOutputStream();
                    outputStream.write(this.f90881h.m84914c());
                    byte[] bArr = new byte[1000];
                    ArrayList arrayList = new ArrayList();
                    boolean z2 = false;
                    while (true) {
                        int i3 = 0;
                        while (true) {
                            if (z2) {
                                this.f90881h.m84916f((String) arrayList.get(0));
                                arrayList.remove(0);
                                HashMap map = new HashMap();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String[] strArrSplit = ((String) it.next()).split(": ", 2);
                                    String str = strArrSplit[0];
                                    Locale locale = Locale.US;
                                    map.put(str.toLowerCase(locale), strArrSplit[1].toLowerCase(locale));
                                }
                                this.f90881h.m84915e(map);
                                this.f90880g.m84934h(outputStream);
                                this.f90879f.m84924g(dataInputStream);
                                this.f90874a = State.CONNECTED;
                                this.f90880g.m84932d().start();
                                this.f90876c.mo84090d();
                                this.f90879f.m84923f();
                                m84901c();
                                return;
                            }
                            int i4 = dataInputStream.read();
                            if (i4 == -1) {
                                throw new WebSocketException("Connection closed before handshake was complete");
                            }
                            bArr[i3] = (byte) i4;
                            int i5 = i3 + 1;
                            if (bArr[i3] != 10 || bArr[i3 - 1] != 13) {
                                if (i5 == 1000) {
                                    throw new WebSocketException("Unexpected long line in handshake: " + new String(bArr, f90871m));
                                }
                                i3 = i5;
                            }
                        }
                        String str2 = new String(bArr, f90871m);
                        if (str2.trim().equals("")) {
                            z2 = true;
                        } else {
                            arrayList.add(str2.trim());
                        }
                        bArr = new byte[1000];
                    }
                }
            } catch (Throwable th) {
                m84901c();
                throw th;
            }
        } catch (WebSocketException e4) {
            this.f90876c.mo84089c(e4);
        } catch (Throwable th2) {
            this.f90876c.mo84089c(new WebSocketException("error while connecting: " + th2.getMessage(), th2));
        }
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m84898o(byte b3, byte[] bArr) {
        try {
            if (this.f90874a != State.CONNECTED) {
                this.f90876c.mo84089c(new WebSocketException("error while sending data: not connected"));
            } else {
                try {
                    this.f90880g.m84933g(b3, true, bArr);
                } catch (IOException e3) {
                    this.f90876c.mo84089c(new WebSocketException("Failed to send frame", e3));
                    m84901c();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m84899q() {
        try {
            this.f90874a = State.DISCONNECTING;
            this.f90880g.m84935i();
            this.f90880g.m84933g((byte) 8, true, new byte[0]);
        } catch (IOException e3) {
            this.f90876c.mo84089c(new WebSocketException("Failed to send close frame", e3));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84900b() throws InterruptedException {
        if (this.f90880g.m84932d().getState() != Thread.State.NEW) {
            this.f90880g.m84932d().join();
        }
        m84904h().join();
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m84901c() {
        int i3 = C120433.f90886a[this.f90874a.ordinal()];
        if (i3 == 1) {
            this.f90874a = State.DISCONNECTED;
            return;
        }
        if (i3 == 2) {
            m84893d();
            return;
        }
        if (i3 == 3) {
            m84899q();
        } else if (i3 != 4) {
            if (i3 != 5) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m84902e() {
        if (this.f90874a != State.NONE) {
            this.f90876c.mo84089c(new WebSocketException("connect() already called"));
            m84901c();
            return;
        }
        m84895i().mo84891a(m84904h(), "TubeSockReader-" + this.f90883j);
        this.f90874a = State.CONNECTING;
        m84904h().start();
    }

    /* JADX INFO: renamed from: g */
    WebSocketEventHandler m84903g() {
        return this.f90876c;
    }

    /* JADX INFO: renamed from: h */
    Thread m84904h() {
        return this.f90884k;
    }

    /* JADX INFO: renamed from: k */
    void m84905k(WebSocketException webSocketException) {
        this.f90876c.mo84089c(webSocketException);
        if (this.f90874a == State.CONNECTED) {
            m84901c();
        }
        m84893d();
    }

    /* JADX INFO: renamed from: l */
    void m84906l() {
        m84893d();
    }

    /* JADX INFO: renamed from: m */
    synchronized void m84907m(byte[] bArr) {
        m84898o((byte) 10, bArr);
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m84908p(String str) {
        m84898o((byte) 1, str.getBytes(f90871m));
    }

    /* JADX INFO: renamed from: r */
    public void m84909r(WebSocketEventHandler webSocketEventHandler) {
        this.f90876c = webSocketEventHandler;
    }
}
