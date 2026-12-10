package com.facebook.ads.redexgen.core;

import android.os.ConditionVariable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7918EA implements Runnable {
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ C7927EL A01;

    public RunnableC7918EA(C7927EL c7927el, ConditionVariable conditionVariable) {
        this.A01 = c7927el;
        this.A00 = conditionVariable;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.open();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
