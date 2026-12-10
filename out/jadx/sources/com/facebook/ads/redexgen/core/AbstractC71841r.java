package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1r */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71841r {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ BuildConfig.API_LEVEL);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ascii.f52493VT, 77, 81, 72, 73};
    }

    public static void A02(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, boolean z2, InterfaceC71821p interfaceC71821p) {
        if (!C8187Im.A23(c9237Zs)) {
            C74786f c74786f = new C74786f(c9237Zs);
            C71681b c71681bA06 = abstractC9379cD.A1P().A0E().A06();
            c74786f.A0d(new C8216JF(abstractC9379cD.A1U(), c9237Zs.A09()));
            if (c71681bA06 == null) {
                interfaceC71821p.AD2(AdError.CACHE_ERROR);
                return;
            }
            if (c71681bA06.A0N()) {
                interfaceC71821p.AD3();
                return;
            }
            C74746b c74746b = new C74746b(c71681bA06.A0F(), abstractC9379cD.A0l(), abstractC9379cD.A0c());
            c74746b.A04 = true;
            if (C8187Im.A1s(c9237Zs)) {
                c74746b.A03 = A00(0, 5, 86);
            }
            switch (C71811o.A00[c71681bA06.A0A().ordinal()]) {
                case 1:
                case 2:
                    c74786f.A0X(c74746b);
                    break;
            }
            c74786f.A0b(new C74766d(abstractC9379cD.A1S().A01(), -1, -1, abstractC9379cD.A0l(), abstractC9379cD.A0c()));
            c74786f.A0b(new C74766d(c71681bA06.A0E(), -1, -1, abstractC9379cD.A0l(), abstractC9379cD.A0c()));
            c74786f.A0W(new C9366c0(c9237Zs, interfaceC71821p, c74786f, c71681bA06, z2), new C74716Y(abstractC9379cD.A0l(), abstractC9379cD.A0c()));
            return;
        }
        interfaceC71821p.AD3();
    }
}
