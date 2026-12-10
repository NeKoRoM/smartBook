package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9243Zy extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C9242Zx A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ascii.f52490SO, 44, 46, 51, 48, -21, 49, 44, 52, 55, -7, -110, -80, -78, -73, -76, 111, -62, -60, -78, -78, -76, -62, -62, 125};
    }

    public C9243Zy(C9242Zx c9242Zx, AtomicBoolean atomicBoolean) {
        this.A00 = c9242Zx;
        this.A01 = atomicBoolean;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                this.A00.A02.A0I(EnumC8215JE.A0H);
                C74816i.A02(this.A00.A02.A04, this.A00.A01, C74816i.A00, A00(11, 14, 1), this.A00.A02.A00);
                this.A00.A02.A0T();
                this.A00.A00.ABc();
                return;
            }
            this.A00.A02.A0I(EnumC8215JE.A0G);
            C74816i.A02(this.A00.A02.A04, this.A00.A01, C74816i.A04, A00(0, 11, 125), this.A00.A02.A00);
            this.A00.A02.A0U();
            this.A00.A00.ABT();
        }
    }
}
