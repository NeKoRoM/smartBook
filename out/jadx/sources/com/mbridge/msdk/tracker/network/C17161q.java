package com.mbridge.msdk.tracker.network;

import android.os.SystemClock;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.same.report.C16450c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.thrid.okhttp.Call;
import com.mbridge.msdk.thrid.okhttp.Connection;
import com.mbridge.msdk.thrid.okhttp.Handshake;
import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.Route;
import com.mbridge.msdk.thrid.okhttp.TlsVersion;
import com.mbridge.msdk.tracker.C17130e;
import com.unity3d.services.core.network.core.OkHttp3Client;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URLEncoder;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.q */
/* JADX INFO: loaded from: classes10.dex */
public final class C17161q {

    /* JADX INFO: renamed from: A */
    private volatile long f125593A;

    /* JADX INFO: renamed from: B */
    private volatile long f125594B;

    /* JADX INFO: renamed from: C */
    private volatile long f125595C;

    /* JADX INFO: renamed from: D */
    private volatile long f125596D;

    /* JADX INFO: renamed from: E */
    private volatile long f125597E;

    /* JADX INFO: renamed from: F */
    private volatile long f125598F;

    /* JADX INFO: renamed from: G */
    private volatile long f125599G;

    /* JADX INFO: renamed from: H */
    private volatile List<InetAddress> f125600H;

    /* JADX INFO: renamed from: I */
    private volatile InetSocketAddress f125601I;

    /* JADX INFO: renamed from: J */
    private volatile Proxy f125602J;

    /* JADX INFO: renamed from: K */
    private volatile Handshake f125603K;

    /* JADX INFO: renamed from: L */
    private volatile Protocol f125604L;

    /* JADX INFO: renamed from: M */
    private volatile IOException f125605M;

    /* JADX INFO: renamed from: O */
    private volatile Exception f125607O;

    /* JADX INFO: renamed from: Q */
    private long f125609Q;

    /* JADX INFO: renamed from: R */
    private long f125610R;

    /* JADX INFO: renamed from: S */
    private long f125611S;

    /* JADX INFO: renamed from: T */
    private long f125612T;

    /* JADX INFO: renamed from: d */
    private volatile String f125616d;

    /* JADX INFO: renamed from: f */
    private volatile long f125618f;

    /* JADX INFO: renamed from: j */
    private volatile String f125622j;

    /* JADX INFO: renamed from: k */
    private volatile String f125623k;

    /* JADX INFO: renamed from: s */
    private volatile long f125631s;

    /* JADX INFO: renamed from: t */
    private volatile long f125632t;

    /* JADX INFO: renamed from: u */
    private volatile IOException f125633u;

    /* JADX INFO: renamed from: v */
    private volatile long f125634v;

    /* JADX INFO: renamed from: w */
    private volatile long f125635w;

    /* JADX INFO: renamed from: x */
    private volatile long f125636x;

    /* JADX INFO: renamed from: y */
    private volatile long f125637y;

    /* JADX INFO: renamed from: z */
    private volatile long f125638z;

    /* JADX INFO: renamed from: a */
    protected volatile String f125613a = "";

    /* JADX INFO: renamed from: b */
    private volatile String f125614b = "";

    /* JADX INFO: renamed from: c */
    private volatile String f125615c = "";

    /* JADX INFO: renamed from: e */
    private volatile String f125617e = "";

    /* JADX INFO: renamed from: g */
    private volatile int f125619g = -1;

    /* JADX INFO: renamed from: h */
    private volatile String f125620h = "";

    /* JADX INFO: renamed from: i */
    private volatile int f125621i = -1;

    /* JADX INFO: renamed from: l */
    private volatile String f125624l = OkHttp3Client.NETWORK_CLIENT_OKHTTP;

    /* JADX INFO: renamed from: m */
    private volatile boolean f125625m = false;

    /* JADX INFO: renamed from: n */
    private final AtomicInteger f125626n = new AtomicInteger(0);

    /* JADX INFO: renamed from: o */
    private volatile String f125627o = "";

    /* JADX INFO: renamed from: p */
    private volatile long f125628p = 0;

    /* JADX INFO: renamed from: q */
    private volatile long f125629q = 0;

    /* JADX INFO: renamed from: r */
    private volatile long f125630r = 0;

    /* JADX INFO: renamed from: N */
    private volatile boolean f125606N = false;

    /* JADX INFO: renamed from: P */
    private volatile boolean f125608P = false;

    public C17161q(String str, String str2) {
        this.f125616d = "";
        this.f125622j = "un_known";
        this.f125623k = "";
        this.f125622j = str;
        this.f125623k = str2;
        this.f125616d = UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: a */
    private static C17130e m114683a(JSONObject jSONObject, String str) {
        C17130e c17130e = new C17130e(str);
        c17130e.m114575b(0);
        c17130e.m114568a(0);
        c17130e.m114570a(C16450c.m112672c());
        c17130e.m114572a(jSONObject);
        return c17130e;
    }

    /* JADX INFO: renamed from: a */
    private static String m114684a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str2)) {
            str2 = "IOException";
        }
        sb.append(String.format(str, str2));
        sb.append(TextUtils.isEmpty(str3) ? "" : str3.replaceAll("[\\n\\r]", " "));
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private String m114685g() {
        return TextUtils.isEmpty(this.f125615c) ? "" : this.f125615c;
    }

    /* JADX INFO: renamed from: h */
    private String m114686h() {
        return TextUtils.isEmpty(this.f125614b) ? "" : this.f125614b;
    }

    /* JADX INFO: renamed from: i */
    private String m114687i() {
        return TextUtils.isEmpty(this.f125616d) ? "" : this.f125616d;
    }

    /* JADX INFO: renamed from: j */
    private String m114688j() {
        return TextUtils.isEmpty(this.f125617e) ? "" : this.f125617e;
    }

    /* JADX INFO: renamed from: k */
    private String m114689k() {
        try {
            return TextUtils.isEmpty(this.f125613a) ? "" : URLEncoder.encode(this.f125613a, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    private String m114690l() {
        return TextUtils.isEmpty(this.f125622j) ? "un_known" : this.f125622j;
    }

    /* JADX INFO: renamed from: m */
    private String m114691m() {
        return TextUtils.isEmpty(this.f125623k) ? "" : this.f125623k;
    }

    /* JADX INFO: renamed from: n */
    private int m114692n() {
        return this.f125626n.getAndAdd(0);
    }

    /* JADX INFO: renamed from: o */
    private String m114693o() {
        if (this.f125600H == null || this.f125600H.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < this.f125600H.size(); i3++) {
            try {
                InetAddress inetAddress = this.f125600H.get(i3);
                if (inetAddress != null) {
                    sb.append(inetAddress.getHostAddress());
                    if (i3 != this.f125600H.size() - 1) {
                        sb.append(StringUtils.COMMA);
                    } else {
                        continue;
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("NetworkMonitor", "getDnsResult ", e3);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    private String m114694p() {
        if (this.f125601I != null) {
            try {
                InetAddress address = this.f125601I.getAddress();
                if (address == null) {
                    return "";
                }
                String hostAddress = address.getHostAddress();
                return TextUtils.isEmpty(hostAddress) ? "" : hostAddress;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("NetworkMonitor", "getAddress ", e3);
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: q */
    private String m114695q() {
        if (this.f125603K != null) {
            try {
                TlsVersion tlsVersion = this.f125603K.tlsVersion();
                return tlsVersion == null ? "" : tlsVersion.javaName();
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("NetworkMonitor", "getTlsVersion ", e3);
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: r */
    private String m114696r() {
        try {
            if (this.f125605M != null) {
                String name = this.f125605M.getClass().getName();
                String message = this.f125605M.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    return m114684a("connection: %s ", name, message);
                }
            }
            if (this.f125633u != null) {
                String name2 = this.f125633u.getClass().getName();
                String message2 = this.f125633u.getMessage();
                if (!TextUtils.isEmpty(message2)) {
                    return m114684a("call: %s ", name2, message2);
                }
            }
            if (this.f125607O == null) {
                return "un_known";
            }
            String name3 = this.f125607O.getClass().getName();
            String message3 = this.f125607O.getMessage();
            return !TextUtils.isEmpty(message3) ? m114684a("error: %s ", name3, message3) : "un_known";
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return "un_known";
            }
            C16489af.m112968b("NetworkMonitor", "getError ", e3);
            return "un_known";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114697a() {
        this.f125634v = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public final void m114698a(int i3) {
        this.f125621i = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114699a(long j3) {
        this.f125609Q = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114700a(Call call) {
        this.f125631s = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public final void m114701a(Connection connection) {
        this.f125625m = !this.f125606N;
        if (!this.f125625m || connection == null) {
            return;
        }
        try {
            this.f125604L = connection.protocol();
            Route route = connection.route();
            if (route != null) {
                this.f125601I = route.socketAddress();
                this.f125602J = route.proxy();
            }
            this.f125603K = connection.handshake();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("NetworkMonitor", "connectionAcquired ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114702a(Handshake handshake) {
        this.f125603K = handshake;
    }

    /* JADX INFO: renamed from: a */
    public final void m114703a(Protocol protocol, IOException iOException) {
        this.f125637y = SystemClock.elapsedRealtime();
        this.f125604L = protocol;
        this.f125605M = iOException;
    }

    /* JADX INFO: renamed from: a */
    public final void m114704a(Request request) {
        this.f125593A = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public final void m114705a(Response response) {
        this.f125597E = SystemClock.elapsedRealtime();
        if (response != null) {
            try {
                Headers headers = response.headers();
                if (headers != null) {
                    String str = headers.get("Content-Type");
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                    this.f125627o = str;
                }
            } catch (Exception e3) {
                this.f125627o = "unknown";
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("NetworkMonitor", "responseHeadersEnd ", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114706a(IOException iOException) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f125632t = jElapsedRealtime;
        this.f125633u = iOException;
        if (iOException != null) {
            if (this.f125634v == 0) {
                this.f125634v = jElapsedRealtime;
            }
            if (this.f125635w == 0) {
                this.f125635w = jElapsedRealtime;
            }
            if (this.f125636x == 0) {
                this.f125636x = jElapsedRealtime;
            }
            if (this.f125637y == 0) {
                this.f125637y = jElapsedRealtime;
            }
            if (this.f125638z == 0) {
                this.f125638z = jElapsedRealtime;
            }
            if (this.f125593A == 0) {
                this.f125593A = jElapsedRealtime;
            }
            if (this.f125594B == 0) {
                this.f125594B = jElapsedRealtime;
            }
            if (this.f125595C == 0) {
                this.f125595C = jElapsedRealtime;
            }
            if (this.f125596D == 0) {
                this.f125596D = jElapsedRealtime;
            }
            if (this.f125597E == 0) {
                this.f125597E = jElapsedRealtime;
            }
            if (this.f125598F == 0) {
                this.f125598F = jElapsedRealtime;
            }
            if (this.f125599G == 0) {
                this.f125599G = jElapsedRealtime;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114707a(Exception exc) {
        this.f125607O = exc;
    }

    /* JADX INFO: renamed from: a */
    public final void m114708a(String str) {
        this.f125613a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m114709a(InetSocketAddress inetSocketAddress, Proxy proxy) {
        this.f125636x = SystemClock.elapsedRealtime();
        this.f125601I = inetSocketAddress;
        this.f125602J = proxy;
        this.f125606N = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m114710a(List<InetAddress> list) {
        this.f125635w = SystemClock.elapsedRealtime();
        this.f125600H = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m114711b() {
        this.f125638z = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: b */
    public final void m114712b(int i3) {
        Proxy.Type type;
        this.f125619g = i3;
        if (this.f125608P) {
            this.f125608P = false;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "m_request_end");
                jSONObject.put(CommonUrlParts.UUID, m114687i());
                jSONObject.put("request_uuid", m114688j());
                jSONObject.put("url", m114689k());
                jSONObject.put("timeout", this.f125609Q);
                jSONObject.put("timeout_connection", this.f125610R);
                jSONObject.put("timeout_read", this.f125611S);
                jSONObject.put("timeout_write", this.f125612T);
                jSONObject.put("scene", m114690l());
                jSONObject.put("lrid", m114686h());
                jSONObject.put("method", m114691m());
                jSONObject.put("adtp", m114685g());
                jSONObject.put("http_stack", this.f125624l);
                jSONObject.put("retry_count", m114692n() - 1);
                jSONObject.put("request_wait_duration", this.f125618f);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, (this.f125632t - this.f125631s) + this.f125618f);
                jSONObject.put("request_duration", this.f125632t - this.f125631s);
                jSONObject.put("response_code", this.f125621i);
                String strM114693o = m114693o();
                jSONObject.put("dns_result", strM114693o);
                jSONObject.put("dns_status", TextUtils.isEmpty(strM114693o) ? 2 : 1);
                jSONObject.put("is_connection_acquired", this.f125625m ? 1 : 0);
                jSONObject.put("address", m114694p());
                jSONObject.put("port", this.f125601I != null ? this.f125601I.getPort() : -1);
                jSONObject.put("proxy", (this.f125602J == null || (type = this.f125602J.type()) == null) ? "" : type.toString());
                jSONObject.put("protocol", this.f125604L != null ? this.f125604L.toString() : "");
                jSONObject.put("tls_version", m114695q());
                jSONObject.put("content_type", C16410d.m112539a(this.f125627o));
                int i4 = this.f125619g;
                jSONObject.put("result", i4);
                if (i4 != 1) {
                    jSONObject.put("error_type", this.f125620h);
                    jSONObject.put("reason", m114696r());
                }
                jSONObject.put("dns_duration", this.f125635w - this.f125634v);
                jSONObject.put("connect_duration", this.f125637y - this.f125636x);
                jSONObject.put("request_header_duration", this.f125593A - this.f125638z);
                jSONObject.put("request_body_duration", this.f125595C - this.f125594B);
                jSONObject.put("request_body_size", this.f125628p);
                jSONObject.put("response_header_duration", this.f125597E - this.f125596D);
                jSONObject.put("response_body_duration", this.f125599G - this.f125598F);
                jSONObject.put("response_body_size", this.f125629q);
                jSONObject.put("transmission_duration", this.f125596D - this.f125638z);
                jSONObject.put("current_response_body_size", this.f125630r);
                C17130e c17130eM114683a = m114683a(jSONObject, "m_request_end");
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("NetworkMonitor_" + m114690l(), "request  end  monitor = " + jSONObject.toString());
                }
                C16457d.m112733a().m112754c().m114640a(c17130eM114683a);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("NetworkMonitor", "reportRequestEnd ", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114713b(long j3) {
        this.f125610R = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m114714b(String str) {
        this.f125615c = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m114715c() {
        this.f125594B = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: c */
    public final void m114716c(long j3) {
        this.f125611S = j3;
    }

    /* JADX INFO: renamed from: c */
    public final void m114717c(String str) {
        this.f125614b = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m114718d() {
        this.f125596D = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: d */
    public final void m114719d(long j3) {
        this.f125612T = j3;
    }

    /* JADX INFO: renamed from: d */
    public final void m114720d(String str) {
        this.f125620h = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m114721e() {
        this.f125598F = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: e */
    public final void m114722e(long j3) {
        this.f125595C = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: f */
    public final long m114723f() {
        return this.f125630r;
    }

    /* JADX INFO: renamed from: f */
    public final void m114724f(long j3) {
        this.f125630r = j3;
    }

    /* JADX INFO: renamed from: g */
    public final void m114725g(long j3) {
        this.f125599G = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: h */
    public final void m114726h(long j3) {
        this.f125629q = j3;
    }

    /* JADX INFO: renamed from: i */
    public final void m114727i(long j3) {
        this.f125628p = j3;
    }

    /* JADX INFO: renamed from: j */
    public final void m114728j(long j3) {
        this.f125617e = UUID.randomUUID().toString();
        this.f125618f = j3;
        this.f125626n.addAndGet(1);
        this.f125605M = null;
        this.f125633u = null;
        this.f125607O = null;
        this.f125631s = 0L;
        this.f125632t = 0L;
        this.f125634v = 0L;
        this.f125635w = 0L;
        this.f125636x = 0L;
        this.f125637y = 0L;
        this.f125638z = 0L;
        this.f125593A = 0L;
        this.f125594B = 0L;
        this.f125595C = 0L;
        this.f125596D = 0L;
        this.f125597E = 0L;
        this.f125598F = 0L;
        this.f125599G = 0L;
        this.f125629q = 0L;
        this.f125630r = 0L;
        this.f125625m = false;
        this.f125619g = -1;
        this.f125621i = -1;
        this.f125620h = "";
        this.f125627o = "";
        this.f125628p = 0L;
        this.f125608P = false;
        this.f125608P = true;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "m_request_start");
            jSONObject.put(CommonUrlParts.UUID, m114687i());
            jSONObject.put("request_uuid", m114688j());
            jSONObject.put("lrid", m114686h());
            jSONObject.put("url", m114689k());
            jSONObject.put("timeout", this.f125609Q);
            jSONObject.put("timeout_connection", this.f125610R);
            jSONObject.put("timeout_read", this.f125611S);
            jSONObject.put("timeout_write", this.f125612T);
            jSONObject.put("scene", m114690l());
            jSONObject.put("method", m114691m());
            jSONObject.put("adtp", m114685g());
            jSONObject.put("http_stack", this.f125624l);
            jSONObject.put("retry_count", m114692n() - 1);
            jSONObject.put("request_wait_duration", this.f125618f);
            C17130e c17130eM114683a = m114683a(jSONObject, "m_request_start");
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("NetworkMonitor_" + m114690l(), "request start monitor = " + jSONObject.toString());
            }
            C16457d.m112733a().m112754c().m114640a(c17130eM114683a);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("NetworkMonitor", "reportRequestStart ", th);
            }
        }
    }
}
