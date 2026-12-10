package com.google.firebase.perf.transport;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.BuildConfig;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.application.AppStateMonitor;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.logging.ConsoleUrlGenerator;
import com.google.firebase.perf.metrics.validator.PerfMetricValidator;
import com.google.firebase.perf.p201v1.AndroidApplicationInfo;
import com.google.firebase.perf.p201v1.ApplicationInfo;
import com.google.firebase.perf.p201v1.ApplicationProcessState;
import com.google.firebase.perf.p201v1.GaugeMetric;
import com.google.firebase.perf.p201v1.NetworkRequestMetric;
import com.google.firebase.perf.p201v1.PerfMetric;
import com.google.firebase.perf.p201v1.PerfMetricOrBuilder;
import com.google.firebase.perf.p201v1.TraceMetric;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Rate;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class TransportManager implements AppStateMonitor.AppStateCallback {

    /* JADX INFO: renamed from: t */
    private static final AndroidLogger f91648t = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: u */
    private static final TransportManager f91649u = new TransportManager();

    /* JADX INFO: renamed from: b */
    private final Map f91650b;

    /* JADX INFO: renamed from: f */
    private FirebaseApp f91653f;

    /* JADX INFO: renamed from: g */
    private FirebasePerformance f91654g;

    /* JADX INFO: renamed from: h */
    private FirebaseInstallationsApi f91655h;

    /* JADX INFO: renamed from: i */
    private Provider f91656i;

    /* JADX INFO: renamed from: j */
    private FlgTransport f91657j;

    /* JADX INFO: renamed from: l */
    private Context f91659l;

    /* JADX INFO: renamed from: m */
    private ConfigResolver f91660m;

    /* JADX INFO: renamed from: n */
    private RateLimiter f91661n;

    /* JADX INFO: renamed from: o */
    private AppStateMonitor f91662o;

    /* JADX INFO: renamed from: p */
    private ApplicationInfo.Builder f91663p;

    /* JADX INFO: renamed from: q */
    private String f91664q;

    /* JADX INFO: renamed from: r */
    private String f91665r;

    /* JADX INFO: renamed from: c */
    private final ConcurrentLinkedQueue f91651c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f91652d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s */
    private boolean f91666s = false;

    /* JADX INFO: renamed from: k */
    private ExecutorService f91658k = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private TransportManager() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f91650b = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    /* JADX INFO: renamed from: D */
    private PerfMetric m86026D(PerfMetric.Builder builder, ApplicationProcessState applicationProcessState) {
        m86029G();
        ApplicationInfo.Builder builderM86145n = this.f91663p.m86145n(applicationProcessState);
        if (builder.mo86293e() || builder.mo86292d()) {
            builderM86145n = builderM86145n.mo168365clone().m86142i(m86040j());
        }
        return builder.m86297h(builderM86145n).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m86027E() {
        Context contextM82279k = this.f91653f.m82279k();
        this.f91659l = contextM82279k;
        this.f91664q = contextM82279k.getPackageName();
        this.f91660m = ConfigResolver.m85639g();
        this.f91661n = new RateLimiter(this.f91659l, new Rate(100L, 1L, TimeUnit.MINUTES), 500L);
        this.f91662o = AppStateMonitor.m85605b();
        this.f91657j = new FlgTransport(this.f91656i, this.f91660m.m85659a());
        m86038h();
    }

    /* JADX INFO: renamed from: F */
    private void m86028F(PerfMetric.Builder builder, ApplicationProcessState applicationProcessState) {
        if (!m86059u()) {
            if (m86048s(builder)) {
                f91648t.m85772b("Transport is not initialized yet, %s will be queued for to be dispatched later", m86044n(builder));
                this.f91651c.add(new PendingPerfEvent(builder, applicationProcessState));
                return;
            }
            return;
        }
        PerfMetric perfMetricM86026D = m86026D(builder, applicationProcessState);
        if (m86049t(perfMetricM86026D)) {
            m86037g(perfMetricM86026D);
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    /* JADX INFO: renamed from: G */
    private void m86029G() {
        String str;
        if (this.f91660m.m85656K()) {
            if (!this.f91663p.m86141h() || this.f91666s) {
                try {
                    str = (String) Tasks.await(this.f91655h.getId(), ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e3) {
                    f91648t.m85774d("Task to retrieve Installation Id is interrupted: %s", e3.getMessage());
                    str = null;
                } catch (ExecutionException e4) {
                    f91648t.m85774d("Unable to retrieve Installation Id: %s", e4.getMessage());
                    str = null;
                } catch (TimeoutException e5) {
                    f91648t.m85774d("Task to retrieve Installation Id is timed out: %s", e5.getMessage());
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    f91648t.m85779j("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                } else {
                    this.f91663p.m86144m(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private void m86030H() {
        if (this.f91654g == null && m86059u()) {
            this.f91654g = FirebasePerformance.m85598c();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m86037g(PerfMetric perfMetric) {
        if (perfMetric.mo86293e()) {
            f91648t.m85776g("Logging %s. In a minute, visit the Firebase console to view your data: %s", m86044n(perfMetric), m86039i(perfMetric.mo86294f()));
        } else {
            f91648t.m85776g("Logging %s", m86044n(perfMetric));
        }
        this.f91657j.m86008b(perfMetric);
    }

    /* JADX INFO: renamed from: h */
    private void m86038h() {
        this.f91662o.m85620k(new WeakReference(f91649u));
        ApplicationInfo.Builder builderM86131u = ApplicationInfo.m86131u();
        this.f91663p = builderM86131u;
        builderM86131u.m86146o(this.f91653f.m82281n().m82307c()).m86143l(AndroidApplicationInfo.m86105n().m86111h(this.f91664q).m86112i(BuildConfig.f91375b).m86113l(m86046p(this.f91659l)));
        this.f91652d.set(true);
        while (!this.f91651c.isEmpty()) {
            final PendingPerfEvent pendingPerfEvent = (PendingPerfEvent) this.f91651c.poll();
            if (pendingPerfEvent != null) {
                this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f91678b.m86050v(pendingPerfEvent);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private String m86039i(TraceMetric traceMetric) {
        String name = traceMetric.getName();
        return name.startsWith("_st_") ? ConsoleUrlGenerator.m85783c(this.f91665r, this.f91664q, name) : ConsoleUrlGenerator.m85781a(this.f91665r, this.f91664q, name);
    }

    /* JADX INFO: renamed from: j */
    private Map m86040j() {
        m86030H();
        FirebasePerformance firebasePerformance = this.f91654g;
        return firebasePerformance != null ? firebasePerformance.m85599b() : Collections.emptyMap();
    }

    /* JADX INFO: renamed from: k */
    public static TransportManager m86041k() {
        return f91649u;
    }

    /* JADX INFO: renamed from: l */
    private static String m86042l(GaugeMetric gaugeMetric) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(gaugeMetric.m86191t()), Integer.valueOf(gaugeMetric.m86189q()), Integer.valueOf(gaugeMetric.m86188p()));
    }

    /* JADX INFO: renamed from: m */
    private static String m86043m(NetworkRequestMetric networkRequestMetric) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", networkRequestMetric.m86243I(), networkRequestMetric.m86246L() ? String.valueOf(networkRequestMetric.m86235A()) : "UNKNOWN", new DecimalFormat("#.####").format((networkRequestMetric.m86250P() ? networkRequestMetric.m86241G() : 0L) / 1000.0d));
    }

    /* JADX INFO: renamed from: n */
    private static String m86044n(PerfMetricOrBuilder perfMetricOrBuilder) {
        if (perfMetricOrBuilder.mo86293e()) {
            return m86045o(perfMetricOrBuilder.mo86294f());
        }
        if (perfMetricOrBuilder.mo86292d()) {
            return m86043m(perfMetricOrBuilder.mo86289a());
        }
        return perfMetricOrBuilder.mo86291c() ? m86042l(perfMetricOrBuilder.mo86290b()) : "log";
    }

    /* JADX INFO: renamed from: o */
    private static String m86045o(TraceMetric traceMetric) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", traceMetric.getName(), new DecimalFormat("#.####").format(traceMetric.m86343B() / 1000.0d));
    }

    /* JADX INFO: renamed from: p */
    private static String m86046p(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: q */
    private void m86047q(PerfMetric perfMetric) {
        if (perfMetric.mo86293e()) {
            this.f91662o.m85614d(Constants.CounterNames.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (perfMetric.mo86292d()) {
            this.f91662o.m85614d(Constants.CounterNames.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m86048s(PerfMetricOrBuilder perfMetricOrBuilder) {
        Integer num = (Integer) this.f91650b.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int iIntValue = num.intValue();
        Integer num2 = (Integer) this.f91650b.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) this.f91650b.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int iIntValue3 = num3.intValue();
        if (perfMetricOrBuilder.mo86293e() && iIntValue > 0) {
            this.f91650b.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (perfMetricOrBuilder.mo86292d() && iIntValue2 > 0) {
            this.f91650b.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!perfMetricOrBuilder.mo86291c() || iIntValue3 <= 0) {
            f91648t.m85772b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", m86044n(perfMetricOrBuilder), num, num2, num3);
            return false;
        }
        this.f91650b.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m86049t(PerfMetric perfMetric) {
        if (!this.f91660m.m85656K()) {
            f91648t.m85776g("Performance collection is not enabled, dropping %s", m86044n(perfMetric));
            return false;
        }
        if (!perfMetric.m86295l().m86138q()) {
            f91648t.m85780k("App Instance ID is null or empty, dropping %s", m86044n(perfMetric));
            return false;
        }
        if (!PerfMetricValidator.m85886b(perfMetric, this.f91659l)) {
            f91648t.m85780k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", m86044n(perfMetric));
            return false;
        }
        if (!this.f91661n.m86016h(perfMetric)) {
            m86047q(perfMetric);
            f91648t.m85776g("Event dropped due to device sampling - %s", m86044n(perfMetric));
            return false;
        }
        if (!this.f91661n.m86015g(perfMetric)) {
            return true;
        }
        m86047q(perfMetric);
        f91648t.m85776g("Rate limited (per device) - %s", m86044n(perfMetric));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m86050v(PendingPerfEvent pendingPerfEvent) {
        m86028F(pendingPerfEvent.f91628a, pendingPerfEvent.f91629b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void m86051w(TraceMetric traceMetric, ApplicationProcessState applicationProcessState) {
        m86028F(PerfMetric.m86284n().m86300m(traceMetric), applicationProcessState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public /* synthetic */ void m86052x(NetworkRequestMetric networkRequestMetric, ApplicationProcessState applicationProcessState) {
        m86028F(PerfMetric.m86284n().m86299l(networkRequestMetric), applicationProcessState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public /* synthetic */ void m86053y(GaugeMetric gaugeMetric, ApplicationProcessState applicationProcessState) {
        m86028F(PerfMetric.m86284n().m86298i(gaugeMetric), applicationProcessState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public /* synthetic */ void m86054z() {
        this.f91661n.m86014a(this.f91666s);
    }

    /* JADX INFO: renamed from: A */
    public void m86055A(final GaugeMetric gaugeMetric, final ApplicationProcessState applicationProcessState) {
        this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91668b.m86053y(gaugeMetric, applicationProcessState);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public void m86056B(final NetworkRequestMetric networkRequestMetric, final ApplicationProcessState applicationProcessState) {
        this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f91674b.m86052x(networkRequestMetric, applicationProcessState);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public void m86057C(final TraceMetric traceMetric, final ApplicationProcessState applicationProcessState) {
        this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f91671b.m86051w(traceMetric, applicationProcessState);
            }
        });
    }

    @Override // com.google.firebase.perf.application.AppStateMonitor.AppStateCallback
    public void onUpdateAppState(ApplicationProcessState applicationProcessState) {
        this.f91666s = applicationProcessState == ApplicationProcessState.FOREGROUND;
        if (m86059u()) {
            this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91667b.m86054z();
                }
            });
        }
    }

    /* JADX INFO: renamed from: r */
    public void m86058r(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider) {
        this.f91653f = firebaseApp;
        this.f91665r = firebaseApp.m82281n().m82310f();
        this.f91655h = firebaseInstallationsApi;
        this.f91656i = provider;
        this.f91658k.execute(new Runnable() { // from class: com.google.firebase.perf.transport.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f91677b.m86027E();
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public boolean m86059u() {
        return this.f91652d.get();
    }
}
