package com.dynatrace.android.lifecycle.appstate;

import android.app.Application;
import com.dynatrace.android.agent.AppFgBgStateListener;
import com.dynatrace.android.lifecycle.callback.ActivityComponentIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public class ApplicationStateMonitor {

    /* JADX INFO: renamed from: a */
    private ApplicationStateTracker f69073a;

    /* JADX INFO: renamed from: a */
    public void m61612a(Application application) {
        ApplicationStateTracker applicationStateTracker = new ApplicationStateTracker(new ActivityComponentIdentifier());
        this.f69073a = applicationStateTracker;
        applicationStateTracker.m61614a(new AppFgBgStateListener());
        application.registerActivityLifecycleCallbacks(this.f69073a);
    }

    /* JADX INFO: renamed from: b */
    public void m61613b(Application application) {
        ApplicationStateTracker applicationStateTracker = this.f69073a;
        if (applicationStateTracker != null) {
            application.unregisterActivityLifecycleCallbacks(applicationStateTracker);
            this.f69073a = null;
        }
    }
}
