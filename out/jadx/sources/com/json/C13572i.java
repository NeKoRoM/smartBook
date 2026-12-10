package com.json;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.json.sdk.utils.SDKUtils;

/* JADX INFO: renamed from: com.ironsource.i */
/* JADX INFO: loaded from: classes14.dex */
public class C13572i implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private InterfaceC13522gn f100607a;

    public C13572i(InterfaceC13522gn interfaceC13522gn) {
        this.f100607a = interfaceC13522gn;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (SDKUtils.isIronSourceActivity(activity)) {
            return;
        }
        this.f100607a.mo94929b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (SDKUtils.isIronSourceActivity(activity)) {
            return;
        }
        this.f100607a.mo94930c(activity);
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
