package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9068X6 implements InterfaceC8073Gu, InterfaceC8100HL<Object> {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public final Handler A06;
    public final InterfaceC8072Gt A07;
    public final InterfaceC8123Hi A08;
    public final C8156IF A09;

    public C9068X6() {
        this(null, null, 1000000L, 2000, InterfaceC8123Hi.A00);
    }

    public C9068X6(Handler handler, InterfaceC8072Gt interfaceC8072Gt, long j3, int i3, InterfaceC8123Hi interfaceC8123Hi) {
        this.A06 = handler;
        this.A07 = interfaceC8072Gt;
        this.A09 = new C8156IF(i3);
        this.A08 = interfaceC8123Hi;
        this.A01 = j3;
    }

    private void A01(int i3, long j3, long j4) {
        if (this.A06 != null && this.A07 != null) {
            this.A06.post(new RunnableC8083H4(this, i3, j3, j4));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8073Gu
    public final synchronized long A6V() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8100HL
    public final synchronized void ABS(Object obj, int i3) {
        this.A02 += (long) i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8100HL
    public final synchronized void ADr(Object obj) {
        AbstractC8120Hf.A04(this.A00 > 0);
        long nowMs = this.A08.A5p();
        int i3 = (int) (nowMs - this.A03);
        this.A05 += (long) i3;
        this.A04 += this.A02;
        if (i3 > 0) {
            this.A09.A03((int) Math.sqrt(this.A02), (this.A02 * 8000) / ((long) i3));
            if (this.A05 >= 2000 || this.A04 >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.A01 = (long) this.A09.A02(0.5f);
            }
        }
        A01(i3, this.A02, this.A01);
        int sampleElapsedTimeMs = this.A00 - 1;
        this.A00 = sampleElapsedTimeMs;
        if (sampleElapsedTimeMs > 0) {
            this.A03 = nowMs;
        }
        this.A02 = 0L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8100HL
    public final synchronized void ADs(Object obj, C8082H3 c8082h3) {
        if (this.A00 == 0) {
            this.A03 = this.A08.A5p();
        }
        this.A00++;
    }
}
