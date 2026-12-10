package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7722Aq extends Exception {
    public static byte[] A01;
    public static String[] A02 = {"9f4E74cmBUvlZ9r8GKUPRXI", CampaignEx.JSON_KEY_AD_K, "FcQ9tYQNKKiD", "j0qb62VKLMRQ8PRw4qiKaZlPPtSv7x0h", "1av", "k3yiwvHxpK5tFRY8KUaXiWkeksXbodjI", "72fVAuzjtBWgXhw67DzT", "sOW"};
    public final int A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        if (A02[5].charAt(23) != 'e') {
            throw new RuntimeException();
        }
        A02[3] = "Alxm9pRAksCVWi4qdGhYTOlqnuoHaQY3";
        A01 = new byte[]{Ascii.f52482FF, -19, -31, -63, -75, -40, 4, 3, -5, -2, -4, -67, -46, 6, -11, -6, 0, -27, 3, -14, -12, -4, -79, -6, -1, -6, 5, -79, -9, -14, -6, -3, -10, -11, -53, -79};
    }

    static {
        A01();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7722Aq(int i3, int i4, int i5, int i6) {
        StringBuilder sbAppend = new StringBuilder().append(A00(12, 24, 19)).append(i3).append(A00(3, 9, 23)).append(i4);
        String strA00 = A00(1, 2, 67);
        super(sbAppend.append(strA00).append(i5).append(strA00).append(i6).append(A00(0, 1, 101)).toString());
        this.A00 = i3;
    }
}
