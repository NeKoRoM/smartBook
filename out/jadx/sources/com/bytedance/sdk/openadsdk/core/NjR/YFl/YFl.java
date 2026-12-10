package com.bytedance.sdk.openadsdk.core.NjR.YFl;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes12.dex */
public class YFl implements Application.ActivityLifecycleCallbacks {
    private static volatile YFl YFl;

    /* JADX INFO: renamed from: Sg */
    private final C6636Sg f66274Sg;

    private YFl(Application application) {
        this.f66274Sg = C6636Sg.YFl(application);
    }

    public static YFl YFl(Application application) {
        if (YFl == null) {
            synchronized (YFl.class) {
                try {
                    if (YFl == null) {
                        YFl = new YFl(application);
                        application.registerActivityLifecycleCallbacks(YFl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public String YFl(String str, long j3, int i3) {
        C6636Sg c6636Sg = this.f66274Sg;
        return c6636Sg != null ? c6636Sg.YFl(str, j3, i3) : "null";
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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C6636Sg c6636Sg = this.f66274Sg;
        if (c6636Sg != null) {
            c6636Sg.YFl(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C6636Sg c6636Sg = this.f66274Sg;
        if (c6636Sg != null) {
            c6636Sg.m58942Sg(activity);
        }
    }
}
