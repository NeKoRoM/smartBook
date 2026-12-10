package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8989Vp extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public static String[] A02 = {"s6McyFvuEc1XiqBn", "hcEKpUAFoi0", "Uxw7Yfkl7Y0EbUXumb1zp", "2eIZNGpCiZfiyfWjpoEHXYEZ89sKOMjU", "P6wJZ5NPzNm0cd9T3B6a4kCxx00um", "avjdKGQRQHprL3nlmChXTO66aPxw1Ezk", "jTYXriUGWk0Q5Onqj2MBy1ZRmPDEVS5l", "vP4DO0q8Z4bTalFPzqbCoE7Mp2WJV4fR"};
    public final /* synthetic */ Context A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[3].charAt(28) == 'p') {
                throw new RuntimeException();
            }
            A02[3] = "yencg2WQyjWgLr4Htapu7BwNwN3x2Tit";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 60);
            i6++;
        }
    }

    public static void A02() {
        A01 = new byte[]{-127, -80, -80, -115, -87, -82, -109, -92, -85, -106, -91, -78, -77, -87, -81, -82};
    }

    static {
        A02();
    }

    public C8989Vp(Context context) {
        this.A00 = context;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        int iA02;
        if (AbstractC8334LE.A04 == EnumC8333LD.A02) {
            return;
        }
        SharedPreferences sharedPreferencesA00 = AbstractC8279KJ.A00(this.A00);
        String strA00 = A00(0, 16, 4);
        int i3 = sharedPreferencesA00.getInt(strA00, -1);
        if (i3 != -1) {
            int unused = AbstractC8334LE.A00 = i3;
            EnumC8333LD enumC8333LD = EnumC8333LD.A02;
            String[] strArr = A02;
            if (strArr[1].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            A02[5] = "hUCmhtQ8p32Ulvvxz3h93PNa760nZTZ8";
            AbstractC8334LE.A04 = enumC8333LD;
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            iA02 = AbstractC8334LE.A03(this.A00);
        } else {
            iA02 = AbstractC8334LE.A02(this.A00);
        }
        int unused2 = AbstractC8334LE.A00 = iA02;
        sharedPreferencesA00.edit().putInt(strA00, iA02).commit();
        AbstractC8334LE.A04 = EnumC8333LD.A02;
    }
}
