package com.facebook.ads.redexgen.core;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.B0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7732B0 extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C9186Z3 A01;

    public C7732B0(C9186Z3 c9186z3, AudioTrack audioTrack) {
        this.A01 = c9186z3;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.flush();
                this.A00.release();
            } finally {
                this.A01.A0f.open();
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
