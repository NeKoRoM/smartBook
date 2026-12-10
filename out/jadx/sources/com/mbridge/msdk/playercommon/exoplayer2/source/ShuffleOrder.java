package com.mbridge.msdk.playercommon.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
public interface ShuffleOrder {

    /* JADX INFO: loaded from: classes14.dex */
    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int i3) {
            this(i3, new Random());
        }

        public DefaultShuffleOrder(int i3, long j3) {
            this(i3, new Random(j3));
        }

        private DefaultShuffleOrder(int i3, Random random) {
            this(createShuffledList(i3, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.shuffled = iArr;
            this.random = random;
            this.indexInShuffled = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.indexInShuffled[iArr[i3]] = i3;
            }
        }

        private static int[] createShuffledList(int i3, Random random) {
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

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i3, int i4) {
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int i5 = 0;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i6] = this.random.nextInt(this.shuffled.length + 1);
                int i7 = i6 + 1;
                int iNextInt = this.random.nextInt(i7);
                iArr2[i6] = iArr2[iNextInt];
                iArr2[iNextInt] = i6 + i3;
                i6 = i7;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.shuffled.length + i4];
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.shuffled;
                if (i5 >= iArr4.length + i4) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.random.nextLong()));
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

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i3) {
            int[] iArr = new int[this.shuffled.length - 1];
            int i4 = 0;
            boolean z2 = false;
            while (true) {
                int[] iArr2 = this.shuffled;
                if (i4 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.random.nextLong()));
                }
                int i5 = iArr2[i4];
                if (i5 == i3) {
                    z2 = true;
                } else {
                    int i6 = z2 ? i4 - 1 : i4;
                    if (i5 > i3) {
                        i5--;
                    }
                    iArr[i6] = i5;
                }
                i4++;
            }
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int i3) {
            int i4 = this.indexInShuffled[i3] + 1;
            int[] iArr = this.shuffled;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int i3) {
            int i4 = this.indexInShuffled[i3] - 1;
            if (i4 >= 0) {
                return this.shuffled[i4];
            }
            return -1;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int i3) {
            this.length = i3;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final ShuffleOrder cloneAndInsert(int i3, int i4) {
            return new UnshuffledShuffleOrder(this.length + i4);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final ShuffleOrder cloneAndRemove(int i3) {
            return new UnshuffledShuffleOrder(this.length - 1);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final int getFirstIndex() {
            return this.length > 0 ? 0 : -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final int getLastIndex() {
            int i3 = this.length;
            if (i3 > 0) {
                return i3 - 1;
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final int getLength() {
            return this.length;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final int getNextIndex(int i3) {
            int i4 = i3 + 1;
            if (i4 < this.length) {
                return i4;
            }
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ShuffleOrder
        public final int getPreviousIndex(int i3) {
            int i4 = i3 - 1;
            if (i4 >= 0) {
                return i4;
            }
            return -1;
        }
    }

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i3, int i4);

    ShuffleOrder cloneAndRemove(int i3);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i3);

    int getPreviousIndex(int i3);
}
