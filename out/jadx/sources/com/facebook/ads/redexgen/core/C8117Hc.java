package com.facebook.ads.redexgen.core;

import android.os.ConditionVariable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8117Hc extends Thread {
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ C9047Wl A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8117Hc(C9047Wl c9047Wl, String str, ConditionVariable conditionVariable) {
        super(str);
        this.A01 = c9047Wl;
        this.A00 = conditionVariable;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001a */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            synchronized (this.A01) {
                try {
                    this.A00.open();
                    this.A01.A04();
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC8286KQ.A00(th2, this);
        }
    }
}
