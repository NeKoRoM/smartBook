package com.json.adqualitysdk.sdk.p209i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13023b {
    /* JADX INFO: renamed from: ﾇ */
    public static void m91189(int i3, int i4, boolean z2, int i5, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z2) {
            m91190(iArr);
        }
        int i6 = i3;
        int i7 = i4;
        int i8 = 0;
        while (i8 < i5) {
            int i9 = i6 ^ iArr[i8];
            int i10 = i7 ^ ((iArr2[2][(i9 >>> 8) & 255] ^ (iArr2[0][i9 >>> 24] + iArr2[1][(i9 >>> 16) & 255])) + iArr2[3][i9 & 255]);
            i8++;
            i7 = i9;
            i6 = i10;
        }
        int i11 = i6 ^ iArr[iArr.length - 2];
        int i12 = i7 ^ iArr[iArr.length - 1];
        if (!z2) {
            m91190(iArr);
        }
        iArr3[0] = i12;
        iArr3[1] = i11;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m91190(int[] iArr) {
        for (int i3 = 0; i3 < iArr.length / 2; i3++) {
            int i4 = iArr[i3];
            iArr[i3] = iArr[(iArr.length - i3) - 1];
            iArr[(iArr.length - i3) - 1] = i4;
        }
    }
}
