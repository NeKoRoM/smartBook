package com.applovin.impl;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: com.applovin.impl.wj */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC5245wj {

    /* JADX INFO: renamed from: com.applovin.impl.wj$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a implements InterfaceC5245wj {

        /* JADX INFO: renamed from: a */
        private final Random f60089a;

        /* JADX INFO: renamed from: b */
        private final int[] f60090b;

        /* JADX INFO: renamed from: c */
        private final int[] f60091c;

        public a(int i3) {
            this(i3, new Random());
        }

        private a(int i3, Random random) {
            this(m53515a(i3, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f60090b = iArr;
            this.f60089a = random;
            this.f60091c = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f60091c[iArr[i3]] = i3;
            }
        }

        /* JADX INFO: renamed from: a */
        private static int[] m53515a(int i3, Random random) {
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                int iNextInt = random.nextInt(i5);
                iArr[i4] = iArr[iNextInt];
                iArr[iNextInt] = i4;
                i4 = i5;
            }
            return iArr;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: a */
        public int mo53507a() {
            return this.f60090b.length;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: a */
        public int mo53508a(int i3) {
            int i4 = this.f60091c[i3] + 1;
            int[] iArr = this.f60090b;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
            return -1;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: a */
        public InterfaceC5245wj mo53509a(int i3, int i4) {
            int i5 = i4 - i3;
            int[] iArr = new int[this.f60090b.length - i5];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr2 = this.f60090b;
                if (i6 >= iArr2.length) {
                    return new a(iArr, new Random(this.f60089a.nextLong()));
                }
                int i8 = iArr2[i6];
                if (i8 < i3 || i8 >= i4) {
                    int i9 = i6 - i7;
                    if (i8 >= i3) {
                        i8 -= i5;
                    }
                    iArr[i9] = i8;
                } else {
                    i7++;
                }
                i6++;
            }
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: b */
        public int mo53510b() {
            int[] iArr = this.f60090b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: b */
        public int mo53511b(int i3) {
            int i4 = this.f60091c[i3] - 1;
            if (i4 >= 0) {
                return this.f60090b[i4];
            }
            return -1;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: b */
        public InterfaceC5245wj mo53512b(int i3, int i4) {
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int i5 = 0;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i6] = this.f60089a.nextInt(this.f60090b.length + 1);
                int i7 = i6 + 1;
                int iNextInt = this.f60089a.nextInt(i7);
                iArr2[i6] = iArr2[iNextInt];
                iArr2[iNextInt] = i6 + i3;
                i6 = i7;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f60090b.length + i4];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f60090b;
                if (i5 >= iArr4.length + i4) {
                    return new a(iArr3, new Random(this.f60089a.nextLong()));
                }
                if (i8 >= i4 || i9 != iArr[i8]) {
                    int i10 = i9 + 1;
                    int i11 = iArr4[i9];
                    iArr3[i5] = i11;
                    if (i11 >= i3) {
                        iArr3[i5] = i11 + i4;
                    }
                    i9 = i10;
                } else {
                    iArr3[i5] = iArr2[i8];
                    i8++;
                }
                i5++;
            }
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: c */
        public int mo53513c() {
            int[] iArr = this.f60090b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.applovin.impl.InterfaceC5245wj
        /* JADX INFO: renamed from: d */
        public InterfaceC5245wj mo53514d() {
            return new a(0, new Random(this.f60089a.nextLong()));
        }
    }

    /* JADX INFO: renamed from: a */
    int mo53507a();

    /* JADX INFO: renamed from: a */
    int mo53508a(int i3);

    /* JADX INFO: renamed from: a */
    InterfaceC5245wj mo53509a(int i3, int i4);

    /* JADX INFO: renamed from: b */
    int mo53510b();

    /* JADX INFO: renamed from: b */
    int mo53511b(int i3);

    /* JADX INFO: renamed from: b */
    InterfaceC5245wj mo53512b(int i3, int i4);

    /* JADX INFO: renamed from: c */
    int mo53513c();

    /* JADX INFO: renamed from: d */
    InterfaceC5245wj mo53514d();
}
