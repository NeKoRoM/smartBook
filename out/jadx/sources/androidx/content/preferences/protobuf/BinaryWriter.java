package androidx.content.preferences.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes12.dex */
abstract class BinaryWriter extends ByteOutput implements Writer {

    /* JADX INFO: renamed from: a */
    private final BufferAllocator f36591a;

    /* JADX INFO: renamed from: b */
    private final int f36592b;

    /* JADX INFO: renamed from: c */
    final ArrayDeque f36593c;

    /* JADX INFO: renamed from: d */
    int f36594d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryWriter$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C21871 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36595a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f36595a = iArr;
            try {
                iArr[WireFormat.FieldType.f37150l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36595a[WireFormat.FieldType.f37149k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36595a[WireFormat.FieldType.f37148j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36595a[WireFormat.FieldType.f37147i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36595a[WireFormat.FieldType.f37145g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36595a[WireFormat.FieldType.f37157s.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36595a[WireFormat.FieldType.f37158t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36595a[WireFormat.FieldType.f37159u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36595a[WireFormat.FieldType.f37160v.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36595a[WireFormat.FieldType.f37151m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36595a[WireFormat.FieldType.f37155q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36595a[WireFormat.FieldType.f37146h.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36595a[WireFormat.FieldType.f37144f.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36595a[WireFormat.FieldType.f37143d.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f36595a[WireFormat.FieldType.f37153o.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f36595a[WireFormat.FieldType.f37154p.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f36595a[WireFormat.FieldType.f37156r.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class SafeDirectWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private ByteBuffer f36596e;

        /* JADX INFO: renamed from: f */
        private int f36597f;

        /* JADX INFO: renamed from: g */
        private int f36598g;

        /* JADX INFO: renamed from: W */
        private int m29223W() {
            return this.f36597f - this.f36598g;
        }

        /* JADX INFO: renamed from: Y */
        private void m29224Y() {
            m29226a0(m29215m());
        }

        /* JADX INFO: renamed from: Z */
        private void m29225Z(int i3) {
            m29226a0(m29216n(i3));
        }

        /* JADX INFO: renamed from: a0 */
        private void m29226a0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo29140d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferMo29142f = allocatedBuffer.mo29142f();
            if (!byteBufferMo29142f.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            m29244X();
            this.f36593c.addFirst(allocatedBuffer);
            this.f36596e = byteBufferMo29142f;
            byteBufferMo29142f.limit(byteBufferMo29142f.capacity());
            this.f36596e.position(0);
            this.f36596e.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.f36596e.limit() - 1;
            this.f36597f = iLimit;
            this.f36598g = iLimit;
        }

        /* JADX INFO: renamed from: b0 */
        private int m29227b0() {
            return this.f36598g + 1;
        }

        /* JADX INFO: renamed from: e0 */
        private void m29228e0(int i3) {
            ByteBuffer byteBuffer = this.f36596e;
            int i4 = this.f36598g;
            this.f36598g = i4 - 1;
            byteBuffer.put(i4, (byte) (i3 >>> 28));
            int i5 = this.f36598g;
            this.f36598g = i5 - 4;
            this.f36596e.putInt(i5 - 3, (i3 & 127) | 128 | ((((i3 >>> 21) & 127) | 128) << 24) | ((((i3 >>> 14) & 127) | 128) << 16) | ((((i3 >>> 7) & 127) | 128) << 8));
        }

        /* JADX INFO: renamed from: f0 */
        private void m29229f0(int i3) {
            int i4 = this.f36598g;
            this.f36598g = i4 - 4;
            this.f36596e.putInt(i4 - 3, (i3 & 127) | 128 | ((266338304 & i3) << 3) | (((2080768 & i3) | 2097152) << 2) | (((i3 & 16256) | Http2.INITIAL_MAX_FRAME_SIZE) << 1));
        }

        /* JADX INFO: renamed from: g0 */
        private void m29230g0(int i3) {
            ByteBuffer byteBuffer = this.f36596e;
            int i4 = this.f36598g;
            this.f36598g = i4 - 1;
            byteBuffer.put(i4, (byte) i3);
        }

        /* JADX INFO: renamed from: h0 */
        private void m29231h0(int i3) {
            int i4 = this.f36598g - 3;
            this.f36598g = i4;
            this.f36596e.putInt(i4, (((i3 & 127) | 128) << 8) | ((2080768 & i3) << 10) | (((i3 & 16256) | Http2.INITIAL_MAX_FRAME_SIZE) << 9));
        }

        /* JADX INFO: renamed from: i0 */
        private void m29232i0(int i3) {
            int i4 = this.f36598g;
            this.f36598g = i4 - 2;
            this.f36596e.putShort(i4 - 1, (short) ((i3 & 127) | 128 | ((i3 & 16256) << 1)));
        }

        /* JADX INFO: renamed from: j0 */
        private void m29233j0(long j3) {
            int i3 = this.f36598g;
            this.f36598g = i3 - 8;
            this.f36596e.putLong(i3 - 7, (j3 & 127) | 128 | ((71494644084506624L & j3) << 7) | (((558551906910208L & j3) | 562949953421312L) << 6) | (((4363686772736L & j3) | 4398046511104L) << 5) | (((34091302912L & j3) | 34359738368L) << 4) | (((266338304 & j3) | 268435456) << 3) | (((2080768 & j3) | 2097152) << 2) | (((16256 & j3) | 16384) << 1));
        }

        /* JADX INFO: renamed from: k0 */
        private void m29234k0(long j3) {
            int i3 = this.f36598g;
            this.f36598g = i3 - 8;
            this.f36596e.putLong(i3 - 7, (j3 & 127) | 128 | (((71494644084506624L & j3) | 72057594037927936L) << 7) | (((558551906910208L & j3) | 562949953421312L) << 6) | (((4363686772736L & j3) | 4398046511104L) << 5) | (((34091302912L & j3) | 34359738368L) << 4) | (((266338304 & j3) | 268435456) << 3) | (((2080768 & j3) | 2097152) << 2) | (((16256 & j3) | 16384) << 1));
        }

        /* JADX INFO: renamed from: l0 */
        private void m29235l0(long j3) {
            int i3 = this.f36598g;
            this.f36598g = i3 - 5;
            this.f36596e.putLong(i3 - 7, (((j3 & 127) | 128) << 24) | ((34091302912L & j3) << 28) | (((266338304 & j3) | 268435456) << 27) | (((2080768 & j3) | 2097152) << 26) | (((16256 & j3) | 16384) << 25));
        }

        /* JADX INFO: renamed from: m0 */
        private void m29236m0(long j3) {
            m29229f0((int) j3);
        }

        /* JADX INFO: renamed from: n0 */
        private void m29237n0(long j3) {
            ByteBuffer byteBuffer = this.f36596e;
            int i3 = this.f36598g;
            this.f36598g = i3 - 1;
            byteBuffer.put(i3, (byte) (j3 >>> 56));
            m29234k0(j3 & 72057594037927935L);
        }

        /* JADX INFO: renamed from: o0 */
        private void m29238o0(long j3) {
            m29230g0((int) j3);
        }

        /* JADX INFO: renamed from: p0 */
        private void m29239p0(long j3) {
            int i3 = this.f36598g - 7;
            this.f36598g = i3;
            this.f36596e.putLong(i3, (((j3 & 127) | 128) << 8) | ((558551906910208L & j3) << 14) | (((4363686772736L & j3) | 4398046511104L) << 13) | (((34091302912L & j3) | 34359738368L) << 12) | (((266338304 & j3) | 268435456) << 11) | (((2080768 & j3) | 2097152) << 10) | (((16256 & j3) | 16384) << 9));
        }

        /* JADX INFO: renamed from: q0 */
        private void m29240q0(long j3) {
            int i3 = this.f36598g;
            this.f36598g = i3 - 6;
            this.f36596e.putLong(i3 - 7, (((j3 & 127) | 128) << 16) | ((4363686772736L & j3) << 21) | (((34091302912L & j3) | 34359738368L) << 20) | (((266338304 & j3) | 268435456) << 19) | (((2080768 & j3) | 2097152) << 18) | (((16256 & j3) | 16384) << 17));
        }

        /* JADX INFO: renamed from: r0 */
        private void m29241r0(long j3) {
            ByteBuffer byteBuffer = this.f36596e;
            int i3 = this.f36598g;
            this.f36598g = i3 - 1;
            byteBuffer.put(i3, (byte) (j3 >>> 63));
            ByteBuffer byteBuffer2 = this.f36596e;
            int i4 = this.f36598g;
            this.f36598g = i4 - 1;
            byteBuffer2.put(i4, (byte) (((j3 >>> 56) & 127) | 128));
            m29234k0(j3 & 72057594037927935L);
        }

        /* JADX INFO: renamed from: s0 */
        private void m29242s0(long j3) {
            m29231h0((int) j3);
        }

        /* JADX INFO: renamed from: t0 */
        private void m29243t0(long j3) {
            m29232i0((int) j3);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo29205E(int i3) {
            if (i3 >= 0) {
                mo29209U(i3);
            } else {
                mo29210V(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: J */
        void mo29206J(int i3) {
            mo29209U(CodedOutputStream.m29519i0(i3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: M */
        void mo29207M(long j3) {
            mo29210V(CodedOutputStream.m29521j0(j3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo29208P(int i3, int i4) {
            mo29209U(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: U */
        void mo29209U(int i3) {
            if ((i3 & (-128)) == 0) {
                m29230g0(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m29232i0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m29231h0(i3);
            } else if (((-268435456) & i3) == 0) {
                m29229f0(i3);
            } else {
                m29228e0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: V */
        void mo29210V(long j3) {
            switch (BinaryWriter.m29198k(j3)) {
                case 1:
                    m29238o0(j3);
                    break;
                case 2:
                    m29243t0(j3);
                    break;
                case 3:
                    m29242s0(j3);
                    break;
                case 4:
                    m29236m0(j3);
                    break;
                case 5:
                    m29235l0(j3);
                    break;
                case 6:
                    m29240q0(j3);
                    break;
                case 7:
                    m29239p0(j3);
                    break;
                case 8:
                    m29233j0(j3);
                    break;
                case 9:
                    m29237n0(j3);
                    break;
                case 10:
                    m29241r0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: X */
        void m29244X() {
            if (this.f36596e != null) {
                this.f36594d += m29223W();
                this.f36596e.position(this.f36598g + 1);
                this.f36596e = null;
                this.f36598g = 0;
                this.f36597f = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: a */
        public void mo29245a(int i3, ByteString byteString) {
            try {
                byteString.mo29356N(this);
                mo29219q(10);
                mo29209U(byteString.size());
                mo29208P(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: b */
        public void mo29246b(int i3, Object obj, Schema schema) {
            int iMo29214l = mo29214l();
            schema.mo29919a(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        /* JADX INFO: renamed from: c0 */
        public void m29247c0(byte b3) {
            ByteBuffer byteBuffer = this.f36596e;
            int i3 = this.f36598g;
            this.f36598g = i3 - 1;
            byteBuffer.put(i3, b3);
        }

        /* JADX INFO: renamed from: d0 */
        void m29248d0(String str) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            mo29219q(str.length());
            int length = str.length() - 1;
            this.f36598g -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f36596e.put(this.f36598g + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.f36598g--;
                return;
            }
            this.f36598g += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i5 = this.f36598g) >= 0) {
                    ByteBuffer byteBuffer = this.f36596e;
                    this.f36598g = i5 - 1;
                    byteBuffer.put(i5, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i4 = this.f36598g) > 0) {
                    ByteBuffer byteBuffer2 = this.f36596e;
                    this.f36598g = i4 - 1;
                    byteBuffer2.put(i4, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.f36596e;
                    int i6 = this.f36598g;
                    this.f36598g = i6 - 1;
                    byteBuffer3.put(i6, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i3 = this.f36598g) > 1) {
                    ByteBuffer byteBuffer4 = this.f36596e;
                    this.f36598g = i3 - 1;
                    byteBuffer4.put(i3, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.f36596e;
                    int i7 = this.f36598g;
                    this.f36598g = i7 - 1;
                    byteBuffer5.put(i7, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.f36596e;
                    int i8 = this.f36598g;
                    this.f36598g = i8 - 1;
                    byteBuffer6.put(i8, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.f36598g > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.f36596e;
                                int i9 = this.f36598g;
                                this.f36598g = i9 - 1;
                                byteBuffer7.put(i9, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.f36596e;
                                int i10 = this.f36598g;
                                this.f36598g = i10 - 1;
                                byteBuffer8.put(i10, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.f36596e;
                                int i11 = this.f36598g;
                                this.f36598g = i11 - 1;
                                byteBuffer9.put(i11, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.f36596e;
                                int i12 = this.f36598g;
                                this.f36598g = i12 - 1;
                                byteBuffer10.put(i12, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    mo29219q(length);
                    length++;
                }
                length--;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo29249e(int i3, Object obj, Schema schema) {
            mo29208P(i3, 4);
            schema.mo29919a(obj, this);
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) {
            if (m29227b0() < i4) {
                m29225Z(i4);
            }
            int i5 = this.f36598g - i4;
            this.f36598g = i5;
            this.f36596e.position(i5 + 1);
            this.f36596e.put(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (m29227b0() < iRemaining) {
                this.f36594d += iRemaining;
                this.f36593c.addFirst(AllocatedBuffer.m29133i(byteBuffer));
                m29224Y();
            } else {
                int i3 = this.f36598g - iRemaining;
                this.f36598g = i3;
                this.f36596e.position(i3 + 1);
                this.f36596e.put(byteBuffer);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) {
            if (m29227b0() < i4) {
                this.f36594d += i4;
                this.f36593c.addFirst(AllocatedBuffer.m29135k(bArr, i3, i4));
                m29224Y();
            } else {
                int i5 = this.f36598g - i4;
                this.f36598g = i5;
                this.f36596e.position(i5 + 1);
                this.f36596e.put(bArr, i3, i4);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        public int mo29214l() {
            return this.f36594d + m29223W();
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: q */
        void mo29219q(int i3) {
            if (m29227b0() < i3) {
                m29225Z(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo29220r(boolean z2) {
            m29247c0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: w */
        void mo29221w(int i3) {
            int i4 = this.f36598g;
            this.f36598g = i4 - 4;
            this.f36596e.putInt(i4 - 3, i3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo29219q(6);
            m29247c0(z2 ? (byte) 1 : (byte) 0);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeEndGroup(int i3) {
            mo29208P(i3, 4);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo29219q(9);
            mo29221w(i4);
            mo29208P(i3, 5);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo29219q(13);
            mo29222z(j3);
            mo29208P(i3, 1);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo29219q(15);
            mo29205E(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int iMo29214l = mo29214l();
            Protobuf.m29937a().m29942f(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo29219q(10);
            mo29206J(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo29219q(15);
            mo29207M(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeStartGroup(int i3) {
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeString(int i3, String str) {
            int iMo29214l = mo29214l();
            m29248d0(str);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo29219q(10);
            mo29209U(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo29219q(15);
            mo29210V(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo29222z(long j3) {
            int i3 = this.f36598g;
            this.f36598g = i3 - 8;
            this.f36596e.putLong(i3 - 7, j3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class SafeHeapWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private AllocatedBuffer f36599e;

        /* JADX INFO: renamed from: f */
        private byte[] f36600f;

        /* JADX INFO: renamed from: g */
        private int f36601g;

        /* JADX INFO: renamed from: h */
        private int f36602h;

        /* JADX INFO: renamed from: i */
        private int f36603i;

        /* JADX INFO: renamed from: j */
        private int f36604j;

        /* JADX INFO: renamed from: k */
        private int f36605k;

        /* JADX INFO: renamed from: Y */
        private void m29253Y() {
            m29255a0(m29217o());
        }

        /* JADX INFO: renamed from: Z */
        private void m29254Z(int i3) {
            m29255a0(m29218p(i3));
        }

        /* JADX INFO: renamed from: a0 */
        private void m29255a0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo29139c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            m29272X();
            this.f36593c.addFirst(allocatedBuffer);
            this.f36599e = allocatedBuffer;
            this.f36600f = allocatedBuffer.mo29137a();
            int iMo29138b = allocatedBuffer.mo29138b();
            this.f36602h = allocatedBuffer.mo29141e() + iMo29138b;
            int iMo29143g = iMo29138b + allocatedBuffer.mo29143g();
            this.f36601g = iMo29143g;
            this.f36603i = iMo29143g - 1;
            int i3 = this.f36602h - 1;
            this.f36604j = i3;
            this.f36605k = i3;
        }

        /* JADX INFO: renamed from: e0 */
        private void m29256e0(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            int i5 = i4 - 1;
            this.f36605k = i5;
            bArr[i4] = (byte) (i3 >>> 28);
            int i6 = i4 - 2;
            this.f36605k = i6;
            bArr[i5] = (byte) (((i3 >>> 21) & 127) | 128);
            int i7 = i4 - 3;
            this.f36605k = i7;
            bArr[i6] = (byte) (((i3 >>> 14) & 127) | 128);
            int i8 = i4 - 4;
            this.f36605k = i8;
            bArr[i7] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f36605k = i4 - 5;
            bArr[i8] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: f0 */
        private void m29257f0(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            int i5 = i4 - 1;
            this.f36605k = i5;
            bArr[i4] = (byte) (i3 >>> 21);
            int i6 = i4 - 2;
            this.f36605k = i6;
            bArr[i5] = (byte) (((i3 >>> 14) & 127) | 128);
            int i7 = i4 - 3;
            this.f36605k = i7;
            bArr[i6] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f36605k = i4 - 4;
            bArr[i7] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: g0 */
        private void m29258g0(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            this.f36605k = i4 - 1;
            bArr[i4] = (byte) i3;
        }

        /* JADX INFO: renamed from: h0 */
        private void m29259h0(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            int i5 = i4 - 1;
            this.f36605k = i5;
            bArr[i4] = (byte) (i3 >>> 14);
            int i6 = i4 - 2;
            this.f36605k = i6;
            bArr[i5] = (byte) (((i3 >>> 7) & 127) | 128);
            this.f36605k = i4 - 3;
            bArr[i6] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: i0 */
        private void m29260i0(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            int i5 = i4 - 1;
            this.f36605k = i5;
            bArr[i4] = (byte) (i3 >>> 7);
            this.f36605k = i4 - 2;
            bArr[i5] = (byte) ((i3 & 127) | 128);
        }

        /* JADX INFO: renamed from: j0 */
        private void m29261j0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 49);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 42) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 35) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 28) & 127) | 128);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((j3 >>> 21) & 127) | 128);
            int i9 = i3 - 6;
            this.f36605k = i9;
            bArr[i8] = (byte) (((j3 >>> 14) & 127) | 128);
            int i10 = i3 - 7;
            this.f36605k = i10;
            bArr[i9] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 8;
            bArr[i10] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: k0 */
        private void m29262k0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 28);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 21) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 14) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 5;
            bArr[i7] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: l0 */
        private void m29263l0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 21);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 14) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 4;
            bArr[i6] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: m0 */
        private void m29264m0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 56);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 49) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 42) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 35) & 127) | 128);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((j3 >>> 28) & 127) | 128);
            int i9 = i3 - 6;
            this.f36605k = i9;
            bArr[i8] = (byte) (((j3 >>> 21) & 127) | 128);
            int i10 = i3 - 7;
            this.f36605k = i10;
            bArr[i9] = (byte) (((j3 >>> 14) & 127) | 128);
            int i11 = i3 - 8;
            this.f36605k = i11;
            bArr[i10] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 9;
            bArr[i11] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: n0 */
        private void m29265n0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            this.f36605k = i3 - 1;
            bArr[i3] = (byte) j3;
        }

        /* JADX INFO: renamed from: o0 */
        private void m29266o0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 42);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 35) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 28) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 21) & 127) | 128);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((j3 >>> 14) & 127) | 128);
            int i9 = i3 - 6;
            this.f36605k = i9;
            bArr[i8] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 7;
            bArr[i9] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: p0 */
        private void m29267p0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 35);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 28) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 21) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 14) & 127) | 128);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 6;
            bArr[i8] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: q0 */
        private void m29268q0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 63);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 56) & 127) | 128);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((j3 >>> 49) & 127) | 128);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((j3 >>> 42) & 127) | 128);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((j3 >>> 35) & 127) | 128);
            int i9 = i3 - 6;
            this.f36605k = i9;
            bArr[i8] = (byte) (((j3 >>> 28) & 127) | 128);
            int i10 = i3 - 7;
            this.f36605k = i10;
            bArr[i9] = (byte) (((j3 >>> 21) & 127) | 128);
            int i11 = i3 - 8;
            this.f36605k = i11;
            bArr[i10] = (byte) (((j3 >>> 14) & 127) | 128);
            int i12 = i3 - 9;
            this.f36605k = i12;
            bArr[i11] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 10;
            bArr[i12] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: r0 */
        private void m29269r0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (((int) j3) >>> 14);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((j3 >>> 7) & 127) | 128);
            this.f36605k = i3 - 3;
            bArr[i5] = (byte) ((j3 & 127) | 128);
        }

        /* JADX INFO: renamed from: s0 */
        private void m29270s0(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (j3 >>> 7);
            this.f36605k = i3 - 2;
            bArr[i4] = (byte) ((((int) j3) & 127) | 128);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo29205E(int i3) {
            if (i3 >= 0) {
                mo29209U(i3);
            } else {
                mo29210V(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: J */
        void mo29206J(int i3) {
            mo29209U(CodedOutputStream.m29519i0(i3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: M */
        void mo29207M(long j3) {
            mo29210V(CodedOutputStream.m29521j0(j3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo29208P(int i3, int i4) {
            mo29209U(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: U */
        void mo29209U(int i3) {
            if ((i3 & (-128)) == 0) {
                m29258g0(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m29260i0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m29259h0(i3);
            } else if (((-268435456) & i3) == 0) {
                m29257f0(i3);
            } else {
                m29256e0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: V */
        void mo29210V(long j3) {
            switch (BinaryWriter.m29198k(j3)) {
                case 1:
                    m29265n0(j3);
                    break;
                case 2:
                    m29270s0(j3);
                    break;
                case 3:
                    m29269r0(j3);
                    break;
                case 4:
                    m29263l0(j3);
                    break;
                case 5:
                    m29262k0(j3);
                    break;
                case 6:
                    m29267p0(j3);
                    break;
                case 7:
                    m29266o0(j3);
                    break;
                case 8:
                    m29261j0(j3);
                    break;
                case 9:
                    m29264m0(j3);
                    break;
                case 10:
                    m29268q0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: W */
        int m29271W() {
            return this.f36604j - this.f36605k;
        }

        /* JADX INFO: renamed from: X */
        void m29272X() {
            if (this.f36599e != null) {
                this.f36594d += m29271W();
                AllocatedBuffer allocatedBuffer = this.f36599e;
                allocatedBuffer.mo29144h((this.f36605k - allocatedBuffer.mo29138b()) + 1);
                this.f36599e = null;
                this.f36605k = 0;
                this.f36604j = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: a */
        public void mo29245a(int i3, ByteString byteString) {
            try {
                byteString.mo29356N(this);
                mo29219q(10);
                mo29209U(byteString.size());
                mo29208P(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: b */
        public void mo29246b(int i3, Object obj, Schema schema) {
            int iMo29214l = mo29214l();
            schema.mo29919a(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        /* JADX INFO: renamed from: b0 */
        int m29273b0() {
            return this.f36605k - this.f36603i;
        }

        /* JADX INFO: renamed from: c0 */
        public void m29274c0(byte b3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            this.f36605k = i3 - 1;
            bArr[i3] = b3;
        }

        /* JADX INFO: renamed from: d0 */
        void m29275d0(String str) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            mo29219q(str.length());
            int length = str.length() - 1;
            this.f36605k -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f36600f[this.f36605k + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.f36605k--;
                return;
            }
            this.f36605k += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i5 = this.f36605k) > this.f36603i) {
                    byte[] bArr = this.f36600f;
                    this.f36605k = i5 - 1;
                    bArr[i5] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i4 = this.f36605k) > this.f36601g) {
                    byte[] bArr2 = this.f36600f;
                    int i6 = i4 - 1;
                    this.f36605k = i6;
                    bArr2[i4] = (byte) ((cCharAt2 & '?') | 128);
                    this.f36605k = i4 - 2;
                    bArr2[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i3 = this.f36605k) > this.f36601g + 1) {
                    byte[] bArr3 = this.f36600f;
                    int i7 = i3 - 1;
                    this.f36605k = i7;
                    bArr3[i3] = (byte) ((cCharAt2 & '?') | 128);
                    int i8 = i3 - 2;
                    this.f36605k = i8;
                    bArr3[i7] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.f36605k = i3 - 3;
                    bArr3[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.f36605k > this.f36601g + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f36600f;
                                int i9 = this.f36605k;
                                int i10 = i9 - 1;
                                this.f36605k = i10;
                                bArr4[i9] = (byte) ((codePoint & 63) | 128);
                                int i11 = i9 - 2;
                                this.f36605k = i11;
                                bArr4[i10] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i12 = i9 - 3;
                                this.f36605k = i12;
                                bArr4[i11] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.f36605k = i9 - 4;
                                bArr4[i12] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    mo29219q(length);
                    length++;
                }
                length--;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo29249e(int i3, Object obj, Schema schema) {
            mo29208P(i3, 4);
            schema.mo29919a(obj, this);
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) {
            if (m29273b0() < i4) {
                m29254Z(i4);
            }
            int i5 = this.f36605k - i4;
            this.f36605k = i5;
            System.arraycopy(bArr, i3, this.f36600f, i5 + 1, i4);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (m29273b0() < iRemaining) {
                this.f36594d += iRemaining;
                this.f36593c.addFirst(AllocatedBuffer.m29133i(byteBuffer));
                m29253Y();
            }
            int i3 = this.f36605k - iRemaining;
            this.f36605k = i3;
            byteBuffer.get(this.f36600f, i3 + 1, iRemaining);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) {
            if (m29273b0() < i4) {
                this.f36594d += i4;
                this.f36593c.addFirst(AllocatedBuffer.m29135k(bArr, i3, i4));
                m29253Y();
            } else {
                int i5 = this.f36605k - i4;
                this.f36605k = i5;
                System.arraycopy(bArr, i3, this.f36600f, i5 + 1, i4);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        public int mo29214l() {
            return this.f36594d + m29271W();
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: q */
        void mo29219q(int i3) {
            if (m29273b0() < i3) {
                m29254Z(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo29220r(boolean z2) {
            m29274c0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: w */
        void mo29221w(int i3) {
            byte[] bArr = this.f36600f;
            int i4 = this.f36605k;
            int i5 = i4 - 1;
            this.f36605k = i5;
            bArr[i4] = (byte) ((i3 >> 24) & 255);
            int i6 = i4 - 2;
            this.f36605k = i6;
            bArr[i5] = (byte) ((i3 >> 16) & 255);
            int i7 = i4 - 3;
            this.f36605k = i7;
            bArr[i6] = (byte) ((i3 >> 8) & 255);
            this.f36605k = i4 - 4;
            bArr[i7] = (byte) (i3 & 255);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo29219q(6);
            m29274c0(z2 ? (byte) 1 : (byte) 0);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeEndGroup(int i3) {
            mo29208P(i3, 4);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo29219q(9);
            mo29221w(i4);
            mo29208P(i3, 5);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo29219q(13);
            mo29222z(j3);
            mo29208P(i3, 1);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo29219q(15);
            mo29205E(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int iMo29214l = mo29214l();
            Protobuf.m29937a().m29942f(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo29219q(10);
            mo29206J(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo29219q(15);
            mo29207M(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeStartGroup(int i3) {
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeString(int i3, String str) {
            int iMo29214l = mo29214l();
            m29275d0(str);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo29219q(10);
            mo29209U(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo29219q(15);
            mo29210V(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo29222z(long j3) {
            byte[] bArr = this.f36600f;
            int i3 = this.f36605k;
            int i4 = i3 - 1;
            this.f36605k = i4;
            bArr[i3] = (byte) (((int) (j3 >> 56)) & 255);
            int i5 = i3 - 2;
            this.f36605k = i5;
            bArr[i4] = (byte) (((int) (j3 >> 48)) & 255);
            int i6 = i3 - 3;
            this.f36605k = i6;
            bArr[i5] = (byte) (((int) (j3 >> 40)) & 255);
            int i7 = i3 - 4;
            this.f36605k = i7;
            bArr[i6] = (byte) (((int) (j3 >> 32)) & 255);
            int i8 = i3 - 5;
            this.f36605k = i8;
            bArr[i7] = (byte) (((int) (j3 >> 24)) & 255);
            int i9 = i3 - 6;
            this.f36605k = i9;
            bArr[i8] = (byte) (((int) (j3 >> 16)) & 255);
            int i10 = i3 - 7;
            this.f36605k = i10;
            bArr[i9] = (byte) (((int) (j3 >> 8)) & 255);
            this.f36605k = i3 - 8;
            bArr[i10] = (byte) (((int) j3) & 255);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class UnsafeDirectWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private ByteBuffer f36606e;

        /* JADX INFO: renamed from: f */
        private long f36607f;

        /* JADX INFO: renamed from: g */
        private long f36608g;

        /* JADX INFO: renamed from: h */
        private long f36609h;

        /* JADX INFO: renamed from: W */
        private int m29276W() {
            return (int) (this.f36609h - this.f36607f);
        }

        /* JADX INFO: renamed from: X */
        private int m29277X() {
            return (int) (this.f36608g - this.f36609h);
        }

        /* JADX INFO: renamed from: Z */
        private void m29278Z() {
            m29280b0(m29215m());
        }

        /* JADX INFO: renamed from: a0 */
        private void m29279a0(int i3) {
            m29280b0(m29216n(i3));
        }

        /* JADX INFO: renamed from: b0 */
        private void m29280b0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo29140d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferMo29142f = allocatedBuffer.mo29142f();
            if (!byteBufferMo29142f.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            m29297Y();
            this.f36593c.addFirst(allocatedBuffer);
            this.f36606e = byteBufferMo29142f;
            byteBufferMo29142f.limit(byteBufferMo29142f.capacity());
            this.f36606e.position(0);
            long jM30153i = UnsafeUtil.m30153i(this.f36606e);
            this.f36607f = jM30153i;
            long jLimit = jM30153i + ((long) (this.f36606e.limit() - 1));
            this.f36608g = jLimit;
            this.f36609h = jLimit;
        }

        /* JADX INFO: renamed from: c0 */
        private int m29281c0() {
            return m29276W() + 1;
        }

        /* JADX INFO: renamed from: f0 */
        private void m29282f0(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) (i3 >>> 28));
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (((i3 >>> 21) & 127) | 128));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((i3 >>> 14) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((i3 >>> 7) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: g0 */
        private void m29283g0(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) (i3 >>> 21));
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (((i3 >>> 14) & 127) | 128));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((i3 >>> 7) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: h0 */
        private void m29284h0(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) i3);
        }

        /* JADX INFO: renamed from: i0 */
        private void m29285i0(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) (i3 >>> 14));
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (((i3 >>> 7) & 127) | 128));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: j0 */
        private void m29286j0(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) (i3 >>> 7));
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: k0 */
        private void m29287k0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 49));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 42) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 35) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 28) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((j3 >>> 21) & 127) | 128));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) (((j3 >>> 14) & 127) | 128));
            long j10 = this.f36609h;
            this.f36609h = j10 - 1;
            UnsafeUtil.m30134N(j10, (byte) (((j3 >>> 7) & 127) | 128));
            long j11 = this.f36609h;
            this.f36609h = j11 - 1;
            UnsafeUtil.m30134N(j11, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: l0 */
        private void m29288l0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 28));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 21) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 14) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 7) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: m0 */
        private void m29289m0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 21));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 14) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 7) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: n0 */
        private void m29290n0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 56));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 49) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 42) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 35) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((j3 >>> 28) & 127) | 128));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) (((j3 >>> 21) & 127) | 128));
            long j10 = this.f36609h;
            this.f36609h = j10 - 1;
            UnsafeUtil.m30134N(j10, (byte) (((j3 >>> 14) & 127) | 128));
            long j11 = this.f36609h;
            this.f36609h = j11 - 1;
            UnsafeUtil.m30134N(j11, (byte) (((j3 >>> 7) & 127) | 128));
            long j12 = this.f36609h;
            this.f36609h = j12 - 1;
            UnsafeUtil.m30134N(j12, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: o0 */
        private void m29291o0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) j3);
        }

        /* JADX INFO: renamed from: p0 */
        private void m29292p0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 42));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 35) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 28) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 21) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((j3 >>> 14) & 127) | 128));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) (((j3 >>> 7) & 127) | 128));
            long j10 = this.f36609h;
            this.f36609h = j10 - 1;
            UnsafeUtil.m30134N(j10, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: q0 */
        private void m29293q0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 35));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 28) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 21) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 14) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((j3 >>> 7) & 127) | 128));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: r0 */
        private void m29294r0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 63));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 56) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((j3 >>> 49) & 127) | 128));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((j3 >>> 42) & 127) | 128));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((j3 >>> 35) & 127) | 128));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) (((j3 >>> 28) & 127) | 128));
            long j10 = this.f36609h;
            this.f36609h = j10 - 1;
            UnsafeUtil.m30134N(j10, (byte) (((j3 >>> 21) & 127) | 128));
            long j11 = this.f36609h;
            this.f36609h = j11 - 1;
            UnsafeUtil.m30134N(j11, (byte) (((j3 >>> 14) & 127) | 128));
            long j12 = this.f36609h;
            this.f36609h = j12 - 1;
            UnsafeUtil.m30134N(j12, (byte) (((j3 >>> 7) & 127) | 128));
            long j13 = this.f36609h;
            this.f36609h = j13 - 1;
            UnsafeUtil.m30134N(j13, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: s0 */
        private void m29295s0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (((int) j3) >>> 14));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((j3 >>> 7) & 127) | 128));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: t0 */
        private void m29296t0(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (j3 >>> 7));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) ((((int) j3) & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo29205E(int i3) {
            if (i3 >= 0) {
                mo29209U(i3);
            } else {
                mo29210V(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: J */
        void mo29206J(int i3) {
            mo29209U(CodedOutputStream.m29519i0(i3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: M */
        void mo29207M(long j3) {
            mo29210V(CodedOutputStream.m29521j0(j3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo29208P(int i3, int i4) {
            mo29209U(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: U */
        void mo29209U(int i3) {
            if ((i3 & (-128)) == 0) {
                m29284h0(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m29286j0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m29285i0(i3);
            } else if (((-268435456) & i3) == 0) {
                m29283g0(i3);
            } else {
                m29282f0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: V */
        void mo29210V(long j3) {
            switch (BinaryWriter.m29198k(j3)) {
                case 1:
                    m29291o0(j3);
                    break;
                case 2:
                    m29296t0(j3);
                    break;
                case 3:
                    m29295s0(j3);
                    break;
                case 4:
                    m29289m0(j3);
                    break;
                case 5:
                    m29288l0(j3);
                    break;
                case 6:
                    m29293q0(j3);
                    break;
                case 7:
                    m29292p0(j3);
                    break;
                case 8:
                    m29287k0(j3);
                    break;
                case 9:
                    m29290n0(j3);
                    break;
                case 10:
                    m29294r0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: Y */
        void m29297Y() {
            if (this.f36606e != null) {
                this.f36594d += m29277X();
                this.f36606e.position(m29276W() + 1);
                this.f36606e = null;
                this.f36609h = 0L;
                this.f36608g = 0L;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: a */
        public void mo29245a(int i3, ByteString byteString) {
            try {
                byteString.mo29356N(this);
                mo29219q(10);
                mo29209U(byteString.size());
                mo29208P(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: b */
        public void mo29246b(int i3, Object obj, Schema schema) {
            int iMo29214l = mo29214l();
            schema.mo29919a(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        /* JADX INFO: renamed from: d0 */
        public void m29298d0(byte b3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, b3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo29249e(int i3, Object obj, Schema schema) {
            mo29208P(i3, 4);
            schema.mo29919a(obj, this);
            mo29208P(i3, 3);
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
        /* JADX INFO: renamed from: e0 */
        void m29299e0(String str) {
            long j3;
            char cCharAt;
            long j4;
            char cCharAt2;
            mo29219q(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = str.charAt(length)) >= 128) {
                    break;
                }
                long j5 = this.f36609h;
                this.f36609h = j5 - 1;
                UnsafeUtil.m30134N(j5, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = str.charAt(length);
                if (cCharAt3 < 128) {
                    long j6 = this.f36609h;
                    if (j6 >= this.f36607f) {
                        this.f36609h = j6 - 1;
                        UnsafeUtil.m30134N(j6, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j4 = this.f36609h;
                        if (j4 > this.f36607f) {
                            this.f36609h = j4 - 1;
                            UnsafeUtil.m30134N(j4, (byte) ((cCharAt3 & '?') | 128));
                            long j7 = this.f36609h;
                            this.f36609h = j7 - 1;
                            UnsafeUtil.m30134N(j7, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j3 = this.f36609h;
                            if (j3 > this.f36607f + 1) {
                                this.f36609h = j3 - 1;
                                UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                                long j8 = this.f36609h;
                                this.f36609h = j8 - 1;
                                UnsafeUtil.m30134N(j8, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                long j9 = this.f36609h;
                                this.f36609h = j9 - 1;
                                UnsafeUtil.m30134N(j9, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.f36609h > this.f36607f + 2) {
                                    if (length != 0) {
                                        cCharAt = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            long j10 = this.f36609h;
                                            this.f36609h = j10 - 1;
                                            UnsafeUtil.m30134N(j10, (byte) ((codePoint & 63) | 128));
                                            long j11 = this.f36609h;
                                            this.f36609h = j11 - 1;
                                            UnsafeUtil.m30134N(j11, (byte) (((codePoint >>> 6) & 63) | 128));
                                            long j12 = this.f36609h;
                                            this.f36609h = j12 - 1;
                                            UnsafeUtil.m30134N(j12, (byte) (((codePoint >>> 12) & 63) | 128));
                                            long j13 = this.f36609h;
                                            this.f36609h = j13 - 1;
                                            UnsafeUtil.m30134N(j13, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                mo29219q(length);
                                length++;
                            }
                        } else {
                            if (this.f36609h > this.f36607f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j14 = this.f36609h;
                                        this.f36609h = j14 - 1;
                                        UnsafeUtil.m30134N(j14, (byte) ((codePoint2 & 63) | 128));
                                        long j15 = this.f36609h;
                                        this.f36609h = j15 - 1;
                                        UnsafeUtil.m30134N(j15, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        long j16 = this.f36609h;
                                        this.f36609h = j16 - 1;
                                        UnsafeUtil.m30134N(j16, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j17 = this.f36609h;
                                        this.f36609h = j17 - 1;
                                        UnsafeUtil.m30134N(j17, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f36609h;
                        if (j3 > this.f36607f + 1) {
                            this.f36609h = j3 - 1;
                            UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j18 = this.f36609h;
                            this.f36609h = j18 - 1;
                            UnsafeUtil.m30134N(j18, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j19 = this.f36609h;
                            this.f36609h = j19 - 1;
                            UnsafeUtil.m30134N(j19, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36609h > this.f36607f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j110 = this.f36609h;
                                        this.f36609h = j110 - 1;
                                        UnsafeUtil.m30134N(j110, (byte) ((codePoint3 & 63) | 128));
                                        long j111 = this.f36609h;
                                        this.f36609h = j111 - 1;
                                        UnsafeUtil.m30134N(j111, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        long j112 = this.f36609h;
                                        this.f36609h = j112 - 1;
                                        UnsafeUtil.m30134N(j112, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        long j113 = this.f36609h;
                                        this.f36609h = j113 - 1;
                                        UnsafeUtil.m30134N(j113, (byte) ((codePoint3 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else {
                        j3 = this.f36609h;
                        if (j3 > this.f36607f + 1) {
                            this.f36609h = j3 - 1;
                            UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j114 = this.f36609h;
                            this.f36609h = j114 - 1;
                            UnsafeUtil.m30134N(j114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j115 = this.f36609h;
                            this.f36609h = j115 - 1;
                            UnsafeUtil.m30134N(j115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36609h > this.f36607f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j116 = this.f36609h;
                                        this.f36609h = j116 - 1;
                                        UnsafeUtil.m30134N(j116, (byte) ((codePoint4 & 63) | 128));
                                        long j117 = this.f36609h;
                                        this.f36609h = j117 - 1;
                                        UnsafeUtil.m30134N(j117, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        long j118 = this.f36609h;
                                        this.f36609h = j118 - 1;
                                        UnsafeUtil.m30134N(j118, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        long j119 = this.f36609h;
                                        this.f36609h = j119 - 1;
                                        UnsafeUtil.m30134N(j119, (byte) ((codePoint4 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j4 = this.f36609h;
                    if (j4 > this.f36607f) {
                        this.f36609h = j4 - 1;
                        UnsafeUtil.m30134N(j4, (byte) ((cCharAt3 & '?') | 128));
                        long j20 = this.f36609h;
                        this.f36609h = j20 - 1;
                        UnsafeUtil.m30134N(j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f36609h;
                        if (j3 > this.f36607f + 1) {
                            this.f36609h = j3 - 1;
                            UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j1110 = this.f36609h;
                            this.f36609h = j1110 - 1;
                            UnsafeUtil.m30134N(j1110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j1111 = this.f36609h;
                            this.f36609h = j1111 - 1;
                            UnsafeUtil.m30134N(j1111, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36609h > this.f36607f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1112 = this.f36609h;
                                        this.f36609h = j1112 - 1;
                                        UnsafeUtil.m30134N(j1112, (byte) ((codePoint5 & 63) | 128));
                                        long j1113 = this.f36609h;
                                        this.f36609h = j1113 - 1;
                                        UnsafeUtil.m30134N(j1113, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        long j1114 = this.f36609h;
                                        this.f36609h = j1114 - 1;
                                        UnsafeUtil.m30134N(j1114, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        long j1115 = this.f36609h;
                                        this.f36609h = j1115 - 1;
                                        UnsafeUtil.m30134N(j1115, (byte) ((codePoint5 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else {
                        j3 = this.f36609h;
                        if (j3 > this.f36607f + 1) {
                            this.f36609h = j3 - 1;
                            UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                            long j1116 = this.f36609h;
                            this.f36609h = j1116 - 1;
                            UnsafeUtil.m30134N(j1116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            long j1117 = this.f36609h;
                            this.f36609h = j1117 - 1;
                            UnsafeUtil.m30134N(j1117, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36609h > this.f36607f + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        long j1118 = this.f36609h;
                                        this.f36609h = j1118 - 1;
                                        UnsafeUtil.m30134N(j1118, (byte) ((codePoint6 & 63) | 128));
                                        long j1119 = this.f36609h;
                                        this.f36609h = j1119 - 1;
                                        UnsafeUtil.m30134N(j1119, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        long j11110 = this.f36609h;
                                        this.f36609h = j11110 - 1;
                                        UnsafeUtil.m30134N(j11110, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        long j11111 = this.f36609h;
                                        this.f36609h = j11111 - 1;
                                        UnsafeUtil.m30134N(j11111, (byte) ((codePoint6 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j3 = this.f36609h;
                    if (j3 > this.f36607f + 1) {
                        this.f36609h = j3 - 1;
                        UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                        long j11112 = this.f36609h;
                        this.f36609h = j11112 - 1;
                        UnsafeUtil.m30134N(j11112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11113 = this.f36609h;
                        this.f36609h = j11113 - 1;
                        UnsafeUtil.m30134N(j11113, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f36609h > this.f36607f + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j11114 = this.f36609h;
                                    this.f36609h = j11114 - 1;
                                    UnsafeUtil.m30134N(j11114, (byte) ((codePoint7 & 63) | 128));
                                    long j11115 = this.f36609h;
                                    this.f36609h = j11115 - 1;
                                    UnsafeUtil.m30134N(j11115, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    long j11116 = this.f36609h;
                                    this.f36609h = j11116 - 1;
                                    UnsafeUtil.m30134N(j11116, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    long j11117 = this.f36609h;
                                    this.f36609h = j11117 - 1;
                                    UnsafeUtil.m30134N(j11117, (byte) ((codePoint7 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo29219q(length);
                        length++;
                    }
                } else {
                    j3 = this.f36609h;
                    if (j3 > this.f36607f + 1) {
                        this.f36609h = j3 - 1;
                        UnsafeUtil.m30134N(j3, (byte) ((cCharAt3 & '?') | 128));
                        long j11118 = this.f36609h;
                        this.f36609h = j11118 - 1;
                        UnsafeUtil.m30134N(j11118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        long j11119 = this.f36609h;
                        this.f36609h = j11119 - 1;
                        UnsafeUtil.m30134N(j11119, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f36609h > this.f36607f + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    long j111110 = this.f36609h;
                                    this.f36609h = j111110 - 1;
                                    UnsafeUtil.m30134N(j111110, (byte) ((codePoint8 & 63) | 128));
                                    long j111111 = this.f36609h;
                                    this.f36609h = j111111 - 1;
                                    UnsafeUtil.m30134N(j111111, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    long j111112 = this.f36609h;
                                    this.f36609h = j111112 - 1;
                                    UnsafeUtil.m30134N(j111112, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    long j111113 = this.f36609h;
                                    this.f36609h = j111113 - 1;
                                    UnsafeUtil.m30134N(j111113, (byte) ((codePoint8 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo29219q(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) {
            if (m29281c0() < i4) {
                m29279a0(i4);
            }
            this.f36609h -= (long) i4;
            this.f36606e.position(m29276W() + 1);
            this.f36606e.put(bArr, i3, i4);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (m29281c0() < iRemaining) {
                this.f36594d += iRemaining;
                this.f36593c.addFirst(AllocatedBuffer.m29133i(byteBuffer));
                m29278Z();
            } else {
                this.f36609h -= (long) iRemaining;
                this.f36606e.position(m29276W() + 1);
                this.f36606e.put(byteBuffer);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) {
            if (m29281c0() < i4) {
                this.f36594d += i4;
                this.f36593c.addFirst(AllocatedBuffer.m29135k(bArr, i3, i4));
                m29278Z();
            } else {
                this.f36609h -= (long) i4;
                this.f36606e.position(m29276W() + 1);
                this.f36606e.put(bArr, i3, i4);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        public int mo29214l() {
            return this.f36594d + m29277X();
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: q */
        void mo29219q(int i3) {
            if (m29281c0() < i3) {
                m29279a0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo29220r(boolean z2) {
            m29298d0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: w */
        void mo29221w(int i3) {
            long j3 = this.f36609h;
            this.f36609h = j3 - 1;
            UnsafeUtil.m30134N(j3, (byte) ((i3 >> 24) & 255));
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) ((i3 >> 16) & 255));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) ((i3 >> 8) & 255));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (i3 & 255));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo29219q(6);
            m29298d0(z2 ? (byte) 1 : (byte) 0);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeEndGroup(int i3) {
            mo29208P(i3, 4);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo29219q(9);
            mo29221w(i4);
            mo29208P(i3, 5);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo29219q(13);
            mo29222z(j3);
            mo29208P(i3, 1);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo29219q(15);
            mo29205E(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int iMo29214l = mo29214l();
            Protobuf.m29937a().m29942f(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo29219q(10);
            mo29206J(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo29219q(15);
            mo29207M(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeStartGroup(int i3) {
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeString(int i3, String str) {
            int iMo29214l = mo29214l();
            m29299e0(str);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo29219q(10);
            mo29209U(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo29219q(15);
            mo29210V(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo29222z(long j3) {
            long j4 = this.f36609h;
            this.f36609h = j4 - 1;
            UnsafeUtil.m30134N(j4, (byte) (((int) (j3 >> 56)) & 255));
            long j5 = this.f36609h;
            this.f36609h = j5 - 1;
            UnsafeUtil.m30134N(j5, (byte) (((int) (j3 >> 48)) & 255));
            long j6 = this.f36609h;
            this.f36609h = j6 - 1;
            UnsafeUtil.m30134N(j6, (byte) (((int) (j3 >> 40)) & 255));
            long j7 = this.f36609h;
            this.f36609h = j7 - 1;
            UnsafeUtil.m30134N(j7, (byte) (((int) (j3 >> 32)) & 255));
            long j8 = this.f36609h;
            this.f36609h = j8 - 1;
            UnsafeUtil.m30134N(j8, (byte) (((int) (j3 >> 24)) & 255));
            long j9 = this.f36609h;
            this.f36609h = j9 - 1;
            UnsafeUtil.m30134N(j9, (byte) (((int) (j3 >> 16)) & 255));
            long j10 = this.f36609h;
            this.f36609h = j10 - 1;
            UnsafeUtil.m30134N(j10, (byte) (((int) (j3 >> 8)) & 255));
            long j11 = this.f36609h;
            this.f36609h = j11 - 1;
            UnsafeUtil.m30134N(j11, (byte) (((int) j3) & 255));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class UnsafeHeapWriter extends BinaryWriter {

        /* JADX INFO: renamed from: e */
        private AllocatedBuffer f36610e;

        /* JADX INFO: renamed from: f */
        private byte[] f36611f;

        /* JADX INFO: renamed from: g */
        private long f36612g;

        /* JADX INFO: renamed from: h */
        private long f36613h;

        /* JADX INFO: renamed from: i */
        private long f36614i;

        /* JADX INFO: renamed from: j */
        private long f36615j;

        /* JADX INFO: renamed from: k */
        private long f36616k;

        /* JADX INFO: renamed from: W */
        private int m29300W() {
            return (int) this.f36616k;
        }

        /* JADX INFO: renamed from: Z */
        private void m29301Z() {
            m29303b0(m29217o());
        }

        /* JADX INFO: renamed from: a0 */
        private void m29302a0(int i3) {
            m29303b0(m29218p(i3));
        }

        /* JADX INFO: renamed from: b0 */
        private void m29303b0(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.mo29139c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            m29320Y();
            this.f36593c.addFirst(allocatedBuffer);
            this.f36610e = allocatedBuffer;
            this.f36611f = allocatedBuffer.mo29137a();
            int iMo29138b = allocatedBuffer.mo29138b();
            this.f36613h = allocatedBuffer.mo29141e() + iMo29138b;
            long jMo29143g = iMo29138b + allocatedBuffer.mo29143g();
            this.f36612g = jMo29143g;
            this.f36614i = jMo29143g - 1;
            long j3 = this.f36613h - 1;
            this.f36615j = j3;
            this.f36616k = j3;
        }

        /* JADX INFO: renamed from: f0 */
        private void m29304f0(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) (i3 >>> 28));
            byte[] bArr2 = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr2, j4, (byte) (((i3 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr3, j5, (byte) (((i3 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr4, j6, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr5, j7, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: g0 */
        private void m29305g0(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) (i3 >>> 21));
            byte[] bArr2 = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr2, j4, (byte) (((i3 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr3, j5, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr4, j6, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: h0 */
        private void m29306h0(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) i3);
        }

        /* JADX INFO: renamed from: i0 */
        private void m29307i0(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) (i3 >>> 14));
            byte[] bArr2 = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr2, j4, (byte) (((i3 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr3, j5, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: j0 */
        private void m29308j0(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) (i3 >>> 7));
            byte[] bArr2 = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr2, j4, (byte) ((i3 & 127) | 128));
        }

        /* JADX INFO: renamed from: k0 */
        private void m29309k0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 49));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr7 = this.f36611f;
            long j10 = this.f36616k;
            this.f36616k = j10 - 1;
            UnsafeUtil.m30135O(bArr7, j10, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr8 = this.f36611f;
            long j11 = this.f36616k;
            this.f36616k = j11 - 1;
            UnsafeUtil.m30135O(bArr8, j11, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: l0 */
        private void m29310l0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 28));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: m0 */
        private void m29311m0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 21));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: n0 */
        private void m29312n0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 56));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 49) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr7 = this.f36611f;
            long j10 = this.f36616k;
            this.f36616k = j10 - 1;
            UnsafeUtil.m30135O(bArr7, j10, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr8 = this.f36611f;
            long j11 = this.f36616k;
            this.f36616k = j11 - 1;
            UnsafeUtil.m30135O(bArr8, j11, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr9 = this.f36611f;
            long j12 = this.f36616k;
            this.f36616k = j12 - 1;
            UnsafeUtil.m30135O(bArr9, j12, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: o0 */
        private void m29313o0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) j3);
        }

        /* JADX INFO: renamed from: p0 */
        private void m29314p0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 42));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr7 = this.f36611f;
            long j10 = this.f36616k;
            this.f36616k = j10 - 1;
            UnsafeUtil.m30135O(bArr7, j10, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: q0 */
        private void m29315q0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 35));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: r0 */
        private void m29316r0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 63));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 56) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((j3 >>> 49) & 127) | 128));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((j3 >>> 42) & 127) | 128));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((j3 >>> 35) & 127) | 128));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) (((j3 >>> 28) & 127) | 128));
            byte[] bArr7 = this.f36611f;
            long j10 = this.f36616k;
            this.f36616k = j10 - 1;
            UnsafeUtil.m30135O(bArr7, j10, (byte) (((j3 >>> 21) & 127) | 128));
            byte[] bArr8 = this.f36611f;
            long j11 = this.f36616k;
            this.f36616k = j11 - 1;
            UnsafeUtil.m30135O(bArr8, j11, (byte) (((j3 >>> 14) & 127) | 128));
            byte[] bArr9 = this.f36611f;
            long j12 = this.f36616k;
            this.f36616k = j12 - 1;
            UnsafeUtil.m30135O(bArr9, j12, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr10 = this.f36611f;
            long j13 = this.f36616k;
            this.f36616k = j13 - 1;
            UnsafeUtil.m30135O(bArr10, j13, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: s0 */
        private void m29317s0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (((int) j3) >>> 14));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((j3 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) ((j3 & 127) | 128));
        }

        /* JADX INFO: renamed from: t0 */
        private void m29318t0(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (j3 >>> 7));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) ((((int) j3) & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: E */
        void mo29205E(int i3) {
            if (i3 >= 0) {
                mo29209U(i3);
            } else {
                mo29210V(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: J */
        void mo29206J(int i3) {
            mo29209U(CodedOutputStream.m29519i0(i3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: M */
        void mo29207M(long j3) {
            mo29210V(CodedOutputStream.m29521j0(j3));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: P */
        void mo29208P(int i3, int i4) {
            mo29209U(WireFormat.m30263c(i3, i4));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: U */
        void mo29209U(int i3) {
            if ((i3 & (-128)) == 0) {
                m29306h0(i3);
                return;
            }
            if ((i3 & (-16384)) == 0) {
                m29308j0(i3);
                return;
            }
            if (((-2097152) & i3) == 0) {
                m29307i0(i3);
            } else if (((-268435456) & i3) == 0) {
                m29305g0(i3);
            } else {
                m29304f0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: V */
        void mo29210V(long j3) {
            switch (BinaryWriter.m29198k(j3)) {
                case 1:
                    m29313o0(j3);
                    break;
                case 2:
                    m29318t0(j3);
                    break;
                case 3:
                    m29317s0(j3);
                    break;
                case 4:
                    m29311m0(j3);
                    break;
                case 5:
                    m29310l0(j3);
                    break;
                case 6:
                    m29315q0(j3);
                    break;
                case 7:
                    m29314p0(j3);
                    break;
                case 8:
                    m29309k0(j3);
                    break;
                case 9:
                    m29312n0(j3);
                    break;
                case 10:
                    m29316r0(j3);
                    break;
            }
        }

        /* JADX INFO: renamed from: X */
        int m29319X() {
            return (int) (this.f36615j - this.f36616k);
        }

        /* JADX INFO: renamed from: Y */
        void m29320Y() {
            if (this.f36610e != null) {
                this.f36594d += m29319X();
                this.f36610e.mo29144h((m29300W() - this.f36610e.mo29138b()) + 1);
                this.f36610e = null;
                this.f36616k = 0L;
                this.f36615j = 0L;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: a */
        public void mo29245a(int i3, ByteString byteString) {
            try {
                byteString.mo29356N(this);
                mo29219q(10);
                mo29209U(byteString.size());
                mo29208P(i3, 2);
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: b */
        public void mo29246b(int i3, Object obj, Schema schema) {
            int iMo29214l = mo29214l();
            schema.mo29919a(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        /* JADX INFO: renamed from: c0 */
        int m29321c0() {
            return (int) (this.f36616k - this.f36614i);
        }

        /* JADX INFO: renamed from: d0 */
        public void m29322d0(byte b3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, b3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        /* JADX INFO: renamed from: e */
        public void mo29249e(int i3, Object obj, Schema schema) {
            mo29208P(i3, 4);
            schema.mo29919a(obj, this);
            mo29208P(i3, 3);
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
        /* JADX INFO: renamed from: e0 */
        void m29323e0(String str) {
            long j3;
            char cCharAt;
            long j4;
            char cCharAt2;
            mo29219q(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt2 = str.charAt(length)) >= 128) {
                    break;
                }
                byte[] bArr = this.f36611f;
                long j5 = this.f36616k;
                this.f36616k = j5 - 1;
                UnsafeUtil.m30135O(bArr, j5, (byte) cCharAt2);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt3 = str.charAt(length);
                if (cCharAt3 < 128) {
                    long j6 = this.f36616k;
                    if (j6 > this.f36614i) {
                        byte[] bArr2 = this.f36611f;
                        this.f36616k = j6 - 1;
                        UnsafeUtil.m30135O(bArr2, j6, (byte) cCharAt3);
                    } else if (cCharAt3 < 2048) {
                        j4 = this.f36616k;
                        if (j4 > this.f36612g) {
                            byte[] bArr3 = this.f36611f;
                            this.f36616k = j4 - 1;
                            UnsafeUtil.m30135O(bArr3, j4, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr4 = this.f36611f;
                            long j7 = this.f36616k;
                            this.f36616k = j7 - 1;
                            UnsafeUtil.m30135O(bArr4, j7, (byte) ((cCharAt3 >>> 6) | 960));
                        } else if (cCharAt3 >= 55296 || 57343 < cCharAt3) {
                            j3 = this.f36616k;
                            if (j3 > this.f36612g + 1) {
                                byte[] bArr5 = this.f36611f;
                                this.f36616k = j3 - 1;
                                UnsafeUtil.m30135O(bArr5, j3, (byte) ((cCharAt3 & '?') | 128));
                                byte[] bArr6 = this.f36611f;
                                long j8 = this.f36616k;
                                this.f36616k = j8 - 1;
                                UnsafeUtil.m30135O(bArr6, j8, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                                byte[] bArr7 = this.f36611f;
                                long j9 = this.f36616k;
                                this.f36616k = j9 - 1;
                                UnsafeUtil.m30135O(bArr7, j9, (byte) ((cCharAt3 >>> '\f') | 480));
                            } else {
                                if (this.f36616k > this.f36612g + 2) {
                                    if (length != 0) {
                                        cCharAt = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt3);
                                            byte[] bArr8 = this.f36611f;
                                            long j10 = this.f36616k;
                                            this.f36616k = j10 - 1;
                                            UnsafeUtil.m30135O(bArr8, j10, (byte) ((codePoint & 63) | 128));
                                            byte[] bArr9 = this.f36611f;
                                            long j11 = this.f36616k;
                                            this.f36616k = j11 - 1;
                                            UnsafeUtil.m30135O(bArr9, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byte[] bArr10 = this.f36611f;
                                            long j12 = this.f36616k;
                                            this.f36616k = j12 - 1;
                                            UnsafeUtil.m30135O(bArr10, j12, (byte) (((codePoint >>> 12) & 63) | 128));
                                            byte[] bArr11 = this.f36611f;
                                            long j13 = this.f36616k;
                                            this.f36616k = j13 - 1;
                                            UnsafeUtil.m30135O(bArr11, j13, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        }
                                    }
                                    throw new Utf8.UnpairedSurrogateException(length - 1, length);
                                }
                                mo29219q(length);
                                length++;
                            }
                        } else {
                            if (this.f36616k > this.f36612g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint2 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr12 = this.f36611f;
                                        long j14 = this.f36616k;
                                        this.f36616k = j14 - 1;
                                        UnsafeUtil.m30135O(bArr12, j14, (byte) ((codePoint2 & 63) | 128));
                                        byte[] bArr13 = this.f36611f;
                                        long j15 = this.f36616k;
                                        this.f36616k = j15 - 1;
                                        UnsafeUtil.m30135O(bArr13, j15, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        byte[] bArr14 = this.f36611f;
                                        long j16 = this.f36616k;
                                        this.f36616k = j16 - 1;
                                        UnsafeUtil.m30135O(bArr14, j16, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        byte[] bArr15 = this.f36611f;
                                        long j17 = this.f36616k;
                                        this.f36616k = j17 - 1;
                                        UnsafeUtil.m30135O(bArr15, j17, (byte) ((codePoint2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f36616k;
                        if (j3 > this.f36612g + 1) {
                            byte[] bArr16 = this.f36611f;
                            this.f36616k = j3 - 1;
                            UnsafeUtil.m30135O(bArr16, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr17 = this.f36611f;
                            long j18 = this.f36616k;
                            this.f36616k = j18 - 1;
                            UnsafeUtil.m30135O(bArr17, j18, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr18 = this.f36611f;
                            long j19 = this.f36616k;
                            this.f36616k = j19 - 1;
                            UnsafeUtil.m30135O(bArr18, j19, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36616k > this.f36612g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint3 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr19 = this.f36611f;
                                        long j110 = this.f36616k;
                                        this.f36616k = j110 - 1;
                                        UnsafeUtil.m30135O(bArr19, j110, (byte) ((codePoint3 & 63) | 128));
                                        byte[] bArr110 = this.f36611f;
                                        long j111 = this.f36616k;
                                        this.f36616k = j111 - 1;
                                        UnsafeUtil.m30135O(bArr110, j111, (byte) (((codePoint3 >>> 6) & 63) | 128));
                                        byte[] bArr111 = this.f36611f;
                                        long j112 = this.f36616k;
                                        this.f36616k = j112 - 1;
                                        UnsafeUtil.m30135O(bArr111, j112, (byte) (((codePoint3 >>> 12) & 63) | 128));
                                        byte[] bArr112 = this.f36611f;
                                        long j113 = this.f36616k;
                                        this.f36616k = j113 - 1;
                                        UnsafeUtil.m30135O(bArr112, j113, (byte) ((codePoint3 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else {
                        j3 = this.f36616k;
                        if (j3 > this.f36612g + 1) {
                            byte[] bArr113 = this.f36611f;
                            this.f36616k = j3 - 1;
                            UnsafeUtil.m30135O(bArr113, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr114 = this.f36611f;
                            long j114 = this.f36616k;
                            this.f36616k = j114 - 1;
                            UnsafeUtil.m30135O(bArr114, j114, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr115 = this.f36611f;
                            long j115 = this.f36616k;
                            this.f36616k = j115 - 1;
                            UnsafeUtil.m30135O(bArr115, j115, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36616k > this.f36612g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint4 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr116 = this.f36611f;
                                        long j116 = this.f36616k;
                                        this.f36616k = j116 - 1;
                                        UnsafeUtil.m30135O(bArr116, j116, (byte) ((codePoint4 & 63) | 128));
                                        byte[] bArr117 = this.f36611f;
                                        long j117 = this.f36616k;
                                        this.f36616k = j117 - 1;
                                        UnsafeUtil.m30135O(bArr117, j117, (byte) (((codePoint4 >>> 6) & 63) | 128));
                                        byte[] bArr118 = this.f36611f;
                                        long j118 = this.f36616k;
                                        this.f36616k = j118 - 1;
                                        UnsafeUtil.m30135O(bArr118, j118, (byte) (((codePoint4 >>> 12) & 63) | 128));
                                        byte[] bArr119 = this.f36611f;
                                        long j119 = this.f36616k;
                                        this.f36616k = j119 - 1;
                                        UnsafeUtil.m30135O(bArr119, j119, (byte) ((codePoint4 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 < 2048) {
                    j4 = this.f36616k;
                    if (j4 > this.f36612g) {
                        byte[] bArr20 = this.f36611f;
                        this.f36616k = j4 - 1;
                        UnsafeUtil.m30135O(bArr20, j4, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr21 = this.f36611f;
                        long j20 = this.f36616k;
                        this.f36616k = j20 - 1;
                        UnsafeUtil.m30135O(bArr21, j20, (byte) ((cCharAt3 >>> 6) | 960));
                    } else if (cCharAt3 >= 55296) {
                        j3 = this.f36616k;
                        if (j3 > this.f36612g + 1) {
                            byte[] bArr1110 = this.f36611f;
                            this.f36616k = j3 - 1;
                            UnsafeUtil.m30135O(bArr1110, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1111 = this.f36611f;
                            long j1110 = this.f36616k;
                            this.f36616k = j1110 - 1;
                            UnsafeUtil.m30135O(bArr1111, j1110, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1112 = this.f36611f;
                            long j1111 = this.f36616k;
                            this.f36616k = j1111 - 1;
                            UnsafeUtil.m30135O(bArr1112, j1111, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36616k > this.f36612g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint5 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr1113 = this.f36611f;
                                        long j1112 = this.f36616k;
                                        this.f36616k = j1112 - 1;
                                        UnsafeUtil.m30135O(bArr1113, j1112, (byte) ((codePoint5 & 63) | 128));
                                        byte[] bArr1114 = this.f36611f;
                                        long j1113 = this.f36616k;
                                        this.f36616k = j1113 - 1;
                                        UnsafeUtil.m30135O(bArr1114, j1113, (byte) (((codePoint5 >>> 6) & 63) | 128));
                                        byte[] bArr1115 = this.f36611f;
                                        long j1114 = this.f36616k;
                                        this.f36616k = j1114 - 1;
                                        UnsafeUtil.m30135O(bArr1115, j1114, (byte) (((codePoint5 >>> 12) & 63) | 128));
                                        byte[] bArr1116 = this.f36611f;
                                        long j1115 = this.f36616k;
                                        this.f36616k = j1115 - 1;
                                        UnsafeUtil.m30135O(bArr1116, j1115, (byte) ((codePoint5 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    } else {
                        j3 = this.f36616k;
                        if (j3 > this.f36612g + 1) {
                            byte[] bArr1117 = this.f36611f;
                            this.f36616k = j3 - 1;
                            UnsafeUtil.m30135O(bArr1117, j3, (byte) ((cCharAt3 & '?') | 128));
                            byte[] bArr1118 = this.f36611f;
                            long j1116 = this.f36616k;
                            this.f36616k = j1116 - 1;
                            UnsafeUtil.m30135O(bArr1118, j1116, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                            byte[] bArr1119 = this.f36611f;
                            long j1117 = this.f36616k;
                            this.f36616k = j1117 - 1;
                            UnsafeUtil.m30135O(bArr1119, j1117, (byte) ((cCharAt3 >>> '\f') | 480));
                        } else {
                            if (this.f36616k > this.f36612g + 2) {
                                if (length != 0) {
                                    cCharAt = str.charAt(length - 1);
                                    if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                        length--;
                                        int codePoint6 = Character.toCodePoint(cCharAt, cCharAt3);
                                        byte[] bArr11110 = this.f36611f;
                                        long j1118 = this.f36616k;
                                        this.f36616k = j1118 - 1;
                                        UnsafeUtil.m30135O(bArr11110, j1118, (byte) ((codePoint6 & 63) | 128));
                                        byte[] bArr11111 = this.f36611f;
                                        long j1119 = this.f36616k;
                                        this.f36616k = j1119 - 1;
                                        UnsafeUtil.m30135O(bArr11111, j1119, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                        byte[] bArr11112 = this.f36611f;
                                        long j11110 = this.f36616k;
                                        this.f36616k = j11110 - 1;
                                        UnsafeUtil.m30135O(bArr11112, j11110, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                        byte[] bArr11113 = this.f36611f;
                                        long j11111 = this.f36616k;
                                        this.f36616k = j11111 - 1;
                                        UnsafeUtil.m30135O(bArr11113, j11111, (byte) ((codePoint6 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    }
                                }
                                throw new Utf8.UnpairedSurrogateException(length - 1, length);
                            }
                            mo29219q(length);
                            length++;
                        }
                    }
                } else if (cCharAt3 >= 55296) {
                    j3 = this.f36616k;
                    if (j3 > this.f36612g + 1) {
                        byte[] bArr11114 = this.f36611f;
                        this.f36616k = j3 - 1;
                        UnsafeUtil.m30135O(bArr11114, j3, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr11115 = this.f36611f;
                        long j11112 = this.f36616k;
                        this.f36616k = j11112 - 1;
                        UnsafeUtil.m30135O(bArr11115, j11112, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr11116 = this.f36611f;
                        long j11113 = this.f36616k;
                        this.f36616k = j11113 - 1;
                        UnsafeUtil.m30135O(bArr11116, j11113, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f36616k > this.f36612g + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint7 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr11117 = this.f36611f;
                                    long j11114 = this.f36616k;
                                    this.f36616k = j11114 - 1;
                                    UnsafeUtil.m30135O(bArr11117, j11114, (byte) ((codePoint7 & 63) | 128));
                                    byte[] bArr11118 = this.f36611f;
                                    long j11115 = this.f36616k;
                                    this.f36616k = j11115 - 1;
                                    UnsafeUtil.m30135O(bArr11118, j11115, (byte) (((codePoint7 >>> 6) & 63) | 128));
                                    byte[] bArr11119 = this.f36611f;
                                    long j11116 = this.f36616k;
                                    this.f36616k = j11116 - 1;
                                    UnsafeUtil.m30135O(bArr11119, j11116, (byte) (((codePoint7 >>> 12) & 63) | 128));
                                    byte[] bArr111110 = this.f36611f;
                                    long j11117 = this.f36616k;
                                    this.f36616k = j11117 - 1;
                                    UnsafeUtil.m30135O(bArr111110, j11117, (byte) ((codePoint7 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo29219q(length);
                        length++;
                    }
                } else {
                    j3 = this.f36616k;
                    if (j3 > this.f36612g + 1) {
                        byte[] bArr111111 = this.f36611f;
                        this.f36616k = j3 - 1;
                        UnsafeUtil.m30135O(bArr111111, j3, (byte) ((cCharAt3 & '?') | 128));
                        byte[] bArr111112 = this.f36611f;
                        long j11118 = this.f36616k;
                        this.f36616k = j11118 - 1;
                        UnsafeUtil.m30135O(bArr111112, j11118, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                        byte[] bArr111113 = this.f36611f;
                        long j11119 = this.f36616k;
                        this.f36616k = j11119 - 1;
                        UnsafeUtil.m30135O(bArr111113, j11119, (byte) ((cCharAt3 >>> '\f') | 480));
                    } else {
                        if (this.f36616k > this.f36612g + 2) {
                            if (length != 0) {
                                cCharAt = str.charAt(length - 1);
                                if (Character.isSurrogatePair(cCharAt, cCharAt3)) {
                                    length--;
                                    int codePoint8 = Character.toCodePoint(cCharAt, cCharAt3);
                                    byte[] bArr111114 = this.f36611f;
                                    long j111110 = this.f36616k;
                                    this.f36616k = j111110 - 1;
                                    UnsafeUtil.m30135O(bArr111114, j111110, (byte) ((codePoint8 & 63) | 128));
                                    byte[] bArr111115 = this.f36611f;
                                    long j111111 = this.f36616k;
                                    this.f36616k = j111111 - 1;
                                    UnsafeUtil.m30135O(bArr111115, j111111, (byte) (((codePoint8 >>> 6) & 63) | 128));
                                    byte[] bArr111116 = this.f36611f;
                                    long j111112 = this.f36616k;
                                    this.f36616k = j111112 - 1;
                                    UnsafeUtil.m30135O(bArr111116, j111112, (byte) (((codePoint8 >>> 12) & 63) | 128));
                                    byte[] bArr111117 = this.f36611f;
                                    long j111113 = this.f36616k;
                                    this.f36616k = j111113 - 1;
                                    UnsafeUtil.m30135O(bArr111117, j111113, (byte) ((codePoint8 >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                }
                            }
                            throw new Utf8.UnpairedSurrogateException(length - 1, length);
                        }
                        mo29219q(length);
                        length++;
                    }
                }
                length--;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: g */
        public void mo29250g(byte[] bArr, int i3, int i4) {
            if (i3 < 0 || i3 + i4 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            mo29219q(i4);
            this.f36616k -= (long) i4;
            System.arraycopy(bArr, i3, this.f36611f, m29300W() + 1, i4);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: h */
        public void mo29251h(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (m29321c0() < iRemaining) {
                this.f36594d += iRemaining;
                this.f36593c.addFirst(AllocatedBuffer.m29133i(byteBuffer));
                m29301Z();
            }
            this.f36616k -= (long) iRemaining;
            byteBuffer.get(this.f36611f, m29300W() + 1, iRemaining);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        /* JADX INFO: renamed from: i */
        public void mo29252i(byte[] bArr, int i3, int i4) {
            if (i3 < 0 || i3 + i4 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            if (m29321c0() >= i4) {
                this.f36616k -= (long) i4;
                System.arraycopy(bArr, i3, this.f36611f, m29300W() + 1, i4);
            } else {
                this.f36594d += i4;
                this.f36593c.addFirst(AllocatedBuffer.m29135k(bArr, i3, i4));
                m29301Z();
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: l */
        public int mo29214l() {
            return this.f36594d + m29319X();
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: q */
        void mo29219q(int i3) {
            if (m29321c0() < i3) {
                m29302a0(i3);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: r */
        void mo29220r(boolean z2) {
            m29322d0(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: w */
        void mo29221w(int i3) {
            byte[] bArr = this.f36611f;
            long j3 = this.f36616k;
            this.f36616k = j3 - 1;
            UnsafeUtil.m30135O(bArr, j3, (byte) ((i3 >> 24) & 255));
            byte[] bArr2 = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr2, j4, (byte) ((i3 >> 16) & 255));
            byte[] bArr3 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr3, j5, (byte) ((i3 >> 8) & 255));
            byte[] bArr4 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr4, j6, (byte) (i3 & 255));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeBool(int i3, boolean z2) {
            mo29219q(6);
            m29322d0(z2 ? (byte) 1 : (byte) 0);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeEndGroup(int i3) {
            mo29208P(i3, 4);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed32(int i3, int i4) {
            mo29219q(9);
            mo29221w(i4);
            mo29208P(i3, 5);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeFixed64(int i3, long j3) {
            mo29219q(13);
            mo29222z(j3);
            mo29208P(i3, 1);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeInt32(int i3, int i4) {
            mo29219q(15);
            mo29205E(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeMessage(int i3, Object obj) {
            int iMo29214l = mo29214l();
            Protobuf.m29937a().m29942f(obj, this);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt32(int i3, int i4) {
            mo29219q(10);
            mo29206J(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeSInt64(int i3, long j3) {
            mo29219q(15);
            mo29207M(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeStartGroup(int i3) {
            mo29208P(i3, 3);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeString(int i3, String str) {
            int iMo29214l = mo29214l();
            m29323e0(str);
            int iMo29214l2 = mo29214l() - iMo29214l;
            mo29219q(10);
            mo29209U(iMo29214l2);
            mo29208P(i3, 2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt32(int i3, int i4) {
            mo29219q(10);
            mo29209U(i4);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public void writeUInt64(int i3, long j3) {
            mo29219q(15);
            mo29210V(j3);
            mo29208P(i3, 0);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /* JADX INFO: renamed from: z */
        void mo29222z(long j3) {
            byte[] bArr = this.f36611f;
            long j4 = this.f36616k;
            this.f36616k = j4 - 1;
            UnsafeUtil.m30135O(bArr, j4, (byte) (((int) (j3 >> 56)) & 255));
            byte[] bArr2 = this.f36611f;
            long j5 = this.f36616k;
            this.f36616k = j5 - 1;
            UnsafeUtil.m30135O(bArr2, j5, (byte) (((int) (j3 >> 48)) & 255));
            byte[] bArr3 = this.f36611f;
            long j6 = this.f36616k;
            this.f36616k = j6 - 1;
            UnsafeUtil.m30135O(bArr3, j6, (byte) (((int) (j3 >> 40)) & 255));
            byte[] bArr4 = this.f36611f;
            long j7 = this.f36616k;
            this.f36616k = j7 - 1;
            UnsafeUtil.m30135O(bArr4, j7, (byte) (((int) (j3 >> 32)) & 255));
            byte[] bArr5 = this.f36611f;
            long j8 = this.f36616k;
            this.f36616k = j8 - 1;
            UnsafeUtil.m30135O(bArr5, j8, (byte) (((int) (j3 >> 24)) & 255));
            byte[] bArr6 = this.f36611f;
            long j9 = this.f36616k;
            this.f36616k = j9 - 1;
            UnsafeUtil.m30135O(bArr6, j9, (byte) (((int) (j3 >> 16)) & 255));
            byte[] bArr7 = this.f36611f;
            long j10 = this.f36616k;
            this.f36616k = j10 - 1;
            UnsafeUtil.m30135O(bArr7, j10, (byte) (((int) (j3 >> 8)) & 255));
            byte[] bArr8 = this.f36611f;
            long j11 = this.f36616k;
            this.f36616k = j11 - 1;
            UnsafeUtil.m30135O(bArr8, j11, (byte) (((int) j3) & 255));
        }
    }

    /* JADX INFO: renamed from: A */
    private final void m29181A(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeFixed64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo29219q((longArrayList.size() * 8) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo29222z(longArrayList.getLong(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: B */
    private final void m29182B(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo29219q((list.size() * 8) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29222z(((Long) list.get(size2)).longValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: C */
    private final void m29183C(int i3, FloatArrayList floatArrayList, boolean z2) {
        if (!z2) {
            for (int size = floatArrayList.size() - 1; size >= 0; size--) {
                writeFloat(i3, floatArrayList.getFloat(size));
            }
            return;
        }
        mo29219q((floatArrayList.size() * 4) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = floatArrayList.size() - 1; size2 >= 0; size2--) {
            mo29221w(Float.floatToRawIntBits(floatArrayList.getFloat(size2)));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: D */
    private final void m29184D(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(i3, ((Float) list.get(size)).floatValue());
            }
            return;
        }
        mo29219q((list.size() * 4) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29221w(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: F */
    private final void m29185F(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo29219q((intArrayList.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo29205E(intArrayList.getInt(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: G */
    private final void m29186G(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo29219q((list.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29205E(((Integer) list.get(size2)).intValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: H */
    private void m29187H(int i3, Object obj) {
        if (obj instanceof String) {
            writeString(i3, (String) obj);
        } else {
            mo29245a(i3, (ByteString) obj);
        }
    }

    /* JADX INFO: renamed from: I */
    static final void m29188I(Writer writer, int i3, WireFormat.FieldType fieldType, Object obj) {
        switch (C21871.f36595a[fieldType.ordinal()]) {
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
                writer.mo29245a(i3, (ByteString) obj);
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

    /* JADX INFO: renamed from: K */
    private final void m29189K(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeSInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo29219q((intArrayList.size() * 5) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo29206J(intArrayList.getInt(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: L */
    private final void m29190L(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo29219q((list.size() * 5) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29206J(((Integer) list.get(size2)).intValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: N */
    private final void m29191N(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeSInt64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo29219q((longArrayList.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo29207M(longArrayList.getLong(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: O */
    private final void m29192O(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo29219q((list.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29207M(((Long) list.get(size2)).longValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: Q */
    private final void m29193Q(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeUInt32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo29219q((intArrayList.size() * 5) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo29209U(intArrayList.getInt(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: R */
    private final void m29194R(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo29219q((list.size() * 5) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29209U(((Integer) list.get(size2)).intValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: S */
    private final void m29195S(int i3, LongArrayList longArrayList, boolean z2) {
        if (!z2) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeUInt64(i3, longArrayList.getLong(size));
            }
            return;
        }
        mo29219q((longArrayList.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            mo29210V(longArrayList.getLong(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: T */
    private final void m29196T(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(i3, ((Long) list.get(size)).longValue());
            }
            return;
        }
        mo29219q((list.size() * 10) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29210V(((Long) list.get(size2)).longValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static byte m29198k(long j3) {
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

    /* JADX INFO: renamed from: s */
    private final void m29199s(int i3, BooleanArrayList booleanArrayList, boolean z2) {
        if (!z2) {
            for (int size = booleanArrayList.size() - 1; size >= 0; size--) {
                writeBool(i3, booleanArrayList.getBoolean(size));
            }
            return;
        }
        mo29219q(booleanArrayList.size() + 10);
        int iMo29214l = mo29214l();
        for (int size2 = booleanArrayList.size() - 1; size2 >= 0; size2--) {
            mo29220r(booleanArrayList.getBoolean(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: t */
    private final void m29200t(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(i3, ((Boolean) list.get(size)).booleanValue());
            }
            return;
        }
        mo29219q(list.size() + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29220r(((Boolean) list.get(size2)).booleanValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: u */
    private final void m29201u(int i3, DoubleArrayList doubleArrayList, boolean z2) {
        if (!z2) {
            for (int size = doubleArrayList.size() - 1; size >= 0; size--) {
                writeDouble(i3, doubleArrayList.getDouble(size));
            }
            return;
        }
        mo29219q((doubleArrayList.size() * 8) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = doubleArrayList.size() - 1; size2 >= 0; size2--) {
            mo29222z(Double.doubleToRawLongBits(doubleArrayList.getDouble(size2)));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: v */
    private final void m29202v(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(i3, ((Double) list.get(size)).doubleValue());
            }
            return;
        }
        mo29219q((list.size() * 8) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29222z(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: x */
    private final void m29203x(int i3, IntArrayList intArrayList, boolean z2) {
        if (!z2) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeFixed32(i3, intArrayList.getInt(size));
            }
            return;
        }
        mo29219q((intArrayList.size() * 4) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            mo29221w(intArrayList.getInt(size2));
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: y */
    private final void m29204y(int i3, List list, boolean z2) {
        if (!z2) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(i3, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        mo29219q((list.size() * 4) + 10);
        int iMo29214l = mo29214l();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            mo29221w(((Integer) list.get(size2)).intValue());
        }
        mo29209U(mo29214l() - iMo29214l);
        mo29208P(i3, 2);
    }

    /* JADX INFO: renamed from: E */
    abstract void mo29205E(int i3);

    /* JADX INFO: renamed from: J */
    abstract void mo29206J(int i3);

    /* JADX INFO: renamed from: M */
    abstract void mo29207M(long j3);

    /* JADX INFO: renamed from: P */
    abstract void mo29208P(int i3, int i4);

    /* JADX INFO: renamed from: U */
    abstract void mo29209U(int i3);

    /* JADX INFO: renamed from: V */
    abstract void mo29210V(long j3);

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: c */
    public void mo29211c(int i3, MapEntryLite.Metadata metadata, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            int iMo29214l = mo29214l();
            m29188I(this, 2, metadata.f36966c, entry.getValue());
            m29188I(this, 1, metadata.f36964a, entry.getKey());
            mo29209U(mo29214l() - iMo29214l);
            mo29208P(i3, 2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: d */
    public final void mo29212d(int i3, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            mo29249e(i3, list.get(size), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    /* JADX INFO: renamed from: f */
    public final void mo29213f(int i3, List list, Schema schema) {
        for (int size = list.size() - 1; size >= 0; size--) {
            mo29246b(i3, list.get(size), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.DESCENDING;
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo29214l();

    /* JADX INFO: renamed from: m */
    final AllocatedBuffer m29215m() {
        return this.f36591a.mo29334a(this.f36592b);
    }

    /* JADX INFO: renamed from: n */
    final AllocatedBuffer m29216n(int i3) {
        return this.f36591a.mo29334a(Math.max(i3, this.f36592b));
    }

    /* JADX INFO: renamed from: o */
    final AllocatedBuffer m29217o() {
        return this.f36591a.mo29335b(this.f36592b);
    }

    /* JADX INFO: renamed from: p */
    final AllocatedBuffer m29218p(int i3) {
        return this.f36591a.mo29335b(Math.max(i3, this.f36592b));
    }

    /* JADX INFO: renamed from: q */
    abstract void mo29219q(int i3);

    /* JADX INFO: renamed from: r */
    abstract void mo29220r(boolean z2);

    /* JADX INFO: renamed from: w */
    abstract void mo29221w(int i3);

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeBoolList(int i3, List list, boolean z2) {
        if (list instanceof BooleanArrayList) {
            m29199s(i3, (BooleanArrayList) list, z2);
        } else {
            m29200t(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeBytesList(int i3, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            mo29245a(i3, (ByteString) list.get(size));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeDouble(int i3, double d3) {
        writeFixed64(i3, Double.doubleToRawLongBits(d3));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeDoubleList(int i3, List list, boolean z2) {
        if (list instanceof DoubleArrayList) {
            m29201u(i3, (DoubleArrayList) list, z2);
        } else {
            m29202v(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeEnum(int i3, int i4) {
        writeInt32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeEnumList(int i3, List list, boolean z2) {
        writeInt32List(i3, list, z2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeFixed32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m29203x(i3, (IntArrayList) list, z2);
        } else {
            m29204y(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeFixed64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m29181A(i3, (LongArrayList) list, z2);
        } else {
            m29182B(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeFloat(int i3, float f3) {
        writeFixed32(i3, Float.floatToRawIntBits(f3));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeFloatList(int i3, List list, boolean z2) {
        if (list instanceof FloatArrayList) {
            m29183C(i3, (FloatArrayList) list, z2);
        } else {
            m29184D(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m29185F(i3, (IntArrayList) list, z2);
        } else {
            m29186G(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeInt64(int i3, long j3) {
        writeUInt64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeInt64List(int i3, List list, boolean z2) {
        writeUInt64List(i3, list, z2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeMessageSetItem(int i3, Object obj) {
        mo29208P(1, 4);
        if (obj instanceof ByteString) {
            mo29245a(3, (ByteString) obj);
        } else {
            writeMessage(3, obj);
        }
        writeUInt32(2, i3);
        mo29208P(1, 3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSFixed32(int i3, int i4) {
        writeFixed32(i3, i4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSFixed32List(int i3, List list, boolean z2) {
        writeFixed32List(i3, list, z2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSFixed64(int i3, long j3) {
        writeFixed64(i3, j3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSFixed64List(int i3, List list, boolean z2) {
        writeFixed64List(i3, list, z2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m29189K(i3, (IntArrayList) list, z2);
        } else {
            m29190L(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeSInt64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m29191N(i3, (LongArrayList) list, z2);
        } else {
            m29192O(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeStringList(int i3, List list) {
        if (!(list instanceof LazyStringList)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(i3, (String) list.get(size));
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            m29187H(i3, lazyStringList.getRaw(size2));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeUInt32List(int i3, List list, boolean z2) {
        if (list instanceof IntArrayList) {
            m29193Q(i3, (IntArrayList) list, z2);
        } else {
            m29194R(i3, list, z2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void writeUInt64List(int i3, List list, boolean z2) {
        if (list instanceof LongArrayList) {
            m29195S(i3, (LongArrayList) list, z2);
        } else {
            m29196T(i3, list, z2);
        }
    }

    /* JADX INFO: renamed from: z */
    abstract void mo29222z(long j3);
}
