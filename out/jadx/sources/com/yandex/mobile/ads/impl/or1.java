package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public interface or1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.or1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C22207a implements or1 {

        /* JADX INFO: renamed from: a */
        private final Random f156445a;

        /* JADX INFO: renamed from: b */
        private final int[] f156446b;

        /* JADX INFO: renamed from: c */
        private final int[] f156447c;

        public C22207a() {
            this(new Random());
        }

        private C22207a(Random random) {
            this(m139532a(random), random);
        }

        private C22207a(int[] iArr, Random random) {
            this.f156446b = iArr;
            this.f156445a = random;
            this.f156447c = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f156447c[iArr[i3]] = i3;
            }
        }

        /* JADX INFO: renamed from: a */
        private static int[] m139532a(Random random) {
            return new int[0];
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: a */
        public final int mo139524a() {
            int[] iArr = this.f156446b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: a */
        public final int mo139525a(int i3) {
            int i4 = this.f156447c[i3] + 1;
            int[] iArr = this.f156446b;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: b */
        public final int mo139526b() {
            return this.f156446b.length;
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: b */
        public final C22207a mo139527b(int i3) {
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int i4 = 0;
            int i5 = 0;
            while (i5 < i3) {
                iArr[i5] = this.f156445a.nextInt(this.f156446b.length + 1);
                int i6 = i5 + 1;
                int iNextInt = this.f156445a.nextInt(i6);
                iArr2[i5] = iArr2[iNextInt];
                iArr2[iNextInt] = i5;
                i5 = i6;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f156446b.length + i3];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f156446b;
                if (i4 >= iArr4.length + i3) {
                    return new C22207a(iArr3, new Random(this.f156445a.nextLong()));
                }
                if (i7 >= i3 || i8 != iArr[i7]) {
                    int i9 = i8 + 1;
                    int i10 = iArr4[i8];
                    iArr3[i4] = i10;
                    if (i10 >= 0) {
                        iArr3[i4] = i10 + i3;
                    }
                    i8 = i9;
                } else {
                    iArr3[i4] = iArr2[i7];
                    i7++;
                }
                i4++;
            }
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: c */
        public final int mo139528c() {
            int[] iArr = this.f156446b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: c */
        public final C22207a mo139529c(int i3) {
            int[] iArr = new int[this.f156446b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f156446b;
                if (i4 >= iArr2.length) {
                    return new C22207a(iArr, new Random(this.f156445a.nextLong()));
                }
                int i6 = iArr2[i4];
                if (i6 < 0 || i6 >= i3) {
                    int i7 = i4 - i5;
                    if (i6 >= 0) {
                        i6 -= i3;
                    }
                    iArr[i7] = i6;
                } else {
                    i5++;
                }
                i4++;
            }
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: d */
        public final int mo139530d(int i3) {
            int i4 = this.f156447c[i3] - 1;
            if (i4 >= 0) {
                return this.f156446b[i4];
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.or1
        /* JADX INFO: renamed from: d */
        public final C22207a mo139531d() {
            return new C22207a(new int[0], new Random(this.f156445a.nextLong()));
        }
    }

    /* JADX INFO: renamed from: a */
    int mo139524a();

    /* JADX INFO: renamed from: a */
    int mo139525a(int i3);

    /* JADX INFO: renamed from: b */
    int mo139526b();

    /* JADX INFO: renamed from: b */
    C22207a mo139527b(int i3);

    /* JADX INFO: renamed from: c */
    int mo139528c();

    /* JADX INFO: renamed from: c */
    C22207a mo139529c(int i3);

    /* JADX INFO: renamed from: d */
    int mo139530d(int i3);

    /* JADX INFO: renamed from: d */
    C22207a mo139531d();
}
