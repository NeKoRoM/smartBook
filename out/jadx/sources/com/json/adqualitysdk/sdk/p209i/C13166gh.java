package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gh */
/* JADX INFO: loaded from: classes8.dex */
public final class C13166gh implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int[] f98259 = {-958913410, 675644574, 1159521691, 1763974836, -741747645, 287705597, 1081980826, 1071893149, 817356427, 1724854742, 2031205562, 649279806, 369339111, 303880131, 769957440, -295154809, -389225747, 1162189475};

    /* JADX INFO: renamed from: ﻛ */
    private static int f98260 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98261 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static String m92628(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98259.clone();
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
        f98260 = (f98261 + 95) % 128;
        String strIntern = m92628(new int[]{-1072131688, 1277010278, 838664108, 1025720367, -1414399442, -1947689937, -103560226, 1215323126, -1310351242, 1463368615, -991705187, -1828908103, 1381033413, 1453672223, 811026656, -763935494, -1006969225, 2125202093, 2074702686, 157640087, 1184499098, 986181537, -638616765, 9791947}, 46 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern();
        f98260 = (f98261 + InterfaceC13347c3.d.b.f99513d) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92628(new int[]{-359581522, 1713606143, -542106515, 1006276778, 248773932, 322129151, -841745190, -1136333971, 1912159397, -614544239}, 17 - (Process.myPid() >> 22)).intern(), m92628(new int[]{-27256586, -208936658}, 2 - TextUtils.lastIndexOf("", '0', 0)).intern());
        f98260 = (f98261 + 81) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98261 + 39;
        f98260 = i3 % 128;
        if (i3 % 2 == 0) {
            return PlacementType.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98261 = (f98260 + 77) % 128;
        String strIntern = m92628(new int[]{838664108, 1025720367, -1144877754, -1597192001}, 6 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        int i3 = f98260 + 53;
        f98261 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13041br c13041br = new C13041br(m92628(new int[]{838664108, 1025720367, -1144877754, -1597192001}, Drawable.resolveOpacity(0, 0) + 6).intern());
        int i3 = f98261 + InterfaceC13347c3.d.b.f99516g;
        f98260 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13041br;
        }
        throw null;
    }
}
