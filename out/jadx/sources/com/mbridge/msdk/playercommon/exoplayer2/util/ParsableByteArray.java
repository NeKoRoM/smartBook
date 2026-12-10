package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public ParsableByteArray(int i3) {
        this.data = new byte[i3];
        this.limit = i3;
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i3) {
        this.data = bArr;
        this.limit = i3;
    }

    public final int bytesLeft() {
        return this.limit - this.position;
    }

    public final int capacity() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int limit() {
        return this.limit;
    }

    public final char peekChar() {
        byte[] bArr = this.data;
        int i3 = this.position;
        return (char) ((bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8));
    }

    public final int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    public final void readBytes(ParsableBitArray parsableBitArray, int i3) {
        readBytes(parsableBitArray.data, 0, i3);
        parsableBitArray.setPosition(0);
    }

    public final void readBytes(ByteBuffer byteBuffer, int i3) {
        byteBuffer.put(this.data, this.position, i3);
        this.position += i3;
    }

    public final void readBytes(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.data, this.position, bArr, i3, i4);
        this.position += i4;
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final int readInt() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = (bArr[i3] & 255) << 24;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 16) | i5;
        int i8 = i3 + 3;
        this.position = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 8);
        this.position = i3 + 4;
        return (bArr[i8] & 255) | i9;
    }

    public final int readInt24() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = ((bArr[i3] & 255) << 24) >> 8;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.position = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    public final String readLine() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i3 = this.position;
        while (i3 < this.limit && !Util.isLinebreak(this.data[i3])) {
            i3++;
        }
        int i4 = this.position;
        if (i3 - i4 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.position = i4 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i5 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr2, i5, i3 - i5);
        this.position = i3;
        int i6 = this.limit;
        if (i3 == i6) {
            return strFromUtf8Bytes;
        }
        byte[] bArr3 = this.data;
        if (bArr3[i3] == 13) {
            int i7 = i3 + 1;
            this.position = i7;
            if (i7 == i6) {
                return strFromUtf8Bytes;
            }
        }
        int i8 = this.position;
        if (bArr3[i8] == 10) {
            this.position = i8 + 1;
        }
        return strFromUtf8Bytes;
    }

    public final int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        int i8 = i3 + 3;
        this.position = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 16);
        this.position = i3 + 4;
        return ((bArr[i8] & 255) << 24) | i9;
    }

    public final int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.position = i3 + 3;
        return ((bArr[i6] & 255) << 16) | i7;
    }

    public final long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        int i7 = i3 + 4;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i3 + 5;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 32);
        int i9 = i3 + 6;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 40);
        int i10 = i3 + 7;
        this.position = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 48);
        this.position = i3 + 8;
        return ((((long) bArr[i10]) & 255) << 56) | j9;
    }

    public final short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = bArr[i3] & 255;
        this.position = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    public final long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        this.position = i3 + 4;
        return ((((long) bArr[i6]) & 255) << 24) | j5;
    }

    public final int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.position = i3 + 3;
        return ((bArr[i6] & 255) << 16) | i7;
    }

    public final int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException("Top bit not zero: " + littleEndianInt);
    }

    public final int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = bArr[i3] & 255;
        this.position = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }

    public final long readLong() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        long j3 = (((long) bArr[i3]) & 255) << 56;
        int i5 = i3 + 2;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 48);
        int i6 = i3 + 3;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 40);
        int i7 = i3 + 4;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i3 + 5;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 24);
        int i9 = i3 + 6;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 16);
        int i10 = i3 + 7;
        this.position = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 8);
        this.position = i3 + 8;
        return (((long) bArr[i10]) & 255) | j9;
    }

    public final String readNullTerminatedString() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i3 = this.position;
        while (i3 < this.limit && this.data[i3] != 0) {
            i3++;
        }
        byte[] bArr = this.data;
        int i4 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i4, i3 - i4);
        this.position = i3;
        if (i3 < this.limit) {
            this.position = i3 + 1;
        }
        return strFromUtf8Bytes;
    }

    public final String readNullTerminatedString(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.position;
        int i5 = (i4 + i3) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i4, (i5 >= this.limit || this.data[i5] != 0) ? i3 : i3 - 1);
        this.position += i3;
        return strFromUtf8Bytes;
    }

    public final short readShort() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.position = i3 + 2;
        return (short) ((bArr[i4] & 255) | i5);
    }

    public final String readString(int i3) {
        return readString(i3, Charset.forName(C16907C.UTF8_NAME));
    }

    public final String readString(int i3, Charset charset) {
        String str = new String(this.data, this.position, i3, charset);
        this.position += i3;
        return str;
    }

    public final int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public final int readUnsignedByte() {
        byte[] bArr = this.data;
        int i3 = this.position;
        this.position = i3 + 1;
        return bArr[i3] & 255;
    }

    public final int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.position = i3 + 2;
        int i6 = (bArr[i4] & 255) | i5;
        this.position = i3 + 4;
        return i6;
    }

    public final long readUnsignedInt() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        long j3 = (((long) bArr[i3]) & 255) << 24;
        int i5 = i3 + 2;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i3 + 3;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        this.position = i3 + 4;
        return (((long) bArr[i6]) & 255) | j5;
    }

    public final int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = (bArr[i3] & 255) << 16;
        int i6 = i3 + 2;
        this.position = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.position = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    public final int readUnsignedIntToInt() {
        int i3 = readInt();
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalStateException("Top bit not zero: " + i3);
    }

    public final long readUnsignedLongToLong() {
        long j3 = readLong();
        if (j3 >= 0) {
            return j3;
        }
        throw new IllegalStateException("Top bit not zero: " + j3);
    }

    public final int readUnsignedShort() {
        byte[] bArr = this.data;
        int i3 = this.position;
        int i4 = i3 + 1;
        this.position = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.position = i3 + 2;
        return (bArr[i4] & 255) | i5;
    }

    public final long readUtf8EncodedLong() {
        int i3;
        int i4;
        long j3 = this.data[this.position];
        int i5 = 7;
        while (true) {
            if (i5 >= 0) {
                int i6 = 1 << i5;
                if ((((long) i6) & j3) == 0) {
                    if (i5 < 6) {
                        j3 &= (long) (i6 - 1);
                        i4 = 7 - i5;
                        break;
                    }
                    if (i5 == 7) {
                        i4 = 1;
                        break;
                    }
                } else {
                    i5--;
                }
            }
            i4 = 0;
            break;
        }
        if (i4 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j3);
        }
        for (i3 = 1; i3 < i4; i3++) {
            byte b3 = this.data[this.position + i3];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.position += i4;
        return j3;
    }

    public final void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public final void reset(int i3) {
        reset(capacity() < i3 ? new byte[i3] : this.data, i3);
    }

    public final void reset(byte[] bArr, int i3) {
        this.data = bArr;
        this.limit = i3;
        this.position = 0;
    }

    public final void setLimit(int i3) {
        Assertions.checkArgument(i3 >= 0 && i3 <= this.data.length);
        this.limit = i3;
    }

    public final void setPosition(int i3) {
        Assertions.checkArgument(i3 >= 0 && i3 <= this.limit);
        this.position = i3;
    }

    public final void skipBytes(int i3) {
        setPosition(this.position + i3);
    }
}
