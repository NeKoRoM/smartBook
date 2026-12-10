package com.google.firebase.database.connection;

import com.google.firebase.database.logging.LogWrapper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
class Connection implements WebsocketConnection.Delegate {

    /* JADX INFO: renamed from: f */
    private static long f90125f;

    /* JADX INFO: renamed from: a */
    private HostInfo f90126a;

    /* JADX INFO: renamed from: b */
    private WebsocketConnection f90127b;

    /* JADX INFO: renamed from: c */
    private Delegate f90128c;

    /* JADX INFO: renamed from: d */
    private State f90129d;

    /* JADX INFO: renamed from: e */
    private final LogWrapper f90130e;

    public interface Delegate {
        /* JADX INFO: renamed from: b */
        void mo83910b(Map map);

        /* JADX INFO: renamed from: f */
        void mo83911f(String str);

        /* JADX INFO: renamed from: i */
        void mo83912i(long j3, String str);

        /* JADX INFO: renamed from: k */
        void mo83913k(DisconnectReason disconnectReason);

        /* JADX INFO: renamed from: m */
        void mo83914m(String str);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum DisconnectReason {
        SERVER_RESET,
        OTHER
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum State {
        REALTIME_CONNECTING,
        REALTIME_CONNECTED,
        REALTIME_DISCONNECTED
    }

    public Connection(ConnectionContext connectionContext, HostInfo hostInfo, String str, Delegate delegate, String str2, String str3) {
        long j3 = f90125f;
        f90125f = 1 + j3;
        this.f90126a = hostInfo;
        this.f90128c = delegate;
        this.f90130e = new LogWrapper(connectionContext.m83922f(), "Connection", "conn_" + j3);
        this.f90129d = State.REALTIME_CONNECTING;
        this.f90127b = new WebsocketConnection(connectionContext, hostInfo, str, str3, this, str2);
    }

    /* JADX INFO: renamed from: e */
    private void m83897e(long j3, String str) {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("realtime connection established", new Object[0]);
        }
        this.f90129d = State.REALTIME_CONNECTED;
        this.f90128c.mo83912i(j3, str);
    }

    /* JADX INFO: renamed from: f */
    private void m83898f(String str) {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("Connection shutdown command received. Shutting down...", new Object[0]);
        }
        this.f90128c.mo83914m(str);
        m83906c();
    }

    /* JADX INFO: renamed from: g */
    private void m83899g(Map map) {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("Got control message: " + map.toString(), new Object[0]);
        }
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (this.f90130e.m84764f()) {
                    this.f90130e.m84761b("Got invalid control message: " + map.toString(), new Object[0]);
                }
                m83906c();
                return;
            }
            if (str.equals("s")) {
                m83898f((String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (str.equals("r")) {
                m83902j((String) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (str.equals("h")) {
                m83901i((Map) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("Ignoring unknown control message: " + str, new Object[0]);
            }
        } catch (ClassCastException e3) {
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("Failed to parse control message: " + e3.toString(), new Object[0]);
            }
            m83906c();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m83900h(Map map) {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("received data message: " + map.toString(), new Object[0]);
        }
        this.f90128c.mo83910b(map);
    }

    /* JADX INFO: renamed from: i */
    private void m83901i(Map map) {
        long jLongValue = ((Long) map.get("ts")).longValue();
        this.f90128c.mo83911f((String) map.get("h"));
        String str = (String) map.get("s");
        if (this.f90129d == State.REALTIME_CONNECTING) {
            this.f90127b.m84085y();
            m83897e(jLongValue, str);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m83902j(String str) {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("Got a reset; killing connection to " + this.f90126a.m83933b() + "; Updating internalHost to " + str, new Object[0]);
        }
        this.f90128c.mo83911f(str);
        m83907d(DisconnectReason.SERVER_RESET);
    }

    /* JADX INFO: renamed from: l */
    private void m83903l(Map map, boolean z2) {
        if (this.f90129d != State.REALTIME_CONNECTED) {
            this.f90130e.m84761b("Tried to send on an unconnected connection", new Object[0]);
            return;
        }
        if (z2) {
            this.f90130e.m84761b("Sending data (contents hidden)", new Object[0]);
        } else {
            this.f90130e.m84761b("Sending data: %s", map);
        }
        this.f90127b.m84084v(map);
    }

    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    /* JADX INFO: renamed from: a */
    public void mo83904a(Map map) {
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (this.f90130e.m84764f()) {
                    this.f90130e.m84761b("Failed to parse server message: missing message type:" + map.toString(), new Object[0]);
                }
                m83906c();
                return;
            }
            if (str.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                m83900h((Map) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (str.equals("c")) {
                m83899g((Map) map.get(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                return;
            }
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("Ignoring unknown server message type: " + str, new Object[0]);
            }
        } catch (ClassCastException e3) {
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("Failed to parse server message: " + e3.toString(), new Object[0]);
            }
            m83906c();
        }
    }

    @Override // com.google.firebase.database.connection.WebsocketConnection.Delegate
    /* JADX INFO: renamed from: b */
    public void mo83905b(boolean z2) {
        this.f90127b = null;
        if (z2 || this.f90129d != State.REALTIME_CONNECTING) {
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("Realtime connection lost", new Object[0]);
            }
        } else if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("Realtime connection failed", new Object[0]);
        }
        m83906c();
    }

    /* JADX INFO: renamed from: c */
    public void m83906c() {
        m83907d(DisconnectReason.OTHER);
    }

    /* JADX INFO: renamed from: d */
    public void m83907d(DisconnectReason disconnectReason) {
        State state = this.f90129d;
        State state2 = State.REALTIME_DISCONNECTED;
        if (state != state2) {
            if (this.f90130e.m84764f()) {
                this.f90130e.m84761b("closing realtime connection", new Object[0]);
            }
            this.f90129d = state2;
            WebsocketConnection websocketConnection = this.f90127b;
            if (websocketConnection != null) {
                websocketConnection.m84082k();
                this.f90127b = null;
            }
            this.f90128c.mo83913k(disconnectReason);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m83908k() {
        if (this.f90130e.m84764f()) {
            this.f90130e.m84761b("Opening a connection", new Object[0]);
        }
        this.f90127b.m84083t();
    }

    /* JADX INFO: renamed from: m */
    public void m83909m(Map map, boolean z2) {
        HashMap map2 = new HashMap();
        map2.put("t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
        map2.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, map);
        m83903l(map2, z2);
    }
}
