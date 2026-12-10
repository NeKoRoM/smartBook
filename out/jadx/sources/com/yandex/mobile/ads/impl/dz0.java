package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class dz0 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f151738a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f151739b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    private static final Object f151740c = new Object();

    /* JADX INFO: renamed from: d */
    private static int[] f151741d = new int[10];

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dz0$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21509a {

        /* JADX INFO: renamed from: a */
        public final int f151742a;

        /* JADX INFO: renamed from: b */
        public final boolean f151743b;

        /* JADX INFO: renamed from: c */
        public final int f151744c;

        /* JADX INFO: renamed from: d */
        public final int f151745d;

        /* JADX INFO: renamed from: e */
        public final int[] f151746e;

        /* JADX INFO: renamed from: f */
        public final int f151747f;

        /* JADX INFO: renamed from: g */
        public final float f151748g;

        public C21509a(int i3, boolean z2, int i4, int i5, int[] iArr, int i6, int i7, int i8, float f3) {
            this.f151742a = i3;
            this.f151743b = z2;
            this.f151744c = i4;
            this.f151745d = i5;
            this.f151746e = iArr;
            this.f151747f = i6;
            this.f151748g = f3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dz0$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C21510b {

        /* JADX INFO: renamed from: a */
        public final int f151749a;

        /* JADX INFO: renamed from: b */
        public final boolean f151750b;

        public C21510b(int i3, int i4, boolean z2) {
            this.f151749a = i4;
            this.f151750b = z2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dz0$c */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21511c {

        /* JADX INFO: renamed from: a */
        public final int f151751a;

        /* JADX INFO: renamed from: b */
        public final int f151752b;

        /* JADX INFO: renamed from: c */
        public final int f151753c;

        /* JADX INFO: renamed from: d */
        public final int f151754d;

        /* JADX INFO: renamed from: e */
        public final int f151755e;

        /* JADX INFO: renamed from: f */
        public final int f151756f;

        /* JADX INFO: renamed from: g */
        public final float f151757g;

        /* JADX INFO: renamed from: h */
        public final boolean f151758h;

        /* JADX INFO: renamed from: i */
        public final boolean f151759i;

        /* JADX INFO: renamed from: j */
        public final int f151760j;

        /* JADX INFO: renamed from: k */
        public final int f151761k;

        /* JADX INFO: renamed from: l */
        public final int f151762l;

        /* JADX INFO: renamed from: m */
        public final boolean f151763m;

        public C21511c(int i3, int i4, int i5, int i6, int i7, int i8, float f3, boolean z2, boolean z3, int i9, int i10, int i11, boolean z4) {
            this.f151751a = i3;
            this.f151752b = i4;
            this.f151753c = i5;
            this.f151754d = i6;
            this.f151755e = i7;
            this.f151756f = i8;
            this.f151757g = f3;
            this.f151758h = z2;
            this.f151759i = z3;
            this.f151760j = i9;
            this.f151761k = i10;
            this.f151762l = i11;
            this.f151763m = z4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m135614a(int i3, byte[] bArr) {
        int i4;
        synchronized (f151740c) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3) {
                while (true) {
                    if (i5 >= i3 - 2) {
                        i5 = i3;
                        break;
                    }
                    try {
                        if (bArr[i5] == 0 && bArr[i5 + 1] == 0 && bArr[i5 + 2] == 3) {
                            break;
                        }
                        i5++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i5 < i3) {
                    int[] iArr = f151741d;
                    if (iArr.length <= i6) {
                        f151741d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f151741d[i6] = i5;
                    i5 += 3;
                    i6++;
                }
            }
            i4 = i3 - i6;
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                int i10 = f151741d[i9] - i8;
                System.arraycopy(bArr, i8, bArr, i7, i10);
                int i11 = i7 + i10;
                int i12 = i11 + 1;
                bArr[i11] = 0;
                i7 = i11 + 2;
                bArr[i12] = 0;
                i8 += i10 + 3;
            }
            System.arraycopy(bArr, i8, bArr, i7, i4 - i7);
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m135615a(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5 = i4 - i3;
        if (i5 < 0) {
            throw new IllegalStateException();
        }
        if (i5 == 0) {
            return i4;
        }
        if (zArr[0]) {
            m135617a(zArr);
            return i3 - 3;
        }
        if (i5 > 1 && zArr[1] && bArr[i3] == 1) {
            m135617a(zArr);
            return i3 - 2;
        }
        if (i5 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            m135617a(zArr);
            return i3 - 1;
        }
        int i6 = i4 - 1;
        int i7 = i3 + 2;
        while (i7 < i6) {
            byte b3 = bArr[i7];
            if ((b3 & 254) == 0) {
                int i8 = i7 - 2;
                if (bArr[i8] == 0 && bArr[i7 - 1] == 0 && b3 == 1) {
                    m135617a(zArr);
                    return i8;
                }
                i7 -= 2;
            }
            i7 += 3;
        }
        zArr[0] = i5 <= 2 ? !(i5 != 2 ? !(zArr[1] && bArr[i6] == 1) : !(zArr[2] && bArr[i4 + (-2)] == 0 && bArr[i6] == 1)) : bArr[i4 + (-3)] == 0 && bArr[i4 + (-2)] == 0 && bArr[i6] == 1;
        zArr[1] = i5 <= 1 ? zArr[2] && bArr[i6] == 0 : bArr[i4 + (-2)] == 0 && bArr[i6] == 0;
        zArr[2] = bArr[i6] == 0;
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static C21509a m135616a(byte[] bArr, int i3, int i4) {
        int i5;
        float f3;
        int[] iArrCopyOf;
        da1 da1Var = new da1(bArr, i3 + 2, i4);
        int i6 = 4;
        da1Var.m135305d(4);
        int iM135301b = da1Var.m135301b(3);
        da1Var.m135307f();
        int iM135301b2 = da1Var.m135301b(2);
        boolean zM135303c = da1Var.m135303c();
        int iM135301b3 = da1Var.m135301b(5);
        int i7 = 0;
        for (int i8 = 0; i8 < 32; i8++) {
            if (da1Var.m135303c()) {
                i7 |= 1 << i8;
            }
        }
        int i9 = 6;
        int[] iArr = new int[6];
        for (int i10 = 0; i10 < 6; i10++) {
            iArr[i10] = da1Var.m135301b(8);
        }
        int iM135301b4 = da1Var.m135301b(8);
        int i11 = 0;
        for (int i12 = 0; i12 < iM135301b; i12++) {
            if (da1Var.m135303c()) {
                i11 += 89;
            }
            if (da1Var.m135303c()) {
                i11 += 8;
            }
        }
        da1Var.m135305d(i11);
        if (iM135301b > 0) {
            da1Var.m135305d((8 - iM135301b) * 2);
        }
        da1Var.m135306e();
        int iM135306e = da1Var.m135306e();
        if (iM135306e == 3) {
            da1Var.m135307f();
        }
        int iM135306e2 = da1Var.m135306e();
        int iM135306e3 = da1Var.m135306e();
        if (da1Var.m135303c()) {
            int iM135306e4 = da1Var.m135306e();
            int iM135306e5 = da1Var.m135306e();
            int iM135306e6 = da1Var.m135306e();
            int iM135306e7 = da1Var.m135306e();
            iM135306e2 -= (iM135306e4 + iM135306e5) * ((iM135306e == 1 || iM135306e == 2) ? 2 : 1);
            iM135306e3 -= (iM135306e6 + iM135306e7) * (iM135306e == 1 ? 2 : 1);
        }
        int i13 = iM135306e3;
        int i14 = iM135306e2;
        da1Var.m135306e();
        da1Var.m135306e();
        int iM135306e8 = da1Var.m135306e();
        for (int i15 = da1Var.m135303c() ? 0 : iM135301b; i15 <= iM135301b; i15++) {
            da1Var.m135306e();
            da1Var.m135306e();
            da1Var.m135306e();
        }
        da1Var.m135306e();
        da1Var.m135306e();
        da1Var.m135306e();
        da1Var.m135306e();
        da1Var.m135306e();
        da1Var.m135306e();
        if (da1Var.m135303c() && da1Var.m135303c()) {
            int i16 = 0;
            while (i16 < i6) {
                int i17 = 0;
                while (i17 < i9) {
                    if (da1Var.m135303c()) {
                        int iMin = Math.min(64, 1 << ((i16 << 1) + 4));
                        if (i16 > 1) {
                            da1Var.m135304d();
                        }
                        for (int i18 = 0; i18 < iMin; i18++) {
                            da1Var.m135304d();
                        }
                    } else {
                        da1Var.m135306e();
                    }
                    i17 += i16 == 3 ? 3 : 1;
                    i9 = 6;
                }
                i16++;
                i6 = 4;
                i9 = 6;
            }
        }
        da1Var.m135305d(2);
        if (da1Var.m135303c()) {
            da1Var.m135305d(8);
            da1Var.m135306e();
            da1Var.m135306e();
            da1Var.m135307f();
        }
        int iM135306e9 = da1Var.m135306e();
        int[] iArr2 = new int[0];
        int[] iArr3 = new int[0];
        int i19 = -1;
        int i20 = 0;
        int iM135306e10 = -1;
        while (i20 < iM135306e9) {
            if (i20 == 0 || !da1Var.m135303c()) {
                int iM135306e11 = da1Var.m135306e();
                iM135306e10 = da1Var.m135306e();
                iArr2 = new int[iM135306e11];
                for (int i21 = 0; i21 < iM135306e11; i21++) {
                    iArr2[i21] = da1Var.m135306e() + 1;
                    da1Var.m135307f();
                }
                int[] iArr4 = new int[iM135306e10];
                for (int i22 = 0; i22 < iM135306e10; i22++) {
                    iArr4[i22] = da1Var.m135306e() + 1;
                    da1Var.m135307f();
                }
                i19 = iM135306e11;
                iArrCopyOf = iArr4;
            } else {
                int i23 = i19 + iM135306e10;
                int iM135306e12 = (1 - ((da1Var.m135303c() ? 1 : 0) * 2)) * (da1Var.m135306e() + 1);
                int i24 = i23 + 1;
                boolean[] zArr = new boolean[i24];
                for (int i25 = 0; i25 <= i23; i25++) {
                    if (da1Var.m135303c()) {
                        zArr[i25] = true;
                    } else {
                        zArr[i25] = da1Var.m135303c();
                    }
                }
                int[] iArr5 = new int[i24];
                int[] iArr6 = new int[i24];
                int i26 = 0;
                for (int i27 = iM135306e10 - 1; i27 >= 0; i27--) {
                    int i28 = iArr3[i27] + iM135306e12;
                    if (i28 < 0 && zArr[i19 + i27]) {
                        iArr5[i26] = i28;
                        i26++;
                    }
                }
                if (iM135306e12 < 0 && zArr[i23]) {
                    iArr5[i26] = iM135306e12;
                    i26++;
                }
                int i29 = i26;
                for (int i30 = 0; i30 < i19; i30++) {
                    int i31 = iArr2[i30] + iM135306e12;
                    if (i31 < 0 && zArr[i30]) {
                        iArr5[i29] = i31;
                        i29++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i29);
                int i32 = 0;
                for (int i33 = i19 - 1; i33 >= 0; i33--) {
                    int i34 = iArr2[i33] + iM135306e12;
                    if (i34 > 0 && zArr[i33]) {
                        iArr6[i32] = i34;
                        i32++;
                    }
                }
                if (iM135306e12 > 0 && zArr[i23]) {
                    iArr6[i32] = iM135306e12;
                    i32++;
                }
                int i35 = i32;
                for (int i36 = 0; i36 < iM135306e10; i36++) {
                    int i37 = iArr3[i36] + iM135306e12;
                    if (i37 > 0 && zArr[i19 + i36]) {
                        iArr6[i35] = i37;
                        i35++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i35);
                iM135306e10 = i35;
                iArr2 = iArrCopyOf2;
                i19 = i29;
            }
            i20++;
            iArr3 = iArrCopyOf;
            iM135306e9 = iM135306e9;
            iM135301b4 = iM135301b4;
            iArr = iArr;
            i7 = i7;
            iM135301b3 = iM135301b3;
        }
        int i38 = iM135301b3;
        int i39 = i7;
        int[] iArr7 = iArr;
        int i40 = iM135301b4;
        if (da1Var.m135303c()) {
            for (int i41 = 0; i41 < da1Var.m135306e(); i41++) {
                da1Var.m135305d(iM135306e8 + 5);
            }
        }
        da1Var.m135305d(2);
        float f4 = 1.0f;
        if (da1Var.m135303c()) {
            if (da1Var.m135303c()) {
                int iM135301b5 = da1Var.m135301b(8);
                if (iM135301b5 == 255) {
                    int iM135301b6 = da1Var.m135301b(16);
                    int iM135301b7 = da1Var.m135301b(16);
                    if (iM135301b6 != 0 && iM135301b7 != 0) {
                        f4 = iM135301b6 / iM135301b7;
                    }
                } else {
                    float[] fArr = f151739b;
                    if (iM135301b5 < 17) {
                        f4 = fArr[iM135301b5];
                    } else {
                        hn0.m137068a("Unexpected aspect_ratio_idc value: ", iM135301b5, "NalUnitUtil");
                    }
                }
            }
            if (da1Var.m135303c()) {
                da1Var.m135307f();
            }
            if (da1Var.m135303c()) {
                da1Var.m135305d(4);
                if (da1Var.m135303c()) {
                    da1Var.m135305d(24);
                }
            }
            if (da1Var.m135303c()) {
                da1Var.m135306e();
                da1Var.m135306e();
            }
            da1Var.m135307f();
            if (da1Var.m135303c()) {
                i13 *= 2;
            }
            f3 = f4;
            i5 = i13;
        } else {
            i5 = i13;
            f3 = 1.0f;
        }
        return new C21509a(iM135301b2, zM135303c, i38, i39, iArr7, i40, i14, i5, f3);
    }

    /* JADX INFO: renamed from: a */
    public static void m135617a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124  */
    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX INFO: renamed from: b */
    public static C21511c m135618b(byte[] bArr, int i3, int i4) {
        int iM135306e;
        boolean zM135303c;
        int iM135306e2;
        boolean z2;
        boolean zM135303c2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        da1 da1Var = new da1(bArr, i3 + 1, i4);
        int iM135301b = da1Var.m135301b(8);
        int iM135301b2 = da1Var.m135301b(8);
        int iM135301b3 = da1Var.m135301b(8);
        int iM135306e3 = da1Var.m135306e();
        if (iM135301b == 100 || iM135301b == 110 || iM135301b == 122 || iM135301b == 244 || iM135301b == 44 || iM135301b == 83 || iM135301b == 86 || iM135301b == 118 || iM135301b == 128 || iM135301b == 138) {
            iM135306e = da1Var.m135306e();
            zM135303c = iM135306e == 3 ? da1Var.m135303c() : false;
            da1Var.m135306e();
            da1Var.m135306e();
            da1Var.m135307f();
            if (da1Var.m135303c()) {
                int i10 = iM135306e != 3 ? 8 : 12;
                int i11 = 0;
                while (i11 < i10) {
                    if (da1Var.m135303c()) {
                        int i12 = i11 < 6 ? 16 : 64;
                        int iM135304d = 8;
                        int i13 = 8;
                        for (int i14 = 0; i14 < i12; i14++) {
                            if (iM135304d != 0) {
                                iM135304d = ((da1Var.m135304d() + i13) + 256) % 256;
                            }
                            if (iM135304d != 0) {
                                i13 = iM135304d;
                            }
                        }
                    }
                    i11++;
                }
            }
        } else {
            iM135306e = 1;
            zM135303c = false;
        }
        int iM135306e4 = da1Var.m135306e() + 4;
        int iM135306e5 = da1Var.m135306e();
        if (iM135306e5 != 0) {
            if (iM135306e5 == 1) {
                boolean zM135303c3 = da1Var.m135303c();
                da1Var.m135304d();
                da1Var.m135304d();
                long jM135306e = da1Var.m135306e();
                for (int i15 = 0; i15 < jM135306e; i15++) {
                    da1Var.m135306e();
                }
                z2 = zM135303c3;
                iM135306e2 = 0;
            } else {
                iM135306e2 = 0;
            }
            da1Var.m135306e();
            da1Var.m135307f();
            int iM135306e6 = da1Var.m135306e() + 1;
            int iM135306e7 = da1Var.m135306e() + 1;
            zM135303c2 = da1Var.m135303c();
            i5 = 2 - (zM135303c2 ? 1 : 0);
            int i16 = iM135306e7 * i5;
            if (!zM135303c2) {
                da1Var.m135307f();
            }
            da1Var.m135307f();
            i6 = iM135306e6 * 16;
            i7 = i16 * 16;
            if (da1Var.m135303c()) {
                int iM135306e8 = da1Var.m135306e();
                int iM135306e9 = da1Var.m135306e();
                int iM135306e10 = da1Var.m135306e();
                int iM135306e11 = da1Var.m135306e();
                if (iM135306e == 0) {
                    i9 = 1;
                } else {
                    if (iM135306e == 3) {
                        i8 = 1;
                    } else {
                        i8 = 2;
                    }
                    i5 *= iM135306e == 1 ? 2 : 1;
                    i9 = i8;
                }
                i6 -= (iM135306e8 + iM135306e9) * i9;
                i7 -= (iM135306e10 + iM135306e11) * i5;
            }
            int i17 = i7;
            if (da1Var.m135303c() || !da1Var.m135303c()) {
                f3 = 1.0f;
            } else {
                int iM135301b4 = da1Var.m135301b(8);
                if (iM135301b4 == 255) {
                    int iM135301b5 = da1Var.m135301b(16);
                    int iM135301b6 = da1Var.m135301b(16);
                    if (iM135301b5 == 0 || iM135301b6 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = iM135301b5 / iM135301b6;
                    }
                } else {
                    float[] fArr = f151739b;
                    if (iM135301b4 < 17) {
                        f3 = fArr[iM135301b4];
                    } else {
                        hn0.m137068a("Unexpected aspect_ratio_idc value: ", iM135301b4, "NalUnitUtil");
                        f3 = 1.0f;
                    }
                }
            }
            return new C21511c(iM135301b, iM135301b2, iM135301b3, iM135306e3, i6, i17, f3, zM135303c, zM135303c2, iM135306e4, iM135306e5, iM135306e2, z2);
        }
        iM135306e2 = da1Var.m135306e() + 4;
        z2 = false;
        da1Var.m135306e();
        da1Var.m135307f();
        int iM135306e12 = da1Var.m135306e() + 1;
        int iM135306e13 = da1Var.m135306e() + 1;
        zM135303c2 = da1Var.m135303c();
        i5 = 2 - (zM135303c2 ? 1 : 0);
        int i18 = iM135306e13 * i5;
        if (!zM135303c2) {
            da1Var.m135307f();
        }
        da1Var.m135307f();
        i6 = iM135306e12 * 16;
        i7 = i18 * 16;
        if (da1Var.m135303c()) {
            int iM135306e14 = da1Var.m135306e();
            int iM135306e15 = da1Var.m135306e();
            int iM135306e16 = da1Var.m135306e();
            int iM135306e17 = da1Var.m135306e();
            if (iM135306e == 0) {
                i9 = 1;
            } else {
                if (iM135306e == 3) {
                    i8 = 1;
                } else {
                    i8 = 2;
                }
                i5 *= iM135306e == 1 ? 2 : 1;
                i9 = i8;
            }
            i6 -= (iM135306e14 + iM135306e15) * i9;
            i7 -= (iM135306e16 + iM135306e17) * i5;
        }
        int i19 = i7;
        if (da1Var.m135303c()) {
            f3 = 1.0f;
        } else {
            f3 = 1.0f;
        }
        return new C21511c(iM135301b, iM135301b2, iM135301b3, iM135306e3, i6, i19, f3, zM135303c, zM135303c2, iM135306e4, iM135306e5, iM135306e2, z2);
    }
}
