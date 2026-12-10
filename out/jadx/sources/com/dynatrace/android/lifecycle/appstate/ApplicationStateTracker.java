package com.dynatrace.android.lifecycle.appstate;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.callback.ComponentIdentifier;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class ApplicationStateTracker implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: g */
    private static final String f69074g = Global.f68522a + "ApplicationStateTracker";

    /* JADX INFO: renamed from: d */
    private final ComponentIdentifier f69077d;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f69075b = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private boolean f69078f = false;

    /* JADX INFO: renamed from: c */
    private final Set f69076c = new HashSet();

    public ApplicationStateTracker(ComponentIdentifier componentIdentifier) {
        this.f69077d = componentIdentifier;
    }

    /* JADX INFO: renamed from: a */
    public void m61614a(ApplicationStateListener applicationStateListener) {
        if (applicationStateListener != null) {
            this.f69075b.add(applicationStateListener);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f69076c.add(this.f69077d.mo61615a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f69076c.add(this.f69077d.mo61615a(activity));
        if (this.f69076c.size() != 1 || this.f69078f) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f69074g, "app returns to foreground");
        }
        Iterator it = this.f69075b.iterator();
        while (it.hasNext()) {
            ((ApplicationStateListener) it.next()).mo60874a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f69078f = activity.isChangingConfigurations();
        this.f69076c.remove(this.f69077d.mo61615a(activity));
        if (!this.f69076c.isEmpty() || this.f69078f) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f69074g, "app goes into background");
        }
        Iterator it = this.f69075b.iterator();
        while (it.hasNext()) {
            ((ApplicationStateListener) it.next()).mo60875b();
        }
    }
}
