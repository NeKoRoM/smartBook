package com.json.adqualitysdk.sdk.p209i;

import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cr */
/* JADX INFO: loaded from: classes14.dex */
public final class C13068cr extends C13078da {

    /* JADX INFO: renamed from: ﻛ */
    private static int[] f97622 = {1847077296, 510183818, 2044626932, 891539176, 1145833465, -1713031350, 2127599353, 1623456884, -1939084039, 571969546, 1825077778, 43209940, 1044101837, 1728782874, 1802074382, 1294795657, -1179931749, -199761057};

    /* JADX INFO: renamed from: ｋ */
    private static int f97623 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97624 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static String m92196(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f97622.clone();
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

    /* JADX INFO: renamed from: ﻐ */
    public final Object m92197(C13059ci c13059ci, List<Object> list) {
        int i3 = f97624 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f97623 = i3 % 128;
        if (i3 % 2 != 0) {
            m92198(c13059ci, list);
            throw null;
        }
        m92198(c13059ci, list);
        int i4 = f97623 + 119;
        f97624 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final Object m92198(C13059ci c13059ci, List<Object> list) {
        C13059ci c13059ci2;
        List list2 = (List) C13078da.m92277(list, 0, List.class);
        try {
            C13093dp c13093dp = (C13093dp) C13078da.m92277(list, 1, C13093dp.class);
            List<Object> arrayList = new ArrayList<>();
            if (list.size() <= 2) {
                c13059ci2 = c13059ci;
            } else if (C13078da.m92280(list, 2, C13059ci.class)) {
                c13059ci2 = (C13059ci) C13078da.m92277(list, 2, C13059ci.class);
                if (list.size() > 3) {
                    arrayList = C13078da.m92279(list, 3);
                }
            } else {
                arrayList = C13078da.m92279(list, 2);
                f97624 = (f97623 + 45) % 128;
                c13059ci2 = c13059ci;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < list2.size(); i3++) {
                arrayList.add(0, list2.get(i3));
                arrayList2.add(c13093dp.m92502(c13059ci2.m92049(), c13059ci2, arrayList).m92538());
                arrayList.remove(0);
            }
            f97624 = (f97623 + 39) % 128;
            return arrayList2;
        } catch (Exception e3) {
            C13066cp.m92184(c13059ci.m92050(), m92196(new int[]{290708054, -1026545, -2071197468, 1279020260, -555056904, -663865690, -477794131, 1374856409, -1893267918, -1975374341, -1002887952, 86935213, -32067709, -392955234, -1893300423, -1783676101, -949219850, 150932736}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 33).intern(), e3);
            return list2;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final Object m92199(C13059ci c13059ci, List<Object> list) {
        C13059ci c13059ci2;
        List list2 = (List) C13078da.m92277(list, 0, List.class);
        try {
            C13093dp c13093dp = (C13093dp) C13078da.m92277(list, 1, C13093dp.class);
            List<Object> arrayList = new ArrayList<>();
            if (list.size() <= 2) {
                c13059ci2 = c13059ci;
            } else if (C13078da.m92280(list, 2, C13059ci.class)) {
                c13059ci2 = (C13059ci) C13078da.m92277(list, 2, C13059ci.class);
                if (list.size() > 3) {
                    int i3 = f97623 + 97;
                    f97624 = i3 % 128;
                    arrayList = i3 % 2 == 0 ? C13078da.m92279(list, 5) : C13078da.m92279(list, 3);
                }
            } else {
                arrayList = C13078da.m92279(list, 2);
                c13059ci2 = c13059ci;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i4 = 0; i4 < list2.size(); i4++) {
                int i5 = f97624 + 23;
                f97623 = i5 % 128;
                if (i5 % 2 != 0) {
                    arrayList.add(0, list2.get(i4));
                    if (c13093dp.m92502(c13059ci2.m92049(), c13059ci2, arrayList).m92537()) {
                        arrayList2.add(list2.get(i4));
                    }
                } else {
                    arrayList.add(0, list2.get(i4));
                    if (c13093dp.m92502(c13059ci2.m92049(), c13059ci2, arrayList).m92537()) {
                        arrayList2.add(list2.get(i4));
                    }
                }
                arrayList.remove(0);
            }
            f97623 = (f97624 + 45) % 128;
            return arrayList2;
        } catch (Exception e3) {
            C13066cp.m92184(c13059ci.m92050(), m92196(new int[]{290708054, -1026545, -2071197468, 1279020260, -555056904, -663865690, 601267451, -1227448524, -497750013, 560146652, -1507223117, -2054491, 1766997862, 1185489344}, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 28).intern(), e3);
            return list2;
        }
    }
}
