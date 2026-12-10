package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes4.dex */
public final class ParsableNalUnitBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    private byte[] data;

    public ParsableNalUnitBitArray(byte[] bArr, int i3, int i4) {
        reset(bArr, i3, i4);
    }

    private void assertValidOffset() {
        int i3;
        int i4 = this.byteOffset;
        Assertions.checkState(i4 >= 0 && (i4 < (i3 = this.byteLimit) || (i4 == i3 && this.bitOffset == 0)));
    }

    private int readExpGolombCodeNum() {
        int i3 = 0;
        while (!readBit()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? readBits(i3) : 0);
    }

    private boolean shouldSkipByte(int i3) {
        if (2 <= i3 && i3 < this.byteLimit) {
            byte[] bArr = this.data;
            if (bArr[i3] == 3 && bArr[i3 - 2] == 0 && bArr[i3 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean canReadBits(int i3) {
        int i4 = this.byteOffset;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.bitOffset + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            i4++;
            if (i4 > i6 || i6 >= this.byteLimit) {
                break;
            }
            if (shouldSkipByte(i4)) {
                i6++;
                i4 += 2;
            }
        }
        int i8 = this.byteLimit;
        if (i6 >= i8) {
            return i6 == i8 && i7 == 0;
        }
        return true;
    }

    public final boolean canReadExpGolombCodedNum() {
        int i3 = this.byteOffset;
        int i4 = this.bitOffset;
        int i5 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i5++;
        }
        boolean z2 = this.byteOffset == this.byteLimit;
        this.byteOffset = i3;
        this.bitOffset = i4;
        return !z2 && canReadBits((i5 * 2) + 1);
    }

    public final boolean readBit() {
        boolean z2 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z2;
    }

    public final int readBits(int i3) {
        int i4;
        this.bitOffset += i3;
        int i5 = 0;
        while (true) {
            i4 = this.bitOffset;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.bitOffset = i7;
            byte[] bArr = this.data;
            int i8 = this.byteOffset;
            i5 |= (bArr[i8] & 255) << i7;
            if (!shouldSkipByte(i8 + 1)) {
                i6 = 1;
            }
            this.byteOffset = i8 + i6;
        }
        byte[] bArr2 = this.data;
        int i9 = this.byteOffset;
        int i10 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i9 + (shouldSkipByte(i9 + 1) ? 2 : 1);
        }
        assertValidOffset();
        return i10;
    }

    public final int readSignedExpGolombCodedInt() {
        int expGolombCodeNum = readExpGolombCodeNum();
        return (expGolombCodeNum % 2 == 0 ? -1 : 1) * ((expGolombCodeNum + 1) / 2);
    }

    public final int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public final void reset(byte[] bArr, int i3, int i4) {
        this.data = bArr;
        this.byteOffset = i3;
        this.byteLimit = i4;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public final void skipBit() {
        int i3 = this.bitOffset + 1;
        this.bitOffset = i3;
        if (i3 == 8) {
            this.bitOffset = 0;
            int i4 = this.byteOffset;
            this.byteOffset = i4 + (shouldSkipByte(i4 + 1) ? 2 : 1);
        }
        assertValidOffset();
    }

    public final void skipBits(int i3) {
        int i4 = this.byteOffset;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.byteOffset = i6;
        int i7 = this.bitOffset + (i3 - (i5 * 8));
        this.bitOffset = i7;
        if (i7 > 7) {
            this.byteOffset = i6 + 1;
            this.bitOffset = i7 - 8;
        }
        while (true) {
            i4++;
            if (i4 > this.byteOffset) {
                assertValidOffset();
                return;
            } else if (shouldSkipByte(i4)) {
                this.byteOffset++;
                i4 += 2;
            }
        }
    }
}
