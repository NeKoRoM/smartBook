package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class NioByteString extends ByteString.LeafByteString {

    /* JADX INFO: renamed from: b */
    private final ByteBuffer f93919b;

    NioByteString(ByteBuffer byteBuffer) {
        Internal.checkNotNull(byteBuffer, "buffer");
        this.f93919b = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    /* JADX INFO: renamed from: d */
    private ByteBuffer m88549d(int i3, int i4) {
        if (i3 < this.f93919b.position() || i4 > this.f93919b.limit() || i3 > i4) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        ByteBuffer byteBufferSlice = this.f93919b.slice();
        Java8Compatibility.m88423d(byteBufferSlice, i3 - this.f93919b.position());
        Java8Compatibility.m88421b(byteBufferSlice, i4 - this.f93919b.position());
        return byteBufferSlice;
    }

    @Override // com.google.protobuf.ByteString.LeafByteString
    /* JADX INFO: renamed from: a */
    boolean mo88223a(ByteString byteString, int i3, int i4) {
        return substring(0, i4).equals(byteString.substring(i3, i4 + i3));
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.f93919b.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i3) {
        try {
            return this.f93919b.get(i3);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new ArrayIndexOutOfBoundsException(e4.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f93919b.slice());
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] bArr, int i3, int i4, int i5) {
        ByteBuffer byteBufferSlice = this.f93919b.slice();
        Java8Compatibility.m88423d(byteBufferSlice, i3);
        byteBufferSlice.get(bArr, i4, i5);
    }

    @Override // com.google.protobuf.ByteString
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
            return this.f93919b.equals(((NioByteString) obj).f93919b);
        }
        return obj instanceof RopeByteString ? obj.equals(this) : this.f93919b.equals(byteString.asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i3) {
        return byteAt(i3);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        return Utf8.m88815s(this.f93919b);
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(this.f93919b, true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new InputStream() { // from class: com.google.protobuf.NioByteString.1

            /* JADX INFO: renamed from: b */
            private final ByteBuffer f93920b;

            {
                this.f93920b = NioByteString.this.f93919b.slice();
            }

            @Override // java.io.InputStream
            public int available() {
                return this.f93920b.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int i3) {
                Java8Compatibility.m88422c(this.f93920b);
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read() {
                if (this.f93920b.hasRemaining()) {
                    return this.f93920b.get() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i3, int i4) {
                if (!this.f93920b.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i4, this.f93920b.remaining());
                this.f93920b.get(bArr, i3, iMin);
                return iMin;
            }

            @Override // java.io.InputStream
            public void reset() throws IOException {
                try {
                    Java8Compatibility.m88424e(this.f93920b);
                } catch (InvalidMarkException e3) {
                    throw new IOException(e3);
                }
            }
        };
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int i3, int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            i3 = (i3 * 31) + this.f93919b.get(i6);
        }
        return i3;
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int i3, int i4, int i5) {
        return Utf8.m88818v(i3, this.f93919b, i4, i5 + i4);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.f93919b.remaining();
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i3, int i4) {
        try {
            return new NioByteString(m88549d(i3, i4));
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new ArrayIndexOutOfBoundsException(e4.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    protected String toStringInternal(Charset charset) {
        byte[] byteArray;
        int length;
        int iArrayOffset;
        if (this.f93919b.hasArray()) {
            byteArray = this.f93919b.array();
            iArrayOffset = this.f93919b.arrayOffset() + this.f93919b.position();
            length = this.f93919b.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            iArrayOffset = 0;
        }
        return new String(byteArray, iArrayOffset, length, charset);
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(ByteOutput byteOutput) throws IOException {
        byteOutput.writeLazy(this.f93919b.slice());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(OutputStream outputStream, int i3, int i4) throws IOException {
        if (!this.f93919b.hasArray()) {
            ByteBufferWriter.m88216g(m88549d(i3, i4 + i3), outputStream);
        } else {
            outputStream.write(this.f93919b.array(), this.f93919b.arrayOffset() + this.f93919b.position() + i3, i4);
        }
    }
}
