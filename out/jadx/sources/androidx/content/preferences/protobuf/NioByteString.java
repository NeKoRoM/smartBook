package androidx.content.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
final class NioByteString extends ByteString.LeafByteString {

    /* JADX INFO: renamed from: g */
    private final ByteBuffer f37000g;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.NioByteString$1 */
    /* JADX INFO: loaded from: classes5.dex */
    class C22241 extends InputStream {

        /* JADX INFO: renamed from: b */
        private final ByteBuffer f37001b;

        @Override // java.io.InputStream
        public int available() {
            return this.f37001b.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
            this.f37001b.mark();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f37001b.hasRemaining()) {
                return this.f37001b.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) {
            if (!this.f37001b.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i4, this.f37001b.remaining());
            this.f37001b.get(bArr, i3, iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            try {
                this.f37001b.reset();
            } catch (InvalidMarkException e3) {
                throw new IOException(e3);
            }
        }
    }

    NioByteString(ByteBuffer byteBuffer) {
        Internal.m29748b(byteBuffer, "buffer");
        this.f37000g = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    /* JADX INFO: renamed from: P */
    private ByteBuffer m29931P(int i3, int i4) {
        if (i3 < this.f37000g.position() || i4 > this.f37000g.limit() || i3 > i4) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        ByteBuffer byteBufferSlice = this.f37000g.slice();
        byteBufferSlice.position(i3 - this.f37000g.position());
        byteBufferSlice.limit(i4 - this.f37000g.position());
        return byteBufferSlice;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: B */
    public ByteString mo29350B(int i3, int i4) {
        try {
            return new NioByteString(m29931P(i3, i4));
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new ArrayIndexOutOfBoundsException(e4.getMessage());
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: F */
    protected String mo29353F(Charset charset) {
        byte[] bArrM29351C;
        int length;
        int iArrayOffset;
        if (this.f37000g.hasArray()) {
            bArrM29351C = this.f37000g.array();
            iArrayOffset = this.f37000g.arrayOffset() + this.f37000g.position();
            length = this.f37000g.remaining();
        } else {
            bArrM29351C = m29351C();
            length = bArrM29351C.length;
            iArrayOffset = 0;
        }
        return new String(bArrM29351C, iArrayOffset, length, charset);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: M */
    void mo29355M(ByteOutput byteOutput) {
        byteOutput.mo29251h(this.f37000g.slice());
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
    /* JADX INFO: renamed from: O */
    boolean mo29374O(ByteString byteString, int i3, int i4) {
        return mo29350B(0, i4).equals(byteString.mo29350B(i3, i4 + i3));
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo29357b() {
        return this.f37000g.asReadOnlyBuffer();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: d */
    public byte mo29358d(int i3) {
        try {
            return this.f37000g.get(i3);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new ArrayIndexOutOfBoundsException(e4.getMessage());
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (size() != byteString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof NioByteString) {
            return this.f37000g.equals(((NioByteString) obj).f37000g);
        }
        return obj instanceof RopeByteString ? obj.equals(this) : this.f37000g.equals(byteString.mo29357b());
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: n */
    protected void mo29360n(byte[] bArr, int i3, int i4, int i5) {
        ByteBuffer byteBufferSlice = this.f37000g.slice();
        byteBufferSlice.position(i3);
        byteBufferSlice.get(bArr, i4, i5);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: p */
    public byte mo29362p(int i3) {
        return mo29358d(i3);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    public boolean mo29363s() {
        return Utf8.m30212s(this.f37000g);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public int size() {
        return this.f37000g.remaining();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: w */
    public CodedInputStream mo29365w() {
        return CodedInputStream.m29382h(this.f37000g, true);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    protected int mo29366x(int i3, int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            i3 = (i3 * 31) + this.f37000g.get(i6);
        }
        return i3;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: y */
    protected int mo29367y(int i3, int i4, int i5) {
        return Utf8.m30215v(i3, this.f37000g, i4, i5 + i4);
    }
}
