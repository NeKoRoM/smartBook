package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    private boolean serializationDeterministic;
    CodedOutputStreamWriter wrapper;
    private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = UnsafeUtil.m88728J();

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class AbstractBufferedEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: a */
        final byte[] f93756a;

        /* JADX INFO: renamed from: b */
        final int f93757b;

        /* JADX INFO: renamed from: c */
        int f93758c;

        /* JADX INFO: renamed from: d */
        int f93759d;

        AbstractBufferedEncoder(int i3) {
            super();
            if (i3 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i3, 20)];
            this.f93756a = bArr;
            this.f93757b = bArr.length;
        }

        /* JADX INFO: renamed from: f */
        final void m88272f(byte b3) {
            byte[] bArr = this.f93756a;
            int i3 = this.f93758c;
            this.f93758c = i3 + 1;
            bArr[i3] = b3;
            this.f93759d++;
        }

        /* JADX INFO: renamed from: g */
        final void m88273g(int i3) {
            byte[] bArr = this.f93756a;
            int i4 = this.f93758c;
            int i5 = i4 + 1;
            this.f93758c = i5;
            bArr[i4] = (byte) (i3 & 255);
            int i6 = i4 + 2;
            this.f93758c = i6;
            bArr[i5] = (byte) ((i3 >> 8) & 255);
            int i7 = i4 + 3;
            this.f93758c = i7;
            bArr[i6] = (byte) ((i3 >> 16) & 255);
            this.f93758c = i4 + 4;
            bArr[i7] = (byte) ((i3 >> 24) & 255);
            this.f93759d += 4;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f93759d;
        }

        /* JADX INFO: renamed from: h */
        final void m88274h(long j3) {
            byte[] bArr = this.f93756a;
            int i3 = this.f93758c;
            int i4 = i3 + 1;
            this.f93758c = i4;
            bArr[i3] = (byte) (j3 & 255);
            int i5 = i3 + 2;
            this.f93758c = i5;
            bArr[i4] = (byte) ((j3 >> 8) & 255);
            int i6 = i3 + 3;
            this.f93758c = i6;
            bArr[i5] = (byte) ((j3 >> 16) & 255);
            int i7 = i3 + 4;
            this.f93758c = i7;
            bArr[i6] = (byte) (255 & (j3 >> 24));
            int i8 = i3 + 5;
            this.f93758c = i8;
            bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
            int i9 = i3 + 6;
            this.f93758c = i9;
            bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
            int i10 = i3 + 7;
            this.f93758c = i10;
            bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
            this.f93758c = i3 + 8;
            bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
            this.f93759d += 8;
        }

        /* JADX INFO: renamed from: i */
        final void m88275i(int i3) {
            if (i3 >= 0) {
                m88277k(i3);
            } else {
                m88278l(i3);
            }
        }

        /* JADX INFO: renamed from: j */
        final void m88276j(int i3, int i4) {
            m88277k(WireFormat.makeTag(i3, i4));
        }

        /* JADX INFO: renamed from: k */
        final void m88277k(int i3) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((i3 & (-128)) != 0) {
                    byte[] bArr = this.f93756a;
                    int i4 = this.f93758c;
                    this.f93758c = i4 + 1;
                    bArr[i4] = (byte) ((i3 & 127) | 128);
                    this.f93759d++;
                    i3 >>>= 7;
                }
                byte[] bArr2 = this.f93756a;
                int i5 = this.f93758c;
                this.f93758c = i5 + 1;
                bArr2[i5] = (byte) i3;
                this.f93759d++;
                return;
            }
            long j3 = this.f93758c;
            while ((i3 & (-128)) != 0) {
                byte[] bArr3 = this.f93756a;
                int i6 = this.f93758c;
                this.f93758c = i6 + 1;
                UnsafeUtil.m88736R(bArr3, i6, (byte) ((i3 & 127) | 128));
                i3 >>>= 7;
            }
            byte[] bArr4 = this.f93756a;
            int i7 = this.f93758c;
            this.f93758c = i7 + 1;
            UnsafeUtil.m88736R(bArr4, i7, (byte) i3);
            this.f93759d += (int) (((long) this.f93758c) - j3);
        }

        /* JADX INFO: renamed from: l */
        final void m88278l(long j3) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.f93756a;
                    int i3 = this.f93758c;
                    this.f93758c = i3 + 1;
                    bArr[i3] = (byte) ((((int) j3) & 127) | 128);
                    this.f93759d++;
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.f93756a;
                int i4 = this.f93758c;
                this.f93758c = i4 + 1;
                bArr2[i4] = (byte) j3;
                this.f93759d++;
                return;
            }
            long j4 = this.f93758c;
            while ((j3 & (-128)) != 0) {
                byte[] bArr3 = this.f93756a;
                int i5 = this.f93758c;
                this.f93758c = i5 + 1;
                UnsafeUtil.m88736R(bArr3, i5, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            byte[] bArr4 = this.f93756a;
            int i6 = this.f93758c;
            this.f93758c = i6 + 1;
            UnsafeUtil.m88736R(bArr4, i6, (byte) j3);
            this.f93759d += (int) (((long) this.f93758c) - j4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class ArrayEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: a */
        private final byte[] f93760a;

        /* JADX INFO: renamed from: b */
        private final int f93761b;

        /* JADX INFO: renamed from: c */
        private final int f93762c;

        /* JADX INFO: renamed from: d */
        private int f93763d;

        ArrayEncoder(byte[] bArr, int i3, int i4) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i5 = i3 + i4;
            if ((i3 | i4 | (bArr.length - i5)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            this.f93760a = bArr;
            this.f93761b = i3;
            this.f93763d = i3;
            this.f93762c = i5;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f93763d - this.f93761b;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.f93762c - this.f93763d;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(byte b3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f93760a;
                int i3 = this.f93763d;
                this.f93763d = i3 + 1;
                bArr[i3] = b3;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), 1), e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f93760a, this.f93763d, iRemaining);
                this.f93763d += iRemaining;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), Integer.valueOf(iRemaining)), e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i3, this.f93760a, this.f93763d, i4);
                this.f93763d += i4;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), Integer.valueOf(i4)), e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            writeTag(i3, 0);
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int i3, byte[] bArr) throws OutOfSpaceException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i4, i5);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(i4);
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 5);
            writeFixed32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int i3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f93760a;
                int i4 = this.f93763d;
                int i5 = i4 + 1;
                this.f93763d = i5;
                bArr[i4] = (byte) (i3 & 255);
                int i6 = i4 + 2;
                this.f93763d = i6;
                bArr[i5] = (byte) ((i3 >> 8) & 255);
                int i7 = i4 + 3;
                this.f93763d = i7;
                bArr[i6] = (byte) ((i3 >> 16) & 255);
                this.f93763d = i4 + 4;
                bArr[i7] = (byte) ((i3 >> 24) & 255);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), 1), e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 1);
            writeFixed64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long j3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f93760a;
                int i3 = this.f93763d;
                int i4 = i3 + 1;
                this.f93763d = i4;
                bArr[i3] = (byte) (((int) j3) & 255);
                int i5 = i3 + 2;
                this.f93763d = i5;
                bArr[i4] = (byte) (((int) (j3 >> 8)) & 255);
                int i6 = i3 + 3;
                this.f93763d = i6;
                bArr[i5] = (byte) (((int) (j3 >> 16)) & 255);
                int i7 = i3 + 4;
                this.f93763d = i7;
                bArr[i6] = (byte) (((int) (j3 >> 24)) & 255);
                int i8 = i3 + 5;
                this.f93763d = i8;
                bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
                int i9 = i3 + 6;
                this.f93763d = i9;
                bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
                int i10 = i3 + 7;
                this.f93763d = i10;
                bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
                this.f93763d = i3 + 8;
                bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), 1), e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void writeLazy(ByteBuffer byteBuffer) throws OutOfSpaceException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void writeLazy(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void writeMessage(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void writeMessageNoTag(MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer) throws OutOfSpaceException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.m88420a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeStringNoTag(String str) throws IOException {
            int i3 = this.f93763d;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i4 = i3 + iComputeUInt32SizeNoTag2;
                    this.f93763d = i4;
                    int iM88805i = Utf8.m88805i(str, this.f93760a, i4, spaceLeft());
                    this.f93763d = i3;
                    writeUInt32NoTag((iM88805i - i3) - iComputeUInt32SizeNoTag2);
                    this.f93763d = iM88805i;
                } else {
                    writeUInt32NoTag(Utf8.m88807k(str));
                    this.f93763d = Utf8.m88805i(str, this.f93760a, this.f93763d, spaceLeft());
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f93763d = i3;
                inefficientWriteStringNoTag(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeTag(int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int i3) throws OutOfSpaceException {
            while ((i3 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f93760a;
                    int i4 = this.f93763d;
                    this.f93763d = i4 + 1;
                    bArr[i4] = (byte) ((i3 & 127) | 128);
                    i3 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), 1), e3);
                }
            }
            byte[] bArr2 = this.f93760a;
            int i5 = this.f93763d;
            this.f93763d = i5 + 1;
            bArr2[i5] = (byte) i3;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long j3) throws OutOfSpaceException {
            if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && spaceLeft() >= 10) {
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.f93760a;
                    int i3 = this.f93763d;
                    this.f93763d = i3 + 1;
                    UnsafeUtil.m88736R(bArr, i3, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.f93760a;
                int i4 = this.f93763d;
                this.f93763d = 1 + i4;
                UnsafeUtil.m88736R(bArr2, i4, (byte) j3);
                return;
            }
            while ((j3 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f93760a;
                    int i5 = this.f93763d;
                    this.f93763d = i5 + 1;
                    bArr3[i5] = (byte) ((((int) j3) & 127) | 128);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f93763d), Integer.valueOf(this.f93762c), 1), e3);
                }
            }
            byte[] bArr4 = this.f93760a;
            int i6 = this.f93763d;
            this.f93763d = i6 + 1;
            bArr4[i6] = (byte) j3;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ByteOutputEncoder extends AbstractBufferedEncoder {

        /* JADX INFO: renamed from: e */
        private final ByteOutput f93764e;

        ByteOutputEncoder(ByteOutput byteOutput, int i3) {
            super(i3);
            if (byteOutput == null) {
                throw new NullPointerException("out");
            }
            this.f93764e = byteOutput;
        }

        /* JADX INFO: renamed from: m */
        private void m88279m() throws IOException {
            this.f93764e.write(this.f93756a, 0, this.f93758c);
            this.f93758c = 0;
        }

        /* JADX INFO: renamed from: n */
        private void m88280n(int i3) throws IOException {
            if (this.f93757b - this.f93758c < i3) {
                m88279m();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.f93758c > 0) {
                m88279m();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b3) throws IOException {
            if (this.f93758c == this.f93757b) {
                m88279m();
            }
            m88272f(b3);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.f93764e.write(byteBuffer);
            this.f93759d += iRemaining;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) throws IOException {
            flush();
            this.f93764e.write(bArr, i3, i4);
            this.f93759d += i4;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws IOException {
            m88280n(11);
            m88276j(i3, 0);
            m88272f(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i4, i5);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws IOException {
            writeUInt32NoTag(i4);
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws IOException {
            m88280n(14);
            m88276j(i3, 5);
            m88273g(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            m88280n(4);
            m88273g(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws IOException {
            m88280n(18);
            m88276j(i3, 1);
            m88274h(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j3) throws IOException {
            m88280n(8);
            m88274h(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws IOException {
            m88280n(20);
            m88276j(i3, 0);
            m88275i(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.f93764e.writeLazy(byteBuffer);
            this.f93759d += iRemaining;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) throws IOException {
            flush();
            this.f93764e.writeLazy(bArr, i3, i4);
            this.f93759d += i4;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.m88420a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int length = str.length() * 3;
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
            int i3 = iComputeUInt32SizeNoTag + length;
            int i4 = this.f93757b;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iM88805i = Utf8.m88805i(str, bArr, 0, length);
                writeUInt32NoTag(iM88805i);
                writeLazy(bArr, 0, iM88805i);
                return;
            }
            if (i3 > i4 - this.f93758c) {
                m88279m();
            }
            int i5 = this.f93758c;
            try {
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i6 = i5 + iComputeUInt32SizeNoTag2;
                    this.f93758c = i6;
                    int iM88805i2 = Utf8.m88805i(str, this.f93756a, i6, this.f93757b - i6);
                    this.f93758c = i5;
                    int i7 = (iM88805i2 - i5) - iComputeUInt32SizeNoTag2;
                    m88277k(i7);
                    this.f93758c = iM88805i2;
                    this.f93759d += i7;
                } else {
                    int iM88807k = Utf8.m88807k(str);
                    m88277k(iM88807k);
                    this.f93758c = Utf8.m88805i(str, this.f93756a, this.f93758c, iM88807k);
                    this.f93759d += iM88807k;
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f93759d -= this.f93758c - i5;
                this.f93758c = i5;
                inefficientWriteStringNoTag(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i4) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws IOException {
            m88280n(20);
            m88276j(i3, 0);
            m88277k(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            m88280n(5);
            m88277k(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws IOException {
            m88280n(20);
            m88276j(i3, 0);
            m88278l(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j3) throws IOException {
            m88280n(10);
            m88278l(j3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class HeapNioEncoder extends ArrayEncoder {

        /* JADX INFO: renamed from: e */
        private final ByteBuffer f93765e;

        /* JADX INFO: renamed from: f */
        private int f93766f;

        HeapNioEncoder(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.f93765e = byteBuffer;
            this.f93766f = byteBuffer.position();
        }

        @Override // com.google.protobuf.CodedOutputStream.ArrayEncoder, com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.m88423d(this.f93765e, this.f93766f + getTotalBytesWritten());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }

        OutOfSpaceException(Throwable th) {
            super(MESSAGE, th);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class OutputStreamEncoder extends AbstractBufferedEncoder {

        /* JADX INFO: renamed from: e */
        private final OutputStream f93767e;

        OutputStreamEncoder(OutputStream outputStream, int i3) {
            super(i3);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f93767e = outputStream;
        }

        /* JADX INFO: renamed from: m */
        private void m88281m() throws IOException {
            this.f93767e.write(this.f93756a, 0, this.f93758c);
            this.f93758c = 0;
        }

        /* JADX INFO: renamed from: n */
        private void m88282n(int i3) throws IOException {
            if (this.f93757b - this.f93758c < i3) {
                m88281m();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.f93758c > 0) {
                m88281m();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b3) throws IOException {
            if (this.f93758c == this.f93757b) {
                m88281m();
            }
            m88272f(b3);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i3 = this.f93757b;
            int i4 = this.f93758c;
            if (i3 - i4 >= iRemaining) {
                byteBuffer.get(this.f93756a, i4, iRemaining);
                this.f93758c += iRemaining;
                this.f93759d += iRemaining;
                return;
            }
            int i5 = i3 - i4;
            byteBuffer.get(this.f93756a, i4, i5);
            int i6 = iRemaining - i5;
            this.f93758c = this.f93757b;
            this.f93759d += i5;
            m88281m();
            while (true) {
                int i7 = this.f93757b;
                if (i6 <= i7) {
                    byteBuffer.get(this.f93756a, 0, i6);
                    this.f93758c = i6;
                    this.f93759d += i6;
                    return;
                } else {
                    byteBuffer.get(this.f93756a, 0, i7);
                    this.f93767e.write(this.f93756a, 0, this.f93757b);
                    int i8 = this.f93757b;
                    i6 -= i8;
                    this.f93759d += i8;
                }
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) throws IOException {
            int i5 = this.f93757b;
            int i6 = this.f93758c;
            if (i5 - i6 >= i4) {
                System.arraycopy(bArr, i3, this.f93756a, i6, i4);
                this.f93758c += i4;
                this.f93759d += i4;
                return;
            }
            int i7 = i5 - i6;
            System.arraycopy(bArr, i3, this.f93756a, i6, i7);
            int i8 = i3 + i7;
            int i9 = i4 - i7;
            this.f93758c = this.f93757b;
            this.f93759d += i7;
            m88281m();
            if (i9 <= this.f93757b) {
                System.arraycopy(bArr, i8, this.f93756a, 0, i9);
                this.f93758c = i9;
            } else {
                this.f93767e.write(bArr, i8, i9);
            }
            this.f93759d += i9;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws IOException {
            m88282n(11);
            m88276j(i3, 0);
            m88272f(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i4, i5);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws IOException {
            writeUInt32NoTag(i4);
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws IOException {
            m88282n(14);
            m88276j(i3, 5);
            m88273g(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            m88282n(4);
            m88273g(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws IOException {
            m88282n(18);
            m88276j(i3, 1);
            m88274h(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j3) throws IOException {
            m88282n(8);
            m88274h(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws IOException {
            m88282n(20);
            m88276j(i3, 0);
            m88275i(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) throws IOException {
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.m88420a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iM88807k;
            try {
                int length = str.length() * 3;
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
                int i3 = iComputeUInt32SizeNoTag + length;
                int i4 = this.f93757b;
                if (i3 > i4) {
                    byte[] bArr = new byte[length];
                    int iM88805i = Utf8.m88805i(str, bArr, 0, length);
                    writeUInt32NoTag(iM88805i);
                    writeLazy(bArr, 0, iM88805i);
                    return;
                }
                if (i3 > i4 - this.f93758c) {
                    m88281m();
                }
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                int i5 = this.f93758c;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i6 = i5 + iComputeUInt32SizeNoTag2;
                        this.f93758c = i6;
                        int iM88805i2 = Utf8.m88805i(str, this.f93756a, i6, this.f93757b - i6);
                        this.f93758c = i5;
                        iM88807k = (iM88805i2 - i5) - iComputeUInt32SizeNoTag2;
                        m88277k(iM88807k);
                        this.f93758c = iM88805i2;
                    } else {
                        iM88807k = Utf8.m88807k(str);
                        m88277k(iM88807k);
                        this.f93758c = Utf8.m88805i(str, this.f93756a, this.f93758c, iM88807k);
                    }
                    this.f93759d += iM88807k;
                } catch (Utf8.UnpairedSurrogateException e3) {
                    this.f93759d -= this.f93758c - i5;
                    this.f93758c = i5;
                    throw e3;
                } catch (ArrayIndexOutOfBoundsException e4) {
                    throw new OutOfSpaceException(e4);
                }
            } catch (Utf8.UnpairedSurrogateException e5) {
                inefficientWriteStringNoTag(str, e5);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i4) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws IOException {
            m88282n(20);
            m88276j(i3, 0);
            m88277k(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            m88282n(5);
            m88277k(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws IOException {
            m88282n(20);
            m88276j(i3, 0);
            m88278l(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j3) throws IOException {
            m88282n(10);
            m88278l(j3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class SafeDirectNioEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f93768a;

        /* JADX INFO: renamed from: b */
        private final ByteBuffer f93769b;

        /* JADX INFO: renamed from: c */
        private final int f93770c;

        SafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.f93768a = byteBuffer;
            this.f93769b = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f93770c = byteBuffer.position();
        }

        /* JADX INFO: renamed from: f */
        private void m88283f(String str) throws OutOfSpaceException {
            try {
                Utf8.m88806j(str, this.f93769b);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.m88423d(this.f93768a, this.f93769b.position());
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.f93769b.position() - this.f93770c;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.f93769b.remaining();
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b3) throws OutOfSpaceException {
            try {
                this.f93769b.put(b3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                this.f93769b.put(byteBuffer);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            try {
                this.f93769b.put(bArr, i3, i4);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            } catch (BufferOverflowException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            writeTag(i3, 0);
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws OutOfSpaceException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i4, i5);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(i4);
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 5);
            writeFixed32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws OutOfSpaceException {
            try {
                this.f93769b.putInt(i3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 1);
            writeFixed64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j3) throws OutOfSpaceException {
            try {
                this.f93769b.putLong(j3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws OutOfSpaceException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessage(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws OutOfSpaceException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.m88420a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iPosition = this.f93769b.position();
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iPosition2 = this.f93769b.position() + iComputeUInt32SizeNoTag2;
                    Java8Compatibility.m88423d(this.f93769b, iPosition2);
                    m88283f(str);
                    int iPosition3 = this.f93769b.position();
                    Java8Compatibility.m88423d(this.f93769b, iPosition);
                    writeUInt32NoTag(iPosition3 - iPosition2);
                    Java8Compatibility.m88423d(this.f93769b, iPosition3);
                } else {
                    writeUInt32NoTag(Utf8.m88807k(str));
                    m88283f(str);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                Java8Compatibility.m88423d(this.f93769b, iPosition);
                inefficientWriteStringNoTag(str, e3);
            } catch (IllegalArgumentException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws OutOfSpaceException {
            while ((i3 & (-128)) != 0) {
                try {
                    this.f93769b.put((byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                } catch (BufferOverflowException e3) {
                    throw new OutOfSpaceException(e3);
                }
            }
            this.f93769b.put((byte) i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j3) throws OutOfSpaceException {
            while (((-128) & j3) != 0) {
                try {
                    this.f93769b.put((byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                } catch (BufferOverflowException e3) {
                    throw new OutOfSpaceException(e3);
                }
            }
            this.f93769b.put((byte) j3);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class UnsafeDirectNioEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f93771a;

        /* JADX INFO: renamed from: b */
        private final ByteBuffer f93772b;

        /* JADX INFO: renamed from: c */
        private final long f93773c;

        /* JADX INFO: renamed from: d */
        private final long f93774d;

        /* JADX INFO: renamed from: e */
        private final long f93775e;

        /* JADX INFO: renamed from: f */
        private final long f93776f;

        /* JADX INFO: renamed from: g */
        private long f93777g;

        UnsafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.f93771a = byteBuffer;
            this.f93772b = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jM88756k = UnsafeUtil.m88756k(byteBuffer);
            this.f93773c = jM88756k;
            long jPosition = ((long) byteBuffer.position()) + jM88756k;
            this.f93774d = jPosition;
            long jLimit = jM88756k + ((long) byteBuffer.limit());
            this.f93775e = jLimit;
            this.f93776f = jLimit - 10;
            this.f93777g = jPosition;
        }

        /* JADX INFO: renamed from: f */
        private int m88284f(long j3) {
            return (int) (j3 - this.f93773c);
        }

        /* JADX INFO: renamed from: g */
        static boolean m88285g() {
            return UnsafeUtil.m88729K();
        }

        /* JADX INFO: renamed from: h */
        private void m88286h(long j3) {
            Java8Compatibility.m88423d(this.f93772b, m88284f(j3));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.m88423d(this.f93771a, m88284f(this.f93777g));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.f93777g - this.f93774d);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.f93775e - this.f93777g);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b3) throws OutOfSpaceException {
            long j3 = this.f93777g;
            if (j3 >= this.f93775e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f93777g), Long.valueOf(this.f93775e), 1));
            }
            this.f93777g = 1 + j3;
            UnsafeUtil.m88735Q(j3, b3);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                int iRemaining = byteBuffer.remaining();
                m88286h(this.f93777g);
                this.f93772b.put(byteBuffer);
                this.f93777g += (long) iRemaining;
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            if (bArr != null && i3 >= 0 && i4 >= 0 && bArr.length - i4 >= i3) {
                long j3 = i4;
                long j4 = this.f93775e - j3;
                long j5 = this.f93777g;
                if (j4 >= j5) {
                    UnsafeUtil.m88762q(bArr, i3, j5, j3);
                    this.f93777g += j3;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f93777g), Long.valueOf(this.f93775e), Integer.valueOf(i4)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            writeTag(i3, 0);
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws OutOfSpaceException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i4, i5);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(i4);
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 5);
            writeFixed32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) {
            this.f93772b.putInt(m88284f(this.f93777g), i3);
            this.f93777g += 4;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 1);
            writeFixed64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j3) {
            this.f93772b.putLong(m88284f(this.f93777g), j3);
            this.f93777g += 8;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws OutOfSpaceException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            write(bArr, i3, i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessage(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.mo88537a(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws OutOfSpaceException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.m88420a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            long j3 = this.f93777g;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iM88284f = m88284f(this.f93777g) + iComputeUInt32SizeNoTag2;
                    Java8Compatibility.m88423d(this.f93772b, iM88284f);
                    Utf8.m88806j(str, this.f93772b);
                    int iPosition = this.f93772b.position() - iM88284f;
                    writeUInt32NoTag(iPosition);
                    this.f93777g += (long) iPosition;
                } else {
                    int iM88807k = Utf8.m88807k(str);
                    writeUInt32NoTag(iM88807k);
                    m88286h(this.f93777g);
                    Utf8.m88806j(str, this.f93772b);
                    this.f93777g += (long) iM88807k;
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f93777g = j3;
                m88286h(j3);
                inefficientWriteStringNoTag(str, e3);
            } catch (IllegalArgumentException e4) {
                throw new OutOfSpaceException(e4);
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(e5);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i4) throws OutOfSpaceException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt32NoTag(i4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws OutOfSpaceException {
            if (this.f93777g <= this.f93776f) {
                while ((i3 & (-128)) != 0) {
                    long j3 = this.f93777g;
                    this.f93777g = j3 + 1;
                    UnsafeUtil.m88735Q(j3, (byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                }
                long j4 = this.f93777g;
                this.f93777g = 1 + j4;
                UnsafeUtil.m88735Q(j4, (byte) i3);
                return;
            }
            while (true) {
                long j5 = this.f93777g;
                if (j5 >= this.f93775e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f93777g), Long.valueOf(this.f93775e), 1));
                }
                if ((i3 & (-128)) == 0) {
                    this.f93777g = 1 + j5;
                    UnsafeUtil.m88735Q(j5, (byte) i3);
                    return;
                } else {
                    this.f93777g = j5 + 1;
                    UnsafeUtil.m88735Q(j5, (byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                }
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            writeTag(i3, 0);
            writeUInt64NoTag(j3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j3) throws OutOfSpaceException {
            if (this.f93777g <= this.f93776f) {
                while ((j3 & (-128)) != 0) {
                    long j4 = this.f93777g;
                    this.f93777g = j4 + 1;
                    UnsafeUtil.m88735Q(j4, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
                long j5 = this.f93777g;
                this.f93777g = 1 + j5;
                UnsafeUtil.m88735Q(j5, (byte) j3);
                return;
            }
            while (true) {
                long j6 = this.f93777g;
                if (j6 >= this.f93775e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f93777g), Long.valueOf(this.f93775e), 1));
                }
                if ((j3 & (-128)) == 0) {
                    this.f93777g = 1 + j6;
                    UnsafeUtil.m88735Q(j6, (byte) j3);
                    return;
                } else {
                    this.f93777g = j6 + 1;
                    UnsafeUtil.m88735Q(j6, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
            }
        }
    }

    private CodedOutputStream() {
    }

    public static int computeBoolSize(int i3, boolean z2) {
        return computeTagSize(i3) + computeBoolSizeNoTag(z2);
    }

    public static int computeBoolSizeNoTag(boolean z2) {
        return 1;
    }

    public static int computeByteArraySize(int i3, byte[] bArr) {
        return computeTagSize(i3) + computeByteArraySizeNoTag(bArr);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return computeLengthDelimitedFieldSize(bArr.length);
    }

    public static int computeByteBufferSize(int i3, ByteBuffer byteBuffer) {
        return computeTagSize(i3) + computeByteBufferSizeNoTag(byteBuffer);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return computeLengthDelimitedFieldSize(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i3, ByteString byteString) {
        return computeTagSize(i3) + computeBytesSizeNoTag(byteString);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return computeLengthDelimitedFieldSize(byteString.size());
    }

    public static int computeDoubleSize(int i3, double d3) {
        return computeTagSize(i3) + computeDoubleSizeNoTag(d3);
    }

    public static int computeDoubleSizeNoTag(double d3) {
        return 8;
    }

    public static int computeEnumSize(int i3, int i4) {
        return computeTagSize(i3) + computeEnumSizeNoTag(i4);
    }

    public static int computeEnumSizeNoTag(int i3) {
        return computeInt32SizeNoTag(i3);
    }

    public static int computeFixed32Size(int i3, int i4) {
        return computeTagSize(i3) + computeFixed32SizeNoTag(i4);
    }

    public static int computeFixed32SizeNoTag(int i3) {
        return 4;
    }

    public static int computeFixed64Size(int i3, long j3) {
        return computeTagSize(i3) + computeFixed64SizeNoTag(j3);
    }

    public static int computeFixed64SizeNoTag(long j3) {
        return 8;
    }

    public static int computeFloatSize(int i3, float f3) {
        return computeTagSize(i3) + computeFloatSizeNoTag(f3);
    }

    public static int computeFloatSizeNoTag(float f3) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i3, MessageLite messageLite) {
        return (computeTagSize(i3) * 2) + messageLite.getSerializedSize();
    }

    @Deprecated
    static int computeGroupSize(int i3, MessageLite messageLite, Schema schema) {
        return (computeTagSize(i3) * 2) + computeGroupSizeNoTag(messageLite, schema);
    }

    @InlineMe
    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    @Deprecated
    static int computeGroupSizeNoTag(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).getSerializedSize(schema);
    }

    public static int computeInt32Size(int i3, int i4) {
        return computeTagSize(i3) + computeInt32SizeNoTag(i4);
    }

    public static int computeInt32SizeNoTag(int i3) {
        if (i3 >= 0) {
            return computeUInt32SizeNoTag(i3);
        }
        return 10;
    }

    public static int computeInt64Size(int i3, long j3) {
        return computeTagSize(i3) + computeInt64SizeNoTag(j3);
    }

    public static int computeInt64SizeNoTag(long j3) {
        return computeUInt64SizeNoTag(j3);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i3, LazyFieldLite lazyFieldLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i3) + computeLazyFieldSize(3, lazyFieldLite);
    }

    public static int computeLazyFieldSize(int i3, LazyFieldLite lazyFieldLite) {
        return computeTagSize(i3) + computeLazyFieldSizeNoTag(lazyFieldLite);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite) {
        return computeLengthDelimitedFieldSize(lazyFieldLite.getSerializedSize());
    }

    static int computeLengthDelimitedFieldSize(int i3) {
        return computeUInt32SizeNoTag(i3) + i3;
    }

    public static int computeMessageSetExtensionSize(int i3, MessageLite messageLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i3) + computeMessageSize(3, messageLite);
    }

    public static int computeMessageSize(int i3, MessageLite messageLite) {
        return computeTagSize(i3) + computeMessageSizeNoTag(messageLite);
    }

    static int computeMessageSize(int i3, MessageLite messageLite, Schema schema) {
        return computeTagSize(i3) + computeMessageSizeNoTag(messageLite, schema);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite) {
        return computeLengthDelimitedFieldSize(messageLite.getSerializedSize());
    }

    static int computeMessageSizeNoTag(MessageLite messageLite, Schema schema) {
        return computeLengthDelimitedFieldSize(((AbstractMessageLite) messageLite).getSerializedSize(schema));
    }

    static int computePreferredBufferSize(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    public static int computeRawMessageSetExtensionSize(int i3, ByteString byteString) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i3) + computeBytesSize(3, byteString);
    }

    @InlineMe
    @Deprecated
    public static int computeRawVarint32Size(int i3) {
        return computeUInt32SizeNoTag(i3);
    }

    @InlineMe
    @Deprecated
    public static int computeRawVarint64Size(long j3) {
        return computeUInt64SizeNoTag(j3);
    }

    public static int computeSFixed32Size(int i3, int i4) {
        return computeTagSize(i3) + computeSFixed32SizeNoTag(i4);
    }

    public static int computeSFixed32SizeNoTag(int i3) {
        return 4;
    }

    public static int computeSFixed64Size(int i3, long j3) {
        return computeTagSize(i3) + computeSFixed64SizeNoTag(j3);
    }

    public static int computeSFixed64SizeNoTag(long j3) {
        return 8;
    }

    public static int computeSInt32Size(int i3, int i4) {
        return computeTagSize(i3) + computeSInt32SizeNoTag(i4);
    }

    public static int computeSInt32SizeNoTag(int i3) {
        return computeUInt32SizeNoTag(encodeZigZag32(i3));
    }

    public static int computeSInt64Size(int i3, long j3) {
        return computeTagSize(i3) + computeSInt64SizeNoTag(j3);
    }

    public static int computeSInt64SizeNoTag(long j3) {
        return computeUInt64SizeNoTag(encodeZigZag64(j3));
    }

    public static int computeStringSize(int i3, String str) {
        return computeTagSize(i3) + computeStringSizeNoTag(str);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = Utf8.m88807k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.UTF_8).length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeTagSize(int i3) {
        return computeUInt32SizeNoTag(WireFormat.makeTag(i3, 0));
    }

    public static int computeUInt32Size(int i3, int i4) {
        return computeTagSize(i3) + computeUInt32SizeNoTag(i4);
    }

    public static int computeUInt32SizeNoTag(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeUInt64Size(int i3, long j3) {
        return computeTagSize(i3) + computeUInt64SizeNoTag(j3);
    }

    public static int computeUInt64SizeNoTag(long j3) {
        int i3;
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (j3 < 0) {
            return 10;
        }
        if (((-34359738368L) & j3) != 0) {
            j3 >>>= 28;
            i3 = 6;
        } else {
            i3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            i3 += 2;
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? i3 + 1 : i3;
    }

    public static int encodeZigZag32(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    public static long encodeZigZag64(long j3) {
        return (j3 >> 63) ^ (j3 << 1);
    }

    static CodedOutputStream newInstance(ByteOutput byteOutput, int i3) {
        if (i3 >= 0) {
            return new ByteOutputEncoder(byteOutput, i3);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i3) {
        return new OutputStreamEncoder(outputStream, i3);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new HeapNioEncoder(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return UnsafeDirectNioEncoder.m88285g() ? newUnsafeInstance(byteBuffer) : newSafeInstance(byteBuffer);
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i3) {
        return newInstance(byteBuffer);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i3, int i4) {
        return new ArrayEncoder(bArr, i3, i4);
    }

    static CodedOutputStream newSafeInstance(ByteBuffer byteBuffer) {
        return new SafeDirectNioEncoder(byteBuffer);
    }

    static CodedOutputStream newUnsafeInstance(ByteBuffer byteBuffer) {
        return new UnsafeDirectNioEncoder(byteBuffer);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    final void inefficientWriteStringNoTag(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.UTF_8);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e3) {
            throw new OutOfSpaceException(e3);
        }
    }

    boolean isSerializationDeterministic() {
        return this.serializationDeterministic;
    }

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte b3) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte[] bArr, int i3, int i4) throws IOException;

    public abstract void writeBool(int i3, boolean z2) throws IOException;

    public final void writeBoolNoTag(boolean z2) throws IOException {
        write(z2 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i3, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i3, byte[] bArr, int i4, int i5) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    abstract void writeByteArrayNoTag(byte[] bArr, int i3, int i4) throws IOException;

    public abstract void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i3, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i3, double d3) throws IOException {
        writeFixed64(i3, Double.doubleToRawLongBits(d3));
    }

    public final void writeDoubleNoTag(double d3) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d3));
    }

    public final void writeEnum(int i3, int i4) throws IOException {
        writeInt32(i3, i4);
    }

    public final void writeEnumNoTag(int i3) throws IOException {
        writeInt32NoTag(i3);
    }

    public abstract void writeFixed32(int i3, int i4) throws IOException;

    public abstract void writeFixed32NoTag(int i3) throws IOException;

    public abstract void writeFixed64(int i3, long j3) throws IOException;

    public abstract void writeFixed64NoTag(long j3) throws IOException;

    public final void writeFloat(int i3, float f3) throws IOException {
        writeFixed32(i3, Float.floatToRawIntBits(f3));
    }

    public final void writeFloatNoTag(float f3) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f3));
    }

    @Deprecated
    public final void writeGroup(int i3, MessageLite messageLite) throws IOException {
        writeTag(i3, 3);
        writeGroupNoTag(messageLite);
        writeTag(i3, 4);
    }

    @Deprecated
    final void writeGroup(int i3, MessageLite messageLite, Schema schema) throws IOException {
        writeTag(i3, 3);
        writeGroupNoTag(messageLite, schema);
        writeTag(i3, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite) throws IOException {
        messageLite.writeTo(this);
    }

    @Deprecated
    final void writeGroupNoTag(MessageLite messageLite, Schema schema) throws IOException {
        schema.mo88537a(messageLite, this.wrapper);
    }

    public abstract void writeInt32(int i3, int i4) throws IOException;

    public abstract void writeInt32NoTag(int i3) throws IOException;

    public final void writeInt64(int i3, long j3) throws IOException {
        writeUInt64(i3, j3);
    }

    public final void writeInt64NoTag(long j3) throws IOException {
        writeUInt64NoTag(j3);
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(byte[] bArr, int i3, int i4) throws IOException;

    public abstract void writeMessage(int i3, MessageLite messageLite) throws IOException;

    abstract void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite) throws IOException;

    abstract void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException;

    public final void writeRawByte(byte b3) throws IOException {
        write(b3);
    }

    public final void writeRawByte(int i3) throws IOException {
        write((byte) i3);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(byte[] bArr, int i3, int i4) throws IOException {
        write(bArr, i3, i4);
    }

    @InlineMe
    @Deprecated
    public final void writeRawLittleEndian32(int i3) throws IOException {
        writeFixed32NoTag(i3);
    }

    @InlineMe
    @Deprecated
    public final void writeRawLittleEndian64(long j3) throws IOException {
        writeFixed64NoTag(j3);
    }

    public abstract void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException;

    @InlineMe
    @Deprecated
    public final void writeRawVarint32(int i3) throws IOException {
        writeUInt32NoTag(i3);
    }

    @InlineMe
    @Deprecated
    public final void writeRawVarint64(long j3) throws IOException {
        writeUInt64NoTag(j3);
    }

    public final void writeSFixed32(int i3, int i4) throws IOException {
        writeFixed32(i3, i4);
    }

    public final void writeSFixed32NoTag(int i3) throws IOException {
        writeFixed32NoTag(i3);
    }

    public final void writeSFixed64(int i3, long j3) throws IOException {
        writeFixed64(i3, j3);
    }

    public final void writeSFixed64NoTag(long j3) throws IOException {
        writeFixed64NoTag(j3);
    }

    public final void writeSInt32(int i3, int i4) throws IOException {
        writeUInt32(i3, encodeZigZag32(i4));
    }

    public final void writeSInt32NoTag(int i3) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i3));
    }

    public final void writeSInt64(int i3, long j3) throws IOException {
        writeUInt64(i3, encodeZigZag64(j3));
    }

    public final void writeSInt64NoTag(long j3) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j3));
    }

    public abstract void writeString(int i3, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i3, int i4) throws IOException;

    public abstract void writeUInt32(int i3, int i4) throws IOException;

    public abstract void writeUInt32NoTag(int i3) throws IOException;

    public abstract void writeUInt64(int i3, long j3) throws IOException;

    public abstract void writeUInt64NoTag(long j3) throws IOException;
}
