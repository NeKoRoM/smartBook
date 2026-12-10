package com.iab.omid.library.mmadbridge.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.d */
/* JADX INFO: loaded from: classes11.dex */
public class C12820d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f95065a;

    /* JADX INFO: renamed from: b */
    protected boolean f95066b;

    /* JADX INFO: renamed from: c */
    private a f95067c;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.d$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo90163a(boolean z2);
    }

    /* JADX INFO: renamed from: a */
    private void m90176a(boolean z2) {
        if (this.f95066b != z2) {
            this.f95066b = z2;
            if (this.f95065a) {
                mo90167b(z2);
                a aVar = this.f95067c;
                if (aVar != null) {
                    aVar.mo90163a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m90177a() {
        return m90180b().importance == 100 || mo90168d();
    }

    /* JADX INFO: renamed from: a */
    public void m90178a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90179a(a aVar) {
        this.f95067c = aVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ActivityManager.RunningAppProcessInfo m90180b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* JADX INFO: renamed from: b */
    protected void mo90167b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m90181c() {
        return this.f95066b;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo90168d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m90182e() {
        this.f95065a = true;
        boolean zM90177a = m90177a();
        this.f95066b = zM90177a;
        mo90167b(zM90177a);
    }

    /* JADX INFO: renamed from: f */
    public void m90183f() {
        this.f95065a = false;
        this.f95067c = null;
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
        m90176a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m90176a(m90177a());
    }
}
