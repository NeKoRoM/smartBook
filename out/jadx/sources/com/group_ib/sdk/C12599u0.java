package com.group_ib.sdk;

import android.media.AudioManager;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: renamed from: com.group_ib.sdk.u0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C12599u0 extends AbstractC12595t0 {

    /* JADX INFO: renamed from: e */
    public boolean f94456e;

    /* JADX INFO: renamed from: f */
    public long f94457f;

    public C12599u0(MobileSdkService mobileSdkService) {
        super(mobileSdkService, Integer.MAX_VALUE, 0L);
        this.f94456e = false;
        this.f94457f = 0L;
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        AudioManager audioManager = (AudioManager) this.f94432a.getSystemService("audio");
        if (audioManager != null) {
            boolean z2 = audioManager.getMode() == 2 || audioManager.getMode() == 3;
            c12568m1.put("CallActive", z2 ? new C12568m1.a(C13781a.f101796g) : "false");
            if (this.f94456e != z2) {
                C12572n1.m89098l("ParamsActiveCall", "Call ".concat(z2 ? C14170v8.h.f104169d0 : "finished"));
                this.f94456e = z2;
            }
        }
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: b */
    public final boolean mo89150b(int i3) {
        long jCurrentTimeMillis;
        if (i3 == 16) {
            jCurrentTimeMillis = 0;
        } else {
            if (i3 != 32) {
                return this.f94457f - System.currentTimeMillis() < 1000;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.f94457f = jCurrentTimeMillis;
        return true;
    }
}
