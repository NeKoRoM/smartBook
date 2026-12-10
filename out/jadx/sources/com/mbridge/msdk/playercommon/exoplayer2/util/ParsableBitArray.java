package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes9.dex */
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i3) {
        this.data = bArr;
        this.byteLimit = i3;
    }

    private void assertValidOffset() {
        int i3;
        int i4 = this.byteOffset;
        Assertions.checkState(i4 >= 0 && (i4 < (i3 = this.byteLimit) || (i4 == i3 && this.bitOffset == 0)));
    }

    public final int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public final void byteAlign() {
        if (this.bitOffset == 0) {
            return;
        }
        this.bitOffset = 0;
        this.byteOffset++;
        assertValidOffset();
    }

    public final int getBytePosition() {
        Assertions.checkState(this.bitOffset == 0);
        return this.byteOffset;
    }

    public final int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public final void putInt(int i3, int i4) {
        if (i4 < 32) {
            i3 &= (1 << i4) - 1;
        }
        int iMin = Math.min(8 - this.bitOffset, i4);
        int i5 = this.bitOffset;
        int i6 = (8 - i5) - iMin;
        byte[] bArr = this.data;
        int i7 = this.byteOffset;
        byte b3 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr[i7]);
        bArr[i7] = b3;
        int i8 = i4 - iMin;
        bArr[i7] = (byte) (b3 | ((i3 >>> i8) << i6));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.data[i9] = (byte) (i3 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.data;
        byte b4 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b4;
        bArr2[i9] = (byte) (((i3 & ((1 << i8) - 1)) << i10) | b4);
        skipBits(i4);
        assertValidOffset();
    }

    public final boolean readBit() {
        boolean z2 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z2;
    }

    public final int readBits(int i3) {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        this.bitOffset += i3;
        int i5 = 0;
        while (true) {
            i4 = this.bitOffset;
            if (i4 <= 8) {
                break;
            }
            int i6 = i4 - 8;
            this.bitOffset = i6;
            byte[] bArr = this.data;
            int i7 = this.byteOffset;
            this.byteOffset = i7 + 1;
            i5 |= (bArr[i7] & 255) << i6;
        }
        byte[] bArr2 = this.data;
        int i8 = this.byteOffset;
        int i9 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i8] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i8 + 1;
        }
        assertValidOffset();
        return i9;
    }

    public final void readBits(byte[] bArr, int i3, int i4) {
        int i5 = (i4 >> 3) + i3;
        while (i3 < i5) {
            byte[] bArr2 = this.data;
            int i6 = this.byteOffset;
            int i7 = i6 + 1;
            this.byteOffset = i7;
            byte b3 = bArr2[i6];
            int i8 = this.bitOffset;
            byte b4 = (byte) (b3 << i8);
            bArr[i3] = b4;
            bArr[i3] = (byte) (((255 & bArr2[i7]) >> (8 - i8)) | b4);
            i3++;
        }
        int i9 = i4 & 7;
        if (i9 == 0) {
            return;
        }
        byte b5 = (byte) (bArr[i5] & (255 >> i9));
        bArr[i5] = b5;
        int i10 = this.bitOffset;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.data;
            int i11 = this.byteOffset;
            this.byteOffset = i11 + 1;
            bArr[i5] = (byte) (b5 | ((bArr3[i11] & 255) << i10));
            this.bitOffset = i10 - 8;
        }
        int i12 = this.bitOffset + i9;
        this.bitOffset = i12;
        byte[] bArr4 = this.data;
        int i13 = this.byteOffset;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | bArr[i5]);
        if (i12 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i13 + 1;
        }
        assertValidOffset();
    }

    public final void readBytes(byte[] bArr, int i3, int i4) {
        Assertions.checkState(this.bitOffset == 0);
        System.arraycopy(this.data, this.byteOffset, bArr, i3, i4);
        this.byteOffset += i4;
        assertValidOffset();
    }

    public final void reset(ParsableByteArray parsableByteArray) {
        reset(parsableByteArray.data, parsableByteArray.limit());
        setPosition(parsableByteArray.getPosition() * 8);
    }

    public final void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public final void reset(byte[] bArr, int i3) {
        this.data = bArr;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = i3;
    }

    public final void setPosition(int i3) {
        int i4 = i3 / 8;
        this.byteOffset = i4;
        this.bitOffset = i3 - (i4 * 8);
        assertValidOffset();
    }

    public final void skipBit() {
        int i3 = this.bitOffset + 1;
        this.bitOffset = i3;
        if (i3 == 8) {
            this.bitOffset = 0;
            this.byteOffset++;
        }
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

    public final void skipBytes(int i3) {
        Assertions.checkState(this.bitOffset == 0);
        this.byteOffset += i3;
        assertValidOffset();
    }
}
