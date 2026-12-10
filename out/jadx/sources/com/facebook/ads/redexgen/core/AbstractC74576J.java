package com.facebook.ads.redexgen.core;

import android.content.ContentResolver;
import android.database.Cursor;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6J */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC74576J {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{61, 53, 56, 79, 64, 74, 92, 65, 71, 74, 71, 74, Ascii.DEL, 115, 114, 104, 121, 114, 104, 38, 51, 51, Ascii.DEL, 115, 113, 50, 122, 125, Ascii.DEL, 121, 126, 115, 115, 119, 50, 119, 125, 104, 125, 114, 125, 50, 108, 110, 115, 106, 117, 120, 121, 110, 50, 93, 104, 104, 110, 117, 126, 105, 104, 117, 115, 114, 85, 120, 76, 110, 115, 106, 117, 120, 121, 110, Ascii.DC2, Ascii.ETB, 19, Ascii.ETB, 10, 33, 10, Ascii.f52482FF, Ascii.f52492US, Ascii.f52484GS, Ascii.NAK, Ascii.ETB, Ascii.DLE, Ascii.f52481EM};
    }

    public static C74566I A00(ContentResolver contentResolver) {
        String strA01 = A01(72, 14, 113);
        String strA02 = A01(3, 9, 33);
        String strA03 = A01(0, 3, 83);
        Cursor c3 = null;
        try {
            c3 = contentResolver.query(AbstractC8325L5.A00(A01(12, 60, 19)), new String[]{strA03, strA02, strA01}, null, null, null);
            if (c3 == null || !c3.moveToFirst()) {
                return new C74566I(null, null, false);
            }
            String string = c3.getString(c3.getColumnIndex(strA03));
            String attributionId = c3.getString(c3.getColumnIndex(strA02));
            return new C74566I(string, attributionId, Boolean.valueOf(c3.getString(c3.getColumnIndex(strA01))).booleanValue());
        } finally {
            if (c3 != null) {
                c3.close();
            }
        }
    }
}
