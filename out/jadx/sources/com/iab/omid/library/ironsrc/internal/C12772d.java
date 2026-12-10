package com.iab.omid.library.ironsrc.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12772d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f94941a;

    /* JADX INFO: renamed from: b */
    protected boolean f94942b;

    /* JADX INFO: renamed from: c */
    private a f94943c;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.d$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89931a(boolean z2);
    }

    /* JADX INFO: renamed from: a */
    private void m89944a(boolean z2) {
        if (this.f94942b != z2) {
            this.f94942b = z2;
            if (this.f94941a) {
                mo89935b(z2);
                a aVar = this.f94943c;
                if (aVar != null) {
                    aVar.mo89931a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89945a() {
        return m89948b().importance == 100 || mo89936d();
    }

    /* JADX INFO: renamed from: a */
    public void m89946a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89947a(a aVar) {
        this.f94943c = aVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ActivityManager.RunningAppProcessInfo m89948b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* JADX INFO: renamed from: b */
    protected void mo89935b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m89949c() {
        return this.f94942b;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo89936d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m89950e() {
        this.f94941a = true;
        boolean zM89945a = m89945a();
        this.f94942b = zM89945a;
        mo89935b(zM89945a);
    }

    /* JADX INFO: renamed from: f */
    public void m89951f() {
        this.f94941a = false;
        this.f94943c = null;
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
        m89944a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m89944a(m89945a());
    }
}
