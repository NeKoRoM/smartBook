package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public interface ShuffleOrder {

    /* JADX INFO: loaded from: classes14.dex */
    public static class DefaultShuffleOrder implements ShuffleOrder {

        /* JADX INFO: renamed from: a */
        private final Random f42820a;

        /* JADX INFO: renamed from: b */
        private final int[] f42821b;

        /* JADX INFO: renamed from: c */
        private final int[] f42822c;

        public DefaultShuffleOrder(int i3) {
            this(i3, new Random());
        }

        private DefaultShuffleOrder(int i3, Random random) {
            this(m36186b(i3, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.f42821b = iArr;
            this.f42820a = random;
            this.f42822c = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f42822c[iArr[i3]] = i3;
            }
        }

        /* JADX INFO: renamed from: b */
        private static int[] m36186b(int i3, Random random) {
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

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        /* JADX INFO: renamed from: a */
        public ShuffleOrder mo36185a(int i3, int i4) {
            int i5 = i4 - i3;
            int[] iArr = new int[this.f42821b.length - i5];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr2 = this.f42821b;
                if (i6 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.f42820a.nextLong()));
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

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.f42820a.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i3, int i4) {
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int i5 = 0;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i6] = this.f42820a.nextInt(this.f42821b.length + 1);
                int i7 = i6 + 1;
                int iNextInt = this.f42820a.nextInt(i7);
                iArr2[i6] = iArr2[iNextInt];
                iArr2[iNextInt] = i6 + i3;
                i6 = i7;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f42821b.length + i4];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f42821b;
                if (i5 >= iArr4.length + i4) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.f42820a.nextLong()));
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

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.f42821b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.f42821b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.f42821b.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int i3) {
            int i4 = this.f42822c[i3] + 1;
            int[] iArr = this.f42821b;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int i3) {
            int i4 = this.f42822c[i3] - 1;
            if (i4 >= 0) {
                return this.f42821b[i4];
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class UnshuffledShuffleOrder implements ShuffleOrder {

        /* JADX INFO: renamed from: a */
        private final int f42823a;

        public UnshuffledShuffleOrder(int i3) {
            this.f42823a = i3;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        /* JADX INFO: renamed from: a */
        public ShuffleOrder mo36185a(int i3, int i4) {
            return new UnshuffledShuffleOrder((this.f42823a - i4) + i3);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i3, int i4) {
            return new UnshuffledShuffleOrder(this.f42823a + i4);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            return this.f42823a > 0 ? 0 : -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int i3 = this.f42823a;
            if (i3 > 0) {
                return i3 - 1;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.f42823a;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int i3) {
            int i4 = i3 + 1;
            if (i4 < this.f42823a) {
                return i4;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int i3) {
            int i4 = i3 - 1;
            if (i4 >= 0) {
                return i4;
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    ShuffleOrder mo36185a(int i3, int i4);

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i3, int i4);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i3);

    int getPreviousIndex(int i3);
}
