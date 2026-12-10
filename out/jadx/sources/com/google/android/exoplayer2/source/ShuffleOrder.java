package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public interface ShuffleOrder {

    /* JADX INFO: loaded from: classes3.dex */
    public static class DefaultShuffleOrder implements ShuffleOrder {

        /* JADX INFO: renamed from: a */
        private final Random f77225a;

        /* JADX INFO: renamed from: b */
        private final int[] f77226b;

        /* JADX INFO: renamed from: c */
        private final int[] f77227c;

        private DefaultShuffleOrder(int i3, Random random) {
            this(m70998b(i3, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.f77226b = iArr;
            this.f77225a = random;
            this.f77227c = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f77227c[iArr[i3]] = i3;
            }
        }

        /* JADX INFO: renamed from: b */
        private static int[] m70998b(int i3, Random random) {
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

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* JADX INFO: renamed from: a */
        public ShuffleOrder mo70997a(int i3, int i4) {
            int i5 = i4 - i3;
            int[] iArr = new int[this.f77226b.length - i5];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr2 = this.f77226b;
                if (i6 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.f77225a.nextLong()));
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

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.f77225a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i3, int i4) {
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int i5 = 0;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i6] = this.f77225a.nextInt(this.f77226b.length + 1);
                int i7 = i6 + 1;
                int iNextInt = this.f77225a.nextInt(i7);
                iArr2[i6] = iArr2[iNextInt];
                iArr2[iNextInt] = i6 + i3;
                i6 = i7;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f77226b.length + i4];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f77226b;
                if (i5 >= iArr4.length + i4) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.f77225a.nextLong()));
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

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.f77226b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.f77226b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.f77226b.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i3) {
            int i4 = this.f77227c[i3] + 1;
            int[] iArr = this.f77226b;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i3) {
            int i4 = this.f77227c[i3] - 1;
            if (i4 >= 0) {
                return this.f77226b[i4];
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class UnshuffledShuffleOrder implements ShuffleOrder {

        /* JADX INFO: renamed from: a */
        private final int f77228a;

        public UnshuffledShuffleOrder(int i3) {
            this.f77228a = i3;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* JADX INFO: renamed from: a */
        public ShuffleOrder mo70997a(int i3, int i4) {
            return new UnshuffledShuffleOrder((this.f77228a - i4) + i3);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i3, int i4) {
            return new UnshuffledShuffleOrder(this.f77228a + i4);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            return this.f77228a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int i3 = this.f77228a;
            if (i3 > 0) {
                return i3 - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.f77228a;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i3) {
            int i4 = i3 + 1;
            if (i4 < this.f77228a) {
                return i4;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i3) {
            int i4 = i3 - 1;
            if (i4 >= 0) {
                return i4;
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    ShuffleOrder mo70997a(int i3, int i4);

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i3, int i4);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i3);

    int getPreviousIndex(int i3);
}
