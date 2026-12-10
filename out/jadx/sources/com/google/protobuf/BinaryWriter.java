package com.google.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
@CheckReturnValue
abstract class BinaryWriter extends ByteOutput implements Writer {

    /* JADX INFO: renamed from: a */
    private final BufferAllocator f93662a;

    /* JADX INFO: renamed from: b */
    private final int f93663b;

    /* JADX INFO: renamed from: c */
    final ArrayDeque f93664c;

    /* JADX INFO: renamed from: d */
    int f93665d;

    /* JADX INFO: renamed from: com.google.protobuf.BinaryWriter$1 */
    static /* synthetic */ class C123971 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f93666a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f93666a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93666a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93666a[WireFormat.FieldType.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93666a[WireFormat.FieldType.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93666a[WireFormat.FieldType.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93666a[WireFormat.FieldType.SFIXED32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93666a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f93666a[WireFormat.FieldType.SINT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f93666a[WireFormat.FieldType.SINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f93666a[WireFormat.FieldType.STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f93666a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f93666a[WireFormat.FieldType.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f93666a[WireFormat.FieldType.FLOAT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f93666a[WireFormat.FieldType.DOUBLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f93666a[WireFormat.FieldType.MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f93666a[WireFormat.FieldType.BYTES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f93666a[WireFormat.FieldType.ENUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class SafeDirectWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private ByteBuffer f93667e;

        /* JADX INFO: renamed from: f */
        private int f93668f;

        /* JADX INFO: renamed from: g */
        private int f93669g;

        /* JADX INFO: renamed from: Q */
        private int m88109Q() {
            return this.f93668f - this.f93669g;
        }

        /* JADX INFO: renamed from: S */
        private void m88110S() {
            m88112U(m88100h());
        }

        /* JADX INFO: renamed from: T */
        private void m88111T(int i3) {
            m88112U(m88101i(i3));
        }

        /* JADX INFO: renamed from: U */
        private void m88112U(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo87988d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferMo87990f = allocatedBuffer.mo87990f();
            if (!byteBufferMo87990f.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            m88129R();
            this.f93664c.addFirst(allocatedBuffer);
            this.f93667e = byteBufferMo87990f;
            Java8Compatibility.m88421b(byteBufferMo87990f, byteBufferMo87990f.capacity());
            Java8Compatibility.m88423d(this.f93667e, 0);
            this.f93667e.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.f93667e.limit() - 1;
            this.f93668f = iLimit;
            this.f93669g = iLimit;
        }

        /* JADX INFO: renamed from: W */
        private void m88113W(int i3) {
            ByteBuffer byteBuffer = this.f93667e;
            int i4 = this.f93669g;
            this.f93669g = i4 - 1;
            byteBuffer.put(i4, (byte) (i3 >>> 28));
            int i5 = this.f93669g;
            this.f93669g = i5 - 4;
            this.f93667e.putInt(i5 - 3, (i3 & 127) | 128 | ((((i3 >>> 21) & 127) | 128) << 24) | ((((i3 >>> 14) & 127) | 128) << 16) | ((((i3 >>> 7) & 127) | 128) << 8));
        }

        /* JADX INFO: renamed from: X */
        private void m88114X(int i3) {
            int i4 = this.f93669g;
            this.f93669g = i4 - 4;
            this.f93667e.putInt(i4 - 3, (i3 & 127) | 128 | ((266338304 & i3) << 3) | (((2080768 & i3) | 2097152) << 2) | (((i3 & 16256) | Http2.INITIAL_MAX_FRAME_SIZE) << 1));
        }

        /* JADX INFO: renamed from: Y */
        private void m88115Y(int i3) {
            ByteBuffer byteBuffer = this.f93667e;
            int i4 = this.f93669g;
            this.f93669g = i4 - 1;
            byteBuffer.put(i4, (byte) i3);
        }

        /* JADX INFO: renamed from: Z */
        private void m88116Z(int i3) {
            int i4 = this.f93669g - 3;
            this.f93669g = i4;
            this.f93667e.putInt(i4, (((i3 & 127) | 128) << 8) | ((2080768 & i3) << 10) | (((i3 & 16256) | Http2.INITIAL_MAX_FRAME_SIZE) << 9));
        }

        /* JADX INFO: renamed from: a0 */
        private void m88117a0(int i3) {
            int i4 = this.f93669g;
            this.f93669g = i4 - 2;
            this.f93667e.putShort(i4 - 1, (short) ((i3 & 127) | 128 | ((i3 & 16256) << 1)));
        }

        /* JADX INFO: renamed from: b0 */
        private void m88118b0(long j3) {
            int i3 = this.f93669g;
            this.f93669g = i3 - 8;
            this.f93667e.putLong(i3 - 7, (j3 & 127) | 128 | ((71494644084506624L & j3) << 7) | (((558551906910208L & j3) | 562949953421312L) << 6) | (((4363686772736L & j3) | 4398046511104L) << 5) | (((34091302912L & j3) | 34359738368L) << 4) | (((266338304 & j3) | 268435456) << 3) | (((2080768 & j3) | 2097152) << 2) | (((16256 & j3) | 16384) << 1));
        }

        /* JADX INFO: renamed from: c0 */
        private void m88119c0(long j3) {
            int i3 = this.f93669g;
            this.f93669g = i3 - 8;
            this.f93667e.putLong(i3 - 7, (j3 & 127) | 128 | (((71494644084506624L & j3) | 72057594037927936L) << 7) | (((558551906910208L & j3) | 562949953421312L) << 6) | (((4363686772736L & j3) | 4398046511104L) << 5) | (((34091302912L & j3) | 34359738368L) << 4) | (((266338304 & j3) | 268435456) << 3) | (((2080768 & j3) | 2097152) << 2) | (((16256 & j3) | 16384) << 1));
        }

        /* JADX INFO: renamed from: d0 */
        private void m88120d0(long j3) {
            int i3 = this.f93669g;
            this.f93669g = i3 - 5;
            this.f93667e.putLong(i3 - 7, (((j3 & 127) | 128) << 24) | ((34091302912L & j3) << 28) | (((266338304 & j3) | 268435456) << 27) | (((2080768 & j3) | 2097152) << 26) | (((16256 & j3) | 16384) << 25));
        }

        /* JADX INFO: renamed from: e0 */
        private void m88121e0(long j3) {
            m88114X((int) j3);
        }

        /* JADX INFO: renamed from: f0 */
        private void m88122f0(long j3) {
            ByteBuffer byteBuffer = this.f93667e;
            int i3 = this.f93669g;
            this.f93669g = i3 - 1;
            byteBuffer.put(i3, (byte) (j3 >>> 56));
            m88119c0(j3 & 72057594037927935L);
        }

        /* JADX INFO: renamed from: g0 */
        private void m88123g0(long j3) {
            m88115Y((int) j3);
        }

        /* JADX INFO: renamed from: h0 */
        private void m88124h0(long j3) {
            int i3 = this.f93669g - 7;
            this.f93669g = i3;
            this.f93667e.putLong(i3, (((j3 & 127) | 128) << 8) | ((558551906910208L & j3) << 14) | (((4363686772736L & j3) | 4398046511104L) << 13) | (((34091302912L & j3) | 34359738368L) << 12) | (((266338304 & j3) | 268435456) << 11) | (((2080768 & j3) | 2097152) << 10) | (((16256 & j3) | 16384) << 9));
        }

        /* JADX INFO: renamed from: i0 */
        private void m88125i0(long j3) {
            int i3 = this.f93669g;
            this.f93669g = i3 - 6;
            this.f93667e.putLong(i3 - 7, (((j3 & 127) | 128) << 16) | ((4363686772736L & j3) << 21) | (((34091302912L & j3) | 34359738368L) << 20) | (((266338304 & j3) | 268435456) << 19) | (((2080768 & j3) | 2097152) << 18) | (((16256 & j3) | 16384) << 17));
        }

        /* JADX INFO: renamed from: j0 */
        private void m88126j0(long j3) {
            ByteBuffer byteBuffer = this.f93667e;
            int i3 = this.f93669g;
            this.f93669g = i3 - 1;
            byteBuffer.put(i3, (byte) (j3 >>> 63));
            ByteBuffer byteBuffer2 = this.f93667e;
            int i4 = this.f93669g;
            this.f93669g = i4 - 1;
            byteBuffer2.put(i4, (byte) (((j3 >>> 56) & 127) | 128));
            m88119c0(j3 & 72057594037927935L);
        }

        /* JADX INFO: renamed from: k0 */
        private void m88127k0(long j3) {
            m88116Z((int) j3);
        }

        /* JADX INFO: renamed from: l0 */
        private void m88128l0(long j3) {
            m88117a0((int) j3);
        }

        private int spaceLeft() {
            return this.f93669g + 1;
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo88093E(int i3) {
            mo88095O(CodedOutputStream.encodeZigZag32(i3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: H */
        void mo88094H(long j3) {
            mo88096P(CodedOutputStream.encodeZigZag64(j3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: O */
        void mo88095O(int i3) {
            if ((i3 & (-128)) == 0) {
                m88115Y(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m88117a0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m88116Z(i3);
            } else if (((-268435456) & i3) == 0) {
                m88114X(i3);
            } else {
                m88113W(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo88096P(long j3) {
            switch (BinaryWriter.m88082g(j3)) {
                case 1:
                    m88123g0(j3);
                    break;
                case 2:
                    m88128l0(j3);
                    break;
                case 3:
                    m88127k0(j3);
                    break;
                case 4:
                    m88121e0(j3);
                    break;
                case 5:
                    m88120d0(j3);
                    break;
                case 6:
                    m88125i0(j3);
                    break;
                case 7:
                    m88124h0(j3);
                    break;
                case 8:
                    m88118b0(j3);
                    break;
                case 9:
                    m88122f0(j3);
                    break;
                case 10:
                    m88126j0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: R */
        void m88129R() {
            if (this.f93667e != null) {
                this.f93665d += m88109Q();
                Java8Compatibility.m88423d(this.f93667e, this.f93669g + 1);
                this.f93667e = null;
                this.f93669g = 0;
                this.f93668f = 0;
            }
        }

        /* JADX INFO: renamed from: V */
        void m88130V(String str) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            mo88104l(str.length());
            int length = str.length() - 1;
            this.f93669g -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f93667e.put(this.f93669g + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.f93669g--;
                return;
            }
            this.f93669g += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i5 = this.f93669g) >= 0) {
                    ByteBuffer byteBuffer = this.f93667e;
                    this.f93669g = i5 - 1;
                    byteBuffer.put(i5, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i4 = this.f93669g) > 0) {
                    ByteBuffer byteBuffer2 = this.f93667e;
                    this.f93669g = i4 - 1;
                    byteBuffer2.put(i4, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.f93667e;
                    int i6 = this.f93669g;
                    this.f93669g = i6 - 1;
                    byteBuffer3.put(i6, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i3 = this.f93669g) > 1) {
                    ByteBuffer byteBuffer4 = this.f93667e;
                    this.f93669g = i3 - 1;
                    byteBuffer4.put(i3, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.f93667e;
                    int i7 = this.f93669g;
                    this.f93669g = i7 - 1;
                    byteBuffer5.put(i7, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.f93667e;
                    int i8 = this.f93669g;
                    this.f93669g = i8 - 1;
                    byteBuffer6.put(i8, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.f93669g > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.f93667e;
                                int i9 = this.f93669g;
                                this.f93669g = i9 - 1;
                                byteBuffer7.put(i9, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.f93667e;
                                int i10 = this.f93669g;
                                this.f93669g = i10 - 1;
                                byteBuffer8.put(i10, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.f93667e;
                                int i11 = this.f93669g;
                                this.f93669g = i11 - 1;
                                byteBuffer9.put(i11, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.f93667e;
                                int i12 = this.f93669g;
                                this.f93669g = i12 - 1;
                                byteBuffer10.put(i12, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    mo88104l(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: c */
        public void mo88131c(int i3, Object obj, Schema schema) {
            writeTag(i3, 4);
            schema.mo88537a(obj, this);
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo88132e(int i3, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.mo88537a(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f93665d + m88109Q();
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        void mo88104l(int i3) {
            if (spaceLeft() < i3) {
                m88111T(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: m */
        void mo88105m(boolean z2) {
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo88106r(int i3) {
            int i4 = this.f93669g;
            this.f93669g = i4 - 4;
            this.f93667e.putInt(i4 - 3, i3);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: u */
        void mo88107u(long j3) {
            int i3 = this.f93669g;
            this.f93669g = i3 - 8;
            this.f93667e.putLong(i3 - 7, j3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b3) {
            ByteBuffer byteBuffer = this.f93667e;
            int i3 = this.f93669g;
            this.f93669g = i3 - 1;
            byteBuffer.put(i3, b3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                m88111T(iRemaining);
            }
            int i3 = this.f93669g - iRemaining;
            this.f93669g = i3;
            Java8Compatibility.m88423d(this.f93667e, i3 + 1);
            this.f93667e.put(byteBuffer);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                m88111T(i4);
            }
            int i5 = this.f93669g - i4;
            this.f93669g = i5;
            Java8Compatibility.m88423d(this.f93667e, i5 + 1);
            this.f93667e.put(bArr, i3, i4);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo88104l(6);
            write(z2 ? (byte) 1 : (byte) 0);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i3, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                mo88104l(10);
                mo88095O(byteString.size());
                writeTag(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeEndGroup(int i3) {
            writeTag(i3, 4);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo88104l(9);
            mo88106r(i4);
            writeTag(i3, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo88104l(13);
            mo88107u(j3);
            writeTag(i3, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo88104l(15);
            mo88108z(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f93665d += iRemaining;
                this.f93664c.addFirst(AllocatedBuffer.m87981i(byteBuffer));
                m88110S();
            } else {
                int i3 = this.f93669g - iRemaining;
                this.f93669g = i3;
                Java8Compatibility.m88423d(this.f93667e, i3 + 1);
                this.f93667e.put(byteBuffer);
            }
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                this.f93665d += i4;
                this.f93664c.addFirst(AllocatedBuffer.m87983k(bArr, i3, i4));
                m88110S();
            } else {
                int i5 = this.f93669g - i4;
                this.f93669g = i5;
                Java8Compatibility.m88423d(this.f93667e, i5 + 1);
                this.f93667e.put(bArr, i3, i4);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.m88553a().m88557e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo88104l(10);
            mo88093E(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo88104l(15);
            mo88094H(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeStartGroup(int i3) {
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i3, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            m88130V(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        void writeTag(int i3, int i4) {
            mo88095O(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo88104l(10);
            mo88095O(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo88104l(15);
            mo88096P(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo88108z(int i3) {
            if (i3 >= 0) {
                mo88095O(i3);
            } else {
                mo88096P(i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SafeHeapWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private AllocatedBuffer f93670e;

        /* JADX INFO: renamed from: f */
        private byte[] f93671f;

        /* JADX INFO: renamed from: g */
        private int f93672g;

        /* JADX INFO: renamed from: h */
        private int f93673h;

        /* JADX INFO: renamed from: i */
        private int f93674i;

        /* JADX INFO: renamed from: j */
        private int f93675j;

        /* JADX INFO: renamed from: k */
        private int f93676k;

        /* JADX INFO: renamed from: S */
        private void m88133S() {
            m88135U(m88102j());
        }

        /* JADX INFO: renamed from: T */
        private void m88134T(int i3) {
            m88135U(m88103k(i3));
        }

        /* JADX INFO: renamed from: U */
        private void m88135U(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo87987c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            m88152R();
            this.f93664c.addFirst(allocatedBuffer);
            this.f93670e = allocatedBuffer;
            this.f93671f = allocatedBuffer.mo87985a();
            int iMo87986b = allocatedBuffer.mo87986b();
            this.f93673h = allocatedBuffer.mo87989e() + iMo87986b;
            int iMo87991g = iMo87986b + allocatedBuffer.mo87991g();
            this.f93672g = iMo87991g;
            this.f93674i = iMo87991g - 1;
            int i3 = this.f93673h - 1;
            this.f93675j = i3;
            this.f93676k = i3;
        }

        /* JADX INFO: renamed from: W */
        private void m88136W(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            int i5 = i4 - 1;
            this.f93676k = i5;
            bArr[i4] = (byte) (i3 >>> 28);
            int i6 = i4 - 2;
            this.f93676k = i6;
            bArr[i5] = (byte) (((i3 >>> 21) & 127) | 128);
            int i7 = i4 - 3;
            this.f93676k = i7;
            bArr[i6] = (byte) (((i3 >>> 14) & 127) | 128);
            int i8 = i4 - 4;
            this.f93676k = i8;
            bArr[i7] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f93676k = i4 - 5;
            bArr[i8] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: X */
        private void m88137X(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            int i5 = i4 - 1;
            this.f93676k = i5;
            bArr[i4] = (byte) (i3 >>> 21);
            int i6 = i4 - 2;
            this.f93676k = i6;
            bArr[i5] = (byte) (((i3 >>> 14) & 127) | 128);
            int i7 = i4 - 3;
            this.f93676k = i7;
            bArr[i6] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f93676k = i4 - 4;
            bArr[i7] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: Y */
        private void m88138Y(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            this.f93676k = i4 - 1;
            bArr[i4] = (byte) i3;
        }

        /* JADX INFO: renamed from: Z */
        private void m88139Z(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            int i5 = i4 - 1;
            this.f93676k = i5;
            bArr[i4] = (byte) (i3 >>> 14);
            int i6 = i4 - 2;
            this.f93676k = i6;
            bArr[i5] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f93676k = i4 - 3;
            bArr[i6] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: a0 */
        private void m88140a0(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            int i5 = i4 - 1;
            this.f93676k = i5;
            bArr[i4] = (byte) (i3 >>> 7);
            this.f93676k = i4 - 2;
            bArr[i5] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: b0 */
        private void m88141b0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 49);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 42) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 35) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 28) & 127) | 128);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((j3 >>> 21) & 127) | 128);
            int i9 = i3 - 6;
            this.f93676k = i9;
            bArr[i8] = (byte) (((j3 >>> 14) & 127) | 128);
            int i10 = i3 - 7;
            this.f93676k = i10;
            bArr[i9] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 8;
            bArr[i10] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: c0 */
        private void m88142c0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 28);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 21) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 14) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 5;
            bArr[i7] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: d0 */
        private void m88143d0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 21);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 14) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 4;
            bArr[i6] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: e0 */
        private void m88144e0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 56);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 49) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 42) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 35) & 127) | 128);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((j3 >>> 28) & 127) | 128);
            int i9 = i3 - 6;
            this.f93676k = i9;
            bArr[i8] = (byte) (((j3 >>> 21) & 127) | 128);
            int i10 = i3 - 7;
            this.f93676k = i10;
            bArr[i9] = (byte) (((j3 >>> 14) & 127) | 128);
            int i11 = i3 - 8;
            this.f93676k = i11;
            bArr[i10] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 9;
            bArr[i11] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: f0 */
        private void m88145f0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            this.f93676k = i3 - 1;
            bArr[i3] = (byte) j3;
        }

        /* JADX INFO: renamed from: g0 */
        private void m88146g0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 42);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 35) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 28) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 21) & 127) | 128);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((j3 >>> 14) & 127) | 128);
            int i9 = i3 - 6;
            this.f93676k = i9;
            bArr[i8] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 7;
            bArr[i9] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: h0 */
        private void m88147h0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 35);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 28) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 21) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 14) & 127) | 128);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 6;
            bArr[i8] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: i0 */
        private void m88148i0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 63);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 56) & 127) | 128);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((j3 >>> 49) & 127) | 128);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((j3 >>> 42) & 127) | 128);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((j3 >>> 35) & 127) | 128);
            int i9 = i3 - 6;
            this.f93676k = i9;
            bArr[i8] = (byte) (((j3 >>> 28) & 127) | 128);
            int i10 = i3 - 7;
            this.f93676k = i10;
            bArr[i9] = (byte) (((j3 >>> 21) & 127) | 128);
            int i11 = i3 - 8;
            this.f93676k = i11;
            bArr[i10] = (byte) (((j3 >>> 14) & 127) | 128);
            int i12 = i3 - 9;
            this.f93676k = i12;
            bArr[i11] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 10;
            bArr[i12] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: j0 */
        private void m88149j0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (((int) j3) >>> 14);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f93676k = i3 - 3;
            bArr[i5] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: k0 */
        private void m88150k0(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (j3 >>> 7);
            this.f93676k = i3 - 2;
            bArr[i4] = (byte) ((((int) j3) & 127) | 128);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo88093E(int i3) {
            mo88095O(CodedOutputStream.encodeZigZag32(i3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: H */
        void mo88094H(long j3) {
            mo88096P(CodedOutputStream.encodeZigZag64(j3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: O */
        void mo88095O(int i3) {
            if ((i3 & (-128)) == 0) {
                m88138Y(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m88140a0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m88139Z(i3);
            } else if (((-268435456) & i3) == 0) {
                m88137X(i3);
            } else {
                m88136W(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo88096P(long j3) {
            switch (BinaryWriter.m88082g(j3)) {
                case 1:
                    m88145f0(j3);
                    break;
                case 2:
                    m88150k0(j3);
                    break;
                case 3:
                    m88149j0(j3);
                    break;
                case 4:
                    m88143d0(j3);
                    break;
                case 5:
                    m88142c0(j3);
                    break;
                case 6:
                    m88147h0(j3);
                    break;
                case 7:
                    m88146g0(j3);
                    break;
                case 8:
                    m88141b0(j3);
                    break;
                case 9:
                    m88144e0(j3);
                    break;
                case 10:
                    m88148i0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: Q */
        int m88151Q() {
            return this.f93675j - this.f93676k;
        }

        /* JADX INFO: renamed from: R */
        void m88152R() {
            if (this.f93670e != null) {
                this.f93665d += m88151Q();
                AllocatedBuffer allocatedBuffer = this.f93670e;
                allocatedBuffer.mo87992h((this.f93676k - allocatedBuffer.mo87986b()) + 1);
                this.f93670e = null;
                this.f93676k = 0;
                this.f93675j = 0;
            }
        }

        /* JADX INFO: renamed from: V */
        void m88153V(String str) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            mo88104l(str.length());
            int length = str.length() - 1;
            this.f93676k -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f93671f[this.f93676k + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.f93676k--;
                return;
            }
            this.f93676k += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i5 = this.f93676k) > this.f93674i) {
                    byte[] bArr = this.f93671f;
                    this.f93676k = i5 - 1;
                    bArr[i5] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i4 = this.f93676k) > this.f93672g) {
                    byte[] bArr2 = this.f93671f;
                    int i6 = i4 - 1;
                    this.f93676k = i6;
                    bArr2[i4] = (byte) ((cCharAt2 & '?') | 128);
                    this.f93676k = i4 - 2;
                    bArr2[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i3 = this.f93676k) > this.f93672g + 1) {
                    byte[] bArr3 = this.f93671f;
                    int i7 = i3 - 1;
                    this.f93676k = i7;
                    bArr3[i3] = (byte) ((cCharAt2 & '?') | 128);
                    int i8 = i3 - 2;
                    this.f93676k = i8;
                    bArr3[i7] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.f93676k = i3 - 3;
                    bArr3[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.f93676k > this.f93672g + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f93671f;
                                int i9 = this.f93676k;
                                int i10 = i9 - 1;
                                this.f93676k = i10;
                                bArr4[i9] = (byte) ((codePoint & 63) | 128);
                                int i11 = i9 - 2;
                                this.f93676k = i11;
                                bArr4[i10] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i12 = i9 - 3;
                                this.f93676k = i12;
                                bArr4[i11] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.f93676k = i9 - 4;
                                bArr4[i12] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    mo88104l(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: c */
        public void mo88131c(int i3, Object obj, Schema schema) {
            writeTag(i3, 4);
            schema.mo88537a(obj, this);
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo88132e(int i3, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.mo88537a(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f93665d + m88151Q();
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        void mo88104l(int i3) {
            if (spaceLeft() < i3) {
                m88134T(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: m */
        void mo88105m(boolean z2) {
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo88106r(int i3) {
            byte[] bArr = this.f93671f;
            int i4 = this.f93676k;
            int i5 = i4 - 1;
            this.f93676k = i5;
            bArr[i4] = (byte) ((i3 >> 24) & 255);
            int i6 = i4 - 2;
            this.f93676k = i6;
            bArr[i5] = (byte) ((i3 >> 16) & 255);
            int i7 = i4 - 3;
            this.f93676k = i7;
            bArr[i6] = (byte) ((i3 >> 8) & 255);
            this.f93676k = i4 - 4;
            bArr[i7] = (byte) (i3 & 255);
        }

        int spaceLeft() {
            return this.f93676k - this.f93674i;
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: u */
        void mo88107u(long j3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            int i4 = i3 - 1;
            this.f93676k = i4;
            bArr[i3] = (byte) (((int) (j3 >> 56)) & 255);
            int i5 = i3 - 2;
            this.f93676k = i5;
            bArr[i4] = (byte) (((int) (j3 >> 48)) & 255);
            int i6 = i3 - 3;
            this.f93676k = i6;
            bArr[i5] = (byte) (((int) (j3 >> 40)) & 255);
            int i7 = i3 - 4;
            this.f93676k = i7;
            bArr[i6] = (byte) (((int) (j3 >> 32)) & 255);
            int i8 = i3 - 5;
            this.f93676k = i8;
            bArr[i7] = (byte) (((int) (j3 >> 24)) & 255);
            int i9 = i3 - 6;
            this.f93676k = i9;
            bArr[i8] = (byte) (((int) (j3 >> 16)) & 255);
            int i10 = i3 - 7;
            this.f93676k = i10;
            bArr[i9] = (byte) (((int) (j3 >> 8)) & 255);
            this.f93676k = i3 - 8;
            bArr[i10] = (byte) (((int) j3) & 255);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b3) {
            byte[] bArr = this.f93671f;
            int i3 = this.f93676k;
            this.f93676k = i3 - 1;
            bArr[i3] = b3;
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                m88134T(iRemaining);
            }
            int i3 = this.f93676k - iRemaining;
            this.f93676k = i3;
            byteBuffer.get(this.f93671f, i3 + 1, iRemaining);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                m88134T(i4);
            }
            int i5 = this.f93676k - i4;
            this.f93676k = i5;
            System.arraycopy(bArr, i3, this.f93671f, i5 + 1, i4);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo88104l(6);
            write(z2 ? (byte) 1 : (byte) 0);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i3, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                mo88104l(10);
                mo88095O(byteString.size());
                writeTag(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeEndGroup(int i3) {
            writeTag(i3, 4);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo88104l(9);
            mo88106r(i4);
            writeTag(i3, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo88104l(13);
            mo88107u(j3);
            writeTag(i3, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo88104l(15);
            mo88108z(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f93665d += iRemaining;
                this.f93664c.addFirst(AllocatedBuffer.m87981i(byteBuffer));
                m88133S();
            }
            int i3 = this.f93676k - iRemaining;
            this.f93676k = i3;
            byteBuffer.get(this.f93671f, i3 + 1, iRemaining);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                this.f93665d += i4;
                this.f93664c.addFirst(AllocatedBuffer.m87983k(bArr, i3, i4));
                m88133S();
            } else {
                int i5 = this.f93676k - i4;
                this.f93676k = i5;
                System.arraycopy(bArr, i3, this.f93671f, i5 + 1, i4);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.m88553a().m88557e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo88104l(10);
            mo88093E(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo88104l(15);
            mo88094H(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeStartGroup(int i3) {
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i3, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            m88153V(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        void writeTag(int i3, int i4) {
            mo88095O(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo88104l(10);
            mo88095O(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo88104l(15);
            mo88096P(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo88108z(int i3) {
            if (i3 >= 0) {
                mo88095O(i3);
            } else {
                mo88096P(i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class UnsafeDirectWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private ByteBuffer f93677e;

        /* JADX INFO: renamed from: f */
        private long f93678f;

        /* JADX INFO: renamed from: g */
        private long f93679g;

        /* JADX INFO: renamed from: h */
        private long f93680h;

        /* JADX INFO: renamed from: Q */
        private int m88154Q() {
            return (int) (this.f93680h - this.f93678f);
        }

        /* JADX INFO: renamed from: R */
        private int m88155R() {
            return (int) (this.f93679g - this.f93680h);
        }

        /* JADX INFO: renamed from: T */
        private void m88156T() {
            m88158V(m88100h());
        }

        /* JADX INFO: renamed from: U */
        private void m88157U(int i3) {
            m88158V(m88101i(i3));
        }

        /* JADX INFO: renamed from: V */
        private void m88158V(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo87988d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferMo87990f = allocatedBuffer.mo87990f();
            if (!byteBufferMo87990f.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            m88174S();
            this.f93664c.addFirst(allocatedBuffer);
            this.f93677e = byteBufferMo87990f;
            Java8Compatibility.m88421b(byteBufferMo87990f, byteBufferMo87990f.capacity());
            Java8Compatibility.m88423d(this.f93677e, 0);
            long jM88756k = UnsafeUtil.m88756k(this.f93677e);
            this.f93678f = jM88756k;
            long jLimit = jM88756k + ((long) (this.f93677e.limit() - 1));
            this.f93679g = jLimit;
            this.f93680h = jLimit;
        }

        /* JADX INFO: renamed from: X */
        private void m88159X(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) (i3 >>> 28));
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (((i3 >>> 21) & 127) | 128));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((i3 >>> 14) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((i3 >>> 7) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: Y */
        private void m88160Y(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) (i3 >>> 21));
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (((i3 >>> 14) & 127) | 128));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((i3 >>> 7) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: Z */
        private void m88161Z(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) i3);
        }

        /* JADX INFO: renamed from: a0 */
        private void m88162a0(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) (i3 >>> 14));
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (((i3 >>> 7) & 127) | 128));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: b0 */
        private void m88163b0(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) (i3 >>> 7));
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: c0 */
        private void m88164c0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 49));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 42) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 35) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 28) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((j3 >>> 21) & 127) | 128));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) (((j3 >>> 14) & 127) | 128));
            long j10 = this.f93680h;
            this.f93680h = j10 - 1;
            UnsafeUtil.m88735Q(j10, (byte) (((j3 >>> 7) & 127) | 128));
            long j11 = this.f93680h;
            this.f93680h = j11 - 1;
            UnsafeUtil.m88735Q(j11, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: d0 */
        private void m88165d0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 28));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 21) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 14) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 7) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: e0 */
        private void m88166e0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 21));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 14) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 7) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: f0 */
        private void m88167f0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 56));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 49) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 42) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 35) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((j3 >>> 28) & 127) | 128));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) (((j3 >>> 21) & 127) | 128));
            long j10 = this.f93680h;
            this.f93680h = j10 - 1;
            UnsafeUtil.m88735Q(j10, (byte) (((j3 >>> 14) & 127) | 128));
            long j11 = this.f93680h;
            this.f93680h = j11 - 1;
            UnsafeUtil.m88735Q(j11, (byte) (((j3 >>> 7) & 127) | 128));
            long j12 = this.f93680h;
            this.f93680h = j12 - 1;
            UnsafeUtil.m88735Q(j12, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: g0 */
        private void m88168g0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) j3);
        }

        /* JADX INFO: renamed from: h0 */
        private void m88169h0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 42));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 35) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 28) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 21) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((j3 >>> 14) & 127) | 128));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) (((j3 >>> 7) & 127) | 128));
            long j10 = this.f93680h;
            this.f93680h = j10 - 1;
            UnsafeUtil.m88735Q(j10, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: i0 */
        private void m88170i0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 35));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 28) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 21) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 14) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((j3 >>> 7) & 127) | 128));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: j0 */
        private void m88171j0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 63));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 56) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((j3 >>> 49) & 127) | 128));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((j3 >>> 42) & 127) | 128));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((j3 >>> 35) & 127) | 128));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) (((j3 >>> 28) & 127) | 128));
            long j10 = this.f93680h;
            this.f93680h = j10 - 1;
            UnsafeUtil.m88735Q(j10, (byte) (((j3 >>> 21) & 127) | 128));
            long j11 = this.f93680h;
            this.f93680h = j11 - 1;
            UnsafeUtil.m88735Q(j11, (byte) (((j3 >>> 14) & 127) | 128));
            long j12 = this.f93680h;
            this.f93680h = j12 - 1;
            UnsafeUtil.m88735Q(j12, (byte) (((j3 >>> 7) & 127) | 128));
            long j13 = this.f93680h;
            this.f93680h = j13 - 1;
            UnsafeUtil.m88735Q(j13, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: k0 */
        private void m88172k0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (((int) j3) >>> 14));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((j3 >>> 7) & 127) | 128));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: l0 */
        private void m88173l0(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (j3 >>> 7));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) ((((int) j3) & 127) | 128));
        }

        private int spaceLeft() {
            return m88154Q() + 1;
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo88093E(int i3) {
            mo88095O(CodedOutputStream.encodeZigZag32(i3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: H */
        void mo88094H(long j3) {
            mo88096P(CodedOutputStream.encodeZigZag64(j3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: O */
        void mo88095O(int i3) {
            if ((i3 & (-128)) == 0) {
                m88161Z(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m88163b0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m88162a0(i3);
            } else if (((-268435456) & i3) == 0) {
                m88160Y(i3);
            } else {
                m88159X(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo88096P(long j3) {
            switch (BinaryWriter.m88082g(j3)) {
                case 1:
                    m88168g0(j3);
                    break;
                case 2:
                    m88173l0(j3);
                    break;
                case 3:
                    m88172k0(j3);
                    break;
                case 4:
                    m88166e0(j3);
                    break;
                case 5:
                    m88165d0(j3);
                    break;
                case 6:
                    m88170i0(j3);
                    break;
                case 7:
                    m88169h0(j3);
                    break;
                case 8:
                    m88164c0(j3);
                    break;
                case 9:
                    m88167f0(j3);
                    break;
                case 10:
                    m88171j0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: S */
        void m88174S() {
            if (this.f93677e != null) {
                this.f93665d += m88155R();
                Java8Compatibility.m88423d(this.f93677e, m88154Q() + 1);
                this.f93677e = null;
                this.f93680h = 0L;
                this.f93679g = 0L;
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0044  */
        /* JADX WARN: Code duplicated, block: B:19:0x0048  */
        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Code duplicated, block: B:22:0x006b  */
        /* JADX WARN: Code duplicated, block: B:24:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x0075  */
        /* JADX WARN: Code duplicated, block: B:28:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:37:0x0108  */
        /* JADX WARN: Code duplicated, block: B:43:0x0100 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0100 A[SYNTHETIC] */
        /* JADX INFO: renamed from: W */
        void m88175W(String str) {
            long j3;
            char cCharAt;
            long j4;
            char cCharAt2;
            mo88104l(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = str.charAt(length)) >= 128) {
                    break;
                }
                long j5 = this.f93680h;
                this.f93680h = j5 - 1;
                UnsafeUtil.m88735Q(j5, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = str.charAt(length);
                if (cCharAt3 < 128) {
                    long j6 = this.f93680h;
                    if (j6 >= this.f93678f) {
                        this.f93680h = j6 - 1;
                        UnsafeUtil.m88735Q(j6, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j4 = this.f93680h;
                        if (j4 > this.f93678f) {
                            this.f93680h = j4 - 1;
                            UnsafeUtil.m88735Q(j4, (byte) ((cCharAt3 & '?') | 128));
                            long j7 = this.f93680h;
                            this.f93680h = j7 - 1;
                            UnsafeUtil.m88735Q(j7, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j3 = this.f93680h;
                            if (j3 > this.f93678f + 1) {
                                this.f93680h = j3 - 1;
                                UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                                long j8 = this.f93680h;
                                this.f93680h = j8 - 1;
                                UnsafeUtil.m88735Q(j8, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                long j9 = this.f93680h;
                                this.f93680h = j9 - 1;
                                UnsafeUtil.m88735Q(j9, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.f93680h > this.f93678f + 2) {
                                    if (length != 0) {
                                        cCharAt = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            long j10 = this.f93680h;
                                            this.f93680h = j10 - 1;
                                            UnsafeUtil.m88735Q(j10, (byte) ((codePoint & 63) | 128));
                                            long j11 = this.f93680h;
                                            this.f93680h = j11 - 1;
                                            UnsafeUtil.m88735Q(j11, (byte) (((codePoint >>> 6) & 63) | 128));
                                            long j12 = this.f93680h;
                                            this.f93680h = j12 - 1;
                                            UnsafeUtil.m88735Q(j12, (byte) (((codePoint >>> 12) & 63) | 128));
                                            long j13 = this.f93680h;
                                            this.f93680h = j13 - 1;
                                            UnsafeUtil.m88735Q(j13, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                mo88104l(length);
                                length++;
                            }
                        } else {
                            if (this.f93680h > this.f93678f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j14 = this.f93680h;
                                        this.f93680h = j14 - 1;
                                        UnsafeUtil.m88735Q(j14, (byte) ((codePoint2 & 63) | 128));
                                        long j15 = this.f93680h;
                                        this.f93680h = j15 - 1;
                                        UnsafeUtil.m88735Q(j15, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        long j16 = this.f93680h;
                                        this.f93680h = j16 - 1;
                                        UnsafeUtil.m88735Q(j16, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j17 = this.f93680h;
                                        this.f93680h = j17 - 1;
                                        UnsafeUtil.m88735Q(j17, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f93680h;
                        if (j3 > this.f93678f + 1) {
                            this.f93680h = j3 - 1;
                            UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j18 = this.f93680h;
                            this.f93680h = j18 - 1;
                            UnsafeUtil.m88735Q(j18, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j19 = this.f93680h;
                            this.f93680h = j19 - 1;
                            UnsafeUtil.m88735Q(j19, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93680h > this.f93678f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j110 = this.f93680h;
                                        this.f93680h = j110 - 1;
                                        UnsafeUtil.m88735Q(j110, (byte) ((codePoint3 & 63) | 128));
                                        long j111 = this.f93680h;
                                        this.f93680h = j111 - 1;
                                        UnsafeUtil.m88735Q(j111, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        long j112 = this.f93680h;
                                        this.f93680h = j112 - 1;
                                        UnsafeUtil.m88735Q(j112, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        long j113 = this.f93680h;
                                        this.f93680h = j113 - 1;
                                        UnsafeUtil.m88735Q(j113, (byte) ((codePoint3 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else {
                        j3 = this.f93680h;
                        if (j3 > this.f93678f + 1) {
                            this.f93680h = j3 - 1;
                            UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j114 = this.f93680h;
                            this.f93680h = j114 - 1;
                            UnsafeUtil.m88735Q(j114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j115 = this.f93680h;
                            this.f93680h = j115 - 1;
                            UnsafeUtil.m88735Q(j115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93680h > this.f93678f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j116 = this.f93680h;
                                        this.f93680h = j116 - 1;
                                        UnsafeUtil.m88735Q(j116, (byte) ((codePoint4 & 63) | 128));
                                        long j117 = this.f93680h;
                                        this.f93680h = j117 - 1;
                                        UnsafeUtil.m88735Q(j117, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        long j118 = this.f93680h;
                                        this.f93680h = j118 - 1;
                                        UnsafeUtil.m88735Q(j118, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        long j119 = this.f93680h;
                                        this.f93680h = j119 - 1;
                                        UnsafeUtil.m88735Q(j119, (byte) ((codePoint4 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j4 = this.f93680h;
                    if (j4 > this.f93678f) {
                        this.f93680h = j4 - 1;
                        UnsafeUtil.m88735Q(j4, (byte) ((cCharAt3 & '?') | 128));
                        long j20 = this.f93680h;
                        this.f93680h = j20 - 1;
                        UnsafeUtil.m88735Q(j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f93680h;
                        if (j3 > this.f93678f + 1) {
                            this.f93680h = j3 - 1;
                            UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j1110 = this.f93680h;
                            this.f93680h = j1110 - 1;
                            UnsafeUtil.m88735Q(j1110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j1111 = this.f93680h;
                            this.f93680h = j1111 - 1;
                            UnsafeUtil.m88735Q(j1111, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93680h > this.f93678f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1112 = this.f93680h;
                                        this.f93680h = j1112 - 1;
                                        UnsafeUtil.m88735Q(j1112, (byte) ((codePoint5 & 63) | 128));
                                        long j1113 = this.f93680h;
                                        this.f93680h = j1113 - 1;
                                        UnsafeUtil.m88735Q(j1113, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        long j1114 = this.f93680h;
                                        this.f93680h = j1114 - 1;
                                        UnsafeUtil.m88735Q(j1114, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        long j1115 = this.f93680h;
                                        this.f93680h = j1115 - 1;
                                        UnsafeUtil.m88735Q(j1115, (byte) ((codePoint5 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else {
                        j3 = this.f93680h;
                        if (j3 > this.f93678f + 1) {
                            this.f93680h = j3 - 1;
                            UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j1116 = this.f93680h;
                            this.f93680h = j1116 - 1;
                            UnsafeUtil.m88735Q(j1116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j1117 = this.f93680h;
                            this.f93680h = j1117 - 1;
                            UnsafeUtil.m88735Q(j1117, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93680h > this.f93678f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1118 = this.f93680h;
                                        this.f93680h = j1118 - 1;
                                        UnsafeUtil.m88735Q(j1118, (byte) ((codePoint6 & 63) | 128));
                                        long j1119 = this.f93680h;
                                        this.f93680h = j1119 - 1;
                                        UnsafeUtil.m88735Q(j1119, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        long j11110 = this.f93680h;
                                        this.f93680h = j11110 - 1;
                                        UnsafeUtil.m88735Q(j11110, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        long j11111 = this.f93680h;
                                        this.f93680h = j11111 - 1;
                                        UnsafeUtil.m88735Q(j11111, (byte) ((codePoint6 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j3 = this.f93680h;
                    if (j3 > this.f93678f + 1) {
                        this.f93680h = j3 - 1;
                        UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                        long j11112 = this.f93680h;
                        this.f93680h = j11112 - 1;
                        UnsafeUtil.m88735Q(j11112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11113 = this.f93680h;
                        this.f93680h = j11113 - 1;
                        UnsafeUtil.m88735Q(j11113, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f93680h > this.f93678f + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j11114 = this.f93680h;
                                    this.f93680h = j11114 - 1;
                                    UnsafeUtil.m88735Q(j11114, (byte) ((codePoint7 & 63) | 128));
                                    long j11115 = this.f93680h;
                                    this.f93680h = j11115 - 1;
                                    UnsafeUtil.m88735Q(j11115, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    long j11116 = this.f93680h;
                                    this.f93680h = j11116 - 1;
                                    UnsafeUtil.m88735Q(j11116, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    long j11117 = this.f93680h;
                                    this.f93680h = j11117 - 1;
                                    UnsafeUtil.m88735Q(j11117, (byte) ((codePoint7 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo88104l(length);
                        length++;
                    }
                } else {
                    j3 = this.f93680h;
                    if (j3 > this.f93678f + 1) {
                        this.f93680h = j3 - 1;
                        UnsafeUtil.m88735Q(j3, (byte) ((cCharAt3 & '?') | 128));
                        long j11118 = this.f93680h;
                        this.f93680h = j11118 - 1;
                        UnsafeUtil.m88735Q(j11118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11119 = this.f93680h;
                        this.f93680h = j11119 - 1;
                        UnsafeUtil.m88735Q(j11119, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f93680h > this.f93678f + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j111110 = this.f93680h;
                                    this.f93680h = j111110 - 1;
                                    UnsafeUtil.m88735Q(j111110, (byte) ((codePoint8 & 63) | 128));
                                    long j111111 = this.f93680h;
                                    this.f93680h = j111111 - 1;
                                    UnsafeUtil.m88735Q(j111111, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    long j111112 = this.f93680h;
                                    this.f93680h = j111112 - 1;
                                    UnsafeUtil.m88735Q(j111112, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    long j111113 = this.f93680h;
                                    this.f93680h = j111113 - 1;
                                    UnsafeUtil.m88735Q(j111113, (byte) ((codePoint8 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo88104l(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: c */
        public void mo88131c(int i3, Object obj, Schema schema) {
            writeTag(i3, 4);
            schema.mo88537a(obj, this);
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo88132e(int i3, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.mo88537a(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f93665d + m88155R();
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        void mo88104l(int i3) {
            if (spaceLeft() < i3) {
                m88157U(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: m */
        void mo88105m(boolean z2) {
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo88106r(int i3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, (byte) ((i3 >> 24) & 255));
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) ((i3 >> 16) & 255));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) ((i3 >> 8) & 255));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (i3 & 255));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: u */
        void mo88107u(long j3) {
            long j4 = this.f93680h;
            this.f93680h = j4 - 1;
            UnsafeUtil.m88735Q(j4, (byte) (((int) (j3 >> 56)) & 255));
            long j5 = this.f93680h;
            this.f93680h = j5 - 1;
            UnsafeUtil.m88735Q(j5, (byte) (((int) (j3 >> 48)) & 255));
            long j6 = this.f93680h;
            this.f93680h = j6 - 1;
            UnsafeUtil.m88735Q(j6, (byte) (((int) (j3 >> 40)) & 255));
            long j7 = this.f93680h;
            this.f93680h = j7 - 1;
            UnsafeUtil.m88735Q(j7, (byte) (((int) (j3 >> 32)) & 255));
            long j8 = this.f93680h;
            this.f93680h = j8 - 1;
            UnsafeUtil.m88735Q(j8, (byte) (((int) (j3 >> 24)) & 255));
            long j9 = this.f93680h;
            this.f93680h = j9 - 1;
            UnsafeUtil.m88735Q(j9, (byte) (((int) (j3 >> 16)) & 255));
            long j10 = this.f93680h;
            this.f93680h = j10 - 1;
            UnsafeUtil.m88735Q(j10, (byte) (((int) (j3 >> 8)) & 255));
            long j11 = this.f93680h;
            this.f93680h = j11 - 1;
            UnsafeUtil.m88735Q(j11, (byte) (((int) j3) & 255));
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b3) {
            long j3 = this.f93680h;
            this.f93680h = j3 - 1;
            UnsafeUtil.m88735Q(j3, b3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                m88157U(iRemaining);
            }
            this.f93680h -= (long) iRemaining;
            Java8Compatibility.m88423d(this.f93677e, m88154Q() + 1);
            this.f93677e.put(byteBuffer);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                m88157U(i4);
            }
            this.f93680h -= (long) i4;
            Java8Compatibility.m88423d(this.f93677e, m88154Q() + 1);
            this.f93677e.put(bArr, i3, i4);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo88104l(6);
            write(z2 ? (byte) 1 : (byte) 0);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i3, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                mo88104l(10);
                mo88095O(byteString.size());
                writeTag(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeEndGroup(int i3) {
            writeTag(i3, 4);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo88104l(9);
            mo88106r(i4);
            writeTag(i3, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo88104l(13);
            mo88107u(j3);
            writeTag(i3, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo88104l(15);
            mo88108z(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f93665d += iRemaining;
                this.f93664c.addFirst(AllocatedBuffer.m87981i(byteBuffer));
                m88156T();
            } else {
                this.f93680h -= (long) iRemaining;
                Java8Compatibility.m88423d(this.f93677e, m88154Q() + 1);
                this.f93677e.put(byteBuffer);
            }
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) {
            if (spaceLeft() < i4) {
                this.f93665d += i4;
                this.f93664c.addFirst(AllocatedBuffer.m87983k(bArr, i3, i4));
                m88156T();
            } else {
                this.f93680h -= (long) i4;
                Java8Compatibility.m88423d(this.f93677e, m88154Q() + 1);
                this.f93677e.put(bArr, i3, i4);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.m88553a().m88557e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo88104l(10);
            mo88093E(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo88104l(15);
            mo88094H(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeStartGroup(int i3) {
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i3, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            m88175W(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        void writeTag(int i3, int i4) {
            mo88095O(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo88104l(10);
            mo88095O(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo88104l(15);
            mo88096P(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo88108z(int i3) {
            if (i3 >= 0) {
                mo88095O(i3);
            } else {
                mo88096P(i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class UnsafeHeapWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private AllocatedBuffer f93681e;

        /* JADX INFO: renamed from: f */
        private byte[] f93682f;

        /* JADX INFO: renamed from: g */
        private long f93683g;

        /* JADX INFO: renamed from: h */
        private long f93684h;

        /* JADX INFO: renamed from: i */
        private long f93685i;

        /* JADX INFO: renamed from: j */
        private long f93686j;

        /* JADX INFO: renamed from: k */
        private long f93687k;

        /* JADX INFO: renamed from: Q */
        private int m88176Q() {
            return (int) this.f93687k;
        }

        /* JADX INFO: renamed from: T */
        private void m88177T() {
            m88179V(m88102j());
        }

        /* JADX INFO: renamed from: U */
        private void m88178U(int i3) {
            m88179V(m88103k(i3));
        }

        /* JADX INFO: renamed from: V */
        private void m88179V(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo87987c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            m88196S();
            this.f93664c.addFirst(allocatedBuffer);
            this.f93681e = allocatedBuffer;
            this.f93682f = allocatedBuffer.mo87985a();
            long jMo87986b = allocatedBuffer.mo87986b();
            this.f93684h = ((long) allocatedBuffer.mo87989e()) + jMo87986b;
            long jMo87991g = jMo87986b + ((long) allocatedBuffer.mo87991g());
            this.f93683g = jMo87991g;
            this.f93685i = jMo87991g - 1;
            long j3 = this.f93684h - 1;
            this.f93686j = j3;
            this.f93687k = j3;
        }

        /* JADX INFO: renamed from: X */
        private void m88180X(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) (i3 >>> 28));
            byte[] bArr2 = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr2, j4, (byte) (((i3 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr3, j5, (byte) (((i3 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr4, j6, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr5, j7, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: Y */
        private void m88181Y(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) (i3 >>> 21));
            byte[] bArr2 = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr2, j4, (byte) (((i3 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr3, j5, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr4, j6, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: Z */
        private void m88182Z(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) i3);
        }

        /* JADX INFO: renamed from: a0 */
        private void m88183a0(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) (i3 >>> 14));
            byte[] bArr2 = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr2, j4, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr3, j5, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: b0 */
        private void m88184b0(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) (i3 >>> 7));
            byte[] bArr2 = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr2, j4, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: c0 */
        private void m88185c0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 49));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr7 = this.f93682f;
            long j10 = this.f93687k;
            this.f93687k = j10 - 1;
            UnsafeUtil.m88736R(bArr7, j10, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr8 = this.f93682f;
            long j11 = this.f93687k;
            this.f93687k = j11 - 1;
            UnsafeUtil.m88736R(bArr8, j11, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: d0 */
        private void m88186d0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 28));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: e0 */
        private void m88187e0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 21));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: f0 */
        private void m88188f0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 56));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 49) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr7 = this.f93682f;
            long j10 = this.f93687k;
            this.f93687k = j10 - 1;
            UnsafeUtil.m88736R(bArr7, j10, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr8 = this.f93682f;
            long j11 = this.f93687k;
            this.f93687k = j11 - 1;
            UnsafeUtil.m88736R(bArr8, j11, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr9 = this.f93682f;
            long j12 = this.f93687k;
            this.f93687k = j12 - 1;
            UnsafeUtil.m88736R(bArr9, j12, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: g0 */
        private void m88189g0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) j3);
        }

        /* JADX INFO: renamed from: h0 */
        private void m88190h0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 42));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr7 = this.f93682f;
            long j10 = this.f93687k;
            this.f93687k = j10 - 1;
            UnsafeUtil.m88736R(bArr7, j10, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: i0 */
        private void m88191i0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 35));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: j0 */
        private void m88192j0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 63));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 56) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((j3 >>> 49) & 127) | 128));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr7 = this.f93682f;
            long j10 = this.f93687k;
            this.f93687k = j10 - 1;
            UnsafeUtil.m88736R(bArr7, j10, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr8 = this.f93682f;
            long j11 = this.f93687k;
            this.f93687k = j11 - 1;
            UnsafeUtil.m88736R(bArr8, j11, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr9 = this.f93682f;
            long j12 = this.f93687k;
            this.f93687k = j12 - 1;
            UnsafeUtil.m88736R(bArr9, j12, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr10 = this.f93682f;
            long j13 = this.f93687k;
            this.f93687k = j13 - 1;
            UnsafeUtil.m88736R(bArr10, j13, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: k0 */
        private void m88193k0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (((int) j3) >>> 14));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: l0 */
        private void m88194l0(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (j3 >>> 7));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) ((((int) j3) & 127) | 128));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo88093E(int i3) {
            mo88095O(CodedOutputStream.encodeZigZag32(i3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: H */
        void mo88094H(long j3) {
            mo88096P(CodedOutputStream.encodeZigZag64(j3));
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: O */
        void mo88095O(int i3) {
            if ((i3 & (-128)) == 0) {
                m88182Z(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m88184b0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m88183a0(i3);
            } else if (((-268435456) & i3) == 0) {
                m88181Y(i3);
            } else {
                m88180X(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo88096P(long j3) {
            switch (BinaryWriter.m88082g(j3)) {
                case 1:
                    m88189g0(j3);
                    break;
                case 2:
                    m88194l0(j3);
                    break;
                case 3:
                    m88193k0(j3);
                    break;
                case 4:
                    m88187e0(j3);
                    break;
                case 5:
                    m88186d0(j3);
                    break;
                case 6:
                    m88191i0(j3);
                    break;
                case 7:
                    m88190h0(j3);
                    break;
                case 8:
                    m88185c0(j3);
                    break;
                case 9:
                    m88188f0(j3);
                    break;
                case 10:
                    m88192j0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: R */
        int m88195R() {
            return (int) (this.f93686j - this.f93687k);
        }

        /* JADX INFO: renamed from: S */
        void m88196S() {
            if (this.f93681e != null) {
                this.f93665d += m88195R();
                this.f93681e.mo87992h((m88176Q() - this.f93681e.mo87986b()) + 1);
                this.f93681e = null;
                this.f93687k = 0L;
                this.f93686j = 0L;
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:19:0x004c  */
        /* JADX WARN: Code duplicated, block: B:21:0x0054  */
        /* JADX WARN: Code duplicated, block: B:22:0x0073  */
        /* JADX WARN: Code duplicated, block: B:24:0x0078  */
        /* JADX WARN: Code duplicated, block: B:26:0x007d  */
        /* JADX WARN: Code duplicated, block: B:28:0x0086  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:37:0x011e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0116 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0116 A[SYNTHETIC] */
        /* JADX INFO: renamed from: W */
        void m88197W(String str) {
            long j3;
            char cCharAt;
            long j4;
            char cCharAt2;
            mo88104l(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = str.charAt(length)) >= 128) {
                    break;
                }
                byte[] bArr = this.f93682f;
                long j5 = this.f93687k;
                this.f93687k = j5 - 1;
                UnsafeUtil.m88736R(bArr, j5, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = str.charAt(length);
                if (cCharAt3 < 128) {
                    long j6 = this.f93687k;
                    if (j6 > this.f93685i) {
                        byte[] bArr2 = this.f93682f;
                        this.f93687k = j6 - 1;
                        UnsafeUtil.m88736R(bArr2, j6, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j4 = this.f93687k;
                        if (j4 > this.f93683g) {
                            byte[] bArr3 = this.f93682f;
                            this.f93687k = j4 - 1;
                            UnsafeUtil.m88736R(bArr3, j4, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr4 = this.f93682f;
                            long j7 = this.f93687k;
                            this.f93687k = j7 - 1;
                            UnsafeUtil.m88736R(bArr4, j7, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j3 = this.f93687k;
                            if (j3 > this.f93683g + 1) {
                                byte[] bArr5 = this.f93682f;
                                this.f93687k = j3 - 1;
                                UnsafeUtil.m88736R(bArr5, j3, (byte) ((cCharAt3 & '?') | 128));
                                byte[] bArr6 = this.f93682f;
                                long j8 = this.f93687k;
                                this.f93687k = j8 - 1;
                                UnsafeUtil.m88736R(bArr6, j8, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                byte[] bArr7 = this.f93682f;
                                long j9 = this.f93687k;
                                this.f93687k = j9 - 1;
                                UnsafeUtil.m88736R(bArr7, j9, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.f93687k > this.f93683g + 2) {
                                    if (length != 0) {
                                        cCharAt = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            byte[] bArr8 = this.f93682f;
                                            long j10 = this.f93687k;
                                            this.f93687k = j10 - 1;
                                            UnsafeUtil.m88736R(bArr8, j10, (byte) ((codePoint & 63) | 128));
                                            byte[] bArr9 = this.f93682f;
                                            long j11 = this.f93687k;
                                            this.f93687k = j11 - 1;
                                            UnsafeUtil.m88736R(bArr9, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byte[] bArr10 = this.f93682f;
                                            long j12 = this.f93687k;
                                            this.f93687k = j12 - 1;
                                            UnsafeUtil.m88736R(bArr10, j12, (byte) (((codePoint >>> 12) & 63) | 128));
                                            byte[] bArr11 = this.f93682f;
                                            long j13 = this.f93687k;
                                            this.f93687k = j13 - 1;
                                            UnsafeUtil.m88736R(bArr11, j13, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                mo88104l(length);
                                length++;
                            }
                        } else {
                            if (this.f93687k > this.f93683g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr12 = this.f93682f;
                                        long j14 = this.f93687k;
                                        this.f93687k = j14 - 1;
                                        UnsafeUtil.m88736R(bArr12, j14, (byte) ((codePoint2 & 63) | 128));
                                        byte[] bArr13 = this.f93682f;
                                        long j15 = this.f93687k;
                                        this.f93687k = j15 - 1;
                                        UnsafeUtil.m88736R(bArr13, j15, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        byte[] bArr14 = this.f93682f;
                                        long j16 = this.f93687k;
                                        this.f93687k = j16 - 1;
                                        UnsafeUtil.m88736R(bArr14, j16, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        byte[] bArr15 = this.f93682f;
                                        long j17 = this.f93687k;
                                        this.f93687k = j17 - 1;
                                        UnsafeUtil.m88736R(bArr15, j17, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f93687k;
                        if (j3 > this.f93683g + 1) {
                            byte[] bArr16 = this.f93682f;
                            this.f93687k = j3 - 1;
                            UnsafeUtil.m88736R(bArr16, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr17 = this.f93682f;
                            long j18 = this.f93687k;
                            this.f93687k = j18 - 1;
                            UnsafeUtil.m88736R(bArr17, j18, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr18 = this.f93682f;
                            long j19 = this.f93687k;
                            this.f93687k = j19 - 1;
                            UnsafeUtil.m88736R(bArr18, j19, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93687k > this.f93683g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr19 = this.f93682f;
                                        long j110 = this.f93687k;
                                        this.f93687k = j110 - 1;
                                        UnsafeUtil.m88736R(bArr19, j110, (byte) ((codePoint3 & 63) | 128));
                                        byte[] bArr110 = this.f93682f;
                                        long j111 = this.f93687k;
                                        this.f93687k = j111 - 1;
                                        UnsafeUtil.m88736R(bArr110, j111, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        byte[] bArr111 = this.f93682f;
                                        long j112 = this.f93687k;
                                        this.f93687k = j112 - 1;
                                        UnsafeUtil.m88736R(bArr111, j112, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        byte[] bArr112 = this.f93682f;
                                        long j113 = this.f93687k;
                                        this.f93687k = j113 - 1;
                                        UnsafeUtil.m88736R(bArr112, j113, (byte) ((codePoint3 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else {
                        j3 = this.f93687k;
                        if (j3 > this.f93683g + 1) {
                            byte[] bArr113 = this.f93682f;
                            this.f93687k = j3 - 1;
                            UnsafeUtil.m88736R(bArr113, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr114 = this.f93682f;
                            long j114 = this.f93687k;
                            this.f93687k = j114 - 1;
                            UnsafeUtil.m88736R(bArr114, j114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr115 = this.f93682f;
                            long j115 = this.f93687k;
                            this.f93687k = j115 - 1;
                            UnsafeUtil.m88736R(bArr115, j115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93687k > this.f93683g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr116 = this.f93682f;
                                        long j116 = this.f93687k;
                                        this.f93687k = j116 - 1;
                                        UnsafeUtil.m88736R(bArr116, j116, (byte) ((codePoint4 & 63) | 128));
                                        byte[] bArr117 = this.f93682f;
                                        long j117 = this.f93687k;
                                        this.f93687k = j117 - 1;
                                        UnsafeUtil.m88736R(bArr117, j117, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        byte[] bArr118 = this.f93682f;
                                        long j118 = this.f93687k;
                                        this.f93687k = j118 - 1;
                                        UnsafeUtil.m88736R(bArr118, j118, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        byte[] bArr119 = this.f93682f;
                                        long j119 = this.f93687k;
                                        this.f93687k = j119 - 1;
                                        UnsafeUtil.m88736R(bArr119, j119, (byte) ((codePoint4 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j4 = this.f93687k;
                    if (j4 > this.f93683g) {
                        byte[] bArr20 = this.f93682f;
                        this.f93687k = j4 - 1;
                        UnsafeUtil.m88736R(bArr20, j4, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr21 = this.f93682f;
                        long j20 = this.f93687k;
                        this.f93687k = j20 - 1;
                        UnsafeUtil.m88736R(bArr21, j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f93687k;
                        if (j3 > this.f93683g + 1) {
                            byte[] bArr1110 = this.f93682f;
                            this.f93687k = j3 - 1;
                            UnsafeUtil.m88736R(bArr1110, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1111 = this.f93682f;
                            long j1110 = this.f93687k;
                            this.f93687k = j1110 - 1;
                            UnsafeUtil.m88736R(bArr1111, j1110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1112 = this.f93682f;
                            long j1111 = this.f93687k;
                            this.f93687k = j1111 - 1;
                            UnsafeUtil.m88736R(bArr1112, j1111, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93687k > this.f93683g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr1113 = this.f93682f;
                                        long j1112 = this.f93687k;
                                        this.f93687k = j1112 - 1;
                                        UnsafeUtil.m88736R(bArr1113, j1112, (byte) ((codePoint5 & 63) | 128));
                                        byte[] bArr1114 = this.f93682f;
                                        long j1113 = this.f93687k;
                                        this.f93687k = j1113 - 1;
                                        UnsafeUtil.m88736R(bArr1114, j1113, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        byte[] bArr1115 = this.f93682f;
                                        long j1114 = this.f93687k;
                                        this.f93687k = j1114 - 1;
                                        UnsafeUtil.m88736R(bArr1115, j1114, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        byte[] bArr1116 = this.f93682f;
                                        long j1115 = this.f93687k;
                                        this.f93687k = j1115 - 1;
                                        UnsafeUtil.m88736R(bArr1116, j1115, (byte) ((codePoint5 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    } else {
                        j3 = this.f93687k;
                        if (j3 > this.f93683g + 1) {
                            byte[] bArr1117 = this.f93682f;
                            this.f93687k = j3 - 1;
                            UnsafeUtil.m88736R(bArr1117, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1118 = this.f93682f;
                            long j1116 = this.f93687k;
                            this.f93687k = j1116 - 1;
                            UnsafeUtil.m88736R(bArr1118, j1116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1119 = this.f93682f;
                            long j1117 = this.f93687k;
                            this.f93687k = j1117 - 1;
                            UnsafeUtil.m88736R(bArr1119, j1117, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f93687k > this.f93683g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr11110 = this.f93682f;
                                        long j1118 = this.f93687k;
                                        this.f93687k = j1118 - 1;
                                        UnsafeUtil.m88736R(bArr11110, j1118, (byte) ((codePoint6 & 63) | 128));
                                        byte[] bArr11111 = this.f93682f;
                                        long j1119 = this.f93687k;
                                        this.f93687k = j1119 - 1;
                                        UnsafeUtil.m88736R(bArr11111, j1119, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        byte[] bArr11112 = this.f93682f;
                                        long j11110 = this.f93687k;
                                        this.f93687k = j11110 - 1;
                                        UnsafeUtil.m88736R(bArr11112, j11110, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        byte[] bArr11113 = this.f93682f;
                                        long j11111 = this.f93687k;
                                        this.f93687k = j11111 - 1;
                                        UnsafeUtil.m88736R(bArr11113, j11111, (byte) ((codePoint6 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo88104l(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j3 = this.f93687k;
                    if (j3 > this.f93683g + 1) {
                        byte[] bArr11114 = this.f93682f;
                        this.f93687k = j3 - 1;
                        UnsafeUtil.m88736R(bArr11114, j3, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr11115 = this.f93682f;
                        long j11112 = this.f93687k;
                        this.f93687k = j11112 - 1;
                        UnsafeUtil.m88736R(bArr11115, j11112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr11116 = this.f93682f;
                        long j11113 = this.f93687k;
                        this.f93687k = j11113 - 1;
                        UnsafeUtil.m88736R(bArr11116, j11113, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f93687k > this.f93683g + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr11117 = this.f93682f;
                                    long j11114 = this.f93687k;
                                    this.f93687k = j11114 - 1;
                                    UnsafeUtil.m88736R(bArr11117, j11114, (byte) ((codePoint7 & 63) | 128));
                                    byte[] bArr11118 = this.f93682f;
                                    long j11115 = this.f93687k;
                                    this.f93687k = j11115 - 1;
                                    UnsafeUtil.m88736R(bArr11118, j11115, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    byte[] bArr11119 = this.f93682f;
                                    long j11116 = this.f93687k;
                                    this.f93687k = j11116 - 1;
                                    UnsafeUtil.m88736R(bArr11119, j11116, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    byte[] bArr111110 = this.f93682f;
                                    long j11117 = this.f93687k;
                                    this.f93687k = j11117 - 1;
                                    UnsafeUtil.m88736R(bArr111110, j11117, (byte) ((codePoint7 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo88104l(length);
                        length++;
                    }
                } else {
                    j3 = this.f93687k;
                    if (j3 > this.f93683g + 1) {
                        byte[] bArr111111 = this.f93682f;
                        this.f93687k = j3 - 1;
                        UnsafeUtil.m88736R(bArr111111, j3, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr111112 = this.f93682f;
                        long j11118 = this.f93687k;
                        this.f93687k = j11118 - 1;
                        UnsafeUtil.m88736R(bArr111112, j11118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr111113 = this.f93682f;
                        long j11119 = this.f93687k;
                        this.f93687k = j11119 - 1;
                        UnsafeUtil.m88736R(bArr111113, j11119, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f93687k > this.f93683g + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr111114 = this.f93682f;
                                    long j111110 = this.f93687k;
                                    this.f93687k = j111110 - 1;
                                    UnsafeUtil.m88736R(bArr111114, j111110, (byte) ((codePoint8 & 63) | 128));
                                    byte[] bArr111115 = this.f93682f;
                                    long j111111 = this.f93687k;
                                    this.f93687k = j111111 - 1;
                                    UnsafeUtil.m88736R(bArr111115, j111111, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    byte[] bArr111116 = this.f93682f;
                                    long j111112 = this.f93687k;
                                    this.f93687k = j111112 - 1;
                                    UnsafeUtil.m88736R(bArr111116, j111112, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    byte[] bArr111117 = this.f93682f;
                                    long j111113 = this.f93687k;
                                    this.f93687k = j111113 - 1;
                                    UnsafeUtil.m88736R(bArr111117, j111113, (byte) ((codePoint8 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo88104l(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: c */
        public void mo88131c(int i3, Object obj, Schema schema) {
            writeTag(i3, 4);
            schema.mo88537a(obj, this);
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo88132e(int i3, Object obj, Schema schema) {
            int totalBytesWritten = getTotalBytesWritten();
            schema.mo88537a(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f93665d + m88195R();
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        void mo88104l(int i3) {
            if (spaceLeft() < i3) {
                m88178U(i3);
            }
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: m */
        void mo88105m(boolean z2) {
            write(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo88106r(int i3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, (byte) ((i3 >> 24) & 255));
            byte[] bArr2 = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr2, j4, (byte) ((i3 >> 16) & 255));
            byte[] bArr3 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr3, j5, (byte) ((i3 >> 8) & 255));
            byte[] bArr4 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr4, j6, (byte) (i3 & 255));
        }

        int spaceLeft() {
            return (int) (this.f93687k - this.f93685i);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: u */
        void mo88107u(long j3) {
            byte[] bArr = this.f93682f;
            long j4 = this.f93687k;
            this.f93687k = j4 - 1;
            UnsafeUtil.m88736R(bArr, j4, (byte) (((int) (j3 >> 56)) & 255));
            byte[] bArr2 = this.f93682f;
            long j5 = this.f93687k;
            this.f93687k = j5 - 1;
            UnsafeUtil.m88736R(bArr2, j5, (byte) (((int) (j3 >> 48)) & 255));
            byte[] bArr3 = this.f93682f;
            long j6 = this.f93687k;
            this.f93687k = j6 - 1;
            UnsafeUtil.m88736R(bArr3, j6, (byte) (((int) (j3 >> 40)) & 255));
            byte[] bArr4 = this.f93682f;
            long j7 = this.f93687k;
            this.f93687k = j7 - 1;
            UnsafeUtil.m88736R(bArr4, j7, (byte) (((int) (j3 >> 32)) & 255));
            byte[] bArr5 = this.f93682f;
            long j8 = this.f93687k;
            this.f93687k = j8 - 1;
            UnsafeUtil.m88736R(bArr5, j8, (byte) (((int) (j3 >> 24)) & 255));
            byte[] bArr6 = this.f93682f;
            long j9 = this.f93687k;
            this.f93687k = j9 - 1;
            UnsafeUtil.m88736R(bArr6, j9, (byte) (((int) (j3 >> 16)) & 255));
            byte[] bArr7 = this.f93682f;
            long j10 = this.f93687k;
            this.f93687k = j10 - 1;
            UnsafeUtil.m88736R(bArr7, j10, (byte) (((int) (j3 >> 8)) & 255));
            byte[] bArr8 = this.f93682f;
            long j11 = this.f93687k;
            this.f93687k = j11 - 1;
            UnsafeUtil.m88736R(bArr8, j11, (byte) (((int) j3) & 255));
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte b3) {
            byte[] bArr = this.f93682f;
            long j3 = this.f93687k;
            this.f93687k = j3 - 1;
            UnsafeUtil.m88736R(bArr, j3, b3);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            mo88104l(iRemaining);
            this.f93687k -= (long) iRemaining;
            byteBuffer.get(this.f93682f, m88176Q() + 1, iRemaining);
        }

        @Override // com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i4) {
            if (i3 < 0 || i3 + i4 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            mo88104l(i4);
            this.f93687k -= (long) i4;
            System.arraycopy(bArr, i3, this.f93682f, m88176Q() + 1, i4);
        }

        @Override // com.google.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo88104l(6);
            write(z2 ? (byte) 1 : (byte) 0);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeBytes(int i3, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                mo88104l(10);
                mo88095O(byteString.size());
                writeTag(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeEndGroup(int i3) {
            writeTag(i3, 4);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo88104l(9);
            mo88106r(i4);
            writeTag(i3, 5);
        }

        @Override // com.google.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo88104l(13);
            mo88107u(j3);
            writeTag(i3, 1);
        }

        @Override // com.google.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo88104l(15);
            mo88108z(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f93665d += iRemaining;
                this.f93664c.addFirst(AllocatedBuffer.m87981i(byteBuffer));
                m88177T();
            }
            this.f93687k -= (long) iRemaining;
            byteBuffer.get(this.f93682f, m88176Q() + 1, iRemaining);
        }

        @Override // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i4) {
            if (i3 < 0 || i3 + i4 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            if (spaceLeft() >= i4) {
                this.f93687k -= (long) i4;
                System.arraycopy(bArr, i3, this.f93682f, m88176Q() + 1, i4);
            } else {
                this.f93665d += i4;
                this.f93664c.addFirst(AllocatedBuffer.m87983k(bArr, i3, i4));
                m88177T();
            }
        }

        @Override // com.google.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.m88553a().m88557e(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo88104l(10);
            mo88093E(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo88104l(15);
            mo88094H(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeStartGroup(int i3) {
            writeTag(i3, 3);
        }

        @Override // com.google.protobuf.Writer
        public void writeString(int i3, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            m88197W(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            mo88104l(10);
            mo88095O(totalBytesWritten2);
            writeTag(i3, 2);
        }

        @Override // com.google.protobuf.BinaryWriter
        void writeTag(int i3, int i4) {
            mo88095O(WireFormat.makeTag(i3, i4));
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo88104l(10);
            mo88095O(i4);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo88104l(15);
            mo88096P(j3);
            writeTag(i3, 0);
        }

        @Override // com.google.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo88108z(int i3) {
            if (i3 >= 0) {
                mo88095O(i3);
            } else {
                mo88096P(i3);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    private void m88069A(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo88104l((intArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo88108z(intArrayList.getInt(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: B */
    private void m88070B(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo88104l((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88108z(((Integer) list.get(size2)).intValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: C */
    private void m88071C(int i3, Object obj) {
        if (obj instanceof String) {
            writeString(i3, (String) obj);
        } else {
            writeBytes(i3, (ByteString) obj);
        }
    }

    /* JADX INFO: renamed from: D */
    static final void m88072D(Writer writer, int i3, WireFormat.FieldType fieldType, Object obj) {
        switch (C123971.f93666a[fieldType.ordinal()]) {
            case 1:
                writer.writeBool(i3, ((Boolean) obj).booleanValue());
                return;
            case 2:
                writer.writeFixed32(i3, ((Integer) obj).intValue());
                return;
            case 3:
                writer.writeFixed64(i3, ((Long) obj).longValue());
                return;
            case 4:
                writer.writeInt32(i3, ((Integer) obj).intValue());
                return;
            case 5:
                writer.writeInt64(i3, ((Long) obj).longValue());
                return;
            case 6:
                writer.writeSFixed32(i3, ((Integer) obj).intValue());
                return;
            case 7:
                writer.writeSFixed64(i3, ((Long) obj).longValue());
                return;
            case 8:
                writer.writeSInt32(i3, ((Integer) obj).intValue());
                return;
            case 9:
                writer.writeSInt64(i3, ((Long) obj).longValue());
                return;
            case 10:
                writer.writeString(i3, (String) obj);
                return;
            case 11:
                writer.writeUInt32(i3, ((Integer) obj).intValue());
                return;
            case 12:
                writer.writeUInt64(i3, ((Long) obj).longValue());
                return;
            case 13:
                writer.writeFloat(i3, ((Float) obj).floatValue());
                return;
            case 14:
                writer.writeDouble(i3, ((Double) obj).doubleValue());
                return;
            case 15:
                writer.writeMessage(i3, obj);
                return;
            case 16:
                writer.writeBytes(i3, (ByteString) obj);
                return;
            case 17:
                if (obj instanceof Internal.EnumLite) {
                    writer.writeEnum(i3, ((Internal.EnumLite) obj).getNumber());
                    return;
                } else {
                    if (!(obj instanceof Integer)) {
                        throw new IllegalArgumentException("Unexpected type for enum in map.");
                    }
                    writer.writeEnum(i3, ((Integer) obj).intValue());
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + fieldType);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m88073F(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeSInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo88104l((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo88093E(intArrayList.getInt(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: G */
    private void m88074G(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo88104l((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88093E(((Integer) list.get(size2)).intValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: I */
    private void m88075I(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeSInt64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo88104l((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo88094H(longArrayList.getLong(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: J */
    private void m88076J(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo88104l((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88094H(((Long) list.get(size2)).longValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: K */
    private void m88077K(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeUInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo88104l((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo88095O(intArrayList.getInt(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: L */
    private void m88078L(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo88104l((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88095O(((Integer) list.get(size2)).intValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: M */
    private void m88079M(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeUInt64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo88104l((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo88096P(longArrayList.getLong(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: N */
    private void m88080N(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo88104l((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88096P(((Long) list.get(size2)).longValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static byte m88082g(long j3) {
        byte b3;
        if (((-128) & j3) == 0) {
            return (byte) 1;
        }
        if (j3 < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j3) != 0) {
            b3 = (byte) 6;
            j3 >>>= 28;
        } else {
            b3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            b3 = (byte) (b3 + 2);
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? (byte) (b3 + 1) : b3;
    }

    /* JADX INFO: renamed from: n */
    private void m88083n(int i3, BooleanArrayList booleanArrayList, boolean z2) {
        if (!z2) {
            for (int size = booleanArrayList.size() - 1; size >= 0; size--) {
                writeBool(i3, booleanArrayList.getBoolean(size));
            }
            return;
        }
        mo88104l(booleanArrayList.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = booleanArrayList.size() - 1; size2 >= 0; size2--) {
            mo88105m(booleanArrayList.getBoolean(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: o */
    private void m88084o(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(i3, ((Boolean) list.get(size)).booleanValue());
            }
            return;
        }
        mo88104l(list.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88105m(((Boolean) list.get(size2)).booleanValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: p */
    private void m88085p(int i3, DoubleArrayList doubleArrayList, boolean z2) {
        if (!z2) {
            for (int size = doubleArrayList.size() - 1; size >= 0; size--) {
                writeDouble(i3, doubleArrayList.getDouble(size));
            }
            return;
        }
        mo88104l((doubleArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = doubleArrayList.size() - 1; size2 >= 0; size2--) {
            mo88107u(Double.doubleToRawLongBits(doubleArrayList.getDouble(size2)));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: q */
    private void m88086q(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(i3, ((Double) list.get(size)).doubleValue());
            }
            return;
        }
        mo88104l((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88107u(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: s */
    private void m88087s(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeFixed32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo88104l((intArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo88106r(intArrayList.getInt(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: t */
    private void m88088t(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo88104l((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88106r(((Integer) list.get(size2)).intValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: v */
    private void m88089v(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeFixed64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo88104l((longArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo88107u(longArrayList.getLong(size2));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: w */
    private void m88090w(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo88104l((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88107u(((Long) list.get(size2)).longValue());
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: x */
    private void m88091x(int i3, FloatArrayList floatArrayList, boolean z2) {
        if (!z2) {
            for (int size = floatArrayList.size() - 1; size >= 0; size--) {
                writeFloat(i3, floatArrayList.getFloat(size));
            }
            return;
        }
        mo88104l((floatArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = floatArrayList.size() - 1; size2 >= 0; size2--) {
            mo88106r(Float.floatToRawIntBits(floatArrayList.getFloat(size2)));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: y */
    private void m88092y(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(i3, ((Float) list.get(size)).floatValue());
            }
            return;
        }
        mo88104l((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo88106r(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
        }
        mo88095O(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i3, 2);
    }

    /* JADX INFO: renamed from: E */
    abstract void mo88093E(int i3);

    /* JADX INFO: renamed from: H */
    abstract void mo88094H(long j3);

    /* JADX INFO: renamed from: O */
    abstract void mo88095O(int i3);

    /* JADX INFO: renamed from: P */
    abstract void mo88096P(long j3);

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: a */
    public void mo88097a(int i3, MapEntryLite.Metadata metadata, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            int totalBytesWritten = getTotalBytesWritten();
            m88072D(this, 2, metadata.f93886c, entry.getValue());
            m88072D(this, 1, metadata.f93884a, entry.getKey());
            mo88095O(getTotalBytesWritten() - totalBytesWritten);
            writeTag(i3, 2);
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: b */
    public final void mo88098b(int i3, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            mo88132e(i3, list.get(size), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public final void mo88099d(int i3, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            mo88131c(i3, list.get(size), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public final Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.DESCENDING;
    }

    public abstract int getTotalBytesWritten();

    /* JADX INFO: renamed from: h */
    final AllocatedBuffer m88100h() {
        return this.f93662a.mo88208a(this.f93663b);
    }

    /* JADX INFO: renamed from: i */
    final AllocatedBuffer m88101i(int i3) {
        return this.f93662a.mo88208a(Math.max(i3, this.f93663b));
    }

    /* JADX INFO: renamed from: j */
    final AllocatedBuffer m88102j() {
        return this.f93662a.mo88209b(this.f93663b);
    }

    /* JADX INFO: renamed from: k */
    final AllocatedBuffer m88103k(int i3) {
        return this.f93662a.mo88209b(Math.max(i3, this.f93663b));
    }

    /* JADX INFO: renamed from: l */
    abstract void mo88104l(int i3);

    /* JADX INFO: renamed from: m */
    abstract void mo88105m(boolean z2);

    /* JADX INFO: renamed from: r */
    abstract void mo88106r(int i3);

    /* JADX INFO: renamed from: u */
    abstract void mo88107u(long j3);

    @Override // com.google.protobuf.Writer
    public final void writeBoolList(int i3, List list, boolean z2) {
        if (list instanceof BooleanArrayList) {
            m88083n(i3, (BooleanArrayList) list, z2);
        } else {
            m88084o(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeBytesList(int i3, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeBytes(i3, (ByteString) list.get(size));
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeDouble(int i3, double d3) {
        writeFixed64(i3, Double.doubleToRawLongBits(d3));
    }

    @Override // com.google.protobuf.Writer
    public final void writeDoubleList(int i3, List list, boolean z2) {
        if (list instanceof DoubleArrayList) {
            m88085p(i3, (DoubleArrayList) list, z2);
        } else {
            m88086q(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeEnum(int i3, int i4) {
        writeInt32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public final void writeEnumList(int i3, List list, boolean z2) {
        writeInt32List(i3, list, z2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeFixed32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m88087s(i3, (IntArrayList) list, z2);
        } else {
            m88088t(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeFixed64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m88089v(i3, (LongArrayList) list, z2);
        } else {
            m88090w(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeFloat(int i3, float f3) {
        writeFixed32(i3, Float.floatToRawIntBits(f3));
    }

    @Override // com.google.protobuf.Writer
    public final void writeFloatList(int i3, List list, boolean z2) {
        if (list instanceof FloatArrayList) {
            m88091x(i3, (FloatArrayList) list, z2);
        } else {
            m88092y(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m88069A(i3, (IntArrayList) list, z2);
        } else {
            m88070B(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeInt64(int i3, long j3) {
        writeUInt64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public final void writeInt64List(int i3, List list, boolean z2) {
        writeUInt64List(i3, list, z2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) {
        writeTag(1, 4);
        if (obj instanceof ByteString) {
            writeBytes(3, (ByteString) obj);
        } else {
            writeMessage(3, obj);
        }
        writeUInt32(2, i3);
        writeTag(1, 3);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed32(int i3, int i4) {
        writeFixed32(i3, i4);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed32List(int i3, List list, boolean z2) {
        writeFixed32List(i3, list, z2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed64(int i3, long j3) {
        writeFixed64(i3, j3);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSFixed64List(int i3, List list, boolean z2) {
        writeFixed64List(i3, list, z2);
    }

    @Override // com.google.protobuf.Writer
    public final void writeSInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m88073F(i3, (IntArrayList) list, z2);
        } else {
            m88074G(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeSInt64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m88075I(i3, (LongArrayList) list, z2);
        } else {
            m88076J(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeStringList(int i3, List list) {
        if (!(list instanceof LazyStringList)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(i3, (String) list.get(size));
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            m88071C(i3, lazyStringList.getRaw(size2));
        }
    }

    abstract void writeTag(int i3, int i4);

    @Override // com.google.protobuf.Writer
    public final void writeUInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m88077K(i3, (IntArrayList) list, z2);
        } else {
            m88078L(i3, list, z2);
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeUInt64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m88079M(i3, (LongArrayList) list, z2);
        } else {
            m88080N(i3, list, z2);
        }
    }

    /* JADX INFO: renamed from: z */
    abstract void mo88108z(int i3);
}
