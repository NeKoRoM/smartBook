package com.google.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class CodedInputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    private static volatile int defaultRecursionLimit = 100;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    CodedInputStreamReader wrapper;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ArrayDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: a */
        private final byte[] f93705a;

        /* JADX INFO: renamed from: b */
        private final boolean f93706b;

        /* JADX INFO: renamed from: c */
        private int f93707c;

        /* JADX INFO: renamed from: d */
        private int f93708d;

        /* JADX INFO: renamed from: e */
        private int f93709e;

        /* JADX INFO: renamed from: f */
        private int f93710f;

        /* JADX INFO: renamed from: g */
        private int f93711g;

        /* JADX INFO: renamed from: h */
        private boolean f93712h;

        /* JADX INFO: renamed from: i */
        private int f93713i;

        private ArrayDecoder(byte[] bArr, int i3, int i4, boolean z2) {
            super();
            this.f93713i = Integer.MAX_VALUE;
            this.f93705a = bArr;
            this.f93707c = i4 + i3;
            this.f93709e = i3;
            this.f93710f = i3;
            this.f93706b = z2;
        }

        /* JADX INFO: renamed from: a */
        private void m88225a() {
            int i3 = this.f93707c + this.f93708d;
            this.f93707c = i3;
            int i4 = i3 - this.f93710f;
            int i5 = this.f93713i;
            if (i4 <= i5) {
                this.f93708d = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f93708d = i6;
            this.f93707c = i3 - i6;
        }

        /* JADX INFO: renamed from: b */
        private void m88226b() throws InvalidProtocolBufferException {
            if (this.f93707c - this.f93709e >= 10) {
                m88227c();
            } else {
                m88228d();
            }
        }

        /* JADX INFO: renamed from: c */
        private void m88227c() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                byte[] bArr = this.f93705a;
                int i4 = this.f93709e;
                this.f93709e = i4 + 1;
                if (bArr[i4] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: d */
        private void m88228d() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i3) throws InvalidProtocolBufferException {
            if (this.f93711g != i3) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z2) {
            this.f93712h = z2;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i3 = this.f93713i;
            if (i3 == Integer.MAX_VALUE) {
                return -1;
            }
            return i3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f93711g;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f93709e - this.f93710f;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            return this.f93709e == this.f93707c;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i3) {
            this.f93713i = i3;
            m88225a();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i3 + getTotalBytesRead();
            if (totalBytesRead < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i4 = this.f93713i;
            if (totalBytesRead > i4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93713i = totalBytesRead;
            m88225a();
            return i4;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i3 = this.f93707c;
                int i4 = this.f93709e;
                if (rawVarint32 <= i3 - i4) {
                    ByteBuffer byteBufferWrap = (this.f93706b || !this.f93712h) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f93705a, i4, i4 + rawVarint32)) : ByteBuffer.wrap(this.f93705a, i4, rawVarint32).slice();
                    this.f93709e += rawVarint32;
                    return byteBufferWrap;
                }
            }
            if (rawVarint32 == 0) {
                return Internal.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i3 = this.f93707c;
                int i4 = this.f93709e;
                if (rawVarint32 <= i3 - i4) {
                    ByteString byteStringWrap = (this.f93706b && this.f93712h) ? ByteString.wrap(this.f93705a, i4, rawVarint32) : ByteString.copyFrom(this.f93705a, i4, rawVarint32);
                    this.f93709e += rawVarint32;
                    return byteStringWrap;
                }
            }
            return rawVarint32 == 0 ? ByteString.EMPTY : ByteString.wrap(readRawBytes(rawVarint32));
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int i3, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws InvalidProtocolBufferException {
            int i3 = this.f93709e;
            if (i3 == this.f93707c) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93705a;
            this.f93709e = i3 + 1;
            return bArr[i3];
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 > 0) {
                int i4 = this.f93707c;
                int i5 = this.f93709e;
                if (i3 <= i4 - i5) {
                    int i6 = i3 + i5;
                    this.f93709e = i6;
                    return Arrays.copyOfRange(this.f93705a, i5, i6);
                }
            }
            if (i3 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i3 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws InvalidProtocolBufferException {
            int i3 = this.f93709e;
            if (this.f93707c - i3 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93705a;
            this.f93709e = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws InvalidProtocolBufferException {
            int i3 = this.f93709e;
            if (this.f93707c - i3 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f93705a;
            this.f93709e = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            int i3;
            int i4 = this.f93709e;
            int i5 = this.f93707c;
            if (i5 != i4) {
                byte[] bArr = this.f93705a;
                int i6 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 >= 0) {
                    this.f93709e = i6;
                    return b3;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b3;
                    if (i8 < 0) {
                        i3 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                        if (i10 >= 0) {
                            i3 = i10 ^ 16256;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                            if (i12 < 0) {
                                i3 = (-2080896) ^ i12;
                            } else {
                                i9 = i4 + 5;
                                byte b4 = bArr[i11];
                                int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                                if (b4 < 0) {
                                    i11 = i4 + 6;
                                    if (bArr[i9] < 0) {
                                        i9 = i4 + 7;
                                        if (bArr[i11] < 0) {
                                            i11 = i4 + 8;
                                            if (bArr[i9] < 0) {
                                                i9 = i4 + 9;
                                                if (bArr[i11] < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i7 = i14;
                                                        i3 = i13;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i13;
                                }
                                i3 = i13;
                            }
                            i7 = i11;
                        }
                        i7 = i9;
                    }
                    this.f93709e = i7;
                    return i3;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long j3;
            long j4;
            long j5;
            int i3 = this.f93709e;
            int i4 = this.f93707c;
            if (i4 != i3) {
                byte[] bArr = this.f93705a;
                int i5 = i3 + 1;
                byte b3 = bArr[i3];
                if (b3 >= 0) {
                    this.f93709e = i5;
                    return b3;
                }
                if (i4 - i5 >= 9) {
                    int i6 = i3 + 2;
                    int i7 = (bArr[i5] << 7) ^ b3;
                    if (i7 < 0) {
                        j3 = i7 ^ (-128);
                    } else {
                        int i8 = i3 + 3;
                        int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                        if (i9 >= 0) {
                            j3 = i9 ^ 16256;
                            i6 = i8;
                        } else {
                            int i10 = i3 + 4;
                            int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                            if (i11 < 0) {
                                long j6 = (-2080896) ^ i11;
                                i6 = i10;
                                j3 = j6;
                            } else {
                                long j7 = i11;
                                i6 = i3 + 5;
                                long j8 = j7 ^ (((long) bArr[i10]) << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i12 = i3 + 6;
                                    long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i6 = i3 + 7;
                                        j8 = j9 ^ (((long) bArr[i12]) << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i12 = i3 + 8;
                                            j9 = j8 ^ (((long) bArr[i6]) << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i6 = i3 + 9;
                                                long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i13 = i3 + 10;
                                                    if (bArr[i6] >= 0) {
                                                        i6 = i13;
                                                    }
                                                }
                                                j3 = j10;
                                            }
                                        }
                                    }
                                    j3 = j9 ^ j4;
                                    i6 = i12;
                                }
                                j3 = j8 ^ j5;
                            }
                        }
                    }
                    this.f93709e = i6;
                    return j3;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte rawByte = readRawByte();
                j3 |= ((long) (rawByte & Ascii.DEL)) << i3;
                if ((rawByte & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i3 = this.f93707c;
                int i4 = this.f93709e;
                if (rawVarint32 <= i3 - i4) {
                    String str = new String(this.f93705a, i4, rawVarint32, Internal.UTF_8);
                    this.f93709e += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i3 = this.f93707c;
                int i4 = this.f93709e;
                if (rawVarint32 <= i3 - i4) {
                    String strM88804h = Utf8.m88804h(this.f93705a, i4, rawVarint32);
                    this.f93709e += rawVarint32;
                    return strM88804h;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws InvalidProtocolBufferException {
            if (isAtEnd()) {
                this.f93711g = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f93711g = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f93711g;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int i3, MessageLite.Builder builder) throws IOException {
            readGroup(i3, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f93710f = this.f93709e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                m88226b();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i3);
                skipMessage(codedOutputStream);
                int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4);
                checkLastTagWas(iMakeTag);
                codedOutputStream.writeUInt32NoTag(iMakeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i3);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 >= 0) {
                int i4 = this.f93707c;
                int i5 = this.f93709e;
                if (i3 <= i4 - i5) {
                    this.f93709e = i5 + i3;
                    return;
                }
            }
            if (i3 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class IterableDirectByteBufferDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: a */
        private final Iterable f93714a;

        /* JADX INFO: renamed from: b */
        private final Iterator f93715b;

        /* JADX INFO: renamed from: c */
        private ByteBuffer f93716c;

        /* JADX INFO: renamed from: d */
        private final boolean f93717d;

        /* JADX INFO: renamed from: e */
        private boolean f93718e;

        /* JADX INFO: renamed from: f */
        private int f93719f;

        /* JADX INFO: renamed from: g */
        private int f93720g;

        /* JADX INFO: renamed from: h */
        private int f93721h;

        /* JADX INFO: renamed from: i */
        private int f93722i;

        /* JADX INFO: renamed from: j */
        private int f93723j;

        /* JADX INFO: renamed from: k */
        private int f93724k;

        /* JADX INFO: renamed from: l */
        private long f93725l;

        /* JADX INFO: renamed from: m */
        private long f93726m;

        /* JADX INFO: renamed from: n */
        private long f93727n;

        /* JADX INFO: renamed from: o */
        private long f93728o;

        private IterableDirectByteBufferDecoder(Iterable iterable, int i3, boolean z2) {
            super();
            this.f93721h = Integer.MAX_VALUE;
            this.f93719f = i3;
            this.f93714a = iterable;
            this.f93715b = iterable.iterator();
            this.f93717d = z2;
            this.f93723j = 0;
            this.f93724k = 0;
            if (i3 != 0) {
                m88236h();
                return;
            }
            this.f93716c = Internal.EMPTY_BYTE_BUFFER;
            this.f93725l = 0L;
            this.f93726m = 0L;
            this.f93728o = 0L;
            this.f93727n = 0L;
        }

        /* JADX INFO: renamed from: a */
        private long m88229a() {
            return this.f93728o - this.f93725l;
        }

        /* JADX INFO: renamed from: b */
        private void m88230b() throws InvalidProtocolBufferException {
            if (!this.f93715b.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            m88236h();
        }

        /* JADX INFO: renamed from: c */
        private void m88231c(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if (i4 < 0 || i4 > m88233e()) {
                if (i4 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i4 != 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i5 = i4;
            while (i5 > 0) {
                if (m88229a() == 0) {
                    m88230b();
                }
                int iMin = Math.min(i5, (int) m88229a());
                long j3 = iMin;
                UnsafeUtil.m88761p(this.f93725l, bArr, (i4 - i5) + i3, j3);
                i5 -= iMin;
                this.f93725l += j3;
            }
        }

        /* JADX INFO: renamed from: d */
        private void m88232d() {
            int i3 = this.f93719f + this.f93720g;
            this.f93719f = i3;
            int i4 = i3 - this.f93724k;
            int i5 = this.f93721h;
            if (i4 <= i5) {
                this.f93720g = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f93720g = i6;
            this.f93719f = i3 - i6;
        }

        /* JADX INFO: renamed from: e */
        private int m88233e() {
            return (int) ((((long) (this.f93719f - this.f93723j)) - this.f93725l) + this.f93726m);
        }

        /* JADX INFO: renamed from: f */
        private void m88234f() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: g */
        private ByteBuffer m88235g(int i3, int i4) {
            int iPosition = this.f93716c.position();
            int iLimit = this.f93716c.limit();
            ByteBuffer byteBuffer = this.f93716c;
            try {
                try {
                    byteBuffer.position(i3);
                    byteBuffer.limit(i4);
                    ByteBuffer byteBufferSlice = this.f93716c.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        /* JADX INFO: renamed from: h */
        private void m88236h() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f93715b.next();
            this.f93716c = byteBuffer;
            this.f93723j += (int) (this.f93725l - this.f93726m);
            long jPosition = byteBuffer.position();
            this.f93725l = jPosition;
            this.f93726m = jPosition;
            this.f93728o = this.f93716c.limit();
            long jM88756k = UnsafeUtil.m88756k(this.f93716c);
            this.f93727n = jM88756k;
            this.f93725l += jM88756k;
            this.f93726m += jM88756k;
            this.f93728o += jM88756k;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i3) throws InvalidProtocolBufferException {
            if (this.f93722i != i3) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z2) {
            this.f93718e = z2;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i3 = this.f93721h;
            if (i3 == Integer.MAX_VALUE) {
                return -1;
            }
            return i3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f93722i;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) ((((long) (this.f93723j - this.f93724k)) + this.f93725l) - this.f93726m);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            return (((long) this.f93723j) + this.f93725l) - this.f93726m == ((long) this.f93719f);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i3) {
            this.f93721h = i3;
            m88232d();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i3 + getTotalBytesRead();
            int i4 = this.f93721h;
            if (totalBytesRead > i4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93721h = totalBytesRead;
            m88232d();
            return i4;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j3 = rawVarint32;
                if (j3 <= m88229a()) {
                    if (this.f93717d || !this.f93718e) {
                        byte[] bArr = new byte[rawVarint32];
                        UnsafeUtil.m88761p(this.f93725l, bArr, 0L, j3);
                        this.f93725l += j3;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j4 = this.f93725l + j3;
                    this.f93725l = j4;
                    long j5 = this.f93727n;
                    return m88235g((int) ((j4 - j5) - j3), (int) (j4 - j5));
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= m88233e()) {
                byte[] bArr2 = new byte[rawVarint32];
                m88231c(bArr2, 0, rawVarint32);
                return ByteBuffer.wrap(bArr2);
            }
            if (rawVarint32 == 0) {
                return Internal.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j3 = rawVarint32;
                long j4 = this.f93728o;
                long j5 = this.f93725l;
                if (j3 <= j4 - j5) {
                    if (this.f93717d && this.f93718e) {
                        int i3 = (int) (j5 - this.f93727n);
                        ByteString byteStringWrap = ByteString.wrap(m88235g(i3, rawVarint32 + i3));
                        this.f93725l += j3;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[rawVarint32];
                    UnsafeUtil.m88761p(j5, bArr, 0L, j3);
                    this.f93725l += j3;
                    return ByteString.wrap(bArr);
                }
            }
            if (rawVarint32 <= 0 || rawVarint32 > m88233e()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f93717d || !this.f93718e) {
                byte[] bArr2 = new byte[rawVarint32];
                m88231c(bArr2, 0, rawVarint32);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (rawVarint32 > 0) {
                if (m88229a() == 0) {
                    m88230b();
                }
                int iMin = Math.min(rawVarint32, (int) m88229a());
                int i4 = (int) (this.f93725l - this.f93727n);
                arrayList.add(ByteString.wrap(m88235g(i4, i4 + iMin)));
                rawVarint32 -= iMin;
                this.f93725l += (long) iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int i3, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws InvalidProtocolBufferException {
            if (m88229a() == 0) {
                m88230b();
            }
            long j3 = this.f93725l;
            this.f93725l = 1 + j3;
            return UnsafeUtil.m88769x(j3);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 >= 0) {
                long j3 = i3;
                if (j3 <= m88229a()) {
                    byte[] bArr = new byte[i3];
                    UnsafeUtil.m88761p(this.f93725l, bArr, 0L, j3);
                    this.f93725l += j3;
                    return bArr;
                }
            }
            if (i3 >= 0 && i3 <= m88233e()) {
                byte[] bArr2 = new byte[i3];
                m88231c(bArr2, 0, i3);
                return bArr2;
            }
            if (i3 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i3 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() {
            if (m88229a() < 4) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
            }
            long j3 = this.f93725l;
            this.f93725l = 4 + j3;
            return ((UnsafeUtil.m88769x(j3 + 3) & 255) << 24) | (UnsafeUtil.m88769x(j3) & 255) | ((UnsafeUtil.m88769x(1 + j3) & 255) << 8) | ((UnsafeUtil.m88769x(2 + j3) & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() {
            if (m88229a() < 8) {
                return (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48) | ((((long) readRawByte()) & 255) << 56);
            }
            long j3 = this.f93725l;
            this.f93725l = 8 + j3;
            return ((((long) UnsafeUtil.m88769x(j3 + 7)) & 255) << 56) | ((((long) UnsafeUtil.m88769x(2 + j3)) & 255) << 16) | (((long) UnsafeUtil.m88769x(j3)) & 255) | ((((long) UnsafeUtil.m88769x(1 + j3)) & 255) << 8) | ((((long) UnsafeUtil.m88769x(3 + j3)) & 255) << 24) | ((((long) UnsafeUtil.m88769x(4 + j3)) & 255) << 32) | ((((long) UnsafeUtil.m88769x(5 + j3)) & 255) << 40) | ((((long) UnsafeUtil.m88769x(6 + j3)) & 255) << 48);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            int i3;
            long j3 = this.f93725l;
            if (this.f93728o != j3) {
                long j4 = j3 + 1;
                byte bM88769x = UnsafeUtil.m88769x(j3);
                if (bM88769x >= 0) {
                    this.f93725l++;
                    return bM88769x;
                }
                if (this.f93728o - this.f93725l >= 10) {
                    long j5 = 2 + j3;
                    int iM88769x = (UnsafeUtil.m88769x(j4) << 7) ^ bM88769x;
                    if (iM88769x < 0) {
                        i3 = iM88769x ^ (-128);
                    } else {
                        long j6 = 3 + j3;
                        int iM88769x2 = (UnsafeUtil.m88769x(j5) << Ascii.f52490SO) ^ iM88769x;
                        if (iM88769x2 >= 0) {
                            i3 = iM88769x2 ^ 16256;
                        } else {
                            long j7 = 4 + j3;
                            int iM88769x3 = iM88769x2 ^ (UnsafeUtil.m88769x(j6) << Ascii.NAK);
                            if (iM88769x3 < 0) {
                                i3 = (-2080896) ^ iM88769x3;
                            } else {
                                j6 = 5 + j3;
                                byte bM88769x2 = UnsafeUtil.m88769x(j7);
                                int i4 = (iM88769x3 ^ (bM88769x2 << Ascii.f52483FS)) ^ 266354560;
                                if (bM88769x2 < 0) {
                                    j7 = 6 + j3;
                                    if (UnsafeUtil.m88769x(j6) < 0) {
                                        j6 = 7 + j3;
                                        if (UnsafeUtil.m88769x(j7) < 0) {
                                            j7 = 8 + j3;
                                            if (UnsafeUtil.m88769x(j6) < 0) {
                                                j6 = 9 + j3;
                                                if (UnsafeUtil.m88769x(j7) < 0) {
                                                    long j8 = j3 + 10;
                                                    if (UnsafeUtil.m88769x(j6) >= 0) {
                                                        i3 = i4;
                                                        j5 = j8;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i4;
                                }
                                i3 = i4;
                            }
                            j5 = j7;
                        }
                        j5 = j6;
                    }
                    this.f93725l = j5;
                    return i3;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long j3;
            long j4;
            long j5;
            long j6 = this.f93725l;
            if (this.f93728o != j6) {
                long j7 = j6 + 1;
                byte bM88769x = UnsafeUtil.m88769x(j6);
                if (bM88769x >= 0) {
                    this.f93725l++;
                    return bM88769x;
                }
                if (this.f93728o - this.f93725l >= 10) {
                    long j8 = 2 + j6;
                    int iM88769x = (UnsafeUtil.m88769x(j7) << 7) ^ bM88769x;
                    if (iM88769x < 0) {
                        j3 = iM88769x ^ (-128);
                    } else {
                        long j9 = 3 + j6;
                        int iM88769x2 = (UnsafeUtil.m88769x(j8) << Ascii.f52490SO) ^ iM88769x;
                        if (iM88769x2 >= 0) {
                            j3 = iM88769x2 ^ 16256;
                            j8 = j9;
                        } else {
                            long j10 = 4 + j6;
                            int iM88769x3 = iM88769x2 ^ (UnsafeUtil.m88769x(j9) << Ascii.NAK);
                            if (iM88769x3 < 0) {
                                j3 = (-2080896) ^ iM88769x3;
                                j8 = j10;
                            } else {
                                long j11 = 5 + j6;
                                long jM88769x = (((long) UnsafeUtil.m88769x(j10)) << 28) ^ ((long) iM88769x3);
                                if (jM88769x >= 0) {
                                    j5 = 266354560;
                                } else {
                                    long j12 = 6 + j6;
                                    long jM88769x2 = jM88769x ^ (((long) UnsafeUtil.m88769x(j11)) << 35);
                                    if (jM88769x2 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        j11 = 7 + j6;
                                        jM88769x = jM88769x2 ^ (((long) UnsafeUtil.m88769x(j12)) << 42);
                                        if (jM88769x >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            j12 = 8 + j6;
                                            jM88769x2 = jM88769x ^ (((long) UnsafeUtil.m88769x(j11)) << 49);
                                            if (jM88769x2 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                j11 = 9 + j6;
                                                long jM88769x3 = (jM88769x2 ^ (((long) UnsafeUtil.m88769x(j12)) << 56)) ^ 71499008037633920L;
                                                if (jM88769x3 < 0) {
                                                    long j13 = j6 + 10;
                                                    if (UnsafeUtil.m88769x(j11) >= 0) {
                                                        j3 = jM88769x3;
                                                        j8 = j13;
                                                    }
                                                } else {
                                                    j3 = jM88769x3;
                                                    j8 = j11;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j4 ^ jM88769x2;
                                    j8 = j12;
                                }
                                j3 = j5 ^ jM88769x;
                                j8 = j11;
                            }
                        }
                    }
                    this.f93725l = j8;
                    return j3;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte rawByte = readRawByte();
                j3 |= ((long) (rawByte & Ascii.DEL)) << i3;
                if ((rawByte & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j3 = rawVarint32;
                long j4 = this.f93728o;
                long j5 = this.f93725l;
                if (j3 <= j4 - j5) {
                    byte[] bArr = new byte[rawVarint32];
                    UnsafeUtil.m88761p(j5, bArr, 0L, j3);
                    String str = new String(bArr, Internal.UTF_8);
                    this.f93725l += j3;
                    return str;
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= m88233e()) {
                byte[] bArr2 = new byte[rawVarint32];
                m88231c(bArr2, 0, rawVarint32);
                return new String(bArr2, Internal.UTF_8);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j3 = rawVarint32;
                long j4 = this.f93728o;
                long j5 = this.f93725l;
                if (j3 <= j4 - j5) {
                    String strM88803g = Utf8.m88803g(this.f93716c, (int) (j5 - this.f93726m), rawVarint32);
                    this.f93725l += j3;
                    return strM88803g;
                }
            }
            if (rawVarint32 >= 0 && rawVarint32 <= m88233e()) {
                byte[] bArr = new byte[rawVarint32];
                m88231c(bArr, 0, rawVarint32);
                return Utf8.m88804h(bArr, 0, rawVarint32);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws InvalidProtocolBufferException {
            if (isAtEnd()) {
                this.f93722i = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f93722i = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f93722i;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int i3, MessageLite.Builder builder) throws IOException {
            readGroup(i3, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f93724k = (int) ((((long) this.f93723j) + this.f93725l) - this.f93726m);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                m88234f();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i3);
                skipMessage(codedOutputStream);
                int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4);
                checkLastTagWas(iMakeTag);
                codedOutputStream.writeUInt32NoTag(iMakeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i3);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0 || i3 > (((long) (this.f93719f - this.f93723j)) - this.f93725l) + this.f93726m) {
                if (i3 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            while (i3 > 0) {
                if (m88229a() == 0) {
                    m88230b();
                }
                int iMin = Math.min(i3, (int) m88229a());
                i3 -= iMin;
                this.f93725l += (long) iMin;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class StreamDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: a */
        private final InputStream f93729a;

        /* JADX INFO: renamed from: b */
        private final byte[] f93730b;

        /* JADX INFO: renamed from: c */
        private int f93731c;

        /* JADX INFO: renamed from: d */
        private int f93732d;

        /* JADX INFO: renamed from: e */
        private int f93733e;

        /* JADX INFO: renamed from: f */
        private int f93734f;

        /* JADX INFO: renamed from: g */
        private int f93735g;

        /* JADX INFO: renamed from: h */
        private int f93736h;

        /* JADX INFO: renamed from: i */
        private RefillCallback f93737i;

        /* JADX INFO: loaded from: classes13.dex */
        private interface RefillCallback {
            void onRefill();
        }

        /* JADX INFO: loaded from: classes13.dex */
        private class SkippedDataSink implements RefillCallback {

            /* JADX INFO: renamed from: a */
            private int f93738a;

            /* JADX INFO: renamed from: b */
            private ByteArrayOutputStream f93739b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ StreamDecoder f93740c;

            @Override // com.google.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.f93739b == null) {
                    this.f93739b = new ByteArrayOutputStream();
                }
                this.f93739b.write(this.f93740c.f93730b, this.f93738a, this.f93740c.f93733e - this.f93738a);
                this.f93738a = 0;
            }
        }

        private StreamDecoder(InputStream inputStream, int i3) {
            super();
            this.f93736h = Integer.MAX_VALUE;
            this.f93737i = null;
            Internal.checkNotNull(inputStream, "input");
            this.f93729a = inputStream;
            this.f93730b = new byte[i3];
            this.f93731c = 0;
            this.f93733e = 0;
            this.f93735g = 0;
        }

        /* JADX INFO: renamed from: c */
        private static int m88239c(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e3) {
                e3.setThrownFromInputStream();
                throw e3;
            }
        }

        /* JADX INFO: renamed from: d */
        private static int m88240d(InputStream inputStream, byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i3, i4);
            } catch (InvalidProtocolBufferException e3) {
                e3.setThrownFromInputStream();
                throw e3;
            }
        }

        /* JADX INFO: renamed from: e */
        private ByteString m88241e(int i3) throws IOException {
            byte[] bArrM88243g = m88243g(i3);
            if (bArrM88243g != null) {
                return ByteString.copyFrom(bArrM88243g);
            }
            int i4 = this.f93733e;
            int i5 = this.f93731c;
            int length = i5 - i4;
            this.f93735g += i5;
            this.f93733e = 0;
            this.f93731c = 0;
            List<byte[]> listM88244h = m88244h(i3 - length);
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f93730b, i4, bArr, 0, length);
            for (byte[] bArr2 : listM88244h) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        /* JADX INFO: renamed from: f */
        private byte[] m88242f(int i3, boolean z2) throws IOException {
            byte[] bArrM88243g = m88243g(i3);
            if (bArrM88243g != null) {
                return z2 ? (byte[]) bArrM88243g.clone() : bArrM88243g;
            }
            int i4 = this.f93733e;
            int i5 = this.f93731c;
            int length = i5 - i4;
            this.f93735g += i5;
            this.f93733e = 0;
            this.f93731c = 0;
            List<byte[]> listM88244h = m88244h(i3 - length);
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f93730b, i4, bArr, 0, length);
            for (byte[] bArr2 : listM88244h) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: g */
        private byte[] m88243g(int i3) throws InvalidProtocolBufferException {
            if (i3 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i4 = this.f93735g;
            int i5 = this.f93733e;
            int i6 = i4 + i5 + i3;
            if (i6 - this.sizeLimit > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i7 = this.f93736h;
            if (i6 > i7) {
                skipRawBytes((i7 - i4) - i5);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i8 = this.f93731c - i5;
            int i9 = i3 - i8;
            if (i9 >= 4096 && i9 > m88239c(this.f93729a)) {
                return null;
            }
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f93730b, this.f93733e, bArr, 0, i8);
            this.f93735g += this.f93731c;
            this.f93733e = 0;
            this.f93731c = 0;
            while (i8 < i3) {
                int iM88240d = m88240d(this.f93729a, bArr, i8, i3 - i8);
                if (iM88240d == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f93735g += iM88240d;
                i8 += iM88240d;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: h */
        private List m88244h(int i3) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i3 > 0) {
                int iMin = Math.min(i3, 4096);
                byte[] bArr = new byte[iMin];
                int i4 = 0;
                while (i4 < iMin) {
                    int i5 = this.f93729a.read(bArr, i4, iMin - i4);
                    if (i5 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f93735g += i5;
                    i4 += i5;
                }
                i3 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: i */
        private void m88245i() {
            int i3 = this.f93731c + this.f93732d;
            this.f93731c = i3;
            int i4 = this.f93735g + i3;
            int i5 = this.f93736h;
            if (i4 <= i5) {
                this.f93732d = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f93732d = i6;
            this.f93731c = i3 - i6;
        }

        /* JADX INFO: renamed from: j */
        private void m88246j(int i3) throws InvalidProtocolBufferException {
            if (m88252p(i3)) {
                return;
            }
            if (i3 <= (this.sizeLimit - this.f93735g) - this.f93733e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        /* JADX INFO: renamed from: k */
        private static long m88247k(InputStream inputStream, long j3) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j3);
            } catch (InvalidProtocolBufferException e3) {
                e3.setThrownFromInputStream();
                throw e3;
            }
        }

        /* JADX INFO: renamed from: l */
        private void m88248l(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i4 = this.f93735g;
            int i5 = this.f93733e;
            int i6 = i4 + i5 + i3;
            int i7 = this.f93736h;
            if (i6 > i7) {
                skipRawBytes((i7 - i4) - i5);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i8 = 0;
            if (this.f93737i == null) {
                this.f93735g = i4 + i5;
                int i9 = this.f93731c - i5;
                this.f93731c = 0;
                this.f93733e = 0;
                i8 = i9;
                while (i8 < i3) {
                    try {
                        long j3 = i3 - i8;
                        long jM88247k = m88247k(this.f93729a, j3);
                        if (jM88247k < 0 || jM88247k > j3) {
                            throw new IllegalStateException(this.f93729a.getClass() + "#skip returned invalid result: " + jM88247k + "\nThe InputStream implementation is buggy.");
                        }
                        if (jM88247k == 0) {
                            break;
                        } else {
                            i8 += (int) jM88247k;
                        }
                    } finally {
                        this.f93735g += i8;
                        m88245i();
                    }
                }
            }
            if (i8 >= i3) {
                return;
            }
            int i10 = this.f93731c;
            int i11 = i10 - this.f93733e;
            this.f93733e = i10;
            m88246j(1);
            while (true) {
                int i12 = i3 - i11;
                int i13 = this.f93731c;
                if (i12 <= i13) {
                    this.f93733e = i12;
                    return;
                } else {
                    i11 += i13;
                    this.f93733e = i13;
                    m88246j(1);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        private void m88249m() throws InvalidProtocolBufferException {
            if (this.f93731c - this.f93733e >= 10) {
                m88250n();
            } else {
                m88251o();
            }
        }

        /* JADX INFO: renamed from: n */
        private void m88250n() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                byte[] bArr = this.f93730b;
                int i4 = this.f93733e;
                this.f93733e = i4 + 1;
                if (bArr[i4] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: o */
        private void m88251o() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: p */
        private boolean m88252p(int i3) throws InvalidProtocolBufferException {
            int i4 = this.f93733e;
            if (i4 + i3 <= this.f93731c) {
                throw new IllegalStateException("refillBuffer() called when " + i3 + " bytes were already available in buffer");
            }
            int i5 = this.sizeLimit;
            int i6 = this.f93735g;
            if (i3 > (i5 - i6) - i4 || i6 + i4 + i3 > this.f93736h) {
                return false;
            }
            RefillCallback refillCallback = this.f93737i;
            if (refillCallback != null) {
                refillCallback.onRefill();
            }
            int i7 = this.f93733e;
            if (i7 > 0) {
                int i8 = this.f93731c;
                if (i8 > i7) {
                    byte[] bArr = this.f93730b;
                    System.arraycopy(bArr, i7, bArr, 0, i8 - i7);
                }
                this.f93735g += i7;
                this.f93731c -= i7;
                this.f93733e = 0;
            }
            InputStream inputStream = this.f93729a;
            byte[] bArr2 = this.f93730b;
            int i9 = this.f93731c;
            int iM88240d = m88240d(inputStream, bArr2, i9, Math.min(bArr2.length - i9, (this.sizeLimit - this.f93735g) - i9));
            if (iM88240d == 0 || iM88240d < -1 || iM88240d > this.f93730b.length) {
                throw new IllegalStateException(this.f93729a.getClass() + "#read(byte[]) returned invalid result: " + iM88240d + "\nThe InputStream implementation is buggy.");
            }
            if (iM88240d <= 0) {
                return false;
            }
            this.f93731c += iM88240d;
            m88245i();
            if (this.f93731c >= i3) {
                return true;
            }
            return m88252p(i3);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i3) throws InvalidProtocolBufferException {
            if (this.f93734f != i3) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z2) {
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i3 = this.f93736h;
            if (i3 == Integer.MAX_VALUE) {
                return -1;
            }
            return i3 - (this.f93735g + this.f93733e);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f93734f;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f93735g + this.f93733e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            return this.f93733e == this.f93731c && !m88252p(1);
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i3) {
            this.f93736h = i3;
            m88245i();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i4 = i3 + this.f93735g + this.f93733e;
            int i5 = this.f93736h;
            if (i4 > i5) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93736h = i4;
            m88245i();
            return i5;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            int i3 = this.f93731c;
            int i4 = this.f93733e;
            if (rawVarint32 > i3 - i4 || rawVarint32 <= 0) {
                if (rawVarint32 >= 0) {
                    return m88242f(rawVarint32, false);
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f93730b, i4, i4 + rawVarint32);
            this.f93733e += rawVarint32;
            return bArrCopyOfRange;
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            int i3 = this.f93731c;
            int i4 = this.f93733e;
            if (rawVarint32 <= i3 - i4 && rawVarint32 > 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f93730b, i4, i4 + rawVarint32));
                this.f93733e += rawVarint32;
                return byteBufferWrap;
            }
            if (rawVarint32 == 0) {
                return Internal.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 >= 0) {
                return ByteBuffer.wrap(m88242f(rawVarint32, true));
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            int i3 = this.f93731c;
            int i4 = this.f93733e;
            if (rawVarint32 <= i3 - i4 && rawVarint32 > 0) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(this.f93730b, i4, rawVarint32);
                this.f93733e += rawVarint32;
                return byteStringCopyFrom;
            }
            if (rawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (rawVarint32 >= 0) {
                return m88241e(rawVarint32);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int i3, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws InvalidProtocolBufferException {
            if (this.f93733e == this.f93731c) {
                m88246j(1);
            }
            byte[] bArr = this.f93730b;
            int i3 = this.f93733e;
            this.f93733e = i3 + 1;
            return bArr[i3];
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i3) {
            int i4 = this.f93733e;
            if (i3 > this.f93731c - i4 || i3 <= 0) {
                return m88242f(i3, false);
            }
            int i5 = i3 + i4;
            this.f93733e = i5;
            return Arrays.copyOfRange(this.f93730b, i4, i5);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws InvalidProtocolBufferException {
            int i3 = this.f93733e;
            if (this.f93731c - i3 < 4) {
                m88246j(4);
                i3 = this.f93733e;
            }
            byte[] bArr = this.f93730b;
            this.f93733e = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws InvalidProtocolBufferException {
            int i3 = this.f93733e;
            if (this.f93731c - i3 < 8) {
                m88246j(8);
                i3 = this.f93733e;
            }
            byte[] bArr = this.f93730b;
            this.f93733e = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawVarint32() {
            int i3;
            int i4 = this.f93733e;
            int i5 = this.f93731c;
            if (i5 != i4) {
                byte[] bArr = this.f93730b;
                int i6 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 >= 0) {
                    this.f93733e = i6;
                    return b3;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b3;
                    if (i8 < 0) {
                        i3 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                        if (i10 >= 0) {
                            i3 = i10 ^ 16256;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                            if (i12 < 0) {
                                i3 = (-2080896) ^ i12;
                            } else {
                                i9 = i4 + 5;
                                byte b4 = bArr[i11];
                                int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                                if (b4 < 0) {
                                    i11 = i4 + 6;
                                    if (bArr[i9] < 0) {
                                        i9 = i4 + 7;
                                        if (bArr[i11] < 0) {
                                            i11 = i4 + 8;
                                            if (bArr[i9] < 0) {
                                                i9 = i4 + 9;
                                                if (bArr[i11] < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i7 = i14;
                                                        i3 = i13;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i13;
                                }
                                i3 = i13;
                            }
                            i7 = i11;
                        }
                        i7 = i9;
                    }
                    this.f93733e = i7;
                    return i3;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long j3;
            long j4;
            long j5;
            int i3 = this.f93733e;
            int i4 = this.f93731c;
            if (i4 != i3) {
                byte[] bArr = this.f93730b;
                int i5 = i3 + 1;
                byte b3 = bArr[i3];
                if (b3 >= 0) {
                    this.f93733e = i5;
                    return b3;
                }
                if (i4 - i5 >= 9) {
                    int i6 = i3 + 2;
                    int i7 = (bArr[i5] << 7) ^ b3;
                    if (i7 < 0) {
                        j3 = i7 ^ (-128);
                    } else {
                        int i8 = i3 + 3;
                        int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                        if (i9 >= 0) {
                            j3 = i9 ^ 16256;
                            i6 = i8;
                        } else {
                            int i10 = i3 + 4;
                            int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                            if (i11 < 0) {
                                long j6 = (-2080896) ^ i11;
                                i6 = i10;
                                j3 = j6;
                            } else {
                                long j7 = i11;
                                i6 = i3 + 5;
                                long j8 = j7 ^ (((long) bArr[i10]) << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i12 = i3 + 6;
                                    long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i6 = i3 + 7;
                                        j8 = j9 ^ (((long) bArr[i12]) << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i12 = i3 + 8;
                                            j9 = j8 ^ (((long) bArr[i6]) << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i6 = i3 + 9;
                                                long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i13 = i3 + 10;
                                                    if (bArr[i6] >= 0) {
                                                        i6 = i13;
                                                    }
                                                }
                                                j3 = j10;
                                            }
                                        }
                                    }
                                    j3 = j9 ^ j4;
                                    i6 = i12;
                                }
                                j3 = j8 ^ j5;
                            }
                        }
                    }
                    this.f93733e = i6;
                    return j3;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte rawByte = readRawByte();
                j3 |= ((long) (rawByte & Ascii.DEL)) << i3;
                if ((rawByte & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i3 = this.f93731c;
                int i4 = this.f93733e;
                if (rawVarint32 <= i3 - i4) {
                    String str = new String(this.f93730b, i4, rawVarint32, Internal.UTF_8);
                    this.f93733e += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (rawVarint32 > this.f93731c) {
                return new String(m88242f(rawVarint32, false), Internal.UTF_8);
            }
            m88246j(rawVarint32);
            String str2 = new String(this.f93730b, this.f93733e, rawVarint32, Internal.UTF_8);
            this.f93733e += rawVarint32;
            return str2;
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            byte[] bArrM88242f;
            int rawVarint32 = readRawVarint32();
            int i3 = this.f93733e;
            int i4 = this.f93731c;
            if (rawVarint32 <= i4 - i3 && rawVarint32 > 0) {
                bArrM88242f = this.f93730b;
                this.f93733e = i3 + rawVarint32;
            } else {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                i3 = 0;
                if (rawVarint32 <= i4) {
                    m88246j(rawVarint32);
                    bArrM88242f = this.f93730b;
                    this.f93733e = rawVarint32;
                } else {
                    bArrM88242f = m88242f(rawVarint32, false);
                }
            }
            return Utf8.m88804h(bArrM88242f, i3, rawVarint32);
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws InvalidProtocolBufferException {
            if (isAtEnd()) {
                this.f93734f = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f93734f = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f93734f;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int i3, MessageLite.Builder builder) throws IOException {
            readGroup(i3, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f93735g = -this.f93733e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                m88249m();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i3);
                skipMessage(codedOutputStream);
                int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4);
                checkLastTagWas(iMakeTag);
                codedOutputStream.writeUInt32NoTag(iMakeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i3);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i3) throws InvalidProtocolBufferException {
            int i4 = this.f93731c;
            int i5 = this.f93733e;
            if (i3 > i4 - i5 || i3 < 0) {
                m88248l(i3);
            } else {
                this.f93733e = i5 + i3;
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class UnsafeDirectNioDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f93741a;

        /* JADX INFO: renamed from: b */
        private final boolean f93742b;

        /* JADX INFO: renamed from: c */
        private final long f93743c;

        /* JADX INFO: renamed from: d */
        private long f93744d;

        /* JADX INFO: renamed from: e */
        private long f93745e;

        /* JADX INFO: renamed from: f */
        private long f93746f;

        /* JADX INFO: renamed from: g */
        private int f93747g;

        /* JADX INFO: renamed from: h */
        private int f93748h;

        /* JADX INFO: renamed from: i */
        private boolean f93749i;

        /* JADX INFO: renamed from: j */
        private int f93750j;

        private UnsafeDirectNioDecoder(ByteBuffer byteBuffer, boolean z2) {
            super();
            this.f93750j = Integer.MAX_VALUE;
            this.f93741a = byteBuffer;
            long jM88756k = UnsafeUtil.m88756k(byteBuffer);
            this.f93743c = jM88756k;
            this.f93744d = ((long) byteBuffer.limit()) + jM88756k;
            long jPosition = jM88756k + ((long) byteBuffer.position());
            this.f93745e = jPosition;
            this.f93746f = jPosition;
            this.f93742b = z2;
        }

        /* JADX INFO: renamed from: a */
        private int m88253a(long j3) {
            return (int) (j3 - this.f93743c);
        }

        /* JADX INFO: renamed from: b */
        static boolean m88254b() {
            return UnsafeUtil.m88729K();
        }

        /* JADX INFO: renamed from: c */
        private void m88255c() {
            long j3 = this.f93744d + ((long) this.f93747g);
            this.f93744d = j3;
            int i3 = (int) (j3 - this.f93746f);
            int i4 = this.f93750j;
            if (i3 <= i4) {
                this.f93747g = 0;
                return;
            }
            int i5 = i3 - i4;
            this.f93747g = i5;
            this.f93744d = j3 - ((long) i5);
        }

        /* JADX INFO: renamed from: d */
        private int m88256d() {
            return (int) (this.f93744d - this.f93745e);
        }

        /* JADX INFO: renamed from: e */
        private void m88257e() throws InvalidProtocolBufferException {
            if (m88256d() >= 10) {
                m88258f();
            } else {
                m88259g();
            }
        }

        /* JADX INFO: renamed from: f */
        private void m88258f() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                long j3 = this.f93745e;
                this.f93745e = 1 + j3;
                if (UnsafeUtil.m88769x(j3) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: g */
        private void m88259g() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX INFO: renamed from: h */
        private ByteBuffer m88260h(long j3, long j4) {
            int iPosition = this.f93741a.position();
            int iLimit = this.f93741a.limit();
            ByteBuffer byteBuffer = this.f93741a;
            try {
                try {
                    byteBuffer.position(m88253a(j3));
                    byteBuffer.limit(m88253a(j4));
                    ByteBuffer byteBufferSlice = this.f93741a.slice();
                    byteBuffer.position(iPosition);
                    byteBuffer.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException e3) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionTruncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                    invalidProtocolBufferExceptionTruncatedMessage.initCause(e3);
                    throw invalidProtocolBufferExceptionTruncatedMessage;
                }
            } catch (Throwable th) {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                throw th;
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int i3) throws InvalidProtocolBufferException {
            if (this.f93748h != i3) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z2) {
            this.f93749i = z2;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i3 = this.f93750j;
            if (i3 == Integer.MAX_VALUE) {
                return -1;
            }
            return i3 - getTotalBytesRead();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f93748h;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.f93745e - this.f93746f);
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() {
            return this.f93745e == this.f93744d;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void popLimit(int i3) {
            this.f93750j = i3;
            m88255c();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int pushLimit(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i3 + getTotalBytesRead();
            int i4 = this.f93750j;
            if (totalBytesRead > i4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93750j = totalBytesRead;
            m88255c();
            return i4;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean readBool() {
            return readRawVarint64() != 0;
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > m88256d()) {
                if (rawVarint32 == 0) {
                    return Internal.EMPTY_BYTE_BUFFER;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f93742b || !this.f93749i) {
                byte[] bArr = new byte[rawVarint32];
                long j3 = rawVarint32;
                UnsafeUtil.m88761p(this.f93745e, bArr, 0L, j3);
                this.f93745e += j3;
                return ByteBuffer.wrap(bArr);
            }
            long j4 = this.f93745e;
            long j5 = rawVarint32;
            ByteBuffer byteBufferM88260h = m88260h(j4, j4 + j5);
            this.f93745e += j5;
            return byteBufferM88260h;
        }

        @Override // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > m88256d()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f93742b && this.f93749i) {
                long j3 = this.f93745e;
                long j4 = rawVarint32;
                ByteBuffer byteBufferM88260h = m88260h(j3, j3 + j4);
                this.f93745e += j4;
                return ByteString.wrap(byteBufferM88260h);
            }
            byte[] bArr = new byte[rawVarint32];
            long j5 = rawVarint32;
            UnsafeUtil.m88761p(this.f93745e, bArr, 0L, j5);
            this.f93745e += j5;
            return ByteString.wrap(bArr);
        }

        @Override // com.google.protobuf.CodedInputStream
        public double readDouble() {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readEnum() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public float readFloat() {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int i3, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            checkRecursionLimit();
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readGroup(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            checkRecursionLimit();
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i3, 4));
            this.recursionDepth--;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
            return messageLite;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws InvalidProtocolBufferException {
            long j3 = this.f93745e;
            if (j3 == this.f93744d) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93745e = 1 + j3;
            return UnsafeUtil.m88769x(j3);
        }

        @Override // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0 || i3 > m88256d()) {
                if (i3 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i3 == 0) {
                    return Internal.EMPTY_BYTE_ARRAY;
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArr = new byte[i3];
            long j3 = this.f93745e;
            long j4 = i3;
            m88260h(j3, j3 + j4).get(bArr);
            this.f93745e += j4;
            return bArr;
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws InvalidProtocolBufferException {
            long j3 = this.f93745e;
            if (this.f93744d - j3 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93745e = 4 + j3;
            return ((UnsafeUtil.m88769x(j3 + 3) & 255) << 24) | (UnsafeUtil.m88769x(j3) & 255) | ((UnsafeUtil.m88769x(1 + j3) & 255) << 8) | ((UnsafeUtil.m88769x(2 + j3) & 255) << 16);
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws InvalidProtocolBufferException {
            long j3 = this.f93745e;
            if (this.f93744d - j3 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f93745e = 8 + j3;
            return ((((long) UnsafeUtil.m88769x(j3 + 7)) & 255) << 56) | (((long) UnsafeUtil.m88769x(j3)) & 255) | ((((long) UnsafeUtil.m88769x(1 + j3)) & 255) << 8) | ((((long) UnsafeUtil.m88769x(2 + j3)) & 255) << 16) | ((((long) UnsafeUtil.m88769x(3 + j3)) & 255) << 24) | ((((long) UnsafeUtil.m88769x(4 + j3)) & 255) << 32) | ((((long) UnsafeUtil.m88769x(5 + j3)) & 255) << 40) | ((((long) UnsafeUtil.m88769x(6 + j3)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88769x(r3) < 0) goto L34;
         */
        @Override // com.google.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int readRawVarint32() {
            int i3;
            long j3 = this.f93745e;
            if (this.f93744d != j3) {
                long j4 = 1 + j3;
                byte bM88769x = UnsafeUtil.m88769x(j3);
                if (bM88769x >= 0) {
                    this.f93745e = j4;
                    return bM88769x;
                }
                if (this.f93744d - j4 >= 9) {
                    long j5 = 2 + j3;
                    int iM88769x = (UnsafeUtil.m88769x(j4) << 7) ^ bM88769x;
                    if (iM88769x < 0) {
                        i3 = iM88769x ^ (-128);
                    } else {
                        long j6 = 3 + j3;
                        int iM88769x2 = iM88769x ^ (UnsafeUtil.m88769x(j5) << Ascii.f52490SO);
                        if (iM88769x2 >= 0) {
                            i3 = iM88769x2 ^ 16256;
                        } else {
                            j5 = 4 + j3;
                            int iM88769x3 = iM88769x2 ^ (UnsafeUtil.m88769x(j6) << Ascii.NAK);
                            if (iM88769x3 < 0) {
                                i3 = (-2080896) ^ iM88769x3;
                            } else {
                                j6 = 5 + j3;
                                byte bM88769x2 = UnsafeUtil.m88769x(j5);
                                int i4 = (iM88769x3 ^ (bM88769x2 << Ascii.f52483FS)) ^ 266354560;
                                if (bM88769x2 < 0) {
                                    j5 = 6 + j3;
                                    if (UnsafeUtil.m88769x(j6) < 0) {
                                        j6 = 7 + j3;
                                        if (UnsafeUtil.m88769x(j5) < 0) {
                                            j5 = 8 + j3;
                                            if (UnsafeUtil.m88769x(j6) < 0) {
                                                j6 = j3 + 9;
                                                if (UnsafeUtil.m88769x(j5) < 0) {
                                                    j5 = 10 + j3;
                                                }
                                            }
                                        }
                                    }
                                    i3 = i4;
                                }
                                i3 = i4;
                            }
                        }
                        j5 = j6;
                    }
                    this.f93745e = j5;
                    return i3;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readRawVarint64() {
            long j3;
            long j4;
            long j5;
            int i3;
            long j6 = this.f93745e;
            if (this.f93744d != j6) {
                long j7 = 1 + j6;
                byte bM88769x = UnsafeUtil.m88769x(j6);
                if (bM88769x >= 0) {
                    this.f93745e = j7;
                    return bM88769x;
                }
                if (this.f93744d - j7 >= 9) {
                    long j8 = 2 + j6;
                    int iM88769x = (UnsafeUtil.m88769x(j7) << 7) ^ bM88769x;
                    if (iM88769x >= 0) {
                        long j9 = 3 + j6;
                        int iM88769x2 = iM88769x ^ (UnsafeUtil.m88769x(j8) << Ascii.f52490SO);
                        if (iM88769x2 >= 0) {
                            j3 = iM88769x2 ^ 16256;
                            j8 = j9;
                        } else {
                            j8 = 4 + j6;
                            int iM88769x3 = iM88769x2 ^ (UnsafeUtil.m88769x(j9) << Ascii.NAK);
                            if (iM88769x3 < 0) {
                                i3 = (-2080896) ^ iM88769x3;
                            } else {
                                long j10 = 5 + j6;
                                long jM88769x = ((long) iM88769x3) ^ (((long) UnsafeUtil.m88769x(j8)) << 28);
                                if (jM88769x >= 0) {
                                    j5 = 266354560;
                                } else {
                                    long j11 = 6 + j6;
                                    long jM88769x2 = jM88769x ^ (((long) UnsafeUtil.m88769x(j10)) << 35);
                                    if (jM88769x2 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        j10 = 7 + j6;
                                        jM88769x = jM88769x2 ^ (((long) UnsafeUtil.m88769x(j11)) << 42);
                                        if (jM88769x >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            j11 = 8 + j6;
                                            jM88769x2 = jM88769x ^ (((long) UnsafeUtil.m88769x(j10)) << 49);
                                            if (jM88769x2 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                long j12 = j6 + 9;
                                                long jM88769x3 = (jM88769x2 ^ (((long) UnsafeUtil.m88769x(j11)) << 56)) ^ 71499008037633920L;
                                                if (jM88769x3 < 0) {
                                                    long j13 = j6 + 10;
                                                    if (UnsafeUtil.m88769x(j12) >= 0) {
                                                        j8 = j13;
                                                        j3 = jM88769x3;
                                                    }
                                                } else {
                                                    j3 = jM88769x3;
                                                    j8 = j12;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j4 ^ jM88769x2;
                                    j8 = j11;
                                }
                                j3 = j5 ^ jM88769x;
                                j8 = j10;
                            }
                        }
                        this.f93745e = j8;
                        return j3;
                    }
                    i3 = iM88769x ^ (-128);
                    j3 = i3;
                    this.f93745e = j8;
                    return j3;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte rawByte = readRawByte();
                j3 |= ((long) (rawByte & Ascii.DEL)) << i3;
                if ((rawByte & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSFixed32() {
            return readRawLittleEndian32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSFixed64() {
            return readRawLittleEndian64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readSInt32() {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readSInt64() {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readString() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > m88256d()) {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[rawVarint32];
            long j3 = rawVarint32;
            UnsafeUtil.m88761p(this.f93745e, bArr, 0L, j3);
            String str = new String(bArr, Internal.UTF_8);
            this.f93745e += j3;
            return str;
        }

        @Override // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws InvalidProtocolBufferException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0 && rawVarint32 <= m88256d()) {
                String strM88803g = Utf8.m88803g(this.f93741a, m88253a(this.f93745e), rawVarint32);
                this.f93745e += (long) rawVarint32;
                return strM88803g;
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readTag() throws InvalidProtocolBufferException {
            if (isAtEnd()) {
                this.f93748h = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f93748h = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f93748h;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.CodedInputStream
        public int readUInt32() {
            return readRawVarint32();
        }

        @Override // com.google.protobuf.CodedInputStream
        public long readUInt64() {
            return readRawVarint64();
        }

        @Override // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int i3, MessageLite.Builder builder) throws IOException {
            readGroup(i3, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f93746f = this.f93745e;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                m88257e();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public boolean skipField(int i3, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i3);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i3);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i3);
                skipMessage(codedOutputStream);
                int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i3), 4);
                checkLastTagWas(iMakeTag);
                codedOutputStream.writeUInt32NoTag(iMakeTag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i3);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }

        @Override // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int i3) throws InvalidProtocolBufferException {
            if (i3 >= 0 && i3 <= m88256d()) {
                this.f93745e += (long) i3;
            } else {
                if (i3 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }
    }

    private CodedInputStream() {
        this.recursionLimit = defaultRecursionLimit;
        this.sizeLimit = Integer.MAX_VALUE;
        this.shouldDiscardUnknownFields = false;
    }

    public static int decodeZigZag32(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public static long decodeZigZag64(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    public static CodedInputStream newInstance(InputStream inputStream) {
        return newInstance(inputStream, 4096);
    }

    public static CodedInputStream newInstance(InputStream inputStream, int i3) {
        if (i3 > 0) {
            return inputStream == null ? newInstance(Internal.EMPTY_BYTE_ARRAY) : new StreamDecoder(inputStream, i3);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static CodedInputStream newInstance(Iterable<ByteBuffer> iterable) {
        return !UnsafeDirectNioDecoder.m88254b() ? newInstance(new IterableByteBufferInputStream(iterable)) : newInstance(iterable, false);
    }

    static CodedInputStream newInstance(Iterable<ByteBuffer> iterable, boolean z2) {
        int i3 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : iterable) {
            iRemaining += byteBuffer.remaining();
            i3 = byteBuffer.hasArray() ? i3 | 1 : byteBuffer.isDirect() ? i3 | 2 : i3 | 4;
        }
        return i3 == 2 ? new IterableDirectByteBufferDecoder(iterable, iRemaining, z2) : newInstance(new IterableByteBufferInputStream(iterable));
    }

    public static CodedInputStream newInstance(ByteBuffer byteBuffer) {
        return newInstance(byteBuffer, false);
    }

    static CodedInputStream newInstance(ByteBuffer byteBuffer, boolean z2) {
        if (byteBuffer.hasArray()) {
            return newInstance(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z2);
        }
        if (byteBuffer.isDirect() && UnsafeDirectNioDecoder.m88254b()) {
            return new UnsafeDirectNioDecoder(byteBuffer, z2);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return newInstance(bArr, 0, iRemaining, true);
    }

    public static CodedInputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static CodedInputStream newInstance(byte[] bArr, int i3, int i4) {
        return newInstance(bArr, i3, i4, false);
    }

    static CodedInputStream newInstance(byte[] bArr, int i3, int i4, boolean z2) {
        ArrayDecoder arrayDecoder = new ArrayDecoder(bArr, i3, i4, z2);
        try {
            arrayDecoder.pushLimit(i4);
            return arrayDecoder;
        } catch (InvalidProtocolBufferException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public static int readRawVarint32(int i3, InputStream inputStream) throws IOException {
        if ((i3 & 128) == 0) {
            return i3;
        }
        int i4 = i3 & 127;
        int i5 = 7;
        while (i5 < 32) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i4 |= (i6 & 127) << i5;
            if ((i6 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        while (i5 < 64) {
            int i7 = inputStream.read();
            if (i7 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i7 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    static int readRawVarint32(InputStream inputStream) throws IOException {
        int i3 = inputStream.read();
        if (i3 != -1) {
            return readRawVarint32(i3, inputStream);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public abstract void checkLastTagWas(int i3) throws InvalidProtocolBufferException;

    public void checkRecursionLimit() throws InvalidProtocolBufferException {
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    final void discardUnknownFields() {
        this.shouldDiscardUnknownFields = true;
    }

    public abstract void enableAliasing(boolean z2);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(int i3);

    public abstract int pushLimit(int i3) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends MessageLite> T readGroup(int i3, Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract void readGroup(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends MessageLite> T readMessage(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int i3) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    abstract long readRawVarint64SlowPath() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int i3, MessageLite.Builder builder) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int i3) {
        if (i3 >= 0) {
            int i4 = this.recursionLimit;
            this.recursionLimit = i3;
            return i4;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i3);
    }

    public final int setSizeLimit(int i3) {
        if (i3 >= 0) {
            int i4 = this.sizeLimit;
            this.sizeLimit = i3;
            return i4;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i3);
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public abstract boolean skipField(int i3) throws IOException;

    @Deprecated
    public abstract boolean skipField(int i3, CodedOutputStream codedOutputStream) throws IOException;

    public void skipMessage() throws IOException {
        boolean zSkipField;
        do {
            int tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.recursionDepth++;
            zSkipField = skipField(tag);
            this.recursionDepth--;
        } while (zSkipField);
    }

    public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
        boolean zSkipField;
        do {
            int tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.recursionDepth++;
            zSkipField = skipField(tag, codedOutputStream);
            this.recursionDepth--;
        } while (zSkipField);
    }

    public abstract void skipRawBytes(int i3) throws IOException;

    final void unsetDiscardUnknownFields() {
        this.shouldDiscardUnknownFields = false;
    }
}
