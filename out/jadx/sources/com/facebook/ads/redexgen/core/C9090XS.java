package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9090XS extends AbstractC7692AM {
    public static final Object A09 = new Object();
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Object A06;
    public final boolean A07;
    public final boolean A08;

    public C9090XS(long j3, long j4, long j5, long j6, long j7, long j8, boolean z2, boolean z3, Object obj) {
        this.A01 = j3;
        this.A05 = j4;
        this.A00 = j5;
        this.A03 = j6;
        this.A04 = j7;
        this.A02 = j8;
        this.A08 = z2;
        this.A07 = z3;
        this.A06 = obj;
    }

    public C9090XS(long j3, long j4, long j5, long j6, boolean z2, boolean z3, Object obj) {
        this(C16907C.TIME_UNSET, C16907C.TIME_UNSET, j3, j4, j5, j6, z2, z3, obj);
    }

    public C9090XS(long j3, boolean z2, boolean z3, Object obj) {
        this(j3, j3, 0L, 0L, z2, z3, obj);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7692AM
    public final int A00() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7692AM
    public final int A01() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7692AM
    public final int A04(Object obj) {
        return A09.equals(obj) ? 0 : -1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7692AM
    public final C7690AK A0A(int i3, C7690AK c7690ak, boolean z2) {
        AbstractC8120Hf.A00(i3, 0, 1);
        return c7690ak.A0B(null, z2 ? A09 : null, 0, this.A00, -this.A04);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7692AM
    public final C7691AL A0D(int i3, C7691AL c7691al, boolean z2, long j3) {
        Object obj;
        AbstractC8120Hf.A00(i3, 0, 1);
        if (z2) {
            obj = this.A06;
        } else {
            obj = null;
        }
        long j4 = this.A02;
        if (this.A07 && j3 != 0) {
            if (this.A03 == C16907C.TIME_UNSET) {
                j4 = C16907C.TIME_UNSET;
            } else {
                j4 += j3;
                if (j4 > this.A03) {
                    j4 = C16907C.TIME_UNSET;
                }
            }
        }
        return c7691al.A04(obj, this.A01, this.A05, this.A08, this.A07, j4, this.A03, 0, 0, this.A04);
    }
}
