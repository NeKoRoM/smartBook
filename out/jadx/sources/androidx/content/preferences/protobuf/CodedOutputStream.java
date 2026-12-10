package androidx.content.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends ByteOutput {

    /* JADX INFO: renamed from: c */
    private static final Logger f36699c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d */
    private static final boolean f36700d = UnsafeUtil.m30128H();

    /* JADX INFO: renamed from: a */
    CodedOutputStreamWriter f36701a;

    /* JADX INFO: renamed from: b */
    private boolean f36702b;

    /* JADX INFO: loaded from: classes5.dex */
    private static abstract class AbstractBufferedEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        final byte[] f36703e;

        /* JADX INFO: renamed from: f */
        final int f36704f;

        /* JADX INFO: renamed from: g */
        int f36705g;

        /* JADX INFO: renamed from: h */
        int f36706h;

        AbstractBufferedEncoder(int i3) {
            super();
            if (i3 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i3, 20)];
            this.f36703e = bArr;
            this.f36704f = bArr.length;
        }

        /* JADX INFO: renamed from: U0 */
        final void m29575U0(byte b3) {
            byte[] bArr = this.f36703e;
            int i3 = this.f36705g;
            this.f36705g = i3 + 1;
            bArr[i3] = b3;
            this.f36706h++;
        }

        /* JADX INFO: renamed from: V0 */
        final void m29576V0(int i3) {
            byte[] bArr = this.f36703e;
            int i4 = this.f36705g;
            int i5 = i4 + 1;
            this.f36705g = i5;
            bArr[i4] = (byte) (i3 & 255);
            int i6 = i4 + 2;
            this.f36705g = i6;
            bArr[i5] = (byte) ((i3 >> 8) & 255);
            int i7 = i4 + 3;
            this.f36705g = i7;
            bArr[i6] = (byte) ((i3 >> 16) & 255);
            this.f36705g = i4 + 4;
            bArr[i7] = (byte) ((i3 >> 24) & 255);
            this.f36706h += 4;
        }

        /* JADX INFO: renamed from: W0 */
        final void m29577W0(long j3) {
            byte[] bArr = this.f36703e;
            int i3 = this.f36705g;
            int i4 = i3 + 1;
            this.f36705g = i4;
            bArr[i3] = (byte) (j3 & 255);
            int i5 = i3 + 2;
            this.f36705g = i5;
            bArr[i4] = (byte) ((j3 >> 8) & 255);
            int i6 = i3 + 3;
            this.f36705g = i6;
            bArr[i5] = (byte) ((j3 >> 16) & 255);
            int i7 = i3 + 4;
            this.f36705g = i7;
            bArr[i6] = (byte) (255 & (j3 >> 24));
            int i8 = i3 + 5;
            this.f36705g = i8;
            bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
            int i9 = i3 + 6;
            this.f36705g = i9;
            bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
            int i10 = i3 + 7;
            this.f36705g = i10;
            bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
            this.f36705g = i3 + 8;
            bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
            this.f36706h += 8;
        }

        /* JADX INFO: renamed from: X0 */
        final void m29578X0(int i3) {
            if (i3 >= 0) {
                m29580Z0(i3);
            } else {
                m29581a1(i3);
            }
        }

        /* JADX INFO: renamed from: Y0 */
        final void m29579Y0(int i3, int i4) {
            m29580Z0(WireFormat.m30263c(i3, i4));
        }

        /* JADX INFO: renamed from: Z0 */
        final void m29580Z0(int i3) {
            if (!CodedOutputStream.f36700d) {
                while ((i3 & (-128)) != 0) {
                    byte[] bArr = this.f36703e;
                    int i4 = this.f36705g;
                    this.f36705g = i4 + 1;
                    bArr[i4] = (byte) ((i3 & 127) | 128);
                    this.f36706h++;
                    i3 >>>= 7;
                }
                byte[] bArr2 = this.f36703e;
                int i5 = this.f36705g;
                this.f36705g = i5 + 1;
                bArr2[i5] = (byte) i3;
                this.f36706h++;
                return;
            }
            long j3 = this.f36705g;
            while ((i3 & (-128)) != 0) {
                byte[] bArr3 = this.f36703e;
                int i6 = this.f36705g;
                this.f36705g = i6 + 1;
                UnsafeUtil.m30135O(bArr3, i6, (byte) ((i3 & 127) | 128));
                i3 >>>= 7;
            }
            byte[] bArr4 = this.f36703e;
            int i7 = this.f36705g;
            this.f36705g = i7 + 1;
            UnsafeUtil.m30135O(bArr4, i7, (byte) i3);
            this.f36706h += (int) (((long) this.f36705g) - j3);
        }

        /* JADX INFO: renamed from: a1 */
        final void m29581a1(long j3) {
            if (!CodedOutputStream.f36700d) {
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.f36703e;
                    int i3 = this.f36705g;
                    this.f36705g = i3 + 1;
                    bArr[i3] = (byte) ((((int) j3) & 127) | 128);
                    this.f36706h++;
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.f36703e;
                int i4 = this.f36705g;
                this.f36705g = i4 + 1;
                bArr2[i4] = (byte) j3;
                this.f36706h++;
                return;
            }
            long j4 = this.f36705g;
            while ((j3 & (-128)) != 0) {
                byte[] bArr3 = this.f36703e;
                int i5 = this.f36705g;
                this.f36705g = i5 + 1;
                UnsafeUtil.m30135O(bArr3, i5, (byte) ((((int) j3) & 127) | 128));
                j3 >>>= 7;
            }
            byte[] bArr4 = this.f36703e;
            int i6 = this.f36705g;
            this.f36705g = i6 + 1;
            UnsafeUtil.m30135O(bArr4, i6, (byte) j3);
            this.f36706h += (int) (((long) this.f36705g) - j4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public final int mo29565q0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class ArrayEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        private final byte[] f36707e;

        /* JADX INFO: renamed from: f */
        private final int f36708f;

        /* JADX INFO: renamed from: g */
        private final int f36709g;

        /* JADX INFO: renamed from: h */
        private int f36710h;

        ArrayEncoder(byte[] bArr, int i3, int i4) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i5 = i3 + i4;
            if ((i3 | i4 | (bArr.length - i5)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            this.f36707e = bArr;
            this.f36708f = i3;
            this.f36710h = i3;
            this.f36709g = i5;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: F0 */
        public final void mo29545F0(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                mo29558S0(i3);
            } else {
                mo29559T0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: H0 */
        public final void mo29547H0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29549J0(messageLite);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: I0 */
        final void mo29548I0(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29558S0(((AbstractMessageLite) messageLite).m29116d(schema));
            schema.mo29919a(messageLite, this.f36701a);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: J0 */
        public final void mo29549J0(MessageLite messageLite) throws OutOfSpaceException {
            mo29558S0(messageLite.getSerializedSize());
            messageLite.mo29710a(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public final void mo29550K0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29547H0(3, messageLite);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public final void mo29551L0(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29560a(3, byteString);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: Q0 */
        public final void mo29556Q0(String str) throws OutOfSpaceException {
            int i3 = this.f36710h;
            try {
                int iM29516f0 = CodedOutputStream.m29516f0(str.length() * 3);
                int iM29516f1 = CodedOutputStream.m29516f0(str.length());
                if (iM29516f1 == iM29516f0) {
                    int i4 = i3 + iM29516f1;
                    this.f36710h = i4;
                    int iM30202i = Utf8.m30202i(str, this.f36707e, i4, mo29565q0());
                    this.f36710h = i3;
                    mo29558S0((iM30202i - i3) - iM29516f1);
                    this.f36710h = iM30202i;
                } else {
                    mo29558S0(Utf8.m30204k(str));
                    this.f36710h = Utf8.m30202i(str, this.f36707e, this.f36710h, mo29565q0());
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f36710h = i3;
                m29563l0(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: R0 */
        public final void mo29557R0(int i3, int i4) throws OutOfSpaceException {
            mo29558S0(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: S0 */
        public final void mo29558S0(int i3) throws OutOfSpaceException {
            if (!CodedOutputStream.f36700d || Android.m29147c() || mo29565q0() < 5) {
                while ((i3 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f36707e;
                        int i4 = this.f36710h;
                        this.f36710h = i4 + 1;
                        bArr[i4] = (byte) ((i3 & 127) | 128);
                        i3 >>>= 7;
                    } catch (IndexOutOfBoundsException e3) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), 1), e3);
                    }
                }
                byte[] bArr2 = this.f36707e;
                int i5 = this.f36710h;
                this.f36710h = i5 + 1;
                bArr2[i5] = (byte) i3;
                return;
            }
            if ((i3 & (-128)) == 0) {
                byte[] bArr3 = this.f36707e;
                int i6 = this.f36710h;
                this.f36710h = 1 + i6;
                UnsafeUtil.m30135O(bArr3, i6, (byte) i3);
                return;
            }
            byte[] bArr4 = this.f36707e;
            int i7 = this.f36710h;
            this.f36710h = i7 + 1;
            UnsafeUtil.m30135O(bArr4, i7, (byte) (i3 | 128));
            int i8 = i3 >>> 7;
            if ((i8 & (-128)) == 0) {
                byte[] bArr5 = this.f36707e;
                int i9 = this.f36710h;
                this.f36710h = 1 + i9;
                UnsafeUtil.m30135O(bArr5, i9, (byte) i8);
                return;
            }
            byte[] bArr6 = this.f36707e;
            int i10 = this.f36710h;
            this.f36710h = i10 + 1;
            UnsafeUtil.m30135O(bArr6, i10, (byte) (i8 | 128));
            int i11 = i3 >>> 14;
            if ((i11 & (-128)) == 0) {
                byte[] bArr7 = this.f36707e;
                int i12 = this.f36710h;
                this.f36710h = 1 + i12;
                UnsafeUtil.m30135O(bArr7, i12, (byte) i11);
                return;
            }
            byte[] bArr8 = this.f36707e;
            int i13 = this.f36710h;
            this.f36710h = i13 + 1;
            UnsafeUtil.m30135O(bArr8, i13, (byte) (i11 | 128));
            int i14 = i3 >>> 21;
            if ((i14 & (-128)) == 0) {
                byte[] bArr9 = this.f36707e;
                int i15 = this.f36710h;
                this.f36710h = 1 + i15;
                UnsafeUtil.m30135O(bArr9, i15, (byte) i14);
                return;
            }
            byte[] bArr10 = this.f36707e;
            int i16 = this.f36710h;
            this.f36710h = i16 + 1;
            UnsafeUtil.m30135O(bArr10, i16, (byte) (i14 | 128));
            byte[] bArr11 = this.f36707e;
            int i17 = this.f36710h;
            this.f36710h = 1 + i17;
            UnsafeUtil.m30135O(bArr11, i17, (byte) (i3 >>> 28));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: T0 */
        public final void mo29559T0(long j3) throws OutOfSpaceException {
            if (CodedOutputStream.f36700d && mo29565q0() >= 10) {
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.f36707e;
                    int i3 = this.f36710h;
                    this.f36710h = i3 + 1;
                    UnsafeUtil.m30135O(bArr, i3, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.f36707e;
                int i4 = this.f36710h;
                this.f36710h = 1 + i4;
                UnsafeUtil.m30135O(bArr2, i4, (byte) j3);
                return;
            }
            while ((j3 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f36707e;
                    int i5 = this.f36710h;
                    this.f36710h = i5 + 1;
                    bArr3[i5] = (byte) ((((int) j3) & 127) | 128);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), 1), e3);
                }
            }
            byte[] bArr4 = this.f36707e;
            int i6 = this.f36710h;
            this.f36710h = i6 + 1;
            bArr4[i6] = (byte) j3;
        }

        /* JADX INFO: renamed from: U0 */
        public final int m29582U0() {
            return this.f36710h - this.f36708f;
        }

        /* JADX INFO: renamed from: V0 */
        public final void m29583V0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f36707e, this.f36710h, iRemaining);
                this.f36710h += iRemaining;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), Integer.valueOf(iRemaining)), e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: a */
        public final void mo29560a(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29570v0(byteString);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public final void mo29250g(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i3, this.f36707e, this.f36710h, i4);
                this.f36710h += i4;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), Integer.valueOf(i4)), e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public final void mo29251h(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m29583V0(byteBuffer);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream, androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public final void mo29252i(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() {
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public final int mo29565q0() {
            return this.f36709g - this.f36710h;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: r0 */
        public final void mo29566r0(byte b3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f36707e;
                int i3 = this.f36710h;
                this.f36710h = i3 + 1;
                bArr[i3] = b3;
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), 1), e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: u0 */
        public final void mo29569u0(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29558S0(i4);
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public final void mo29570v0(ByteString byteString) throws OutOfSpaceException {
            mo29558S0(byteString.size());
            byteString.mo29355M(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29566r0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 5);
            mo29573y0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 1);
            mo29574z0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29545F0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeString(int i3, String str) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29556Q0(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29558S0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29559T0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: y0 */
        public final void mo29573y0(int i3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f36707e;
                int i4 = this.f36710h;
                int i5 = i4 + 1;
                this.f36710h = i5;
                bArr[i4] = (byte) (i3 & 255);
                int i6 = i4 + 2;
                this.f36710h = i6;
                bArr[i5] = (byte) ((i3 >> 8) & 255);
                int i7 = i4 + 3;
                this.f36710h = i7;
                bArr[i6] = (byte) ((i3 >> 16) & 255);
                this.f36710h = i4 + 4;
                bArr[i7] = (byte) ((i3 >> 24) & 255);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), 1), e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public final void mo29574z0(long j3) throws OutOfSpaceException {
            try {
                byte[] bArr = this.f36707e;
                int i3 = this.f36710h;
                int i4 = i3 + 1;
                this.f36710h = i4;
                bArr[i3] = (byte) (((int) j3) & 255);
                int i5 = i3 + 2;
                this.f36710h = i5;
                bArr[i4] = (byte) (((int) (j3 >> 8)) & 255);
                int i6 = i3 + 3;
                this.f36710h = i6;
                bArr[i5] = (byte) (((int) (j3 >> 16)) & 255);
                int i7 = i3 + 4;
                this.f36710h = i7;
                bArr[i6] = (byte) (((int) (j3 >> 24)) & 255);
                int i8 = i3 + 5;
                this.f36710h = i8;
                bArr[i7] = (byte) (((int) (j3 >> 32)) & 255);
                int i9 = i3 + 6;
                this.f36710h = i9;
                bArr[i8] = (byte) (((int) (j3 >> 40)) & 255);
                int i10 = i3 + 7;
                this.f36710h = i10;
                bArr[i9] = (byte) (((int) (j3 >> 48)) & 255);
                this.f36710h = i3 + 8;
                bArr[i10] = (byte) (((int) (j3 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f36710h), Integer.valueOf(this.f36709g), 1), e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class ByteOutputEncoder extends AbstractBufferedEncoder {

        /* JADX INFO: renamed from: i */
        private final ByteOutput f36711i;

        /* JADX INFO: renamed from: b1 */
        private void m29584b1() {
            this.f36711i.mo29250g(this.f36703e, 0, this.f36705g);
            this.f36705g = 0;
        }

        /* JADX INFO: renamed from: c1 */
        private void m29585c1(int i3) {
            if (this.f36704f - this.f36705g < i3) {
                m29584b1();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: F0 */
        public void mo29545F0(int i3) {
            if (i3 >= 0) {
                mo29558S0(i3);
            } else {
                mo29559T0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: H0 */
        public void mo29547H0(int i3, MessageLite messageLite) {
            mo29557R0(i3, 2);
            mo29549J0(messageLite);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: I0 */
        void mo29548I0(int i3, MessageLite messageLite, Schema schema) {
            mo29557R0(i3, 2);
            m29586d1(messageLite, schema);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: J0 */
        public void mo29549J0(MessageLite messageLite) {
            mo29558S0(messageLite.getSerializedSize());
            messageLite.mo29710a(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public void mo29550K0(int i3, MessageLite messageLite) {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29547H0(3, messageLite);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public void mo29551L0(int i3, ByteString byteString) {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29560a(3, byteString);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: Q0 */
        public void mo29556Q0(String str) throws OutOfSpaceException {
            int length = str.length() * 3;
            int iM29516f0 = CodedOutputStream.m29516f0(length);
            int i3 = iM29516f0 + length;
            int i4 = this.f36704f;
            if (i3 > i4) {
                byte[] bArr = new byte[length];
                int iM30202i = Utf8.m30202i(str, bArr, 0, length);
                mo29558S0(iM30202i);
                mo29252i(bArr, 0, iM30202i);
                return;
            }
            if (i3 > i4 - this.f36705g) {
                m29584b1();
            }
            int i5 = this.f36705g;
            try {
                int iM29516f1 = CodedOutputStream.m29516f0(str.length());
                if (iM29516f1 == iM29516f0) {
                    int i6 = i5 + iM29516f1;
                    this.f36705g = i6;
                    int iM30202i2 = Utf8.m30202i(str, this.f36703e, i6, this.f36704f - i6);
                    this.f36705g = i5;
                    int i7 = (iM30202i2 - i5) - iM29516f1;
                    m29580Z0(i7);
                    this.f36705g = iM30202i2;
                    this.f36706h += i7;
                } else {
                    int iM30204k = Utf8.m30204k(str);
                    m29580Z0(iM30204k);
                    this.f36705g = Utf8.m30202i(str, this.f36703e, this.f36705g, iM30204k);
                    this.f36706h += iM30204k;
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f36706h -= this.f36705g - i5;
                this.f36705g = i5;
                m29563l0(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: R0 */
        public void mo29557R0(int i3, int i4) {
            mo29558S0(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: S0 */
        public void mo29558S0(int i3) {
            m29585c1(5);
            m29580Z0(i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: T0 */
        public void mo29559T0(long j3) {
            m29585c1(10);
            m29581a1(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: a */
        public void mo29560a(int i3, ByteString byteString) {
            mo29557R0(i3, 2);
            mo29570v0(byteString);
        }

        /* JADX INFO: renamed from: d1 */
        void m29586d1(MessageLite messageLite, Schema schema) {
            mo29558S0(((AbstractMessageLite) messageLite).m29116d(schema));
            schema.mo29919a(messageLite, this.f36701a);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) {
            mo29562k0();
            this.f36711i.mo29250g(bArr, i3, i4);
            this.f36706h += i4;
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) {
            mo29562k0();
            int iRemaining = byteBuffer.remaining();
            this.f36711i.mo29251h(byteBuffer);
            this.f36706h += iRemaining;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream, androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) {
            mo29562k0();
            this.f36711i.mo29252i(bArr, i3, i4);
            this.f36706h += i4;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() {
            if (this.f36705g > 0) {
                m29584b1();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: r0 */
        public void mo29566r0(byte b3) {
            if (this.f36705g == this.f36704f) {
                m29584b1();
            }
            m29575U0(b3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: u0 */
        public void mo29569u0(byte[] bArr, int i3, int i4) {
            mo29558S0(i4);
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public void mo29570v0(ByteString byteString) {
            mo29558S0(byteString.size());
            byteString.mo29355M(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) {
            m29585c1(11);
            m29579Y0(i3, 0);
            m29575U0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) {
            m29585c1(14);
            m29579Y0(i3, 5);
            m29576V0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) {
            m29585c1(18);
            m29579Y0(i3, 1);
            m29577W0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) {
            m29585c1(20);
            m29579Y0(i3, 0);
            m29578X0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29556Q0(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) {
            m29585c1(20);
            m29579Y0(i3, 0);
            m29580Z0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) {
            m29585c1(20);
            m29579Y0(i3, 0);
            m29581a1(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: y0 */
        public void mo29573y0(int i3) {
            m29585c1(4);
            m29576V0(i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public void mo29574z0(long j3) {
            m29585c1(8);
            m29577W0(j3);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class HeapNioEncoder extends ArrayEncoder {

        /* JADX INFO: renamed from: i */
        private final ByteBuffer f36712i;

        /* JADX INFO: renamed from: j */
        private int f36713j;

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream.ArrayEncoder, androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() {
            this.f36712i.position(this.f36713j + m29582U0());
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class OutputStreamEncoder extends AbstractBufferedEncoder {

        /* JADX INFO: renamed from: i */
        private final OutputStream f36714i;

        OutputStreamEncoder(OutputStream outputStream, int i3) {
            super(i3);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f36714i = outputStream;
        }

        /* JADX INFO: renamed from: b1 */
        private void m29587b1() throws IOException {
            this.f36714i.write(this.f36703e, 0, this.f36705g);
            this.f36705g = 0;
        }

        /* JADX INFO: renamed from: c1 */
        private void m29588c1(int i3) throws IOException {
            if (this.f36704f - this.f36705g < i3) {
                m29587b1();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: F0 */
        public void mo29545F0(int i3) throws IOException {
            if (i3 >= 0) {
                mo29558S0(i3);
            } else {
                mo29559T0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: H0 */
        public void mo29547H0(int i3, MessageLite messageLite) throws IOException {
            mo29557R0(i3, 2);
            mo29549J0(messageLite);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: I0 */
        void mo29548I0(int i3, MessageLite messageLite, Schema schema) throws IOException {
            mo29557R0(i3, 2);
            m29590e1(messageLite, schema);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: J0 */
        public void mo29549J0(MessageLite messageLite) throws IOException {
            mo29558S0(messageLite.getSerializedSize());
            messageLite.mo29710a(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public void mo29550K0(int i3, MessageLite messageLite) throws IOException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29547H0(3, messageLite);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public void mo29551L0(int i3, ByteString byteString) throws IOException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29560a(3, byteString);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: Q0 */
        public void mo29556Q0(String str) throws IOException {
            int iM30204k;
            try {
                int length = str.length() * 3;
                int iM29516f0 = CodedOutputStream.m29516f0(length);
                int i3 = iM29516f0 + length;
                int i4 = this.f36704f;
                if (i3 > i4) {
                    byte[] bArr = new byte[length];
                    int iM30202i = Utf8.m30202i(str, bArr, 0, length);
                    mo29558S0(iM30202i);
                    mo29252i(bArr, 0, iM30202i);
                    return;
                }
                if (i3 > i4 - this.f36705g) {
                    m29587b1();
                }
                int iM29516f1 = CodedOutputStream.m29516f0(str.length());
                int i5 = this.f36705g;
                try {
                    if (iM29516f1 == iM29516f0) {
                        int i6 = i5 + iM29516f1;
                        this.f36705g = i6;
                        int iM30202i2 = Utf8.m30202i(str, this.f36703e, i6, this.f36704f - i6);
                        this.f36705g = i5;
                        iM30204k = (iM30202i2 - i5) - iM29516f1;
                        m29580Z0(iM30204k);
                        this.f36705g = iM30202i2;
                    } else {
                        iM30204k = Utf8.m30204k(str);
                        m29580Z0(iM30204k);
                        this.f36705g = Utf8.m30202i(str, this.f36703e, this.f36705g, iM30204k);
                    }
                    this.f36706h += iM30204k;
                } catch (Utf8.UnpairedSurrogateException e3) {
                    this.f36706h -= this.f36705g - i5;
                    this.f36705g = i5;
                    throw e3;
                } catch (ArrayIndexOutOfBoundsException e4) {
                    throw new OutOfSpaceException(e4);
                }
            } catch (Utf8.UnpairedSurrogateException e5) {
                m29563l0(str, e5);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: R0 */
        public void mo29557R0(int i3, int i4) throws IOException {
            mo29558S0(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: S0 */
        public void mo29558S0(int i3) throws IOException {
            m29588c1(5);
            m29580Z0(i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: T0 */
        public void mo29559T0(long j3) throws IOException {
            m29588c1(10);
            m29581a1(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: a */
        public void mo29560a(int i3, ByteString byteString) throws IOException {
            mo29557R0(i3, 2);
            mo29570v0(byteString);
        }

        /* JADX INFO: renamed from: d1 */
        public void m29589d1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i3 = this.f36704f;
            int i4 = this.f36705g;
            if (i3 - i4 >= iRemaining) {
                byteBuffer.get(this.f36703e, i4, iRemaining);
                this.f36705g += iRemaining;
                this.f36706h += iRemaining;
                return;
            }
            int i5 = i3 - i4;
            byteBuffer.get(this.f36703e, i4, i5);
            int i6 = iRemaining - i5;
            this.f36705g = this.f36704f;
            this.f36706h += i5;
            m29587b1();
            while (true) {
                int i7 = this.f36704f;
                if (i6 <= i7) {
                    byteBuffer.get(this.f36703e, 0, i6);
                    this.f36705g = i6;
                    this.f36706h += i6;
                    return;
                } else {
                    byteBuffer.get(this.f36703e, 0, i7);
                    this.f36714i.write(this.f36703e, 0, this.f36704f);
                    int i8 = this.f36704f;
                    i6 -= i8;
                    this.f36706h += i8;
                }
            }
        }

        /* JADX INFO: renamed from: e1 */
        void m29590e1(MessageLite messageLite, Schema schema) throws IOException {
            mo29558S0(((AbstractMessageLite) messageLite).m29116d(schema));
            schema.mo29919a(messageLite, this.f36701a);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) throws IOException {
            int i5 = this.f36704f;
            int i6 = this.f36705g;
            if (i5 - i6 >= i4) {
                System.arraycopy(bArr, i3, this.f36703e, i6, i4);
                this.f36705g += i4;
                this.f36706h += i4;
                return;
            }
            int i7 = i5 - i6;
            System.arraycopy(bArr, i3, this.f36703e, i6, i7);
            int i8 = i3 + i7;
            int i9 = i4 - i7;
            this.f36705g = this.f36704f;
            this.f36706h += i7;
            m29587b1();
            if (i9 <= this.f36704f) {
                System.arraycopy(bArr, i8, this.f36703e, 0, i9);
                this.f36705g = i9;
            } else {
                this.f36714i.write(bArr, i8, i9);
            }
            this.f36706h += i9;
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) throws IOException {
            m29589d1(byteBuffer);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream, androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) throws IOException {
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() throws IOException {
            if (this.f36705g > 0) {
                m29587b1();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: r0 */
        public void mo29566r0(byte b3) throws IOException {
            if (this.f36705g == this.f36704f) {
                m29587b1();
            }
            m29575U0(b3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: u0 */
        public void mo29569u0(byte[] bArr, int i3, int i4) throws IOException {
            mo29558S0(i4);
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public void mo29570v0(ByteString byteString) throws IOException {
            mo29558S0(byteString.size());
            byteString.mo29355M(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws IOException {
            m29588c1(11);
            m29579Y0(i3, 0);
            m29575U0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws IOException {
            m29588c1(14);
            m29579Y0(i3, 5);
            m29576V0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws IOException {
            m29588c1(18);
            m29579Y0(i3, 1);
            m29577W0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws IOException {
            m29588c1(20);
            m29579Y0(i3, 0);
            m29578X0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            mo29557R0(i3, 2);
            mo29556Q0(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws IOException {
            m29588c1(20);
            m29579Y0(i3, 0);
            m29580Z0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws IOException {
            m29588c1(20);
            m29579Y0(i3, 0);
            m29581a1(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: y0 */
        public void mo29573y0(int i3) throws IOException {
            m29588c1(4);
            m29576V0(i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public void mo29574z0(long j3) throws IOException {
            m29588c1(8);
            m29577W0(j3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class SafeDirectNioEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        private final ByteBuffer f36715e;

        /* JADX INFO: renamed from: f */
        private final ByteBuffer f36716f;

        /* JADX INFO: renamed from: U0 */
        private void m29591U0(String str) throws OutOfSpaceException {
            try {
                Utf8.m30203j(str, this.f36716f);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: F0 */
        public void mo29545F0(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                mo29558S0(i3);
            } else {
                mo29559T0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: H0 */
        public void mo29547H0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29549J0(messageLite);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: I0 */
        void mo29548I0(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            m29593W0(messageLite, schema);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: J0 */
        public void mo29549J0(MessageLite messageLite) throws OutOfSpaceException {
            mo29558S0(messageLite.getSerializedSize());
            messageLite.mo29710a(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public void mo29550K0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29547H0(3, messageLite);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public void mo29551L0(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29560a(3, byteString);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: Q0 */
        public void mo29556Q0(String str) throws OutOfSpaceException {
            int iPosition = this.f36716f.position();
            try {
                int iM29516f0 = CodedOutputStream.m29516f0(str.length() * 3);
                int iM29516f1 = CodedOutputStream.m29516f0(str.length());
                if (iM29516f1 == iM29516f0) {
                    int iPosition2 = this.f36716f.position() + iM29516f1;
                    this.f36716f.position(iPosition2);
                    m29591U0(str);
                    int iPosition3 = this.f36716f.position();
                    this.f36716f.position(iPosition);
                    mo29558S0(iPosition3 - iPosition2);
                    this.f36716f.position(iPosition3);
                } else {
                    mo29558S0(Utf8.m30204k(str));
                    m29591U0(str);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f36716f.position(iPosition);
                m29563l0(str, e3);
            } catch (IllegalArgumentException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: R0 */
        public void mo29557R0(int i3, int i4) throws OutOfSpaceException {
            mo29558S0(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: S0 */
        public void mo29558S0(int i3) throws OutOfSpaceException {
            while ((i3 & (-128)) != 0) {
                try {
                    this.f36716f.put((byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                } catch (BufferOverflowException e3) {
                    throw new OutOfSpaceException(e3);
                }
            }
            this.f36716f.put((byte) i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: T0 */
        public void mo29559T0(long j3) throws OutOfSpaceException {
            while (((-128) & j3) != 0) {
                try {
                    this.f36716f.put((byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                } catch (BufferOverflowException e3) {
                    throw new OutOfSpaceException(e3);
                }
            }
            this.f36716f.put((byte) j3);
        }

        /* JADX INFO: renamed from: V0 */
        public void m29592V0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                this.f36716f.put(byteBuffer);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        /* JADX INFO: renamed from: W0 */
        void m29593W0(MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            mo29558S0(((AbstractMessageLite) messageLite).m29116d(schema));
            schema.mo29919a(messageLite, this.f36701a);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: a */
        public void mo29560a(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29570v0(byteString);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            try {
                this.f36716f.put(bArr, i3, i4);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            } catch (BufferOverflowException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m29592V0(byteBuffer);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream, androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() {
            this.f36715e.position(this.f36716f.position());
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public int mo29565q0() {
            return this.f36716f.remaining();
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: r0 */
        public void mo29566r0(byte b3) throws OutOfSpaceException {
            try {
                this.f36716f.put(b3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: u0 */
        public void mo29569u0(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29558S0(i4);
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public void mo29570v0(ByteString byteString) throws OutOfSpaceException {
            mo29558S0(byteString.size());
            byteString.mo29355M(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29566r0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 5);
            mo29573y0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 1);
            mo29574z0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29545F0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29556Q0(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29558S0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29559T0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: y0 */
        public void mo29573y0(int i3) throws OutOfSpaceException {
            try {
                this.f36716f.putInt(i3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public void mo29574z0(long j3) throws OutOfSpaceException {
            try {
                this.f36716f.putLong(j3);
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class UnsafeDirectNioEncoder extends CodedOutputStream {

        /* JADX INFO: renamed from: e */
        private final ByteBuffer f36717e;

        /* JADX INFO: renamed from: f */
        private final ByteBuffer f36718f;

        /* JADX INFO: renamed from: g */
        private final long f36719g;

        /* JADX INFO: renamed from: h */
        private final long f36720h;

        /* JADX INFO: renamed from: i */
        private final long f36721i;

        /* JADX INFO: renamed from: j */
        private long f36722j;

        /* JADX INFO: renamed from: U0 */
        private int m29594U0(long j3) {
            return (int) (j3 - this.f36719g);
        }

        /* JADX INFO: renamed from: V0 */
        private void m29595V0(long j3) {
            this.f36718f.position(m29594U0(j3));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: F0 */
        public void mo29545F0(int i3) throws OutOfSpaceException {
            if (i3 >= 0) {
                mo29558S0(i3);
            } else {
                mo29559T0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: H0 */
        public void mo29547H0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29549J0(messageLite);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: I0 */
        void mo29548I0(int i3, MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            m29597X0(messageLite, schema);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: J0 */
        public void mo29549J0(MessageLite messageLite) throws OutOfSpaceException {
            mo29558S0(messageLite.getSerializedSize());
            messageLite.mo29710a(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: K0 */
        public void mo29550K0(int i3, MessageLite messageLite) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29547H0(3, messageLite);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: L0 */
        public void mo29551L0(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(1, 3);
            writeUInt32(2, i3);
            mo29560a(3, byteString);
            mo29557R0(1, 4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: Q0 */
        public void mo29556Q0(String str) throws OutOfSpaceException {
            long j3 = this.f36722j;
            try {
                int iM29516f0 = CodedOutputStream.m29516f0(str.length() * 3);
                int iM29516f1 = CodedOutputStream.m29516f0(str.length());
                if (iM29516f1 == iM29516f0) {
                    int iM29594U0 = m29594U0(this.f36722j) + iM29516f1;
                    this.f36718f.position(iM29594U0);
                    Utf8.m30203j(str, this.f36718f);
                    int iPosition = this.f36718f.position() - iM29594U0;
                    mo29558S0(iPosition);
                    this.f36722j += (long) iPosition;
                } else {
                    int iM30204k = Utf8.m30204k(str);
                    mo29558S0(iM30204k);
                    m29595V0(this.f36722j);
                    Utf8.m30203j(str, this.f36718f);
                    this.f36722j += (long) iM30204k;
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.f36722j = j3;
                m29595V0(j3);
                m29563l0(str, e3);
            } catch (IllegalArgumentException e4) {
                throw new OutOfSpaceException(e4);
            } catch (IndexOutOfBoundsException e5) {
                throw new OutOfSpaceException(e5);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: R0 */
        public void mo29557R0(int i3, int i4) throws OutOfSpaceException {
            mo29558S0(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: S0 */
        public void mo29558S0(int i3) throws OutOfSpaceException {
            if (this.f36722j <= this.f36721i) {
                while ((i3 & (-128)) != 0) {
                    long j3 = this.f36722j;
                    this.f36722j = j3 + 1;
                    UnsafeUtil.m30134N(j3, (byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                }
                long j4 = this.f36722j;
                this.f36722j = 1 + j4;
                UnsafeUtil.m30134N(j4, (byte) i3);
                return;
            }
            while (true) {
                long j5 = this.f36722j;
                if (j5 >= this.f36720h) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f36722j), Long.valueOf(this.f36720h), 1));
                }
                if ((i3 & (-128)) == 0) {
                    this.f36722j = 1 + j5;
                    UnsafeUtil.m30134N(j5, (byte) i3);
                    return;
                } else {
                    this.f36722j = j5 + 1;
                    UnsafeUtil.m30134N(j5, (byte) ((i3 & 127) | 128));
                    i3 >>>= 7;
                }
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: T0 */
        public void mo29559T0(long j3) throws OutOfSpaceException {
            if (this.f36722j <= this.f36721i) {
                while ((j3 & (-128)) != 0) {
                    long j4 = this.f36722j;
                    this.f36722j = j4 + 1;
                    UnsafeUtil.m30134N(j4, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
                long j5 = this.f36722j;
                this.f36722j = 1 + j5;
                UnsafeUtil.m30134N(j5, (byte) j3);
                return;
            }
            while (true) {
                long j6 = this.f36722j;
                if (j6 >= this.f36720h) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f36722j), Long.valueOf(this.f36720h), 1));
                }
                if ((j3 & (-128)) == 0) {
                    this.f36722j = 1 + j6;
                    UnsafeUtil.m30134N(j6, (byte) j3);
                    return;
                } else {
                    this.f36722j = j6 + 1;
                    UnsafeUtil.m30134N(j6, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
            }
        }

        /* JADX INFO: renamed from: W0 */
        public void m29596W0(ByteBuffer byteBuffer) throws OutOfSpaceException {
            try {
                int iRemaining = byteBuffer.remaining();
                m29595V0(this.f36722j);
                this.f36718f.put(byteBuffer);
                this.f36722j += (long) iRemaining;
            } catch (BufferOverflowException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        /* JADX INFO: renamed from: X0 */
        void m29597X0(MessageLite messageLite, Schema schema) throws OutOfSpaceException {
            mo29558S0(((AbstractMessageLite) messageLite).m29116d(schema));
            schema.mo29919a(messageLite, this.f36701a);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: a */
        public void mo29560a(int i3, ByteString byteString) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29570v0(byteString);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            if (bArr != null && i3 >= 0 && i4 >= 0 && bArr.length - i4 >= i3) {
                long j3 = i4;
                long j4 = this.f36720h - j3;
                long j5 = this.f36722j;
                if (j4 >= j5) {
                    UnsafeUtil.m30159o(bArr, i3, j5, j3);
                    this.f36722j += j3;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f36722j), Long.valueOf(this.f36720h), Integer.valueOf(i4)));
            }
            throw new NullPointerException("value");
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) throws OutOfSpaceException {
            m29596W0(byteBuffer);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream, androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: k0 */
        public void mo29562k0() {
            this.f36717e.position(m29594U0(this.f36722j));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: q0 */
        public int mo29565q0() {
            return (int) (this.f36720h - this.f36722j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: r0 */
        public void mo29566r0(byte b3) throws OutOfSpaceException {
            long j3 = this.f36722j;
            if (j3 >= this.f36720h) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f36722j), Long.valueOf(this.f36720h), 1));
            }
            this.f36722j = 1 + j3;
            UnsafeUtil.m30134N(j3, b3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: u0 */
        public void mo29569u0(byte[] bArr, int i3, int i4) throws OutOfSpaceException {
            mo29558S0(i4);
            mo29250g(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: v0 */
        public void mo29570v0(ByteString byteString) throws OutOfSpaceException {
            mo29558S0(byteString.size());
            byteString.mo29355M(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z2) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29566r0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 5);
            mo29573y0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 1);
            mo29574z0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29545F0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws OutOfSpaceException {
            mo29557R0(i3, 2);
            mo29556Q0(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i4) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29558S0(i4);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j3) throws OutOfSpaceException {
            mo29557R0(i3, 0);
            mo29559T0(j3);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: y0 */
        public void mo29573y0(int i3) {
            this.f36718f.putInt(m29594U0(this.f36722j), i3);
            this.f36722j += 4;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        /* JADX INFO: renamed from: z0 */
        public void mo29574z0(long j3) {
            this.f36718f.putLong(m29594U0(this.f36722j), j3);
            this.f36722j += 8;
        }
    }

    private CodedOutputStream() {
    }

    /* JADX INFO: renamed from: A */
    static int m29485A(int i3, MessageLite messageLite, Schema schema) {
        return (m29514d0(i3) * 2) + m29487C(messageLite, schema);
    }

    /* JADX INFO: renamed from: B */
    public static int m29486B(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    /* JADX INFO: renamed from: C */
    static int m29487C(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).m29116d(schema);
    }

    /* JADX INFO: renamed from: D */
    public static int m29488D(int i3, int i4) {
        return m29514d0(i3) + m29489E(i4);
    }

    /* JADX INFO: renamed from: E */
    public static int m29489E(int i3) {
        if (i3 >= 0) {
            return m29516f0(i3);
        }
        return 10;
    }

    /* JADX INFO: renamed from: F */
    public static int m29490F(int i3, long j3) {
        return m29514d0(i3) + m29491G(j3);
    }

    /* JADX INFO: renamed from: G */
    public static int m29491G(long j3) {
        return m29518h0(j3);
    }

    /* JADX INFO: renamed from: H */
    public static int m29492H(int i3, LazyFieldLite lazyFieldLite) {
        return (m29514d0(1) * 2) + m29515e0(2, i3) + m29493I(3, lazyFieldLite);
    }

    /* JADX INFO: renamed from: I */
    public static int m29493I(int i3, LazyFieldLite lazyFieldLite) {
        return m29514d0(i3) + m29494J(lazyFieldLite);
    }

    /* JADX INFO: renamed from: J */
    public static int m29494J(LazyFieldLite lazyFieldLite) {
        return m29495K(lazyFieldLite.m29780b());
    }

    /* JADX INFO: renamed from: K */
    static int m29495K(int i3) {
        return m29516f0(i3) + i3;
    }

    /* JADX INFO: renamed from: L */
    public static int m29496L(int i3, MessageLite messageLite) {
        return (m29514d0(1) * 2) + m29515e0(2, i3) + m29497M(3, messageLite);
    }

    /* JADX INFO: renamed from: M */
    public static int m29497M(int i3, MessageLite messageLite) {
        return m29514d0(i3) + m29499O(messageLite);
    }

    /* JADX INFO: renamed from: N */
    static int m29498N(int i3, MessageLite messageLite, Schema schema) {
        return m29514d0(i3) + m29500P(messageLite, schema);
    }

    /* JADX INFO: renamed from: O */
    public static int m29499O(MessageLite messageLite) {
        return m29495K(messageLite.getSerializedSize());
    }

    /* JADX INFO: renamed from: P */
    static int m29500P(MessageLite messageLite, Schema schema) {
        return m29495K(((AbstractMessageLite) messageLite).m29116d(schema));
    }

    /* JADX INFO: renamed from: Q */
    static int m29501Q(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    /* JADX INFO: renamed from: R */
    public static int m29502R(int i3, ByteString byteString) {
        return (m29514d0(1) * 2) + m29515e0(2, i3) + m29526o(3, byteString);
    }

    /* JADX INFO: renamed from: S */
    public static int m29503S(int i3) {
        return m29516f0(i3);
    }

    /* JADX INFO: renamed from: T */
    public static int m29504T(int i3, int i4) {
        return m29514d0(i3) + m29505U(i4);
    }

    /* JADX INFO: renamed from: U */
    public static int m29505U(int i3) {
        return 4;
    }

    /* JADX INFO: renamed from: V */
    public static int m29506V(int i3, long j3) {
        return m29514d0(i3) + m29507W(j3);
    }

    /* JADX INFO: renamed from: W */
    public static int m29507W(long j3) {
        return 8;
    }

    /* JADX INFO: renamed from: X */
    public static int m29508X(int i3, int i4) {
        return m29514d0(i3) + m29509Y(i4);
    }

    /* JADX INFO: renamed from: Y */
    public static int m29509Y(int i3) {
        return m29516f0(m29519i0(i3));
    }

    /* JADX INFO: renamed from: Z */
    public static int m29510Z(int i3, long j3) {
        return m29514d0(i3) + m29511a0(j3);
    }

    /* JADX INFO: renamed from: a0 */
    public static int m29511a0(long j3) {
        return m29518h0(m29521j0(j3));
    }

    /* JADX INFO: renamed from: b0 */
    public static int m29512b0(int i3, String str) {
        return m29514d0(i3) + m29513c0(str);
    }

    /* JADX INFO: renamed from: c0 */
    public static int m29513c0(String str) {
        int length;
        try {
            length = Utf8.m30204k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.f36896a).length;
        }
        return m29495K(length);
    }

    /* JADX INFO: renamed from: d0 */
    public static int m29514d0(int i3) {
        return m29516f0(WireFormat.m30263c(i3, 0));
    }

    /* JADX INFO: renamed from: e0 */
    public static int m29515e0(int i3, int i4) {
        return m29514d0(i3) + m29516f0(i4);
    }

    /* JADX INFO: renamed from: f0 */
    public static int m29516f0(int i3) {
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

    /* JADX INFO: renamed from: g0 */
    public static int m29517g0(int i3, long j3) {
        return m29514d0(i3) + m29518h0(j3);
    }

    /* JADX INFO: renamed from: h0 */
    public static int m29518h0(long j3) {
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

    /* JADX INFO: renamed from: i0 */
    public static int m29519i0(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    /* JADX INFO: renamed from: j0 */
    public static long m29521j0(long j3) {
        return (j3 >> 63) ^ (j3 << 1);
    }

    /* JADX INFO: renamed from: l */
    public static int m29522l(int i3, boolean z2) {
        return m29514d0(i3) + m29523m(z2);
    }

    /* JADX INFO: renamed from: m */
    public static int m29523m(boolean z2) {
        return 1;
    }

    /* JADX INFO: renamed from: n */
    public static int m29524n(byte[] bArr) {
        return m29495K(bArr.length);
    }

    /* JADX INFO: renamed from: n0 */
    public static CodedOutputStream m29525n0(OutputStream outputStream, int i3) {
        return new OutputStreamEncoder(outputStream, i3);
    }

    /* JADX INFO: renamed from: o */
    public static int m29526o(int i3, ByteString byteString) {
        return m29514d0(i3) + m29528p(byteString);
    }

    /* JADX INFO: renamed from: o0 */
    public static CodedOutputStream m29527o0(byte[] bArr) {
        return m29529p0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: p */
    public static int m29528p(ByteString byteString) {
        return m29495K(byteString.size());
    }

    /* JADX INFO: renamed from: p0 */
    public static CodedOutputStream m29529p0(byte[] bArr, int i3, int i4) {
        return new ArrayEncoder(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: q */
    public static int m29530q(int i3, double d3) {
        return m29514d0(i3) + m29531r(d3);
    }

    /* JADX INFO: renamed from: r */
    public static int m29531r(double d3) {
        return 8;
    }

    /* JADX INFO: renamed from: s */
    public static int m29532s(int i3, int i4) {
        return m29514d0(i3) + m29533t(i4);
    }

    /* JADX INFO: renamed from: t */
    public static int m29533t(int i3) {
        return m29489E(i3);
    }

    /* JADX INFO: renamed from: u */
    public static int m29534u(int i3, int i4) {
        return m29514d0(i3) + m29535v(i4);
    }

    /* JADX INFO: renamed from: v */
    public static int m29535v(int i3) {
        return 4;
    }

    /* JADX INFO: renamed from: w */
    public static int m29536w(int i3, long j3) {
        return m29514d0(i3) + m29537x(j3);
    }

    /* JADX INFO: renamed from: x */
    public static int m29537x(long j3) {
        return 8;
    }

    /* JADX INFO: renamed from: y */
    public static int m29538y(int i3, float f3) {
        return m29514d0(i3) + m29539z(f3);
    }

    /* JADX INFO: renamed from: z */
    public static int m29539z(float f3) {
        return 4;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m29540A0(float f3) {
        mo29573y0(Float.floatToRawIntBits(f3));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m29541B0(int i3, MessageLite messageLite) {
        mo29557R0(i3, 3);
        m29543D0(messageLite);
        mo29557R0(i3, 4);
    }

    /* JADX INFO: renamed from: C0 */
    final void m29542C0(int i3, MessageLite messageLite, Schema schema) {
        mo29557R0(i3, 3);
        m29544E0(messageLite, schema);
        mo29557R0(i3, 4);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m29543D0(MessageLite messageLite) {
        messageLite.mo29710a(this);
    }

    /* JADX INFO: renamed from: E0 */
    final void m29544E0(MessageLite messageLite, Schema schema) {
        schema.mo29919a(messageLite, this.f36701a);
    }

    /* JADX INFO: renamed from: F0 */
    public abstract void mo29545F0(int i3);

    /* JADX INFO: renamed from: G0 */
    public final void m29546G0(long j3) {
        mo29559T0(j3);
    }

    /* JADX INFO: renamed from: H0 */
    public abstract void mo29547H0(int i3, MessageLite messageLite);

    /* JADX INFO: renamed from: I0 */
    abstract void mo29548I0(int i3, MessageLite messageLite, Schema schema);

    /* JADX INFO: renamed from: J0 */
    public abstract void mo29549J0(MessageLite messageLite);

    /* JADX INFO: renamed from: K0 */
    public abstract void mo29550K0(int i3, MessageLite messageLite);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo29551L0(int i3, ByteString byteString);

    /* JADX INFO: renamed from: M0 */
    public final void m29552M0(int i3) {
        mo29573y0(i3);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m29553N0(long j3) {
        mo29574z0(j3);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m29554O0(int i3) {
        mo29558S0(m29519i0(i3));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m29555P0(long j3) {
        mo29559T0(m29521j0(j3));
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract void mo29556Q0(String str);

    /* JADX INFO: renamed from: R0 */
    public abstract void mo29557R0(int i3, int i4);

    /* JADX INFO: renamed from: S0 */
    public abstract void mo29558S0(int i3);

    /* JADX INFO: renamed from: T0 */
    public abstract void mo29559T0(long j3);

    /* JADX INFO: renamed from: a */
    public abstract void mo29560a(int i3, ByteString byteString);

    @Override // androidx.content.preferences.protobuf.ByteOutput
    /* JADX INFO: renamed from: i */
    public abstract void mo29252i(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: k */
    public final void m29561k() {
        if (mo29565q0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: k0 */
    public abstract void mo29562k0();

    /* JADX INFO: renamed from: l0 */
    final void m29563l0(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        f36699c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.f36896a);
        try {
            mo29558S0(bytes.length);
            mo29252i(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new OutOfSpaceException(e4);
        }
    }

    /* JADX INFO: renamed from: m0 */
    boolean m29564m0() {
        return this.f36702b;
    }

    /* JADX INFO: renamed from: q0 */
    public abstract int mo29565q0();

    /* JADX INFO: renamed from: r0 */
    public abstract void mo29566r0(byte b3);

    /* JADX INFO: renamed from: s0 */
    public final void m29567s0(boolean z2) {
        mo29566r0(z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m29568t0(byte[] bArr) {
        mo29569u0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: u0 */
    abstract void mo29569u0(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo29570v0(ByteString byteString);

    /* JADX INFO: renamed from: w0 */
    public final void m29571w0(double d3) {
        mo29574z0(Double.doubleToRawLongBits(d3));
    }

    public abstract void writeBool(int i3, boolean z2);

    public final void writeDouble(int i3, double d3) {
        writeFixed64(i3, Double.doubleToRawLongBits(d3));
    }

    public final void writeEnum(int i3, int i4) {
        writeInt32(i3, i4);
    }

    public abstract void writeFixed32(int i3, int i4);

    public abstract void writeFixed64(int i3, long j3);

    public final void writeFloat(int i3, float f3) {
        writeFixed32(i3, Float.floatToRawIntBits(f3));
    }

    public abstract void writeInt32(int i3, int i4);

    public final void writeInt64(int i3, long j3) {
        writeUInt64(i3, j3);
    }

    public final void writeSFixed32(int i3, int i4) {
        writeFixed32(i3, i4);
    }

    public final void writeSFixed64(int i3, long j3) {
        writeFixed64(i3, j3);
    }

    public final void writeSInt32(int i3, int i4) {
        writeUInt32(i3, m29519i0(i4));
    }

    public final void writeSInt64(int i3, long j3) {
        writeUInt64(i3, m29521j0(j3));
    }

    public abstract void writeString(int i3, String str);

    public abstract void writeUInt32(int i3, int i4);

    public abstract void writeUInt64(int i3, long j3);

    /* JADX INFO: renamed from: x0 */
    public final void m29572x0(int i3) {
        mo29545F0(i3);
    }

    /* JADX INFO: renamed from: y0 */
    public abstract void mo29573y0(int i3);

    /* JADX INFO: renamed from: z0 */
    public abstract void mo29574z0(long j3);
}
