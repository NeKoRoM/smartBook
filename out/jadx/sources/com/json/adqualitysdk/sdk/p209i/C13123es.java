package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.es */
/* JADX INFO: loaded from: classes.dex */
public final class C13123es extends AbstractC13113ei {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98089 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f98090 = {417267543, -2131636626, 2081242076, 151219251, -34119475, 1947830087, 604544292, 773918067, -957948798, -1632379360, -511727136, 828028493, -178887640, -1806286640, -805179541, 355008807, -1088124288, 1207546456};

    /* JADX INFO: renamed from: ｋ */
    private static int f98091 = 1;

    public C13123es(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92582(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98090.clone();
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
        f98089 = (f98091 + 35) % 128;
        String strIntern = m92582(new int[]{-297908651, 1958974994}, 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern();
        f98089 = (f98091 + 105) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo92578(int i3) {
        int i4 = f98091;
        int i5 = (i4 + InterfaceC13347c3.d.b.f99518i) % 128;
        f98089 = i5;
        if (i3 > 0) {
            f98089 = (i4 + 67) % 128;
            return true;
        }
        f98091 = (i5 + 27) % 128;
        return false;
    }
}
