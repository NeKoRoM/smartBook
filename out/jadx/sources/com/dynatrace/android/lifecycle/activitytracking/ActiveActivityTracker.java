package com.dynatrace.android.lifecycle.activitytracking;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsCollector;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsListener;
import com.dynatrace.android.lifecycle.callback.ComponentIdentifier;
import com.dynatrace.android.lifecycle.callback.ComponentIdentity;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes12.dex */
public class ActiveActivityTracker implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: i */
    private static final String f69035i = Global.f68522a + "ActiveActivityTracker";

    /* JADX INFO: renamed from: b */
    private final ComponentIdentifier f69036b;

    /* JADX INFO: renamed from: c */
    private final ActiveActivityListener f69037c;

    /* JADX INFO: renamed from: d */
    private final ScreenMetricsCollector f69038d;

    /* JADX INFO: renamed from: f */
    private final ScreenMetricsListener f69039f;

    /* JADX INFO: renamed from: g */
    private final LinkedList f69040g = new LinkedList();

    /* JADX INFO: renamed from: h */
    private ComponentIdentity f69041h;

    public ActiveActivityTracker(ComponentIdentifier componentIdentifier, ActiveActivityListener activeActivityListener, ScreenMetricsCollector screenMetricsCollector, ScreenMetricsListener screenMetricsListener) {
        this.f69036b = componentIdentifier;
        this.f69037c = activeActivityListener;
        this.f69038d = screenMetricsCollector;
        this.f69039f = screenMetricsListener;
    }

    /* JADX INFO: renamed from: a */
    private void m61576a(ComponentIdentity componentIdentity) {
        if (this.f69041h == componentIdentity) {
            return;
        }
        if (Global.f68523b) {
            if (componentIdentity == null) {
                Utility.m61509r(f69035i, "unset current activity");
            } else {
                Utility.m61509r(f69035i, "set current activity to " + componentIdentity.m61617a());
            }
        }
        if (componentIdentity == null) {
            this.f69037c.mo61572b(null);
        } else {
            this.f69037c.mo61572b(componentIdentity.m61617a());
        }
        this.f69041h = componentIdentity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f69039f.mo61573a(this.f69038d.mo61577a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f69040g.remove(this.f69036b.mo61615a(activity));
        if (this.f69040g.size() > 0) {
            m61576a((ComponentIdentity) this.f69040g.peekFirst());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        ComponentIdentity componentIdentityMo61615a = this.f69036b.mo61615a(activity);
        if (componentIdentityMo61615a.equals(this.f69041h)) {
            return;
        }
        this.f69040g.addFirst(componentIdentityMo61615a);
        m61576a(componentIdentityMo61615a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.f69040g.size() == 0) {
            m61576a(null);
        }
    }
}
