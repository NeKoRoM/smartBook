package androidx.content.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: l */
    static final int[] f37024l = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: g */
    private final int f37025g;

    /* JADX INFO: renamed from: h */
    private final ByteString f37026h;

    /* JADX INFO: renamed from: i */
    private final ByteString f37027i;

    /* JADX INFO: renamed from: j */
    private final int f37028j;

    /* JADX INFO: renamed from: k */
    private final int f37029k;

    private static class Balancer {
    }

    private static final class PieceIterator implements Iterator<ByteString.LeafByteString> {

        /* JADX INFO: renamed from: b */
        private final ArrayDeque f37033b;

        /* JADX INFO: renamed from: c */
        private ByteString.LeafByteString f37034c;

        private PieceIterator(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f37033b = null;
                this.f37034c = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.mo29361o());
            this.f37033b = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f37034c = m29954a(ropeByteString.f37026h);
        }

        /* JADX INFO: renamed from: a */
        private ByteString.LeafByteString m29954a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f37033b.push(ropeByteString);
                byteString = ropeByteString.f37026h;
            }
            return (ByteString.LeafByteString) byteString;
        }

        /* JADX INFO: renamed from: b */
        private ByteString.LeafByteString m29955b() {
            ByteString.LeafByteString leafByteStringM29954a;
            do {
                ArrayDeque arrayDeque = this.f37033b;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringM29954a = m29954a(((RopeByteString) this.f37033b.pop()).f37027i);
            } while (leafByteStringM29954a.isEmpty());
            return leafByteStringM29954a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f37034c;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f37034c = m29955b();
            return leafByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f37034c != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        private PieceIterator f37035b;

        /* JADX INFO: renamed from: c */
        private ByteString.LeafByteString f37036c;

        /* JADX INFO: renamed from: d */
        private int f37037d;

        /* JADX INFO: renamed from: f */
        private int f37038f;

        /* JADX INFO: renamed from: g */
        private int f37039g;

        /* JADX INFO: renamed from: h */
        private int f37040h;

        public RopeInputStream() {
            m29958b();
        }

        /* JADX INFO: renamed from: a */
        private void m29957a() {
            if (this.f37036c != null) {
                int i3 = this.f37038f;
                int i4 = this.f37037d;
                if (i3 == i4) {
                    this.f37039g += i4;
                    this.f37038f = 0;
                    if (!this.f37035b.hasNext()) {
                        this.f37036c = null;
                        this.f37037d = 0;
                    } else {
                        ByteString.LeafByteString next = this.f37035b.next();
                        this.f37036c = next;
                        this.f37037d = next.size();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m29958b() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.f37035b = pieceIterator;
            ByteString.LeafByteString next = pieceIterator.next();
            this.f37036c = next;
            this.f37037d = next.size();
            this.f37038f = 0;
            this.f37039g = 0;
        }

        /* JADX INFO: renamed from: c */
        private int m29959c(byte[] bArr, int i3, int i4) {
            int i5 = i4;
            while (i5 > 0) {
                m29957a();
                if (this.f37036c == null) {
                    if (i5 != i4) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f37037d - this.f37038f, i5);
                if (bArr != null) {
                    this.f37036c.m29359m(bArr, this.f37038f, i3, iMin);
                    i3 += iMin;
                }
                this.f37038f += iMin;
                i5 -= iMin;
            }
            return i4 - i5;
        }

        @Override // java.io.InputStream
        public int available() {
            return RopeByteString.this.size() - (this.f37039g + this.f37038f);
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
            this.f37040h = this.f37039g + this.f37038f;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            m29957a();
            ByteString.LeafByteString leafByteString = this.f37036c;
            if (leafByteString == null) {
                return -1;
            }
            int i3 = this.f37038f;
            this.f37038f = i3 + 1;
            return leafByteString.mo29358d(i3) & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) {
            bArr.getClass();
            if (i3 < 0 || i4 < 0 || i4 > bArr.length - i3) {
                throw new IndexOutOfBoundsException();
            }
            return m29959c(bArr, i3, i4);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m29958b();
            m29959c(null, 0, this.f37040h);
        }

        @Override // java.io.InputStream
        public long skip(long j3) {
            if (j3 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j3 > 2147483647L) {
                j3 = 2147483647L;
            }
            return m29959c(null, 0, (int) j3);
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.f37026h = byteString;
        this.f37027i = byteString2;
        int size = byteString.size();
        this.f37028j = size;
        this.f37025g = size + byteString2.size();
        this.f37029k = Math.max(byteString.mo29361o(), byteString2.mo29361o()) + 1;
    }

    /* JADX INFO: renamed from: R */
    private boolean m29952R(ByteString byteString) {
        PieceIterator pieceIterator = new PieceIterator(this);
        ByteString.LeafByteString next = pieceIterator.next();
        PieceIterator pieceIterator2 = new PieceIterator(byteString);
        ByteString.LeafByteString next2 = pieceIterator2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int size = next.size() - i3;
            int size2 = next2.size() - i4;
            int iMin = Math.min(size, size2);
            if (!(i3 == 0 ? next.mo29374O(next2, i4, iMin) : next2.mo29374O(next, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            int i6 = this.f37025g;
            if (i5 >= i6) {
                if (i5 == i6) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i3 = 0;
                next = pieceIterator.next();
            } else {
                i3 += iMin;
                next = next;
            }
            if (iMin == size2) {
                next2 = pieceIterator2.next();
                i4 = 0;
            } else {
                i4 += iMin;
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: B */
    public ByteString mo29350B(int i3, int i4) {
        int iM29344f = ByteString.m29344f(i3, i4, this.f37025g);
        if (iM29344f == 0) {
            return ByteString.f36625c;
        }
        if (iM29344f == this.f37025g) {
            return this;
        }
        int i5 = this.f37028j;
        if (i4 <= i5) {
            return this.f37026h.mo29350B(i3, i4);
        }
        return i3 >= i5 ? this.f37027i.mo29350B(i3 - i5, i4 - i5) : new RopeByteString(this.f37026h.m29349A(i3), this.f37027i.mo29350B(0, i4 - this.f37028j));
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: F */
    protected String mo29353F(Charset charset) {
        return new String(m29351C(), charset);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: M */
    void mo29355M(ByteOutput byteOutput) {
        this.f37026h.mo29355M(byteOutput);
        this.f37027i.mo29355M(byteOutput);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: N */
    void mo29356N(ByteOutput byteOutput) {
        this.f37027i.mo29356N(byteOutput);
        this.f37026h.mo29356N(byteOutput);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo29357b() {
        return ByteBuffer.wrap(m29351C()).asReadOnlyBuffer();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: d */
    public byte mo29358d(int i3) {
        ByteString.m29343e(i3, this.f37025g);
        return mo29362p(i3);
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
        if (this.f37025g != byteString.size()) {
            return false;
        }
        if (this.f37025g == 0) {
            return true;
        }
        int iM29368z = m29368z();
        int iM29368z2 = byteString.m29368z();
        if (iM29368z == 0 || iM29368z2 == 0 || iM29368z == iM29368z2) {
            return m29952R(byteString);
        }
        return false;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: n */
    protected void mo29360n(byte[] bArr, int i3, int i4, int i5) {
        int i6 = i3 + i5;
        int i7 = this.f37028j;
        if (i6 <= i7) {
            this.f37026h.mo29360n(bArr, i3, i4, i5);
        } else {
            if (i3 >= i7) {
                this.f37027i.mo29360n(bArr, i3 - i7, i4, i5);
                return;
            }
            int i8 = i7 - i3;
            this.f37026h.mo29360n(bArr, i3, i4, i8);
            this.f37027i.mo29360n(bArr, 0, i4 + i8, i5 - i8);
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: o */
    protected int mo29361o() {
        return this.f37029k;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: p */
    byte mo29362p(int i3) {
        int i4 = this.f37028j;
        return i3 < i4 ? this.f37026h.mo29362p(i3) : this.f37027i.mo29362p(i3 - i4);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: s */
    public boolean mo29363s() {
        int iMo29367y = this.f37026h.mo29367y(0, 0, this.f37028j);
        ByteString byteString = this.f37027i;
        return byteString.mo29367y(iMo29367y, 0, byteString.size()) == 0;
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public int size() {
        return this.f37025g;
    }

    @Override // androidx.content.preferences.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: u */
    public ByteString.ByteIterator iterator() {
        return new ByteString.AbstractByteIterator() { // from class: androidx.datastore.preferences.protobuf.RopeByteString.1

            /* JADX INFO: renamed from: b */
            final PieceIterator f37030b;

            /* JADX INFO: renamed from: c */
            ByteString.ByteIterator f37031c = m29953b();

            {
                this.f37030b = new PieceIterator(RopeByteString.this);
            }

            /* JADX INFO: renamed from: b */
            private ByteString.ByteIterator m29953b() {
                if (this.f37030b.hasNext()) {
                    return this.f37030b.next().iterator();
                }
                return null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f37031c != null;
            }

            @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                ByteString.ByteIterator byteIterator = this.f37031c;
                if (byteIterator == null) {
                    throw new NoSuchElementException();
                }
                byte bNextByte = byteIterator.nextByte();
                if (!this.f37031c.hasNext()) {
                    this.f37031c = m29953b();
                }
                return bNextByte;
            }
        };
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: w */
    public CodedInputStream mo29365w() {
        return CodedInputStream.m29380f(new RopeInputStream());
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: x */
    protected int mo29366x(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f37028j;
        if (i6 <= i7) {
            return this.f37026h.mo29366x(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f37027i.mo29366x(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f37027i.mo29366x(this.f37026h.mo29366x(i3, i4, i8), 0, i5 - i8);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    /* JADX INFO: renamed from: y */
    protected int mo29367y(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f37028j;
        if (i6 <= i7) {
            return this.f37026h.mo29367y(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f37027i.mo29367y(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f37027i.mo29367y(this.f37026h.mo29367y(i3, i4, i8), 0, i5 - i8);
    }
}
