package com.facebook.ads.redexgen.core;

import android.database.sqlite.SQLiteDatabase;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7w */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC75447w {
    public static byte[] A01;
    public final C75407s A00;

    static {
        A04();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{85, 93, 87, 74, 87, 72, 54, 80, 68, 89, 91, 54, 84, 35, 60, 49, 38, 49, 84, 95, 4, 8, 79, 94, 73, 77, 88, 73, 44, 88, 77, 78, 64, 73, 44, 6, Ascii.DLE, Ascii.f52480CR, Ascii.DC2, 98, Ascii.SYN, 3, 0, Ascii.f52490SO, 7, 98, Ascii.f52493VT, 4, 98, 7, Ascii.SUB, Ascii.f52493VT, 17, Ascii.SYN, 17, 98, 34, 52, 61, 52, 50, 37, 81};
    }

    public abstract String A06();

    public abstract C75387q[] A0A();

    public AbstractC75447w(C75407s c75407s) {
        this.A00 = c75407s;
    }

    private String A00() {
        C75387q[] c75387qArrA0A = A0A();
        if (c75387qArrA0A.length < 1) {
            return null;
        }
        String result = A01(0, 0, 12);
        for (int i3 = 0; i3 < c75387qArrA0A.length - 1; i3++) {
            result = result + c75387qArrA0A[i3].A02() + A01(20, 2, 43);
        }
        return result + c75387qArrA0A[c75387qArrA0A.length - 1].A02();
    }

    public static String A02(String str, C75387q[] c75387qArr) {
        StringBuilder sb = new StringBuilder(A01(56, 7, IronSourceConstants.FIRST_INSTANCE_RESULT));
        for (int i3 = 0; i3 < c75387qArr.length - 1; i3++) {
            sb.append(c75387qArr[i3].A01);
            sb.append(A01(20, 2, 43));
        }
        sb.append(c75387qArr[c75387qArr.length - 1].A01);
        sb.append(A01(6, 6, 21));
        sb.append(str);
        return sb.toString();
    }

    public static String A03(String str, C75387q[] c75387qArr, C75387q c75387q) {
        return A02(str, c75387qArr) + A01(12, 7, 119) + c75387q.A01 + A01(2, 4, 116);
    }

    public final SQLiteDatabase A05() {
        return this.A00.A0E();
    }

    public final void A07(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(A01(22, 13, 15) + A06() + A01(0, 2, 118) + A00() + A01(19, 1, 117));
    }

    public final void A08(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(A01(35, 21, 65) + A06());
    }

    public final boolean A09() {
        return A05().delete(A06(), null, null) > 0;
    }
}
