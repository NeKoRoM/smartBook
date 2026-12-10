package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jq */
/* JADX INFO: loaded from: classes3.dex */
public final class C13256jq {

    /* JADX INFO: renamed from: ﻐ */
    private static int[] f98933 = {-1991199294, 1305735621, 1193532417, -555896209, -114900783, -2030014393, -295386333, 1420510026, -1417513871, -2034012364, 384673835, -589012085, -1242551257, 153570970, -1337688641, -2114089395, 562694760, -803369517};

    /* JADX INFO: renamed from: ﻛ */
    private static int f98934 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98935 = 1;

    /* JADX INFO: renamed from: ﻛ */
    public static JSONObject m93133(String str, C13016at c13016at, boolean z2, C13008al c13008al) {
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            f98935 = (f98934 + 83) % 128;
            try {
                jSONObject.put(m93134(new int[]{478151292, 33911925}, 2 - Color.argb(0, 0, 0, 0)).intern(), true);
            } catch (JSONException e3) {
                C13270l.m93303(m93134(new int[]{-269253448, 1401387953, -485988222, -2006607849, 1617149277, 1721612659, 1604733317, 6877696, 1497938294, 1330604849, -565474600, -288652272, 1852804800, 835728214}, Color.red(0) + 26).intern(), m93134(new int[]{-68457008, 1734609281, 1133510543, 1283266143, -100357711, -631698998, -571867227, -1156974861, 651106161, -106882704, -458282346, -452765631, -156173217, 2121700056, 1443115212, -1298232943, -1247878127, 2097661104, -142617614, -332065147, -569457613, -582295734, 2061749020, 982883081, -2104080901, 1534123696}, Drawable.resolveOpacity(0, 0) + 51).intern(), e3);
            }
        }
        if (c13008al.m90937()) {
            int i3 = f98934 + 5;
            f98935 = i3 % 128;
            jSONObject.put(i3 % 2 == 0 ? m93134(new int[]{-22204585, 608061566, -1797938883, 574944561}, (Process.getElapsedCpuTime() > 1L ? 1 : (Process.getElapsedCpuTime() == 1L ? 0 : -1)) + 5).intern() : m93134(new int[]{-22204585, 608061566, -1797938883, 574944561}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4).intern(), true);
        }
        jSONObject.put(m93134(new int[]{-1532200594, 800672163}, (Process.myPid() >> 22) + 4).intern(), str);
        C13263jx.m93210(jSONObject, c13016at.m91111());
        C13263jx.m93210(jSONObject, c13016at.m91110());
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93134(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98933.clone();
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
}
