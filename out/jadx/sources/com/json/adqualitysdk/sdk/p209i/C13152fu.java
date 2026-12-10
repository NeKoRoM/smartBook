package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fu */
/* JADX INFO: loaded from: classes4.dex */
public final class C13152fu implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f98190 = {115410161, 1712358302, -1349298471, -86864267, -1118603523, -500182395, 222825887, 123184875, -2031866679, 842089022, 858469818, 399590225, 1128941310, 1628534185, 1734340063, -249156576, 738139747, -57468024};

    /* JADX INFO: renamed from: ｋ */
    private static int f98191 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98192;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92613(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98190.clone();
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
        int i3 = f98191 + 55;
        f98192 = i3 % 128;
        return (i3 % 2 != 0 ? m92613(new int[]{-1622523534, -1566503715, 203067442, 1969880360, -996546430, 832926711, -1528931811, -1661138316, 1539261931, -620598921, -88686251, -60631267, -2028233592, 686421706, -2028233592, 686421706, 1180865532, 843639017, 683403110, -2028174742, 825073535, -1578802700, -2033213040, 736169749, -1238297377, -837871603}, 3 / (ViewConfiguration.getKeyRepeatDelay() % 25)) : m92613(new int[]{-1622523534, -1566503715, 203067442, 1969880360, -996546430, 832926711, -1528931811, -1661138316, 1539261931, -620598921, -88686251, -60631267, -2028233592, 686421706, -2028233592, 686421706, 1180865532, 843639017, 683403110, -2028174742, 825073535, -1578802700, -2033213040, 736169749, -1238297377, -837871603}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 51)).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92613(new int[]{2083489998, -1891440964, -1804213116, -1216792783, 759399281, -3749224, 1285011138, -58374723, 914411749, -1001653149, 1914319315, 1809370367, -1740368942, 412291053}, ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.ESC).intern(), m92613(new int[]{-1880320478, -91880837}, 2 - Process.getGidForName("")).intern());
        f98191 = (f98192 + 77) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98192 + 71) % 128;
        f98191 = i3;
        f98192 = (i3 + 7) % 128;
        return IronSourceAdQuality.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98192 + InterfaceC13347c3.d.b.f99513d;
        f98191 = i3 % 128;
        int[] iArr = {1524750755, -1595507631, 1500733712, 1936229223, 1611438666, 247019055, 1318827650, 467463272};
        String strIntern = (i3 % 2 == 0 ? m92613(iArr, TextUtils.lastIndexOf("", (char) 16, 1, 1) + 102) : m92613(iArr, 14 - TextUtils.lastIndexOf("", '0', 0, 0))).intern();
        int i4 = f98192 + 49;
        f98191 = i4 % 128;
        if (i4 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13022az c13022az = new C13022az(m92613(new int[]{1524750755, -1595507631, 1500733712, 1936229223, 1611438666, 247019055, 1318827650, 467463272}, 15 - Color.alpha(0)).intern());
        int i3 = f98191 + 87;
        f98192 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13022az;
        }
        throw null;
    }
}
