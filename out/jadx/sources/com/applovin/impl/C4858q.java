package com.applovin.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.q */
/* JADX INFO: loaded from: classes5.dex */
public class C4858q implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private final List f57458a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b */
    private WeakReference f57459b;

    /* JADX INFO: renamed from: c */
    private WeakReference f57460c;

    public C4858q(Context context) {
        this.f57459b = new WeakReference(null);
        this.f57460c = new WeakReference(null);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            this.f57459b = new WeakReference(activity);
            if (activity.hasWindowFocus()) {
                this.f57460c = this.f57459b;
            }
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: a */
    public Activity m50752a() {
        return (Activity) this.f57460c.get();
    }

    /* JADX INFO: renamed from: a */
    public void m50753a(AbstractC4815p abstractC4815p) {
        this.f57458a.add(abstractC4815p);
    }

    /* JADX INFO: renamed from: b */
    public Activity m50754b() {
        return (Activity) this.f57459b.get();
    }

    /* JADX INFO: renamed from: b */
    public void m50755b(AbstractC4815p abstractC4815p) {
        this.f57458a.remove(abstractC4815p);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityDestroyed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f57460c = new WeakReference(null);
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        this.f57459b = weakReference;
        this.f57460c = weakReference;
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivitySaveInstanceState(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityStarted(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Iterator it = new ArrayList(this.f57458a).iterator();
        while (it.hasNext()) {
            ((AbstractC4815p) it.next()).onActivityStopped(activity);
        }
    }
}
