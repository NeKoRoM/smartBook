package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1s */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71851s {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{10, 76, 80, 73, 72, 121, 126, 100, 117, 98, 99, 100, 121, 100, 121, 113, 124, 101, 114, 96, 118, 101, 115, 114, 115, 72, 97, 126, 115, 114, 120};
    }

    public static void A02(C9237Zs c9237Zs, C74786f c74786f, C8003Fk c8003Fk) {
        c74786f.A0c(new C74766d(c8003Fk.A1S().A01(), C8649QJ.A04, C8649QJ.A04, c8003Fk.A0l(), A00(17, 14, 113)));
        boolean zA19 = c8003Fk.A19();
        if (zA19) {
            C74746b c74746b = new C74746b(c8003Fk.A0Z(), c8003Fk.A0l(), A00(17, 14, 113));
            c74746b.A04 = true;
            c74746b.A03 = A00(0, 5, 66);
            c74786f.A0X(c74746b);
        }
        boolean isDSL = C8720RS.A03();
        boolean zA2n = C8187Im.A2n(c9237Zs, isDSL);
        C74746b c74746b2 = new C74746b(c8003Fk.A1P().A0E().A08(), c8003Fk.A0l(), A00(17, 14, 113), c8003Fk.A1P().A0E().A05());
        if (zA19 && !zA2n) {
            c74786f.A0X(c74746b2);
        } else {
            c74786f.A0a(c74746b2);
        }
        c74786f.A0c(new C74766d(c8003Fk.A1P().A0E().A07(), AbstractC71801n.A00(c8003Fk.A1P().A0E()), AbstractC71801n.A01(c8003Fk.A1P().A0E()), c8003Fk.A0l(), A00(17, 14, 113)));
        Iterator<String> it = c8003Fk.A1P().A0H().A01().iterator();
        while (isDSL) {
            String url = it.next();
            c74786f.A0c(new C74766d(url, -1, -1, c8003Fk.A0l(), A00(17, 14, 113)));
        }
    }

    public static void A03(C9237Zs c9237Zs, C74786f c74786f, C8003Fk c8003Fk) {
        int i3 = 0;
        for (C71461F c71461f : c8003Fk.A1W()) {
            C74766d c74766d = new C74766d(c71461f.A0E().A07(), AbstractC71801n.A00(c71461f.A0E()), AbstractC71801n.A01(c71461f.A0E()), c8003Fk.A0l(), A00(5, 12, 118));
            if (i3 == 0) {
                c74786f.A0b(c74766d);
            } else {
                c74786f.A0c(c74766d);
            }
            Iterator<String> it = c71461f.A0H().A01().iterator();
            while (it.hasNext()) {
                c74786f.A0c(new C74766d(it.next(), -1, -1, c8003Fk.A0l(), A00(5, 12, 118)));
            }
            if (!TextUtils.isEmpty(c71461f.A0E().A08())) {
                new C74746b(c71461f.A0E().A08(), c8003Fk.A0l(), A00(5, 12, 118), c71461f.A0E().A05()).A04 = false;
            }
            i3++;
        }
    }
}
