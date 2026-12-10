package com.dynatrace.android.lifecycle.appstart;

import android.app.Application;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.events.lifecycle.AppStartActionObserverImpl;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.useraction.AppStartAggregatorImpl;
import com.dynatrace.android.useraction.LoadingActionNameGenerator;

/* JADX INFO: loaded from: classes4.dex */
public class ApplicationStartMonitor {

    /* JADX INFO: renamed from: a */
    private ActivityStateListener f69071a;

    /* JADX INFO: renamed from: b */
    private AppStartController f69072b;

    /* JADX INFO: renamed from: a */
    public void m61610a(Application application) {
        ActivityStateListener activityStateListener = this.f69071a;
        if (activityStateListener != null) {
            application.unregisterActivityLifecycleCallbacks(activityStateListener);
            this.f69071a = null;
            this.f69072b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m61611b(Application application, TimeLineProvider timeLineProvider) {
        AppStartController appStartController = new AppStartController(new MeasurementProviderImpl(timeLineProvider), new AppStartAggregatorImpl(new LoadingActionNameGenerator()), new AppStartActionObserverImpl(), application);
        this.f69072b = appStartController;
        this.f69071a = appStartController.m61609d();
    }
}
