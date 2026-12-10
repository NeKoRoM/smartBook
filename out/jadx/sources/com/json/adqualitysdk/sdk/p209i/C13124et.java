package com.json.adqualitysdk.sdk.p209i;

import android.widget.ExpandableListView;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.et */
/* JADX INFO: loaded from: classes4.dex */
public final class C13124et extends AbstractC13113ei {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98092 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98093 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int[] f98094 = {-779376881, -363322121, 132787403, -1889324751, 2070851554, 415339626, -86772508, 1765196896, -320337127, 635700819, -968126145, -1241767071, -2140590307, -903961815, 822076961, -1428988370, -118788054, 195104033};

    public C13124et(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92583(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98094.clone();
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
        int i3 = f98092 + 57;
        f98093 = i3 % 128;
        String strIntern = (i3 % 2 == 0 ? m92583(new int[]{-1448353963, 1646637957}, -ExpandableListView.getPackedPositionChild(1L)) : m92583(new int[]{-1448353963, 1646637957}, -ExpandableListView.getPackedPositionChild(0L))).intern();
        f98092 = (f98093 + 99) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo92578(int i3) {
        int i4 = f98093;
        f98092 = (i4 + 119) % 128;
        if (i3 >= 0) {
            return false;
        }
        int i5 = i4 + 63;
        f98092 = i5 % 128;
        boolean z2 = i5 % 2 == 0;
        int i6 = i4 + 101;
        f98092 = i6 % 128;
        if (i6 % 2 == 0) {
            return z2;
        }
        throw null;
    }
}
