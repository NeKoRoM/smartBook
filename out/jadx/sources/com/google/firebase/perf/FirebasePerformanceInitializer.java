package com.google.firebase.perf;

import com.google.firebase.perf.application.AppStateMonitor;
import com.google.firebase.perf.logging.AndroidLogger;

/* JADX INFO: loaded from: classes8.dex */
public final class FirebasePerformanceInitializer implements AppStateMonitor.AppColdStartCallback {

    /* JADX INFO: renamed from: a */
    private static final AndroidLogger f91386a = AndroidLogger.m85770e();

    @Override // com.google.firebase.perf.application.AppStateMonitor.AppColdStartCallback
    /* JADX INFO: renamed from: a */
    public void mo85601a() {
        try {
            FirebasePerformance.m85598c();
        } catch (IllegalStateException e3) {
            f91386a.m85780k("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e3);
        }
    }
}
