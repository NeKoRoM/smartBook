package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ji */
/* JADX INFO: loaded from: classes11.dex */
public final class C13248ji {

    /* JADX INFO: renamed from: ﻛ */
    private InterfaceC13253jn f98895;

    /* JADX INFO: renamed from: ｋ */
    private boolean f98896 = false;

    /* JADX INFO: renamed from: ﻐ */
    private Handler f98894 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13245jf f98897 = new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.ji.2
        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C13248ji.m93095(C13248ji.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C13248ji.m93095(C13248ji.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C13248ji.m93096(C13248ji.this, activity);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C13248ji.m93097(C13248ji.this, activity);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            C13248ji.m93095(C13248ji.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C13248ji.m93095(C13248ji.this);
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C13248ji.m93095(C13248ji.this);
        }
    };

    public C13248ji(InterfaceC13253jn interfaceC13253jn) {
        this.f98895 = interfaceC13253jn;
        AbstractC13240ja.m93009().m93014(this.f98897);
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m93095(C13248ji c13248ji) {
        c13248ji.f98894.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ void m93096(C13248ji c13248ji, final Activity activity) {
        c13248ji.f98894.postDelayed(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ji.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13248ji.m93098(C13248ji.this);
                if (C13248ji.this.f98895 != null) {
                    C13248ji.this.f98895.mo90869(activity);
                }
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ void m93097(C13248ji c13248ji, Activity activity) {
        if (c13248ji.f98896) {
            c13248ji.f98896 = false;
            InterfaceC13253jn interfaceC13253jn = c13248ji.f98895;
            if (interfaceC13253jn != null) {
                interfaceC13253jn.mo90868(activity);
            }
        }
        c13248ji.f98894.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ boolean m93098(C13248ji c13248ji) {
        c13248ji.f98896 = true;
        return true;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93100() {
        this.f98894.removeCallbacksAndMessages(null);
        if (this.f98897 != null) {
            AbstractC13240ja.m93009().m93012(this.f98897);
            this.f98897 = null;
        }
    }
}
