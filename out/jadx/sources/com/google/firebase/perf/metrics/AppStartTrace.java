package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Keep;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.OnLifecycleEvent;
import androidx.p504lifecycle.ProcessLifecycleOwner;
import com.google.firebase.FirebaseApp;
import com.google.firebase.StartupTime;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.ApplicationProcessState;
import com.google.firebase.perf.p201v1.TraceMetric;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Clock;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.perf.util.FirstDrawDoneListener;
import com.google.firebase.perf.util.PreDrawListener;
import com.google.firebase.perf.util.Timer;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, LifecycleObserver {

    /* JADX INFO: renamed from: A */
    private static final Timer f91482A = new Clock().m86060a();

    /* JADX INFO: renamed from: B */
    private static final long f91483B = TimeUnit.MINUTES.toMicros(1);

    /* JADX INFO: renamed from: C */
    private static volatile AppStartTrace f91484C;

    /* JADX INFO: renamed from: D */
    private static ExecutorService f91485D;

    /* JADX INFO: renamed from: c */
    private final TransportManager f91487c;

    /* JADX INFO: renamed from: d */
    private final Clock f91488d;

    /* JADX INFO: renamed from: f */
    private final ConfigResolver f91489f;

    /* JADX INFO: renamed from: g */
    private final TraceMetric.Builder f91490g;

    /* JADX INFO: renamed from: h */
    private Context f91491h;

    /* JADX INFO: renamed from: i */
    private WeakReference f91492i;

    /* JADX INFO: renamed from: j */
    private WeakReference f91493j;

    /* JADX INFO: renamed from: l */
    private final Timer f91495l;

    /* JADX INFO: renamed from: m */
    private final Timer f91496m;

    /* JADX INFO: renamed from: v */
    private PerfSession f91505v;

    /* JADX INFO: renamed from: b */
    private boolean f91486b = false;

    /* JADX INFO: renamed from: k */
    private boolean f91494k = false;

    /* JADX INFO: renamed from: n */
    private Timer f91497n = null;

    /* JADX INFO: renamed from: o */
    private Timer f91498o = null;

    /* JADX INFO: renamed from: p */
    private Timer f91499p = null;

    /* JADX INFO: renamed from: q */
    private Timer f91500q = null;

    /* JADX INFO: renamed from: r */
    private Timer f91501r = null;

    /* JADX INFO: renamed from: s */
    private Timer f91502s = null;

    /* JADX INFO: renamed from: t */
    private Timer f91503t = null;

    /* JADX INFO: renamed from: u */
    private Timer f91504u = null;

    /* JADX INFO: renamed from: w */
    private boolean f91506w = false;

    /* JADX INFO: renamed from: x */
    private int f91507x = 0;

    /* JADX INFO: renamed from: y */
    private final DrawCounter f91508y = new DrawCounter();

    /* JADX INFO: renamed from: z */
    private boolean f91509z = false;

    /* JADX INFO: loaded from: classes13.dex */
    private final class DrawCounter implements ViewTreeObserver.OnDrawListener {
        private DrawCounter() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AppStartTrace.m85798l(AppStartTrace.this);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class StartFromBackgroundRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final AppStartTrace f91511b;

        public StartFromBackgroundRunnable(AppStartTrace appStartTrace) {
            this.f91511b = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f91511b.f91497n == null) {
                this.f91511b.f91506w = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    AppStartTrace(TransportManager transportManager, Clock clock, ConfigResolver configResolver, ExecutorService executorService) {
        this.f91487c = transportManager;
        this.f91488d = clock;
        this.f91489f = configResolver;
        f91485D = executorService;
        this.f91490g = TraceMetric.m86324L().m86361t("_experiment_app_start_ttid");
        this.f91495l = Build.VERSION.SDK_INT >= 24 ? Timer.m86084h(Process.getStartElapsedRealtime()) : null;
        StartupTime startupTime = (StartupTime) FirebaseApp.m82267l().m82278j(StartupTime.class);
        this.f91496m = startupTime != null ? Timer.m86084h(startupTime.mo82257b()) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m85790A() {
        if (this.f91503t != null) {
            return;
        }
        this.f91503t = this.f91488d.m86060a();
        this.f91490g.m86354m(TraceMetric.m86324L().m86361t("_experiment_preDrawFoQ").m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(this.f91503t)).build());
        m85807x(this.f91490g);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ int m85798l(AppStartTrace appStartTrace) {
        int i3 = appStartTrace.f91507x;
        appStartTrace.f91507x = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: m */
    private Timer m85799m() {
        Timer timer = this.f91496m;
        return timer != null ? timer : f91482A;
    }

    /* JADX INFO: renamed from: n */
    public static AppStartTrace m85800n() {
        return f91484C != null ? f91484C : m85801o(TransportManager.m86041k(), new Clock());
    }

    /* JADX INFO: renamed from: o */
    static AppStartTrace m85801o(TransportManager transportManager, Clock clock) {
        if (f91484C == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (f91484C == null) {
                        f91484C = new AppStartTrace(transportManager, clock, ConfigResolver.m85639g(), new ThreadPoolExecutor(0, 1, f91483B + 10, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f91484C;
    }

    /* JADX INFO: renamed from: s */
    private Timer m85802s() {
        Timer timer = this.f91495l;
        return timer != null ? timer : m85799m();
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    /* JADX INFO: renamed from: t */
    public static boolean m85803t(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String str = packageName + StringUtils.PROCESS_POSTFIX_DELIMITER;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(str))) {
                if (Build.VERSION.SDK_INT < 23 ? m85804u(context) : true) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m85804u(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return true;
        }
        return powerManager.isInteractive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m85805v(TraceMetric.Builder builder) {
        this.f91487c.m86057C(builder.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m85806w() {
        TraceMetric.Builder builderM86360s = TraceMetric.m86324L().m86361t(Constants.TraceNames.APP_START_TRACE_NAME.toString()).m86359r(m85799m().m86089g()).m86360s(m85799m().m86088f(this.f91499p));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(TraceMetric.m86324L().m86361t(Constants.TraceNames.ON_CREATE_TRACE_NAME.toString()).m86359r(m85799m().m86089g()).m86360s(m85799m().m86088f(this.f91497n)).build());
        if (this.f91498o != null) {
            TraceMetric.Builder builderM86324L = TraceMetric.m86324L();
            builderM86324L.m86361t(Constants.TraceNames.ON_START_TRACE_NAME.toString()).m86359r(this.f91497n.m86089g()).m86360s(this.f91497n.m86088f(this.f91498o));
            arrayList.add(builderM86324L.build());
            TraceMetric.Builder builderM86324L2 = TraceMetric.m86324L();
            builderM86324L2.m86361t(Constants.TraceNames.ON_RESUME_TRACE_NAME.toString()).m86359r(this.f91498o.m86089g()).m86360s(this.f91498o.m86088f(this.f91499p));
            arrayList.add(builderM86324L2.build());
        }
        builderM86360s.m86352i(arrayList).m86353l(this.f91505v.m85965c());
        this.f91487c.m86057C((TraceMetric) builderM86360s.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    /* JADX INFO: renamed from: x */
    private void m85807x(final TraceMetric.Builder builder) {
        if (this.f91502s == null || this.f91503t == null || this.f91504u == null) {
            return;
        }
        f91485D.execute(new Runnable() { // from class: com.google.firebase.perf.metrics.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f91547b.m85805v(builder);
            }
        });
        m85811C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m85808y() {
        if (this.f91504u != null) {
            return;
        }
        this.f91504u = this.f91488d.m86060a();
        this.f91490g.m86354m(TraceMetric.m86324L().m86361t("_experiment_onDrawFoQ").m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(this.f91504u)).build());
        if (this.f91495l != null) {
            this.f91490g.m86354m(TraceMetric.m86324L().m86361t("_experiment_procStart_to_classLoad").m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(m85799m())).build());
        }
        this.f91490g.m86358q("systemDeterminedForeground", this.f91509z ? C13781a.f101796g : "false");
        this.f91490g.m86357p("onDrawCount", this.f91507x);
        this.f91490g.m86353l(this.f91505v.m85965c());
        m85807x(this.f91490g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m85809z() {
        if (this.f91502s != null) {
            return;
        }
        this.f91502s = this.f91488d.m86060a();
        this.f91490g.m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(this.f91502s));
        m85807x(this.f91490g);
    }

    /* JADX INFO: renamed from: B */
    public synchronized void m85810B(Context context) {
        try {
            if (this.f91486b) {
                return;
            }
            ProcessLifecycleOwner.m31404l().getLifecycle().mo31327a(this);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                this.f91509z = this.f91509z || m85803t(applicationContext);
                this.f91486b = true;
                this.f91491h = applicationContext;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public synchronized void m85811C() {
        if (this.f91486b) {
            ProcessLifecycleOwner.m31404l().getLifecycle().mo31330d(this);
            ((Application) this.f91491h).unregisterActivityLifecycleCallbacks(this);
            this.f91486b = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (!this.f91506w && this.f91497n == null) {
                this.f91509z = this.f91509z || m85803t(this.f91491h);
                this.f91492i = new WeakReference(activity);
                this.f91497n = this.f91488d.m86060a();
                if (m85802s().m86088f(this.f91497n) > f91483B) {
                    this.f91494k = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.f91506w || this.f91494k || !this.f91489f.m85661h()) {
            return;
        }
        activity.findViewById(R.id.content).getViewTreeObserver().removeOnDrawListener(this.f91508y);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (!this.f91506w && !this.f91494k) {
                boolean zM85661h = this.f91489f.m85661h();
                if (zM85661h) {
                    View viewFindViewById = activity.findViewById(R.id.content);
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.f91508y);
                    FirstDrawDoneListener.m86067e(viewFindViewById, new Runnable() { // from class: com.google.firebase.perf.metrics.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f91543b.m85808y();
                        }
                    });
                    PreDrawListener.m86078a(viewFindViewById, new Runnable() { // from class: com.google.firebase.perf.metrics.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f91544b.m85809z();
                        }
                    }, new Runnable() { // from class: com.google.firebase.perf.metrics.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f91545b.m85790A();
                        }
                    });
                }
                if (this.f91499p != null) {
                    return;
                }
                this.f91493j = new WeakReference(activity);
                this.f91499p = this.f91488d.m86060a();
                this.f91505v = SessionManager.getInstance().perfSession();
                AndroidLogger.m85770e().m85771a("onResume(): " + activity.getClass().getName() + ": " + m85799m().m86088f(this.f91499p) + " microseconds");
                f91485D.execute(new Runnable() { // from class: com.google.firebase.perf.metrics.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f91546b.m85806w();
                    }
                });
                if (!zM85661h) {
                    m85811C();
                }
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
        if (!this.f91506w && this.f91498o == null && !this.f91494k) {
            this.f91498o = this.f91488d.m86060a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Keep
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.f91506w || this.f91494k || this.f91501r != null) {
            return;
        }
        this.f91501r = this.f91488d.m86060a();
        this.f91490g.m86354m(TraceMetric.m86324L().m86361t("_experiment_firstBackgrounding").m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(this.f91501r)).build());
    }

    @Keep
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppEnteredForeground() {
        if (this.f91506w || this.f91494k || this.f91500q != null) {
            return;
        }
        this.f91500q = this.f91488d.m86060a();
        this.f91490g.m86354m(TraceMetric.m86324L().m86361t("_experiment_firstForegrounding").m86359r(m85802s().m86089g()).m86360s(m85802s().m86088f(this.f91500q)).build());
    }
}
