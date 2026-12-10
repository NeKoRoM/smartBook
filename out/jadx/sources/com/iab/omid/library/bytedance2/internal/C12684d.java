package com.iab.omid.library.bytedance2.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12684d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f94702a;

    /* JADX INFO: renamed from: b */
    protected boolean f94703b;

    /* JADX INFO: renamed from: c */
    private a f94704c;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.d$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89487a(boolean z2);
    }

    /* JADX INFO: renamed from: a */
    private void m89500a(boolean z2) {
        if (this.f94703b != z2) {
            this.f94703b = z2;
            if (this.f94702a) {
                mo89491b(z2);
                a aVar = this.f94704c;
                if (aVar != null) {
                    aVar.mo89487a(z2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m89501a() {
        return m89504b().importance == 100 || mo89492d();
    }

    /* JADX INFO: renamed from: a */
    public void m89502a(@NonNull Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89503a(a aVar) {
        this.f94704c = aVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    ActivityManager.RunningAppProcessInfo m89504b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    /* JADX INFO: renamed from: b */
    protected void mo89491b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m89505c() {
        return this.f94703b;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo89492d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m89506e() {
        this.f94702a = true;
        boolean zM89501a = m89501a();
        this.f94703b = zM89501a;
        mo89491b(zM89501a);
    }

    /* JADX INFO: renamed from: f */
    public void m89507f() {
        this.f94702a = false;
        this.f94704c = null;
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
        m89500a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m89500a(m89501a());
    }
}
