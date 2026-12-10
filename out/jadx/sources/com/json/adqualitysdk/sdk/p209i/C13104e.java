package com.json.adqualitysdk.sdk.p209i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C13104e {

    /* JADX INFO: renamed from: ﻛ */
    public static int f98022;

    /* JADX INFO: renamed from: ｋ */
    public static int f98023;

    /* JADX INFO: renamed from: ﾇ */
    public static final Object f98024 = new Object();

    /* JADX INFO: renamed from: ﾒ */
    public static int f98025;

    /* JADX INFO: renamed from: ﻐ */
    public static int m92553(int i3) {
        int[][] iArr = C13050c.f97357.f97360;
        return ((iArr[0][i3 >>> 24] + iArr[1][(i3 >>> 16) & 255]) ^ iArr[2][(i3 >>> 8) & 255]) + iArr[3][i3 & 255];
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m92554(int[] iArr) {
        for (int i3 = 0; i3 < iArr.length / 2; i3++) {
            int i4 = iArr[i3];
            iArr[i3] = iArr[(iArr.length - i3) - 1];
            iArr[(iArr.length - i3) - 1] = i4;
        }
    }
}
