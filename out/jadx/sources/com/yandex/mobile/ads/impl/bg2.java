package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class bg2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    private static bg2 f150394d = new bg2();

    /* JADX INFO: renamed from: a */
    private boolean f150395a;

    /* JADX INFO: renamed from: b */
    private boolean f150396b;

    /* JADX INFO: renamed from: c */
    private InterfaceC21340a f150397c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bg2$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC21340a {
    }

    private bg2() {
    }

    /* JADX INFO: renamed from: a */
    public static bg2 m134421a() {
        return f150394d;
    }

    /* JADX INFO: renamed from: a */
    public final void m134422a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134423a(InterfaceC21340a interfaceC21340a) {
        this.f150397c = interfaceC21340a;
    }

    /* JADX INFO: renamed from: b */
    public final void m134424b() {
        this.f150395a = true;
        this.f150396b = false;
        Iterator<qf2> it = rf2.m140302a().m140304b().iterator();
        while (it.hasNext()) {
            it.next().m140058j().m135262a(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m134425c() {
        this.f150395a = false;
        this.f150396b = false;
        this.f150397c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f150396b) {
            this.f150396b = false;
            if (this.f150395a) {
                Iterator<qf2> it = rf2.m140302a().m140304b().iterator();
                while (it.hasNext()) {
                    it.next().m140058j().m135262a(true);
                }
                if (this.f150397c != null) {
                    xz1.m142931g().getClass();
                    xz1.m142925a();
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        View viewM140054f;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        boolean z2 = false;
        boolean z3 = runningAppProcessInfo.importance != 100;
        boolean z4 = true;
        for (qf2 qf2Var : rf2.m140302a().m140306c()) {
            if (qf2Var.m140055g() && (viewM140054f = qf2Var.m140054f()) != null && viewM140054f.hasWindowFocus()) {
                z4 = false;
            }
        }
        if (z3 && z4) {
            z2 = true;
        }
        if (this.f150396b != z2) {
            this.f150396b = z2;
            if (this.f150395a) {
                boolean z5 = !z2;
                Iterator<qf2> it = rf2.m140302a().m140304b().iterator();
                while (it.hasNext()) {
                    it.next().m140058j().m135262a(z5);
                }
                if (this.f150397c != null) {
                    if (z2) {
                        xz1.m142931g().getClass();
                        xz1.m142927c();
                    } else {
                        xz1.m142931g().getClass();
                        xz1.m142925a();
                    }
                }
            }
        }
    }
}
