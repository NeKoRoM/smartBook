package com.iab.omid.library.applovin.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.d */
/* JADX INFO: loaded from: classes11.dex */
public class C12636d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f94572a;

    /* JADX INFO: renamed from: b */
    protected boolean f94573b;

    /* JADX INFO: renamed from: c */
    private a f94574c;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89243a(boolean z2);
    }

    /* JADX INFO: renamed from: a */
    private void m89256a(boolean z2) {
        if (this.f94573b != z2) {
            this.f94573b = z2;
            if (this.f94572a) {
                mo89247b(z2);
                a aVar = this.f94574c;
                if (aVar != null) {
                    aVar.mo89243a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89257a() {
        return m89260b().importance == 100 || mo89248d();
    }

    /* JADX INFO: renamed from: a */
    public void m89258a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89259a(a aVar) {
        this.f94574c = aVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ActivityManager.RunningAppProcessInfo m89260b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* JADX INFO: renamed from: b */
    protected void mo89247b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m89261c() {
        return this.f94573b;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo89248d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m89262e() {
        this.f94572a = true;
        boolean zM89257a = m89257a();
        this.f94573b = zM89257a;
        mo89247b(zM89257a);
    }

    /* JADX INFO: renamed from: f */
    public void m89263f() {
        this.f94572a = false;
        this.f94574c = null;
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
        m89256a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m89256a(m89257a());
    }
}
