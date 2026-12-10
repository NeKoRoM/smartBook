package com.google.firebase.perf;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.StartupTime;
import com.google.firebase.perf.application.AppStateMonitor;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class FirebasePerfEarly {
    public FirebasePerfEarly(FirebaseApp firebaseApp, StartupTime startupTime, Executor executor) {
        Context contextM82279k = firebaseApp.m82279k();
        ConfigResolver.m85639g().m85657O(contextM82279k);
        AppStateMonitor appStateMonitorM85605b = AppStateMonitor.m85605b();
        appStateMonitorM85605b.m85618i(contextM82279k);
        appStateMonitorM85605b.m85619j(new FirebasePerformanceInitializer());
        if (startupTime != null) {
            AppStartTrace appStartTraceM85800n = AppStartTrace.m85800n();
            appStartTraceM85800n.m85810B(contextM82279k);
            executor.execute(new AppStartTrace.StartFromBackgroundRunnable(appStartTraceM85800n));
        }
        SessionManager.getInstance().initializeGaugeCollection();
    }
}
