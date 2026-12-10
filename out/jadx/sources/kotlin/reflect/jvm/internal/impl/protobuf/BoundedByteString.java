package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
class BoundedByteString extends LiteralByteString {

    /* JADX INFO: renamed from: f */
    private final int f178881f;

    /* JADX INFO: renamed from: g */
    private final int f178882g;

    /* JADX INFO: loaded from: classes13.dex */
    private class BoundedByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b */
        private int f178883b;

        /* JADX INFO: renamed from: c */
        private final int f178884c;

        private BoundedByteIterator() {
            int iMo155730D = BoundedByteString.this.mo155730D();
            this.f178883b = iMo155730D;
            this.f178884c = iMo155730D + BoundedByteString.this.size();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178883b < this.f178884c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            int i3 = this.f178883b;
            if (i3 >= this.f178884c) {
                throw new NoSuchElementException();
            }
            byte[] bArr = BoundedByteString.this.f178954c;
            this.f178883b = i3 + 1;
            return bArr[i3];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    BoundedByteString(byte[] bArr, int i3, int i4) {
        super(bArr);
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(29);
            sb.append("Offset too small: ");
            sb.append(i3);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i4 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Length too small: ");
            sb2.append(i3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (((long) i3) + ((long) i4) <= bArr.length) {
            this.f178881f = i3;
            this.f178882g = i4;
            return;
        }
        StringBuilder sb3 = new StringBuilder(48);
        sb3.append("Offset+Length too large: ");
        sb3.append(i3);
        sb3.append("+");
        sb3.append(i4);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString
    /* JADX INFO: renamed from: B */
    public byte mo155729B(int i3) {
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Index too small: ");
            sb.append(i3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        if (i3 < size()) {
            return this.f178954c[this.f178881f + i3];
        }
        int size = size();
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("Index too large: ");
        sb2.append(i3);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString
    /* JADX INFO: renamed from: D */
    protected int mo155730D() {
        return this.f178881f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: j */
    protected void mo155731j(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(this.f178954c, mo155730D() + i3, bArr, i4, i5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public ByteString.ByteIterator iterator() {
        return new BoundedByteIterator();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LiteralByteString, kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f178882g;
    }
}
