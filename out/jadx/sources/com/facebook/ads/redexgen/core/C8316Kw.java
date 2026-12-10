package com.facebook.ads.redexgen.core;

import android.app.Activity;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8316Kw {
    public static final C8316Kw A04 = new C8316Kw(new C8991Vr(), new C8990Vq());
    public final InterfaceC8315Kv A02;
    public final InterfaceC8375Lt A03;
    public boolean A01 = true;
    public long A00 = -1;

    public C8316Kw(InterfaceC8375Lt interfaceC8375Lt, InterfaceC8315Kv interfaceC8315Kv) {
        this.A03 = interfaceC8375Lt;
        this.A02 = interfaceC8315Kv;
    }

    public static C8316Kw A00() {
        return A04;
    }

    public final synchronized void A01() {
        this.A01 = false;
        this.A00 = this.A03.A5M();
    }

    public final synchronized void A02() {
        this.A00 = -1L;
    }

    public final boolean A03() {
        Activity lastResumedActivity = this.A02.A7e();
        boolean z2 = true;
        if (lastResumedActivity != null) {
            return true;
        }
        synchronized (C8316Kw.class) {
            if (this.A01) {
                return true;
            }
            if (this.A00 >= 0 && this.A03.A5M() - this.A00 >= 1000) {
                z2 = false;
            }
            return z2;
        }
    }
}
