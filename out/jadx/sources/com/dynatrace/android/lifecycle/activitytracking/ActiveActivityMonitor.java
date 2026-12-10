package com.dynatrace.android.lifecycle.activitytracking;

import android.app.Application;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsListener;
import com.dynatrace.android.lifecycle.callback.ActivityComponentIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public class ActiveActivityMonitor implements ActiveActivityListener, ScreenMetricsListener {

    /* JADX INFO: renamed from: a */
    private ActiveActivityTracker f69034a;

    @Override // com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsListener
    /* JADX INFO: renamed from: a */
    public void mo61573a(ScreenMetrics screenMetrics) {
        AndroidMetrics.m61461g().m61479u(screenMetrics);
    }

    @Override // com.dynatrace.android.lifecycle.activitytracking.ActiveActivityListener
    /* JADX INFO: renamed from: b */
    public void mo61572b(String str) {
        AndroidMetrics.m61461g().m61476n(str);
    }

    /* JADX INFO: renamed from: c */
    public void m61574c(Application application) {
        ActiveActivityTracker activeActivityTracker = new ActiveActivityTracker(new ActivityComponentIdentifier(), this, new ActivityScreenMetricsCollector(), this);
        this.f69034a = activeActivityTracker;
        application.registerActivityLifecycleCallbacks(activeActivityTracker);
    }

    /* JADX INFO: renamed from: d */
    public void m61575d(Application application) {
        ActiveActivityTracker activeActivityTracker = this.f69034a;
        if (activeActivityTracker != null) {
            application.unregisterActivityLifecycleCallbacks(activeActivityTracker);
            this.f69034a = null;
        }
    }
}
