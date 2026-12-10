package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6U */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74676U {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C74686V A00;
    public final C74696W A01;
    public final C9236Zr A02;
    public final InterfaceC8769SF A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{122, 108, 71, 125, 96, 108, 106, 121, 107};
    }

    static {
        A01();
        A06 = C74676U.class.getSimpleName();
    }

    public C74676U(C9236Zr c9236Zr, InterfaceC8257Jw interfaceC8257Jw, C74686V c74686v, C74696W c74696w) {
        this.A02 = c9236Zr;
        this.A03 = interfaceC8257Jw.A54(EnumC8770SG.A06);
        this.A00 = c74686v;
        this.A01 = c74696w;
        this.A03.A3n(new C9245a0(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A03.A9b()) {
                this.A02.A04().A9O();
                return;
            }
            String btExtras = this.A03.A75().optString(A00(0, 9, 7));
            if (!TextUtils.isEmpty(btExtras)) {
                this.A00.A04(this.A02, btExtras);
                if (!A04 || C8187Im.A0h(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
