package com.dynatrace.android.window;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWindowTracker implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b */
    private final WindowCallbackInstrumentation f69137b;

    /* JADX INFO: renamed from: c */
    private final Set f69138c = new HashSet();

    private ActivityWindowTracker(WindowCallbackInstrumentation windowCallbackInstrumentation) {
        this.f69137b = windowCallbackInstrumentation;
    }

    /* JADX INFO: renamed from: a */
    private int m61659a(Activity activity) {
        return System.identityHashCode(activity);
    }

    /* JADX INFO: renamed from: b */
    private void m61660b(Activity activity) {
        int iM61659a = m61659a(activity);
        if (this.f69138c.contains(Integer.valueOf(iM61659a))) {
            return;
        }
        this.f69137b.m61663a(activity.getWindow());
        this.f69138c.add(Integer.valueOf(iM61659a));
    }

    /* JADX INFO: renamed from: c */
    public static ActivityWindowTracker m61661c(WindowCallbackInstrumentation windowCallbackInstrumentation, Activity activity) {
        ActivityWindowTracker activityWindowTracker = new ActivityWindowTracker(windowCallbackInstrumentation);
        if (activity != null) {
            activityWindowTracker.m61660b(activity);
        }
        return activityWindowTracker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f69138c.remove(Integer.valueOf(m61659a(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m61660b(activity);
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
