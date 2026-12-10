package com.google.firebase.perf.metrics;

import com.google.firebase.perf.application.AppStateMonitor;
import com.google.firebase.perf.application.AppStateUpdateHandler;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.network.NetworkRequestMetricBuilderUtil;
import com.google.firebase.perf.p201v1.NetworkRequestMetric;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionAwareObject;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Utils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkRequestMetricBuilder extends AppStateUpdateHandler implements SessionAwareObject {

    /* JADX INFO: renamed from: k */
    private static final AndroidLogger f91518k = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: b */
    private final List f91519b;

    /* JADX INFO: renamed from: c */
    private final GaugeManager f91520c;

    /* JADX INFO: renamed from: d */
    private final TransportManager f91521d;

    /* JADX INFO: renamed from: f */
    private final NetworkRequestMetric.Builder f91522f;

    /* JADX INFO: renamed from: g */
    private final WeakReference f91523g;

    /* JADX INFO: renamed from: h */
    private String f91524h;

    /* JADX INFO: renamed from: i */
    private boolean f91525i;

    /* JADX INFO: renamed from: j */
    private boolean f91526j;

    private NetworkRequestMetricBuilder(TransportManager transportManager) {
        this(transportManager, AppStateMonitor.m85605b(), GaugeManager.getInstance());
    }

    public NetworkRequestMetricBuilder(TransportManager transportManager, AppStateMonitor appStateMonitor, GaugeManager gaugeManager) {
        super(appStateMonitor);
        this.f91522f = NetworkRequestMetric.m86205R();
        this.f91523g = new WeakReference(this);
        this.f91521d = transportManager;
        this.f91520c = gaugeManager;
        this.f91519b = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    /* JADX INFO: renamed from: d */
    public static NetworkRequestMetricBuilder m85822d(TransportManager transportManager) {
        return new NetworkRequestMetricBuilder(transportManager);
    }

    /* JADX INFO: renamed from: h */
    private boolean m85823h() {
        return this.f91522f.m86257m();
    }

    /* JADX INFO: renamed from: i */
    private boolean m85824i() {
        return this.f91522f.m86259o();
    }

    /* JADX INFO: renamed from: j */
    private static boolean m85825j(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: A */
    public NetworkRequestMetricBuilder m85826A(long j3) {
        this.f91522f.m86268x(j3);
        if (SessionManager.getInstance().perfSession().m85967g()) {
            this.f91520c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m85966f());
        }
        return this;
    }

    /* JADX INFO: renamed from: B */
    public NetworkRequestMetricBuilder m85827B(long j3) {
        this.f91522f.m86269y(j3);
        return this;
    }

    /* JADX INFO: renamed from: C */
    public NetworkRequestMetricBuilder m85828C(String str) {
        if (str != null) {
            this.f91522f.m86270z(Utils.m86099e(Utils.m86098d(str), 2000));
        }
        return this;
    }

    /* JADX INFO: renamed from: D */
    public NetworkRequestMetricBuilder m85829D(String str) {
        this.f91524h = str;
        return this;
    }

    @Override // com.google.firebase.perf.session.SessionAwareObject
    /* JADX INFO: renamed from: a */
    public void mo85830a(PerfSession perfSession) {
        if (perfSession == null) {
            f91518k.m85779j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!m85823h() || m85824i()) {
                return;
            }
            this.f91519b.add(perfSession);
        }
    }

    /* JADX INFO: renamed from: c */
    public NetworkRequestMetric m85831c() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f91523g);
        unregisterForAppState();
        com.google.firebase.perf.p201v1.PerfSession[] perfSessionArrM85962d = PerfSession.m85962d(m85832e());
        if (perfSessionArrM85962d != null) {
            this.f91522f.m86254h(Arrays.asList(perfSessionArrM85962d));
        }
        NetworkRequestMetric networkRequestMetricBuild = this.f91522f.build();
        if (!NetworkRequestMetricBuilderUtil.m85958c(this.f91524h)) {
            f91518k.m85771a("Dropping network request from a 'User-Agent' that is not allowed");
            return networkRequestMetricBuild;
        }
        if (this.f91525i) {
            if (this.f91526j) {
                f91518k.m85771a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return networkRequestMetricBuild;
        }
        this.f91521d.m86056B(networkRequestMetricBuild, getAppState());
        this.f91525i = true;
        return networkRequestMetricBuild;
    }

    /* JADX INFO: renamed from: e */
    List m85832e() {
        List listUnmodifiableList;
        synchronized (this.f91519b) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f91519b) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: f */
    public long m85833f() {
        return this.f91522f.m86256l();
    }

    /* JADX INFO: renamed from: g */
    public boolean m85834g() {
        return this.f91522f.m86258n();
    }

    /* JADX INFO: renamed from: k */
    public NetworkRequestMetricBuilder m85835k(String str) {
        NetworkRequestMetric.HttpMethod httpMethod;
        if (str != null) {
            NetworkRequestMetric.HttpMethod httpMethod2 = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.hashCode();
            switch (upperCase) {
                case "OPTIONS":
                    httpMethod = NetworkRequestMetric.HttpMethod.OPTIONS;
                    break;
                case "GET":
                    httpMethod = NetworkRequestMetric.HttpMethod.GET;
                    break;
                case "PUT":
                    httpMethod = NetworkRequestMetric.HttpMethod.PUT;
                    break;
                case "HEAD":
                    httpMethod = NetworkRequestMetric.HttpMethod.HEAD;
                    break;
                case "POST":
                    httpMethod = NetworkRequestMetric.HttpMethod.POST;
                    break;
                case "PATCH":
                    httpMethod = NetworkRequestMetric.HttpMethod.PATCH;
                    break;
                case "TRACE":
                    httpMethod = NetworkRequestMetric.HttpMethod.TRACE;
                    break;
                case "CONNECT":
                    httpMethod = NetworkRequestMetric.HttpMethod.CONNECT;
                    break;
                case "DELETE":
                    httpMethod = NetworkRequestMetric.HttpMethod.DELETE;
                    break;
                default:
                    httpMethod = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f91522f.m86261q(httpMethod);
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public NetworkRequestMetricBuilder m85836l(int i3) {
        this.f91522f.m86262r(i3);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public NetworkRequestMetricBuilder m85837o() {
        this.f91522f.m86263s(NetworkRequestMetric.NetworkClientErrorReason.GENERIC_CLIENT_ERROR);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public NetworkRequestMetricBuilder m85838q(long j3) {
        this.f91522f.m86264t(j3);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public NetworkRequestMetricBuilder m85839r(long j3) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f91523g);
        this.f91522f.m86260p(j3);
        mo85830a(perfSession);
        if (perfSession.m85967g()) {
            this.f91520c.collectGaugeMetricOnce(perfSession.m85966f());
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public NetworkRequestMetricBuilder m85840t(String str) {
        if (str == null) {
            this.f91522f.m86255i();
            return this;
        }
        if (m85825j(str)) {
            this.f91522f.m86265u(str);
        } else {
            f91518k.m85779j("The content type of the response is not a valid content-type:" + str);
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public NetworkRequestMetricBuilder m85841y(long j3) {
        this.f91522f.m86266v(j3);
        return this;
    }

    /* JADX INFO: renamed from: z */
    public NetworkRequestMetricBuilder m85842z(long j3) {
        this.f91522f.m86267w(j3);
        return this;
    }
}
