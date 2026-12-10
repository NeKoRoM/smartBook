package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EH */
/* JADX INFO: loaded from: classes3.dex */
public class C6594EH {

    /* JADX INFO: renamed from: Sg */
    private boolean f66087Sg;
    private final com.bytedance.sdk.openadsdk.utils.YFl YFl = new com.bytedance.sdk.openadsdk.utils.YFl();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EH$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    private static class YFl {
        private static final C6594EH YFl = new C6594EH();
    }

    public static C6594EH YFl() {
        return YFl.YFl;
    }

    public boolean AlY() {
        return this.YFl.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58668Sg() {
        try {
            Context contextYFl = C6707lG.YFl();
            if (contextYFl instanceof Application) {
                ((Application) contextYFl).registerActivityLifecycleCallbacks(this.YFl);
                this.f66087Sg = true;
            } else {
                if (contextYFl == null || contextYFl.getApplicationContext() == null) {
                    return;
                }
                ((Application) contextYFl.getApplicationContext()).registerActivityLifecycleCallbacks(this.YFl);
                this.f66087Sg = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean YFl(boolean z2) {
        return this.YFl.YFl(z2);
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58669tN() {
        return this.f66087Sg;
    }

    /* JADX INFO: renamed from: wN */
    public com.bytedance.sdk.openadsdk.utils.YFl m58670wN() {
        return this.YFl;
    }
}
