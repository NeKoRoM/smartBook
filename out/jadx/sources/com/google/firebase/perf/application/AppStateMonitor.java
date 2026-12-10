package com.google.firebase.perf.application;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.FrameMetricsCalculator;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.p201v1.ApplicationProcessState;
import com.google.firebase.perf.p201v1.TraceMetric;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.Optional;
import com.google.firebase.perf.util.ScreenTraceUtil;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class AppStateMonitor implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: t */
    private static final AndroidLogger f91394t = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: u */
    private static volatile AppStateMonitor f91395u;

    /* JADX INFO: renamed from: b */
    private final WeakHashMap f91396b;

    /* JADX INFO: renamed from: c */
    private final WeakHashMap f91397c;

    /* JADX INFO: renamed from: d */
    private final WeakHashMap f91398d;

    /* JADX INFO: renamed from: f */
    private final WeakHashMap f91399f;

    /* JADX INFO: renamed from: g */
    private final Map f91400g;

    /* JADX INFO: renamed from: h */
    private final Set f91401h;

    /* JADX INFO: renamed from: i */
    private Set f91402i;

    /* JADX INFO: renamed from: j */
    private final AtomicInteger f91403j;

    /* JADX INFO: renamed from: k */
    private final TransportManager f91404k;

    /* JADX INFO: renamed from: l */
    private final ConfigResolver f91405l;

    /* JADX INFO: renamed from: m */
    private final Clock f91406m;

    /* JADX INFO: renamed from: n */
    private final boolean f91407n;

    /* JADX INFO: renamed from: o */
    private Timer f91408o;

    /* JADX INFO: renamed from: p */
    private Timer f91409p;

    /* JADX INFO: renamed from: q */
    private ApplicationProcessState f91410q;

    /* JADX INFO: renamed from: r */
    private boolean f91411r;

    /* JADX INFO: renamed from: s */
    private boolean f91412s;

    public interface AppColdStartCallback {
        /* JADX INFO: renamed from: a */
        void mo85601a();
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface AppStateCallback {
        void onUpdateAppState(ApplicationProcessState applicationProcessState);
    }

    AppStateMonitor(TransportManager transportManager, Clock clock) {
        this(transportManager, clock, ConfigResolver.m85639g(), m85607g());
    }

    AppStateMonitor(TransportManager transportManager, Clock clock, ConfigResolver configResolver, boolean z2) {
        this.f91396b = new WeakHashMap();
        this.f91397c = new WeakHashMap();
        this.f91398d = new WeakHashMap();
        this.f91399f = new WeakHashMap();
        this.f91400g = new HashMap();
        this.f91401h = new HashSet();
        this.f91402i = new HashSet();
        this.f91403j = new AtomicInteger(0);
        this.f91410q = ApplicationProcessState.BACKGROUND;
        this.f91411r = false;
        this.f91412s = true;
        this.f91404k = transportManager;
        this.f91406m = clock;
        this.f91405l = configResolver;
        this.f91407n = z2;
    }

    /* JADX INFO: renamed from: b */
    public static AppStateMonitor m85605b() {
        if (f91395u == null) {
            synchronized (AppStateMonitor.class) {
                try {
                    if (f91395u == null) {
                        f91395u = new AppStateMonitor(TransportManager.m86041k(), new Clock());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f91395u;
    }

    /* JADX INFO: renamed from: c */
    public static String m85606c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m85607g() {
        return FrameMetricsRecorder.m85623a();
    }

    /* JADX INFO: renamed from: l */
    private void m85608l() {
        synchronized (this.f91402i) {
            try {
                for (AppColdStartCallback appColdStartCallback : this.f91402i) {
                    if (appColdStartCallback != null) {
                        appColdStartCallback.mo85601a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m85609m(Activity activity) {
        Trace trace = (Trace) this.f91399f.get(activity);
        if (trace == null) {
            return;
        }
        this.f91399f.remove(activity);
        Optional optionalM85627e = ((FrameMetricsRecorder) this.f91397c.get(activity)).m85627e();
        if (!optionalM85627e.m86077d()) {
            f91394t.m85780k("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            ScreenTraceUtil.m86080a(trace, (FrameMetricsCalculator.PerfFrameMetrics) optionalM85627e.m86076c());
            trace.stop();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m85610n(String str, Timer timer, Timer timer2) {
        if (this.f91405l.m85656K()) {
            TraceMetric.Builder builderM86353l = TraceMetric.m86324L().m86361t(str).m86359r(timer.m86089g()).m86360s(timer.m86088f(timer2)).m86353l(SessionManager.getInstance().perfSession().m85965c());
            int andSet = this.f91403j.getAndSet(0);
            synchronized (this.f91400g) {
                try {
                    builderM86353l.m86355n(this.f91400g);
                    if (andSet != 0) {
                        builderM86353l.m86357p(Constants.CounterNames.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                    }
                    this.f91400g.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f91404k.m86057C(builderM86353l.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m85611o(Activity activity) {
        if (m85617h() && this.f91405l.m85656K()) {
            FrameMetricsRecorder frameMetricsRecorder = new FrameMetricsRecorder(activity);
            this.f91397c.put(activity, frameMetricsRecorder);
            if (activity instanceof FragmentActivity) {
                FragmentStateMonitor fragmentStateMonitor = new FragmentStateMonitor(this.f91406m, this.f91404k, this, frameMetricsRecorder);
                this.f91398d.put(activity, fragmentStateMonitor);
                ((FragmentActivity) activity).getSupportFragmentManager().m31027r1(fragmentStateMonitor, true);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m85612q(ApplicationProcessState applicationProcessState) {
        this.f91410q = applicationProcessState;
        synchronized (this.f91401h) {
            try {
                Iterator it = this.f91401h.iterator();
                while (it.hasNext()) {
                    AppStateCallback appStateCallback = (AppStateCallback) ((WeakReference) it.next()).get();
                    if (appStateCallback != null) {
                        appStateCallback.onUpdateAppState(this.f91410q);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public ApplicationProcessState m85613a() {
        return this.f91410q;
    }

    /* JADX INFO: renamed from: d */
    public void m85614d(String str, long j3) {
        synchronized (this.f91400g) {
            try {
                Long l2 = (Long) this.f91400g.get(str);
                if (l2 == null) {
                    this.f91400g.put(str, Long.valueOf(j3));
                } else {
                    this.f91400g.put(str, Long.valueOf(l2.longValue() + j3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m85615e(int i3) {
        this.f91403j.addAndGet(i3);
    }

    /* JADX INFO: renamed from: f */
    public boolean m85616f() {
        return this.f91412s;
    }

    /* JADX INFO: renamed from: h */
    protected boolean m85617h() {
        return this.f91407n;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m85618i(Context context) {
        if (this.f91411r) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f91411r = true;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m85619j(AppColdStartCallback appColdStartCallback) {
        synchronized (this.f91402i) {
            this.f91402i.add(appColdStartCallback);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m85620k(WeakReference weakReference) {
        synchronized (this.f91401h) {
            this.f91401h.add(weakReference);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m85611o(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f91397c.remove(activity);
        if (this.f91398d.containsKey(activity)) {
            ((FragmentActivity) activity).getSupportFragmentManager().m30980P1((FragmentManager.FragmentLifecycleCallbacks) this.f91398d.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f91396b.isEmpty()) {
                this.f91408o = this.f91406m.m86060a();
                this.f91396b.put(activity, Boolean.TRUE);
                if (this.f91412s) {
                    m85612q(ApplicationProcessState.FOREGROUND);
                    m85608l();
                    this.f91412s = false;
                } else {
                    m85610n(Constants.TraceNames.BACKGROUND_TRACE_NAME.toString(), this.f91409p, this.f91408o);
                    m85612q(ApplicationProcessState.FOREGROUND);
                }
            } else {
                this.f91396b.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (m85617h() && this.f91405l.m85656K()) {
                if (!this.f91397c.containsKey(activity)) {
                    m85611o(activity);
                }
                ((FrameMetricsRecorder) this.f91397c.get(activity)).m85625c();
                Trace trace = new Trace(m85606c(activity), this.f91404k, this.f91406m, this);
                trace.start();
                this.f91399f.put(activity, trace);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            if (m85617h()) {
                m85609m(activity);
            }
            if (this.f91396b.containsKey(activity)) {
                this.f91396b.remove(activity);
                if (this.f91396b.isEmpty()) {
                    this.f91409p = this.f91406m.m86060a();
                    m85610n(Constants.TraceNames.FOREGROUND_TRACE_NAME.toString(), this.f91408o, this.f91409p);
                    m85612q(ApplicationProcessState.BACKGROUND);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m85621p(WeakReference weakReference) {
        synchronized (this.f91401h) {
            this.f91401h.remove(weakReference);
        }
    }
}
