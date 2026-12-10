package com.iab.omid.library.unity3d.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12869d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f95201a;

    /* JADX INFO: renamed from: b */
    protected boolean f95202b;

    /* JADX INFO: renamed from: c */
    private a f95203c;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.d$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo90419a(boolean z2);
    }

    /* JADX INFO: renamed from: a */
    private void m90432a(boolean z2) {
        if (this.f95202b != z2) {
            this.f95202b = z2;
            if (this.f95201a) {
                mo90423b(z2);
                a aVar = this.f95203c;
                if (aVar != null) {
                    aVar.mo90419a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m90433a() {
        return m90436b().importance == 100 || mo90424d();
    }

    /* JADX INFO: renamed from: a */
    public void m90434a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90435a(a aVar) {
        this.f95203c = aVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ActivityManager.RunningAppProcessInfo m90436b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* JADX INFO: renamed from: b */
    protected void mo90423b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m90437c() {
        return this.f95202b;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo90424d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m90438e() {
        this.f95201a = true;
        boolean zM90433a = m90433a();
        this.f95202b = zM90433a;
        mo90423b(zM90433a);
    }

    /* JADX INFO: renamed from: f */
    public void m90439f() {
        this.f95201a = false;
        this.f95203c = null;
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
        m90432a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m90432a(m90433a());
    }
}
