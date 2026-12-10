package com.group_ib.sdk;

import android.os.Debug;
import com.json.mediationsdk.metadata.C13781a;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.group_ib.sdk.x0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C12611x0 extends AbstractC12595t0 {

    /* JADX INFO: renamed from: e */
    public Method f94504e;

    /* JADX INFO: renamed from: f */
    public boolean f94505f;

    public C12611x0(MobileSdkService mobileSdkService) {
        super(mobileSdkService, Integer.MAX_VALUE, 0L);
        this.f94504e = null;
        this.f94505f = false;
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        try {
            if (this.f94504e == null) {
                this.f94504e = Debug.class.getDeclaredMethod(C12508a0.m88981b(0), null);
            }
            Method method = this.f94504e;
            c12568m1.put("DebuggerConnected", method != null ? ((Boolean) method.invoke(null, null)).booleanValue() : false ? new C12568m1.a(C13781a.f101796g) : "false");
        } catch (Exception e3) {
            if (this.f94505f) {
                return;
            }
            C12572n1.m89095i("ParamsDebugger", "detection of debugger is failed", e3);
            this.f94505f = true;
        }
    }
}
