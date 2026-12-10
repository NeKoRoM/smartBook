package com.json.adqualitysdk.sdk.p209i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.i */
/* JADX INFO: loaded from: classes13.dex */
public final class C13212i {

    /* JADX INFO: renamed from: ﻛ */
    public static int f98520;

    /* JADX INFO: renamed from: ｋ */
    public static int f98521;

    /* JADX INFO: renamed from: ﾇ */
    public static final Object f98522 = new Object();

    /* JADX INFO: renamed from: ｋ */
    public static char[] m92874(long j3, char[] cArr, int i3) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i4 = 0;
        int i5 = 4;
        for (int i6 = 0; i6 < cArr.length; i6++) {
            if ((((j3 >>> i6) & 1) != i3 || i4 >= 4) && i5 < length) {
                cArr2[i5] = cArr[i6];
                i5++;
            } else {
                cArr2[i4] = cArr[i6];
                i4++;
            }
        }
        return cArr2;
    }
}
