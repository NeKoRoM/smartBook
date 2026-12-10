package com.group_ib.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.y */
/* JADX INFO: loaded from: classes10.dex */
public final class C12614y implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b */
    public final HashMap f94506b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final C12519c1 f94507c = new C12519c1(this);

    /* JADX INFO: renamed from: d */
    public a f94508d = null;

    /* JADX INFO: renamed from: f */
    public int f94509f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f94510g = false;

    /* JADX INFO: renamed from: com.group_ib.sdk.y$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public final void m89191a(Activity activity) {
        if (activity == null) {
            return;
        }
        if (this.f94508d == null) {
            this.f94506b.put(activity, null);
            return;
        }
        if (this.f94506b.get(activity) == null) {
            HashMap map = this.f94506b;
            a aVar = this.f94508d;
            Window window = activity.getWindow();
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof WindowCallbackC12566m)) {
                WindowCallbackC12566m windowCallbackC12566m = new WindowCallbackC12566m(aVar, activity, callback);
                window.setCallback(windowCallbackC12566m);
                callback = windowCallbackC12566m;
            }
            map.put(activity, (WindowCallbackC12566m) callback);
            C12519c1 c12519c1 = this.f94507c;
            c12519c1.getClass();
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().m31027r1(c12519c1, true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (C12610x.f94496r == 1) {
            C12534f1.f94229b.m89015c(4, null);
        }
        C12610x.f94496r = 2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C12610x.f94496r = 7;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C12572n1.m89100n("ActivityLifecycleHandler", "Application activity paused: " + activity.getLocalClassName());
        C12610x.f94496r = 5;
        if (this.f94509f == 0) {
            m89191a(activity);
            C12534f1.f94230c.m89015c(5, Boolean.TRUE);
            this.f94510g = true;
            this.f94509f = 1;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C12572n1.m89100n("ActivityLifecycleHandler", "Application activity resumed: " + activity.getLocalClassName());
        C12610x.f94496r = 4;
        a aVar = this.f94508d;
        if (aVar != null) {
            try {
                ((HandlerC12518c0) aVar).m88999b(new C12582q(new C12570n(activity), new JSONObject().put("t", System.currentTimeMillis())));
            } catch (Exception e3) {
                C12572n1.m89092f("ActivityLifecycleHandler", "failed to add navigation event", e3);
            }
        }
        if (this.f94509f == 0) {
            m89191a(activity);
            C12534f1.f94230c.m89015c(5, Boolean.TRUE);
            this.f94510g = true;
            this.f94509f = 1;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C12572n1.m89100n("ActivityLifecycleHandler", "Application activity started: " + activity.getLocalClassName());
        C12610x.f94496r = 3;
        m89191a(activity);
        if (!this.f94510g) {
            C12534f1.f94230c.m89015c(5, Boolean.TRUE);
            this.f94510g = true;
        }
        this.f94509f++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C12572n1.m89100n("ActivityLifecycleHandler", "Application activity stopped: " + activity.getLocalClassName());
        C12610x.f94496r = 6;
        WindowCallbackC12566m windowCallbackC12566m = (WindowCallbackC12566m) this.f94506b.get(activity);
        if (windowCallbackC12566m != null) {
            activity.getWindow().setCallback(windowCallbackC12566m.f94310c);
            C12519c1 c12519c1 = this.f94507c;
            c12519c1.getClass();
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().m30980P1(c12519c1);
            }
        }
        if (this.f94506b.containsKey(activity)) {
            this.f94506b.remove(activity);
            this.f94509f--;
        }
        if (this.f94509f <= 0) {
            this.f94510g = false;
            this.f94509f = 0;
            C12534f1.f94230c.m89015c(5, Boolean.FALSE);
        }
    }
}
