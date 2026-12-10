package com.dynatrace.android.lifecycle.appstart;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import com.dynatrace.android.agent.measurement.MeasurementProvider;

/* JADX INFO: loaded from: classes14.dex */
public class ActivityStateListener implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b */
    private final AppStartController f69051b;

    /* JADX INFO: renamed from: c */
    private final MeasurementProvider f69052c;

    public ActivityStateListener(AppStartController appStartController, MeasurementProvider measurementProvider) {
        this.f69051b = appStartController;
        this.f69052c = measurementProvider;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.f69051b.m61606a(this.f69052c.mo61458a(), activity.getComponentName().getClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (Build.VERSION.SDK_INT < 29) {
            this.f69051b.m61606a(this.f69052c.mo61458a(), activity.getComponentName().getClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
