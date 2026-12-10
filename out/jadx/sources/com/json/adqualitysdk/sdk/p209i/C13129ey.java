package com.json.adqualitysdk.sdk.p209i;

import android.view.View;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ey */
/* JADX INFO: loaded from: classes11.dex */
public final class C13129ey extends AbstractC13115ek {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98113 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int[] f98114 = {-1086289706, 1774230497, -1513474124, -1231826975, -1764577059, -1949008540, -178848132, -1906822170, -1154704305, -184100995, -1144931955, -1253765398, -2001924968, -519018000, -877637433, 2036037041, -1781399419, -228505145};

    /* JADX INFO: renamed from: ﾒ */
    private static int f98115 = 1;

    public C13129ey(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92588(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98114.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13109ee
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92564() {
        String strM92588;
        int i3 = f98115 + 7;
        f98113 = i3 % 128;
        if (i3 % 2 != 0) {
            View.combineMeasuredStates(0, 0);
            strM92588 = m92588(new int[]{-885344982, 1647337764}, 0);
        } else {
            strM92588 = m92588(new int[]{-885344982, 1647337764}, 1 - View.combineMeasuredStates(0, 0));
        }
        String strIntern = strM92588.intern();
        int i4 = f98115 + 75;
        f98113 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return strIntern;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r4 instanceof java.lang.Long) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if ((r4 instanceof java.lang.Long) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        return java.lang.Integer.valueOf(r3.intValue() * r4.intValue());
     */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13115ek
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Number mo92576(Number number, Number number2) {
        if (!(number instanceof Double)) {
            int i3 = f98115;
            f98113 = (i3 + 51) % 128;
            if (!(number2 instanceof Double)) {
                if (!(number instanceof Long)) {
                    int i4 = i3 + InterfaceC13347c3.d.b.f99513d;
                    f98113 = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 5 / 0;
                    }
                }
                return Long.valueOf(number.longValue() * number2.longValue());
            }
        }
        return Double.valueOf(number.doubleValue() * number2.doubleValue());
    }
}
