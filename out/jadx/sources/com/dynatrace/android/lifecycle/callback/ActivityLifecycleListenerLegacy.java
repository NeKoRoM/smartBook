package com.dynatrace.android.lifecycle.callback;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.dynatrace.android.lifecycle.LifecycleController;
import com.dynatrace.android.lifecycle.event.ActivityEventType;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class ActivityLifecycleListenerLegacy implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b */
    private final LifecycleController f69081b;

    /* JADX INFO: renamed from: c */
    private final ComponentIdentifier f69082c;

    public ActivityLifecycleListenerLegacy(LifecycleController lifecycleController, ComponentIdentifier componentIdentifier) {
        this.f69081b = lifecycleController;
        this.f69082c = componentIdentifier;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f69081b.m61551a(this.f69082c.mo61615a(activity), ActivityEventType.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f69081b.m61552b(this.f69082c.mo61615a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f69081b.m61551a(this.f69082c.mo61615a(activity), ActivityEventType.ON_RESUME);
        this.f69081b.m61552b(this.f69082c.mo61615a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f69081b.m61551a(this.f69082c.mo61615a(activity), ActivityEventType.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f69081b.m61552b(this.f69082c.mo61615a(activity));
    }
}
