package com.facebook.ads.redexgen.core;

import android.content.ActivityNotFoundException;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8523OH {
    public static long A0D;
    public static byte[] A0E;
    public static String[] A0F = {"R0SbMgWAoC497HVFrz", "HjDMjTQFKfQjEPdjddKMHVEmssyIO6xJ", "qLmiUd82g2mhrwqPXxjSPUm4NIZHyVr2", "b8w5", "5ahVLoWejnV8u5u0zxB2Y4aA1Z0H734m", "82nB4Ww4zktBcOGVc7", "fE0nEfPNcAkneFTlCeTsSM9yzZ1yQJUc", "9xmO"};
    public AbstractC9379cD A00;
    public C8341LL A01;
    public InterfaceC8355LZ A02;
    public InterfaceC8522OG A03;
    public boolean A04;
    public boolean A05;
    public final C71601T A06;
    public final C9237Zs A07;
    public final InterfaceC8208J7 A08;
    public final C8377Lv A09;
    public final InterfaceC8409MR A0A;
    public final C8738Rk A0B;
    public final String A0C;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {119, -120, 117, 118, -87, -88, -88, -93, -94, 119, -96, -99, -105, -97, -128, -99, -89, -88, -103, -94, -103, -90, 115, -96, -96, -99, -96, 78, -109, -90, -109, -111, -93, -94, -105, -100, -107, 78, -113, -111, -94, -105, -99, -100, -100, -55, -55, -58, -55, 119, -50, -65, -64, -61, -68, 119, -58, -57, -68, -59, -64, -59, -66, 119};
        String[] strArr = A0F;
        if (strArr[4].charAt(11) == strArr[6].charAt(11)) {
            throw new RuntimeException();
        }
        A0F[5] = "";
        A0E = bArr;
    }

    static {
        A01();
        A0D = 0L;
    }

    public C8523OH(C9237Zs c9237Zs, String str, C8738Rk c8738Rk, C8377Lv c8377Lv, InterfaceC8208J7 interfaceC8208J7, C71601T c71601t) {
        this(c9237Zs, str, c8738Rk, c8377Lv, interfaceC8208J7, c71601t, new C8922Uj());
    }

    public C8523OH(C9237Zs c9237Zs, String str, C8738Rk c8738Rk, C8377Lv c8377Lv, InterfaceC8208J7 interfaceC8208J7, C71601T c71601t, InterfaceC8409MR interfaceC8409MR) {
        this.A04 = true;
        this.A07 = c9237Zs;
        this.A0C = str;
        this.A0B = c8738Rk;
        this.A09 = c8377Lv;
        this.A08 = interfaceC8208J7;
        this.A06 = c71601t;
        this.A0A = interfaceC8409MR;
    }

    public C8523OH(C9237Zs c9237Zs, String str, C8738Rk c8738Rk, C8377Lv c8377Lv, InterfaceC8208J7 interfaceC8208J7, C71601T c71601t, InterfaceC8409MR interfaceC8409MR, InterfaceC8355LZ interfaceC8355LZ) {
        this.A04 = true;
        this.A07 = c9237Zs;
        this.A0C = str;
        this.A0B = c8738Rk;
        this.A09 = c8377Lv;
        this.A08 = interfaceC8208J7;
        this.A06 = c71601t;
        this.A0A = interfaceC8409MR;
        this.A02 = interfaceC8355LZ;
    }

    private void A02(String str, String str2, Map<String, String> map) {
        String strA00 = A00(0, 22, 33);
        try {
            AbstractC8385M3.A0a(map, this.A00);
            AbstractC71130h adAction = C71140i.A01(this.A07, this.A08, str, AbstractC8325L5.A00(str2), new C8514O8(map).A03(this.A0B).A02(this.A09).A05(), this.A04, this.A05, this.A06);
            if (adAction instanceof C8059Gf) {
                ((C8059Gf) adAction).A0H(this.A01);
            }
            EnumC71120g enumC71120gA0C = EnumC71120g.A09;
            if (adAction != null) {
                enumC71120gA0C = adAction.A0C();
            }
            if (!(((adAction instanceof C8045GQ) || (adAction instanceof C8059Gf)) && AbstractC8385M3.A0g(this.A07, enumC71120gA0C, map)) && enumC71120gA0C != EnumC71120g.A06) {
                if (this.A03 != null) {
                    this.A03.ABf();
                }
                this.A0A.A4P(this.A0C);
            }
        } catch (ActivityNotFoundException e3) {
            Log.e(strA00, A00(44, 20, 68) + str2, e3);
        } catch (Exception e4) {
            String strA01 = A00(22, 22, 27);
            if (A0F[2].charAt(19) != 'S') {
                throw new RuntimeException();
            }
            A0F[0] = "pDGFYqmHYV4Rom3KsQ";
            Log.e(strA00, strA01, e4);
        }
    }

    public static boolean A03(C9237Zs c9237Zs) {
        boolean zA2j = C8187Im.A2j(c9237Zs);
        int iA07 = C8187Im.A07(c9237Zs);
        long jCurrentTimeMillis = System.currentTimeMillis() - A0D;
        if (zA2j && A0D > 0 && jCurrentTimeMillis < iA07) {
            return true;
        }
        A0D = System.currentTimeMillis();
        return false;
    }

    public final void A04(AbstractC9379cD abstractC9379cD) {
        this.A00 = abstractC9379cD;
    }

    public final void A05(C8341LL c8341ll) {
        this.A01 = c8341ll;
    }

    public final void A06(InterfaceC8355LZ interfaceC8355LZ) {
        this.A02 = interfaceC8355LZ;
    }

    public final void A07(InterfaceC8522OG interfaceC8522OG) {
        this.A03 = interfaceC8522OG;
    }

    public final void A08(String str, String str2, Map<String, String> extraData) {
        new C8216JF(str, this.A08).A04(EnumC8215JE.A0J, extraData);
        if (this.A09.A09(this.A07)) {
            this.A08.A9w(str, extraData);
            return;
        }
        A02(str, str2, extraData);
        if (this.A00 == null || this.A00.A1P().A0I() == null || this.A02 == null) {
            return;
        }
        AbstractC8332LC.A07(this.A07.A01(), this.A00.A1P().A0I(), this.A02);
    }

    public final void A09(boolean z2) {
        this.A05 = z2;
    }
}
