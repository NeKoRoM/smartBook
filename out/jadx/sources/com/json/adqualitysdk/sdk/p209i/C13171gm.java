package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import jp.maio.sdk.android.MaioAds;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gm */
/* JADX INFO: loaded from: classes3.dex */
public final class C13171gm implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98281 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int[] f98282 = {-163548438, 1859337791, -1705184557, 1653119456, 1309433368, 1217072854, -905030232, 852423926, -1687240264, 376814067, 1050559268, -525741632, -165199486, -490780271, -1924454009, -2011146615, 1810591856, -1187252110};

    /* JADX INFO: renamed from: ﾒ */
    private static int f98283 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92634(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98282.clone();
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98281 = (f98283 + 113) % 128;
        String strIntern = m92634(new int[]{-3501110, -1475457901, -258886532, -1332807504, 2029625671, 456479412, 348399676, -2110901461, 1878434922, 981114916, -567922055, -1613625734, 445670986, -782742520}, (ViewConfiguration.getScrollBarSize() >> 8) + 27).intern();
        f98283 = (f98281 + 47) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92634(new int[]{13342271, -1136691693, -1306483319, 97889156, -1753662966, 172036004, 1041480811, 1842478551}, (-16777201) - Color.rgb(0, 0, 0)).intern(), m92634(new int[]{-527701686, -1240782962}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3).intern());
        int i3 = f98283 + 95;
        f98281 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 75 / 0;
        }
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98281;
        f98283 = (i3 + InterfaceC13347c3.d.b.f99516g) % 128;
        f98283 = (i3 + 101) % 128;
        return MaioAds.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98281 = (f98283 + InterfaceC13347c3.d.b.f99518i) % 128;
        String strIntern = m92634(new int[]{379367867, 1857762968}, 4 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
        int i3 = f98283 + 43;
        f98281 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 48 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13044bu c13044bu = new C13044bu(m92634(new int[]{379367867, 1857762968}, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 4).intern());
        int i3 = f98283 + 19;
        f98281 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 81 / 0;
        }
        return c13044bu;
    }
}
