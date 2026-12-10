package com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes13.dex */
final class VorbisBitArray {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public VorbisBitArray(byte[] bArr) {
        this.data = bArr;
        this.byteLimit = bArr.length;
    }

    private void assertValidOffset() {
        int i3;
        int i4 = this.byteOffset;
        Assertions.checkState(i4 >= 0 && (i4 < (i3 = this.byteLimit) || (i4 == i3 && this.bitOffset == 0)));
    }

    public final int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public final int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public final boolean readBit() {
        boolean z2 = (((this.data[this.byteOffset] & 255) >> this.bitOffset) & 1) == 1;
        skipBits(1);
        return z2;
    }

    public final int readBits(int i3) {
        int i4 = this.byteOffset;
        int iMin = Math.min(i3, 8 - this.bitOffset);
        int i5 = i4 + 1;
        int i6 = ((this.data[i4] & 255) >> this.bitOffset) & (255 >> (8 - iMin));
        while (iMin < i3) {
            i6 |= (this.data[i5] & 255) << iMin;
            iMin += 8;
            i5++;
        }
        int i7 = i6 & ((-1) >>> (32 - i3));
        skipBits(i3);
        return i7;
    }

    public final void reset() {
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    public final void setPosition(int i3) {
        int i4 = i3 / 8;
        this.byteOffset = i4;
        this.bitOffset = i3 - (i4 * 8);
        assertValidOffset();
    }

    public final void skipBits(int i3) {
        int i4 = i3 / 8;
        int i5 = this.byteOffset + i4;
        this.byteOffset = i5;
        int i6 = this.bitOffset + (i3 - (i4 * 8));
        this.bitOffset = i6;
        if (i6 > 7) {
            this.byteOffset = i5 + 1;
            this.bitOffset = i6 - 8;
        }
        assertValidOffset();
    }
}
