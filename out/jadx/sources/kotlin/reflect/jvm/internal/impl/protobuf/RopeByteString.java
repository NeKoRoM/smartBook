package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: j */
    private static final int[] f178959j;

    /* JADX INFO: renamed from: c */
    private final int f178960c;

    /* JADX INFO: renamed from: d */
    private final ByteString f178961d;

    /* JADX INFO: renamed from: f */
    private final ByteString f178962f;

    /* JADX INFO: renamed from: g */
    private final int f178963g;

    /* JADX INFO: renamed from: h */
    private final int f178964h;

    /* JADX INFO: renamed from: i */
    private int f178965i;

    /* JADX INFO: loaded from: classes9.dex */
    private static class Balancer {

        /* JADX INFO: renamed from: a */
        private final Stack f178966a;

        private Balancer() {
            this.f178966a = new Stack();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public ByteString m155982b(ByteString byteString, ByteString byteString2) {
            m155983c(byteString);
            m155983c(byteString2);
            ByteString ropeByteString = (ByteString) this.f178966a.pop();
            while (!this.f178966a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f178966a.pop(), ropeByteString);
            }
            return ropeByteString;
        }

        /* JADX INFO: renamed from: c */
        private void m155983c(ByteString byteString) {
            if (byteString.mo155744l()) {
                m155985e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                m155983c(ropeByteString.f178961d);
                m155983c(ropeByteString.f178962f);
            } else {
                String strValueOf = String.valueOf(byteString.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }

        /* JADX INFO: renamed from: d */
        private int m155984d(int i3) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.f178959j, i3);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* JADX INFO: renamed from: e */
        private void m155985e(ByteString byteString) {
            int iM155984d = m155984d(byteString.size());
            int i3 = RopeByteString.f178959j[iM155984d + 1];
            if (this.f178966a.isEmpty() || ((ByteString) this.f178966a.peek()).size() >= i3) {
                this.f178966a.push(byteString);
                return;
            }
            int i4 = RopeByteString.f178959j[iM155984d];
            ByteString ropeByteString = (ByteString) this.f178966a.pop();
            while (true) {
                if (this.f178966a.isEmpty() || ((ByteString) this.f178966a.peek()).size() >= i4) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f178966a.pop(), ropeByteString);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString);
            while (!this.f178966a.isEmpty()) {
                if (((ByteString) this.f178966a.peek()).size() >= RopeByteString.f178959j[m155984d(ropeByteString2.size()) + 1]) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f178966a.pop(), ropeByteString2);
                }
            }
            this.f178966a.push(ropeByteString2);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class PieceIterator implements Iterator<LiteralByteString> {

        /* JADX INFO: renamed from: b */
        private final Stack f178967b;

        /* JADX INFO: renamed from: c */
        private LiteralByteString f178968c;

        private PieceIterator(ByteString byteString) {
            this.f178967b = new Stack();
            this.f178968c = m155986a(byteString);
        }

        /* JADX INFO: renamed from: a */
        private LiteralByteString m155986a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f178967b.push(ropeByteString);
                byteString = ropeByteString.f178961d;
            }
            return (LiteralByteString) byteString;
        }

        /* JADX INFO: renamed from: b */
        private LiteralByteString m155987b() {
            while (!this.f178967b.isEmpty()) {
                LiteralByteString literalByteStringM155986a = m155986a(((RopeByteString) this.f178967b.pop()).f178962f);
                if (!literalByteStringM155986a.isEmpty()) {
                    return literalByteStringM155986a;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public LiteralByteString next() {
            LiteralByteString literalByteString = this.f178968c;
            if (literalByteString == null) {
                throw new NoSuchElementException();
            }
            this.f178968c = m155987b();
            return literalByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178968c != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class RopeByteIterator implements ByteString.ByteIterator {

        /* JADX INFO: renamed from: b */
        private final PieceIterator f178969b;

        /* JADX INFO: renamed from: c */
        private ByteString.ByteIterator f178970c;

        /* JADX INFO: renamed from: d */
        int f178971d;

        private RopeByteIterator() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.f178969b = pieceIterator;
            this.f178970c = pieceIterator.next().iterator();
            this.f178971d = RopeByteString.this.size();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f178971d > 0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            if (!this.f178970c.hasNext()) {
                this.f178970c = this.f178969b.next().iterator();
            }
            this.f178971d--;
            return this.f178970c.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        private PieceIterator f178973b;

        /* JADX INFO: renamed from: c */
        private LiteralByteString f178974c;

        /* JADX INFO: renamed from: d */
        private int f178975d;

        /* JADX INFO: renamed from: f */
        private int f178976f;

        /* JADX INFO: renamed from: g */
        private int f178977g;

        /* JADX INFO: renamed from: h */
        private int f178978h;

        public RopeInputStream() {
            m155991b();
        }

        /* JADX INFO: renamed from: a */
        private void m155990a() {
            if (this.f178974c != null) {
                int i3 = this.f178976f;
                int i4 = this.f178975d;
                if (i3 == i4) {
                    this.f178977g += i4;
                    this.f178976f = 0;
                    if (!this.f178973b.hasNext()) {
                        this.f178974c = null;
                        this.f178975d = 0;
                    } else {
                        LiteralByteString next = this.f178973b.next();
                        this.f178974c = next;
                        this.f178975d = next.size();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m155991b() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.f178973b = pieceIterator;
            LiteralByteString next = pieceIterator.next();
            this.f178974c = next;
            this.f178975d = next.size();
            this.f178976f = 0;
            this.f178977g = 0;
        }

        /* JADX INFO: renamed from: c */
        private int m155992c(byte[] bArr, int i3, int i4) {
            int i5 = i4;
            while (i5 > 0) {
                m155990a();
                if (this.f178974c == null) {
                    if (i5 != i4) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f178975d - this.f178976f, i5);
                if (bArr != null) {
                    this.f178974c.m155742h(bArr, this.f178976f, i3, iMin);
                    i3 += iMin;
                }
                this.f178976f += iMin;
                i5 -= iMin;
            }
            return i4 - i5;
        }

        @Override // java.io.InputStream
        public int available() {
            return RopeByteString.this.size() - (this.f178977g + this.f178976f);
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
            this.f178978h = this.f178977g + this.f178976f;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            m155990a();
            LiteralByteString literalByteString = this.f178974c;
            if (literalByteString == null) {
                return -1;
            }
            int i3 = this.f178976f;
            this.f178976f = i3 + 1;
            return literalByteString.mo155729B(i3) & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) {
            bArr.getClass();
            if (i3 < 0 || i4 < 0 || i4 > bArr.length - i3) {
                throw new IndexOutOfBoundsException();
            }
            return m155992c(bArr, i3, i4);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m155991b();
            m155992c(null, 0, this.f178978h);
        }

        @Override // java.io.InputStream
        public long skip(long j3) {
            if (j3 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j3 > 2147483647L) {
                j3 = 2147483647L;
            }
            return m155992c(null, 0, (int) j3);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i4 = 1;
        while (i3 > 0) {
            arrayList.add(Integer.valueOf(i3));
            int i5 = i4 + i3;
            i4 = i3;
            i3 = i5;
        }
        arrayList.add(Integer.MAX_VALUE);
        f178959j = new int[arrayList.size()];
        int i6 = 0;
        while (true) {
            int[] iArr = f178959j;
            if (i6 >= iArr.length) {
                return;
            }
            iArr[i6] = ((Integer) arrayList.get(i6)).intValue();
            i6++;
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.f178965i = 0;
        this.f178961d = byteString;
        this.f178962f = byteString2;
        int size = byteString.size();
        this.f178963g = size;
        this.f178960c = size + byteString2.size();
        this.f178964h = Math.max(byteString.mo155743k(), byteString2.mo155743k()) + 1;
    }

    /* JADX INFO: renamed from: E */
    static ByteString m155978E(ByteString byteString, ByteString byteString2) {
        RopeByteString ropeByteString = byteString instanceof RopeByteString ? (RopeByteString) byteString : null;
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() != 0) {
            int size = byteString.size() + byteString2.size();
            if (size < 128) {
                return m155979F(byteString, byteString2);
            }
            if (ropeByteString != null && ropeByteString.f178962f.size() + byteString2.size() < 128) {
                byteString2 = new RopeByteString(ropeByteString.f178961d, m155979F(ropeByteString.f178962f, byteString2));
            } else {
                if (ropeByteString == null || ropeByteString.f178961d.mo155743k() <= ropeByteString.f178962f.mo155743k() || ropeByteString.mo155743k() <= byteString2.mo155743k()) {
                    return size >= f178959j[Math.max(byteString.mo155743k(), byteString2.mo155743k()) + 1] ? new RopeByteString(byteString, byteString2) : new Balancer().m155982b(byteString, byteString2);
                }
                byteString2 = new RopeByteString(ropeByteString.f178961d, new RopeByteString(ropeByteString.f178962f, byteString2));
            }
        }
        return byteString2;
    }

    /* JADX INFO: renamed from: F */
    private static LiteralByteString m155979F(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.m155742h(bArr, 0, 0, size);
        byteString2.m155742h(bArr, 0, size, size2);
        return new LiteralByteString(bArr);
    }

    /* JADX INFO: renamed from: G */
    private boolean m155980G(ByteString byteString) {
        PieceIterator pieceIterator = new PieceIterator(this);
        LiteralByteString next = pieceIterator.next();
        PieceIterator pieceIterator2 = new PieceIterator(byteString);
        LiteralByteString next2 = pieceIterator2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int size = next.size() - i3;
            int size2 = next2.size() - i4;
            int iMin = Math.min(size, size2);
            if (!(i3 == 0 ? next.m155973C(next2, i4, iMin) : next2.m155973C(next, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            int i6 = this.f178960c;
            if (i5 >= i6) {
                if (i5 == i6) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = pieceIterator.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
            if (iMin == size2) {
                next2 = pieceIterator2.next();
                i4 = 0;
            } else {
                i4 += iMin;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: A */
    void mo155740A(OutputStream outputStream, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.f178963g;
        if (i5 <= i6) {
            this.f178961d.mo155740A(outputStream, i3, i4);
        } else {
            if (i3 >= i6) {
                this.f178962f.mo155740A(outputStream, i3 - i6, i4);
                return;
            }
            int i7 = i6 - i3;
            this.f178961d.mo155740A(outputStream, i3, i7);
            this.f178962f.mo155740A(outputStream, 0, i4 - i7);
        }
    }

    public boolean equals(Object obj) {
        int iMo155749v;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.f178960c != byteString.size()) {
            return false;
        }
        if (this.f178960c == 0) {
            return true;
        }
        if (this.f178965i == 0 || (iMo155749v = byteString.mo155749v()) == 0 || this.f178965i == iMo155749v) {
            return m155980G(byteString);
        }
        return false;
    }

    public int hashCode() {
        int iMo155747s = this.f178965i;
        if (iMo155747s == 0) {
            int i3 = this.f178960c;
            iMo155747s = mo155747s(i3, 0, i3);
            if (iMo155747s == 0) {
                iMo155747s = 1;
            }
            this.f178965i = iMo155747s;
        }
        return iMo155747s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: j */
    protected void mo155731j(byte[] bArr, int i3, int i4, int i5) {
        int i6 = i3 + i5;
        int i7 = this.f178963g;
        if (i6 <= i7) {
            this.f178961d.mo155731j(bArr, i3, i4, i5);
        } else {
            if (i3 >= i7) {
                this.f178962f.mo155731j(bArr, i3 - i7, i4, i5);
                return;
            }
            int i8 = i7 - i3;
            this.f178961d.mo155731j(bArr, i3, i4, i8);
            this.f178962f.mo155731j(bArr, 0, i4 + i8, i5 - i8);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: k */
    protected int mo155743k() {
        return this.f178964h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: l */
    protected boolean mo155744l() {
        return this.f178960c >= f178959j[this.f178964h];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: m */
    public boolean mo155745m() {
        int iMo155748u = this.f178961d.mo155748u(0, 0, this.f178963g);
        ByteString byteString = this.f178962f;
        return byteString.mo155748u(iMo155748u, 0, byteString.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public ByteString.ByteIterator iterator() {
        return new RopeByteIterator();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: o */
    public CodedInputStream mo155746o() {
        return CodedInputStream.m155767g(new RopeInputStream());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    protected int mo155747s(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f178963g;
        if (i6 <= i7) {
            return this.f178961d.mo155747s(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f178962f.mo155747s(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f178962f.mo155747s(this.f178961d.mo155747s(i3, i4, i8), 0, i5 - i8);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    public int size() {
        return this.f178960c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: u */
    protected int mo155748u(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f178963g;
        if (i6 <= i7) {
            return this.f178961d.mo155748u(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f178962f.mo155748u(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f178962f.mo155748u(this.f178961d.mo155748u(i3, i4, i8), 0, i5 - i8);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: v */
    protected int mo155749v() {
        return this.f178965i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    public String mo155751x(String str) {
        return new String(m155750w(), str);
    }
}
