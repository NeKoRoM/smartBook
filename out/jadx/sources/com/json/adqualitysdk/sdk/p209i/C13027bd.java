package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bd */
/* JADX INFO: loaded from: classes2.dex */
public final class C13027bd extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻛ */
    private static int f96909 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int f96910;

    /* JADX INFO: renamed from: ﾇ */
    private static int[] f96911 = {1425232708, -1145878666, -601919069, -1559430527, 868232113, -1204826942, -1467352596, 794761059, -267048081, -516672969, -1389028051, -755275291, -1813957714, -1825578012, 1934409777, 362918740, 2023222541, 744447737};

    public C13027bd(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91288(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f96911.clone();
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﺙ */
    public final boolean mo91185() {
        int i3 = f96910;
        int i4 = i3 + 105;
        f96909 = i4 % 128;
        boolean z2 = i4 % 2 != 0;
        f96909 = (i3 + 73) % 128;
        return z2;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        f96909 = (f96910 + 59) % 128;
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3 = f96909 + 89;
        f96910 = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f96909 = (f96910 + 43) % 128;
        String strIntern = m91288(new int[]{997488216, -1573477014, -760482045, -1583193517}, 7 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
        f96910 = (f96909 + 37) % 128;
        return strIntern;
    }
}
