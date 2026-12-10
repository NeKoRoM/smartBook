package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: h */
    static final int[] f93936h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: b */
    private final int f93937b;

    /* JADX INFO: renamed from: c */
    private final ByteString f93938c;

    /* JADX INFO: renamed from: d */
    private final ByteString f93939d;

    /* JADX INFO: renamed from: f */
    private final int f93940f;

    /* JADX INFO: renamed from: g */
    private final int f93941g;

    /* JADX INFO: loaded from: classes.dex */
    private static class Balancer {

        /* JADX INFO: renamed from: a */
        private final ArrayDeque f93945a;

        private Balancer() {
            this.f93945a = new ArrayDeque();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public ByteString m88573b(ByteString byteString, ByteString byteString2) {
            m88574c(byteString);
            m88574c(byteString2);
            ByteString ropeByteString = (ByteString) this.f93945a.pop();
            while (!this.f93945a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f93945a.pop(), ropeByteString);
            }
            return ropeByteString;
        }

        /* JADX INFO: renamed from: c */
        private void m88574c(ByteString byteString) {
            if (byteString.isBalanced()) {
                m88576e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                m88574c(ropeByteString.f93938c);
                m88574c(ropeByteString.f93939d);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        /* JADX INFO: renamed from: d */
        private int m88575d(int i3) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.f93936h, i3);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* JADX INFO: renamed from: e */
        private void m88576e(ByteString byteString) {
            int iM88575d = m88575d(byteString.size());
            int iM88570g = RopeByteString.m88570g(iM88575d + 1);
            if (this.f93945a.isEmpty() || ((ByteString) this.f93945a.peek()).size() >= iM88570g) {
                this.f93945a.push(byteString);
                return;
            }
            int iM88570g2 = RopeByteString.m88570g(iM88575d);
            ByteString ropeByteString = (ByteString) this.f93945a.pop();
            while (true) {
                if (this.f93945a.isEmpty() || ((ByteString) this.f93945a.peek()).size() >= iM88570g2) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f93945a.pop(), ropeByteString);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString);
            while (!this.f93945a.isEmpty()) {
                if (((ByteString) this.f93945a.peek()).size() >= RopeByteString.m88570g(m88575d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f93945a.pop(), ropeByteString2);
                }
            }
            this.f93945a.push(ropeByteString2);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class PieceIterator implements Iterator<ByteString.LeafByteString> {

        /* JADX INFO: renamed from: b */
        private final ArrayDeque f93946b;

        /* JADX INFO: renamed from: c */
        private ByteString.LeafByteString f93947c;

        private PieceIterator(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f93946b = null;
                this.f93947c = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
            this.f93946b = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f93947c = m88577a(ropeByteString.f93938c);
        }

        /* JADX INFO: renamed from: a */
        private ByteString.LeafByteString m88577a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f93946b.push(ropeByteString);
                byteString = ropeByteString.f93938c;
            }
            return (ByteString.LeafByteString) byteString;
        }

        /* JADX INFO: renamed from: b */
        private ByteString.LeafByteString m88578b() {
            ByteString.LeafByteString leafByteStringM88577a;
            do {
                ArrayDeque arrayDeque = this.f93946b;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringM88577a = m88577a(((RopeByteString) this.f93946b.pop()).f93939d);
            } while (leafByteStringM88577a.isEmpty());
            return leafByteStringM88577a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f93947c;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f93947c = m88578b();
            return leafByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f93947c != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class RopeInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        private PieceIterator f93948b;

        /* JADX INFO: renamed from: c */
        private ByteString.LeafByteString f93949c;

        /* JADX INFO: renamed from: d */
        private int f93950d;

        /* JADX INFO: renamed from: f */
        private int f93951f;

        /* JADX INFO: renamed from: g */
        private int f93952g;

        /* JADX INFO: renamed from: h */
        private int f93953h;

        public RopeInputStream() {
            m88582c();
        }

        /* JADX INFO: renamed from: a */
        private void m88580a() {
            if (this.f93949c != null) {
                int i3 = this.f93951f;
                int i4 = this.f93950d;
                if (i3 == i4) {
                    this.f93952g += i4;
                    this.f93951f = 0;
                    if (!this.f93948b.hasNext()) {
                        this.f93949c = null;
                        this.f93950d = 0;
                    } else {
                        ByteString.LeafByteString next = this.f93948b.next();
                        this.f93949c = next;
                        this.f93950d = next.size();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private int m88581b() {
            return RopeByteString.this.size() - (this.f93952g + this.f93951f);
        }

        /* JADX INFO: renamed from: c */
        private void m88582c() {
            PieceIterator pieceIterator = new PieceIterator(RopeByteString.this);
            this.f93948b = pieceIterator;
            ByteString.LeafByteString next = pieceIterator.next();
            this.f93949c = next;
            this.f93950d = next.size();
            this.f93951f = 0;
            this.f93952g = 0;
        }

        /* JADX INFO: renamed from: d */
        private int m88583d(byte[] bArr, int i3, int i4) {
            int i5 = i4;
            while (i5 > 0) {
                m88580a();
                if (this.f93949c == null) {
                    break;
                }
                int iMin = Math.min(this.f93950d - this.f93951f, i5);
                if (bArr != null) {
                    this.f93949c.copyTo(bArr, this.f93951f, i3, iMin);
                    i3 += iMin;
                }
                this.f93951f += iMin;
                i5 -= iMin;
            }
            return i4 - i5;
        }

        @Override // java.io.InputStream
        public int available() {
            return m88581b();
        }

        @Override // java.io.InputStream
        public void mark(int i3) {
            this.f93953h = this.f93952g + this.f93951f;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            m88580a();
            ByteString.LeafByteString leafByteString = this.f93949c;
            if (leafByteString == null) {
                return -1;
            }
            int i3 = this.f93951f;
            this.f93951f = i3 + 1;
            return leafByteString.byteAt(i3) & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) {
            bArr.getClass();
            if (i3 < 0 || i4 < 0 || i4 > bArr.length - i3) {
                throw new IndexOutOfBoundsException();
            }
            int iM88583d = m88583d(bArr, i3, i4);
            if (iM88583d != 0) {
                return iM88583d;
            }
            if (i4 > 0 || m88581b() == 0) {
                return -1;
            }
            return iM88583d;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m88582c();
            m88583d(null, 0, this.f93953h);
        }

        @Override // java.io.InputStream
        public long skip(long j3) {
            if (j3 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j3 > 2147483647L) {
                j3 = 2147483647L;
            }
            return m88583d(null, 0, (int) j3);
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.f93938c = byteString;
        this.f93939d = byteString2;
        int size = byteString.size();
        this.f93940f = size;
        this.f93937b = size + byteString2.size();
        this.f93941g = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    /* JADX INFO: renamed from: d */
    static ByteString m88567d(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return m88568e(byteString, byteString2);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (ropeByteString.f93939d.size() + byteString2.size() < 128) {
                return new RopeByteString(ropeByteString.f93938c, m88568e(ropeByteString.f93939d, byteString2));
            }
            if (ropeByteString.f93938c.getTreeDepth() > ropeByteString.f93939d.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new RopeByteString(ropeByteString.f93938c, new RopeByteString(ropeByteString.f93939d, byteString2));
            }
        }
        return size >= m88570g(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new RopeByteString(byteString, byteString2) : new Balancer().m88573b(byteString, byteString2);
    }

    /* JADX INFO: renamed from: e */
    private static ByteString m88568e(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    /* JADX INFO: renamed from: f */
    private boolean m88569f(ByteString byteString) {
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
            if (!(i3 == 0 ? next.mo88223a(next2, i4, iMin) : next2.mo88223a(next, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            int i6 = this.f93937b;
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

    /* JADX INFO: renamed from: g */
    static int m88570g(int i3) {
        int[] iArr = f93936h;
        if (i3 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i3];
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        PieceIterator pieceIterator = new PieceIterator(this);
        while (pieceIterator.hasNext()) {
            arrayList.add(pieceIterator.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i3) {
        ByteString.checkIndex(i3, this.f93937b);
        return internalByteAt(i3);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.f93938c.copyTo(byteBuffer);
        this.f93939d.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] bArr, int i3, int i4, int i5) {
        int i6 = i3 + i5;
        int i7 = this.f93940f;
        if (i6 <= i7) {
            this.f93938c.copyToInternal(bArr, i3, i4, i5);
        } else {
            if (i3 >= i7) {
                this.f93939d.copyToInternal(bArr, i3 - i7, i4, i5);
                return;
            }
            int i8 = i7 - i3;
            this.f93938c.copyToInternal(bArr, i3, i4, i8);
            this.f93939d.copyToInternal(bArr, 0, i4 + i8, i5 - i8);
        }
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
        if (this.f93937b != byteString.size()) {
            return false;
        }
        if (this.f93937b == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return m88569f(byteString);
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    protected int getTreeDepth() {
        return this.f93941g;
    }

    @Override // com.google.protobuf.ByteString
    byte internalByteAt(int i3) {
        int i4 = this.f93940f;
        return i3 < i4 ? this.f93938c.internalByteAt(i3) : this.f93939d.internalByteAt(i3 - i4);
    }

    @Override // com.google.protobuf.ByteString
    protected boolean isBalanced() {
        return this.f93937b >= m88570g(this.f93941g);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.f93938c.partialIsValidUtf8(0, 0, this.f93940f);
        ByteString byteString = this.f93939d;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new ByteString.AbstractByteIterator() { // from class: com.google.protobuf.RopeByteString.1

            /* JADX INFO: renamed from: b */
            final PieceIterator f93942b;

            /* JADX INFO: renamed from: c */
            ByteString.ByteIterator f93943c = m88571b();

            {
                this.f93942b = new PieceIterator(RopeByteString.this);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$ByteIterator] */
            /* JADX INFO: renamed from: b */
            private ByteString.ByteIterator m88571b() {
                if (this.f93942b.hasNext()) {
                    return this.f93942b.next().iterator2();
                }
                return null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f93943c != null;
            }

            @Override // com.google.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                ByteString.ByteIterator byteIterator = this.f93943c;
                if (byteIterator == null) {
                    throw new NoSuchElementException();
                }
                byte bNextByte = byteIterator.nextByte();
                if (!this.f93943c.hasNext()) {
                    this.f93943c = m88571b();
                }
                return bNextByte;
            }
        };
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new RopeInputStream();
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f93940f;
        if (i6 <= i7) {
            return this.f93938c.partialHash(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f93939d.partialHash(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f93939d.partialHash(this.f93938c.partialHash(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        int i7 = this.f93940f;
        if (i6 <= i7) {
            return this.f93938c.partialIsValidUtf8(i3, i4, i5);
        }
        if (i4 >= i7) {
            return this.f93939d.partialIsValidUtf8(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return this.f93939d.partialIsValidUtf8(this.f93938c.partialIsValidUtf8(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.f93937b;
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i3, int i4) {
        int iCheckRange = ByteString.checkRange(i3, i4, this.f93937b);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.f93937b) {
            return this;
        }
        int i5 = this.f93940f;
        if (i4 <= i5) {
            return this.f93938c.substring(i3, i4);
        }
        return i3 >= i5 ? this.f93939d.substring(i3 - i5, i4 - i5) : new RopeByteString(this.f93938c.substring(i3), this.f93939d.substring(0, i4 - this.f93940f));
    }

    @Override // com.google.protobuf.ByteString
    protected String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(ByteOutput byteOutput) throws IOException {
        this.f93938c.writeTo(byteOutput);
        this.f93939d.writeTo(byteOutput);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f93938c.writeTo(outputStream);
        this.f93939d.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(OutputStream outputStream, int i3, int i4) throws IOException {
        int i5 = i3 + i4;
        int i6 = this.f93940f;
        if (i5 <= i6) {
            this.f93938c.writeToInternal(outputStream, i3, i4);
        } else {
            if (i3 >= i6) {
                this.f93939d.writeToInternal(outputStream, i3 - i6, i4);
                return;
            }
            int i7 = i6 - i3;
            this.f93938c.writeToInternal(outputStream, i3, i7);
            this.f93939d.writeToInternal(outputStream, 0, i4 - i7);
        }
    }

    @Override // com.google.protobuf.ByteString
    void writeToReverse(ByteOutput byteOutput) throws IOException {
        this.f93939d.writeToReverse(byteOutput);
        this.f93938c.writeToReverse(byteOutput);
    }
}
