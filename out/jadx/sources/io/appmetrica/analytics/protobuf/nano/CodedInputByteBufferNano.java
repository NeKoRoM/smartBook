package io.appmetrica.analytics.protobuf.nano;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class CodedInputByteBufferNano {
    private static final int DEFAULT_RECURSION_LIMIT = 64;
    private static final int DEFAULT_SIZE_LIMIT = 67108864;
    private final byte[] buffer;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int bufferStart;
    private int lastTag;
    private int recursionDepth;
    private int currentLimit = Integer.MAX_VALUE;
    private int recursionLimit = 64;
    private int sizeLimit = DEFAULT_SIZE_LIMIT;

    private CodedInputByteBufferNano(byte[] bArr, int i3, int i4) {
        this.buffer = bArr;
        this.bufferStart = i3;
        this.bufferSize = i4 + i3;
        this.bufferPos = i3;
    }

    public static int decodeZigZag32(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public static long decodeZigZag64(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static CodedInputByteBufferNano newInstance(byte[] bArr, int i3, int i4) {
        return new CodedInputByteBufferNano(bArr, i3, i4);
    }

    private void recomputeBufferSizeAfterLimit() {
        int i3 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i3;
        int i4 = this.currentLimit;
        if (i3 <= i4) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i5 = i3 - i4;
        this.bufferSizeAfterLimit = i5;
        this.bufferSize = i3 - i5;
    }

    public void checkLastTagWas(int i3) throws InvalidProtocolBufferNanoException {
        if (this.lastTag != i3) {
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        }
    }

    public int getBytesUntilLimit() {
        int i3 = this.currentLimit;
        if (i3 == Integer.MAX_VALUE) {
            return -1;
        }
        return i3 - this.bufferPos;
    }

    public byte[] getData(int i3, int i4) {
        if (i4 == 0) {
            return WireFormatNano.EMPTY_BYTES;
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.buffer, this.bufferStart + i3, bArr, 0, i4);
        return bArr;
    }

    public int getPosition() {
        return this.bufferPos - this.bufferStart;
    }

    public boolean isAtEnd() {
        return this.bufferPos == this.bufferSize;
    }

    public void popLimit(int i3) {
        this.currentLimit = i3;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i3) throws InvalidProtocolBufferNanoException {
        if (i3 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i4 = i3 + this.bufferPos;
        int i5 = this.currentLimit;
        if (i4 > i5) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.currentLimit = i4;
        recomputeBufferSizeAfterLimit();
        return i5;
    }

    public boolean readBool() throws IOException {
        return readRawVarint32() != 0;
    }

    public byte[] readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i3 = this.bufferSize;
        int i4 = this.bufferPos;
        if (rawVarint32 > i3 - i4 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? WireFormatNano.EMPTY_BYTES : readRawBytes(rawVarint32);
        }
        byte[] bArr = new byte[rawVarint32];
        System.arraycopy(this.buffer, i4, bArr, 0, rawVarint32);
        this.bufferPos += rawVarint32;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(MessageNano messageNano, int i3) throws IOException {
        int i4 = this.recursionDepth;
        if (i4 >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        this.recursionDepth = i4 + 1;
        messageNano.mergeFrom(this);
        checkLastTagWas(WireFormatNano.makeTag(i3, 4));
        this.recursionDepth--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(MessageNano messageNano) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferNanoException.recursionLimitExceeded();
        }
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        messageNano.mergeFrom(this);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(iPushLimit);
    }

    Object readPrimitiveField(int i3) throws IOException {
        switch (i3) {
            case 1:
                return Double.valueOf(readDouble());
            case 2:
                return Float.valueOf(readFloat());
            case 3:
                return Long.valueOf(readInt64());
            case 4:
                return Long.valueOf(readUInt64());
            case 5:
                return Integer.valueOf(readInt32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Integer.valueOf(readFixed32());
            case 8:
                return Boolean.valueOf(readBool());
            case 9:
                return readString();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Unknown type " + i3);
            case 12:
                return readBytes();
            case 13:
                return Integer.valueOf(readUInt32());
            case 14:
                return Integer.valueOf(readEnum());
            case 15:
                return Integer.valueOf(readSFixed32());
            case 16:
                return Long.valueOf(readSFixed64());
            case 17:
                return Integer.valueOf(readSInt32());
            case 18:
                return Long.valueOf(readSInt64());
        }
    }

    public byte readRawByte() throws IOException {
        int i3 = this.bufferPos;
        if (i3 == this.bufferSize) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i3 + 1;
        return bArr[i3];
    }

    public byte[] readRawBytes(int i3) throws IOException {
        if (i3 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i4 = this.bufferPos;
        int i5 = i4 + i3;
        int i6 = this.currentLimit;
        if (i5 > i6) {
            skipRawBytes(i6 - i4);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i3 > this.bufferSize - i4) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.buffer, i4, bArr, 0, i3);
        this.bufferPos += i3;
        return bArr;
    }

    public int readRawLittleEndian32() throws IOException {
        return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
    }

    public long readRawLittleEndian64() throws IOException {
        byte rawByte = readRawByte();
        return ((((long) readRawByte()) & 255) << 8) | (((long) rawByte) & 255) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48) | ((((long) readRawByte()) & 255) << 56);
    }

    public int readRawVarint32() throws IOException {
        int i3;
        byte rawByte = readRawByte();
        if (rawByte >= 0) {
            return rawByte;
        }
        int i4 = rawByte & Ascii.DEL;
        byte rawByte2 = readRawByte();
        if (rawByte2 >= 0) {
            i3 = rawByte2 << 7;
        } else {
            i4 |= (rawByte2 & Ascii.DEL) << 7;
            byte rawByte3 = readRawByte();
            if (rawByte3 >= 0) {
                i3 = rawByte3 << Ascii.f52490SO;
            } else {
                i4 |= (rawByte3 & Ascii.DEL) << 14;
                byte rawByte4 = readRawByte();
                if (rawByte4 < 0) {
                    int i5 = i4 | ((rawByte4 & Ascii.DEL) << 21);
                    byte rawByte5 = readRawByte();
                    int i6 = i5 | (rawByte5 << Ascii.f52483FS);
                    if (rawByte5 >= 0) {
                        return i6;
                    }
                    for (int i7 = 0; i7 < 5; i7++) {
                        if (readRawByte() >= 0) {
                            return i6;
                        }
                    }
                    throw InvalidProtocolBufferNanoException.malformedVarint();
                }
                i3 = rawByte4 << Ascii.NAK;
            }
        }
        return i4 | i3;
    }

    public long readRawVarint64() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte rawByte = readRawByte();
            j3 |= ((long) (rawByte & Ascii.DEL)) << i3;
            if ((rawByte & 128) == 0) {
                return j3;
            }
        }
        throw InvalidProtocolBufferNanoException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i3 = this.bufferSize;
        int i4 = this.bufferPos;
        if (rawVarint32 > i3 - i4 || rawVarint32 <= 0) {
            return new String(readRawBytes(rawVarint32), InternalNano.UTF_8);
        }
        String str = new String(this.buffer, i4, rawVarint32, InternalNano.UTF_8);
        this.bufferPos += rawVarint32;
        return str;
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (rawVarint32 != 0) {
            return rawVarint32;
        }
        throw InvalidProtocolBufferNanoException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public void resetSizeCounter() {
    }

    public void rewindToPosition(int i3) {
        int i4 = this.bufferPos;
        int i5 = this.bufferStart;
        if (i3 > i4 - i5) {
            throw new IllegalArgumentException("Position " + i3 + " is beyond current " + (this.bufferPos - this.bufferStart));
        }
        if (i3 >= 0) {
            this.bufferPos = i5 + i3;
        } else {
            throw new IllegalArgumentException("Bad position " + i3);
        }
    }

    public int setRecursionLimit(int i3) {
        if (i3 >= 0) {
            int i4 = this.recursionLimit;
            this.recursionLimit = i3;
            return i4;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i3);
    }

    public int setSizeLimit(int i3) {
        if (i3 >= 0) {
            int i4 = this.sizeLimit;
            this.sizeLimit = i3;
            return i4;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i3);
    }

    public boolean skipField(int i3) throws IOException {
        int tagWireType = WireFormatNano.getTagWireType(i3);
        if (tagWireType == 0) {
            readInt32();
            return true;
        }
        if (tagWireType == 1) {
            readRawLittleEndian64();
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormatNano.makeTag(WireFormatNano.getTagFieldNumber(i3), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferNanoException.invalidWireType();
        }
        readRawLittleEndian32();
        return true;
    }

    public void skipMessage() throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag));
    }

    public void skipRawBytes(int i3) throws IOException {
        if (i3 < 0) {
            throw InvalidProtocolBufferNanoException.negativeSize();
        }
        int i4 = this.bufferPos;
        int i5 = i4 + i3;
        int i6 = this.currentLimit;
        if (i5 > i6) {
            skipRawBytes(i6 - i4);
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        if (i3 > this.bufferSize - i4) {
            throw InvalidProtocolBufferNanoException.truncatedMessage();
        }
        this.bufferPos = i5;
    }
}
