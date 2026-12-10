package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9061Wz implements InterfaceC8147I6<String> {
    public static byte[] A00;
    public static String[] A01 = {"uH4cRPiNAtd6hIF4d2nHkiKOYdeJaHzO", "JLNchjpJQuqbhh", "FWMzr4wbAebCjAMdCNncG5waeot5HoRB", "MfzvzGDE906n0IsIni7", "UQ8hk87iKtjST5OwSTOxRTAmcFw5heUv", "WkhjXxlb50SSewekCHh9frN5EhGMAbac", "AG13Y1v", "zPzrjTlkXgIdZhcUl4R5"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-94, -82, -89, -90, -29, -44, -25, -29, -81, -96, -77, -81, 106, -79, -81, -81, -119, 126, 125};
    }

    static {
        A01();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8147I6
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final boolean A5x(String str) {
        String strA0M = AbstractC8161IK.A0M(str);
        if (!TextUtils.isEmpty(strA0M) && ((!strA0M.contains(A00(4, 4, 100)) || strA0M.contains(A00(8, 8, 48))) && !strA0M.contains(A00(0, 4, 47)))) {
            boolean zContains = strA0M.contains(A00(16, 3, 6));
            String[] strArr = A01;
            if (strArr[4].charAt(9) != strArr[0].charAt(9)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[5] = "NsSUytDbyDHOAvFQAY0dcpKHGU0KX3yK";
            strArr2[2] = "9aubWKHbvVA5AKhHWjYseXE5rNVVWtMF";
            if (!zContains) {
                return true;
            }
        }
        return false;
    }
}
