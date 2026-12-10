package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ck */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9412ck extends AbstractC71130h {
    public static byte[] A01;
    public static final String A02;
    public final Uri A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ascii.DLE, 43, 51, 54, 47, 46, -22, 62, 57, -22, 57, 58, 47, 56, -22, 54, 51, 56, 53, -22, Utf8.REPLACEMENT_BYTE, 60, 54, 4, -22};
    }

    static {
        A01();
        A02 = C9412ck.class.getSimpleName();
    }

    public C9412ck(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri) {
        super(c9237Zs, interfaceC8208J7, str);
        this.A00 = uri;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71130h
    public final EnumC71120g A0C() {
        try {
            C8322L2.A0D(new C8322L2(), super.A00, this.A00, this.A02);
        } catch (Exception unused) {
            String str = A00(0, 25, 104) + this.A00.toString();
        }
        return EnumC71120g.A09;
    }
}
