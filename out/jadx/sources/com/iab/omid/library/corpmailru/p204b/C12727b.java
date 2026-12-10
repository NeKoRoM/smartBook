package com.iab.omid.library.corpmailru.p204b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12727b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static C12727b f94813a = new C12727b();

    /* JADX INFO: renamed from: b */
    private boolean f94814b;

    /* JADX INFO: renamed from: c */
    private boolean f94815c;

    /* JADX INFO: renamed from: d */
    private a f94816d;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.b$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89725a(boolean z2);
    }

    private C12727b() {
    }

    /* JADX INFO: renamed from: a */
    public static C12727b m89717a() {
        return f94813a;
    }

    /* JADX INFO: renamed from: a */
    private void m89718a(boolean z2) {
        if (this.f94815c != z2) {
            this.f94815c = z2;
            if (this.f94814b) {
                m89719e();
                a aVar = this.f94816d;
                if (aVar != null) {
                    aVar.mo89725a(!z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m89719e() {
        boolean z2 = !this.f94815c;
        Iterator<C12724a> it = C12726a.m89710a().m89712b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().m89824a(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89720a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89721a(a aVar) {
        this.f94816d = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m89722b() {
        this.f94814b = true;
        this.f94815c = false;
        m89719e();
    }

    /* JADX INFO: renamed from: c */
    public void m89723c() {
        this.f94814b = false;
        this.f94815c = false;
        this.f94816d = null;
    }

    @VisibleForTesting
    @RequiresApi(api = 16)
    /* JADX INFO: renamed from: d */
    public ActivityManager.RunningAppProcessInfo m89724d() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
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
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m89718a(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        View viewM89698d;
        boolean z2 = false;
        boolean z3 = m89724d().importance != 100;
        boolean z4 = true;
        for (C12724a c12724a : C12726a.m89710a().m89714c()) {
            if (c12724a.m89699e() && (viewM89698d = c12724a.m89698d()) != null && viewM89698d.hasWindowFocus()) {
                z4 = false;
            }
        }
        if (z3 && z4) {
            z2 = true;
        }
        m89718a(z2);
    }
}
