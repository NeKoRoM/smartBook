package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ei */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13113ei extends AbstractC13118en {

    /* JADX INFO: renamed from: ﻐ */
    private static int[] f98066 = {420236066, -295460615, -1364122726, -873565050, 1181204239, 1826356215, -581828312, 653940874, -14598368, -130304883, 1801134568, -1772069097, -730486609, 1442290713, -979193622, 835078411, 1546149777, -1419428701};

    public AbstractC13113ei(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92572(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98066.clone();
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ｋ */
    final boolean mo92573(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92572(new int[]{-1299109438, -977746931, -1737262799, -1230715444, 791933722, 841976593, 1253184017, -1197495615}, 15 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern());
        sb.append(obj);
        sb.append(m92572(new int[]{32283717, -1183259188, -291211779, 968533596}, 5 - TextUtils.indexOf("", "")).intern());
        sb.append(obj2);
        throw new RuntimeException(sb.toString());
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾇ */
    final boolean mo92574(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92572(new int[]{-1299109438, -977746931, -1737262799, -1230715444, 791933722, 841976593, 1253184017, -1197495615}, (ViewConfiguration.getTouchSlop() >> 8) + 15).intern());
        sb.append(str);
        sb.append(m92572(new int[]{32283717, -1183259188, -291211779, 968533596}, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 4).intern());
        sb.append(str2);
        throw new RuntimeException(sb.toString());
    }
}
