package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
class LiteralByteString extends ByteString {

    /* JADX INFO: renamed from: c */
    protected final byte[] f178954c;

    /* JADX INFO: renamed from: d */
    private int f178955d = 0;

    private class LiteralByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b */
        private int f178956b;

        /* JADX INFO: renamed from: c */
        private final int f178957c;

        private LiteralByteIterator() {
            this.f178956b = 0;
            this.f178957c = LiteralByteString.this.size();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178956b < this.f178957c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            try {
                byte[] bArr = LiteralByteString.this.f178954c;
                int i3 = this.f178956b;
                this.f178956b = i3 + 1;
                return bArr[i3];
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new NoSuchElementException(e3.getMessage());
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    LiteralByteString(byte[] bArr) {
        this.f178954c = bArr;
    }

    /* JADX INFO: renamed from: E */
    static int m155972E(int i3, byte[] bArr, int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            i3 = (i3 * 31) + bArr[i6];
        }
        return i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: A */
    void mo155740A(OutputStream outputStream, int i3, int i4) throws IOException {
        outputStream.write(this.f178954c, mo155730D() + i3, i4);
    }

    /* JADX INFO: renamed from: B */
    public byte mo155729B(int i3) {
        return this.f178954c[i3];
    }

    /* JADX INFO: renamed from: C */
    boolean m155973C(LiteralByteString literalByteString, int i3, int i4) {
        if (i4 > literalByteString.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i4);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i3 + i4 > literalByteString.size()) {
            int size2 = literalByteString.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i3);
            sb2.append(", ");
            sb2.append(i4);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f178954c;
        byte[] bArr2 = literalByteString.f178954c;
        int iMo155730D = mo155730D() + i4;
        int iMo155730D2 = mo155730D();
        int iMo155730D3 = literalByteString.mo155730D() + i3;
        while (iMo155730D2 < iMo155730D) {
            if (bArr[iMo155730D2] != bArr2[iMo155730D3]) {
                return false;
            }
            iMo155730D2++;
            iMo155730D3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    protected int mo155730D() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof LiteralByteString) {
            return m155973C((LiteralByteString) obj, 0, size());
        }
        if (obj instanceof RopeByteString) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
        sb.append("Has a new type of ByteString been created? Found ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public int hashCode() {
        int iMo155747s = this.f178955d;
        if (iMo155747s == 0) {
            int size = size();
            iMo155747s = mo155747s(size, 0, size);
            if (iMo155747s == 0) {
                iMo155747s = 1;
            }
            this.f178955d = iMo155747s;
        }
        return iMo155747s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: j */
    protected void mo155731j(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(this.f178954c, i3, bArr, i4, i5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: k */
    protected int mo155743k() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: l */
    protected boolean mo155744l() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: m */
    public boolean mo155745m() {
        int iMo155730D = mo155730D();
        return Utf8.m156030f(this.f178954c, iMo155730D, size() + iMo155730D);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ByteString.ByteIterator iterator() {
        return new LiteralByteIterator();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: o */
    public CodedInputStream mo155746o() {
        return CodedInputStream.m155768h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    protected int mo155747s(int i3, int i4, int i5) {
        return m155972E(i3, this.f178954c, mo155730D() + i4, i5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f178954c.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: u */
    protected int mo155748u(int i3, int i4, int i5) {
        int iMo155730D = mo155730D() + i4;
        return Utf8.m156031g(i3, this.f178954c, iMo155730D, i5 + iMo155730D);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: v */
    protected int mo155749v() {
        return this.f178955d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    public String mo155751x(String str) {
        return new String(this.f178954c, mo155730D(), size(), str);
    }
}
