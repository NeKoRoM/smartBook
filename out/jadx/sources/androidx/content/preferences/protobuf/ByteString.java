package androidx.content.preferences.protobuf;

import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: c */
    public static final ByteString f36625c = new LiteralByteString(Internal.f36898c);

    /* JADX INFO: renamed from: d */
    private static final ByteArrayCopier f36626d;

    /* JADX INFO: renamed from: f */
    private static final Comparator f36627f;

    /* JADX INFO: renamed from: b */
    private int f36628b = 0;

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class AbstractByteIterator implements ByteIterator {
        AbstractByteIterator() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class ArraysByteArrayCopier implements ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bArr, int i3, int i4) {
            return Arrays.copyOfRange(bArr, i3, i4 + i3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class BoundedByteString extends LiteralByteString {

        /* JADX INFO: renamed from: h */
        private final int f36632h;

        /* JADX INFO: renamed from: i */
        private final int f36633i;

        BoundedByteString(byte[] bArr, int i3, int i4) {
            super(bArr);
            ByteString.m29344f(i3, i3 + i4, bArr.length);
            this.f36632h = i3;
            this.f36633i = i4;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        /* JADX INFO: renamed from: P */
        protected int mo29371P() {
            return this.f36632h;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: d */
        public byte mo29358d(int i3) {
            ByteString.m29343e(i3, size());
            return this.f36636g[this.f36632h + i3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: n */
        protected void mo29360n(byte[] bArr, int i3, int i4, int i5) {
            System.arraycopy(this.f36636g, mo29371P() + i3, bArr, i4, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: p */
        byte mo29362p(int i3) {
            return this.f36636g[this.f36632h + i3];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.content.preferences.protobuf.ByteString
        public int size() {
            return this.f36633i;
        }
    }

    private interface ByteArrayCopier {
        byte[] copyFrom(byte[] bArr, int i3, int i4);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class CodedBuilder {

        /* JADX INFO: renamed from: a */
        private final CodedOutputStream f36634a;

        /* JADX INFO: renamed from: b */
        private final byte[] f36635b;

        private CodedBuilder(int i3) {
            byte[] bArr = new byte[i3];
            this.f36635b = bArr;
            this.f36634a = CodedOutputStream.m29527o0(bArr);
        }

        /* JADX INFO: renamed from: a */
        public ByteString m29372a() {
            this.f36634a.m29561k();
            return new LiteralByteString(this.f36635b);
        }

        /* JADX INFO: renamed from: b */
        public CodedOutputStream m29373b() {
            return this.f36634a;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static abstract class LeafByteString extends ByteString {
        LeafByteString() {
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: N */
        void mo29356N(ByteOutput byteOutput) {
            mo29355M(byteOutput);
        }

        /* JADX INFO: renamed from: O */
        abstract boolean mo29374O(ByteString byteString, int i3, int i4);

        @Override // androidx.content.preferences.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: o */
        protected final int mo29361o() {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class LiteralByteString extends LeafByteString {

        /* JADX INFO: renamed from: g */
        protected final byte[] f36636g;

        LiteralByteString(byte[] bArr) {
            bArr.getClass();
            this.f36636g = bArr;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: B */
        public final ByteString mo29350B(int i3, int i4) {
            int iM29344f = ByteString.m29344f(i3, i4, size());
            return iM29344f == 0 ? ByteString.f36625c : new BoundedByteString(this.f36636g, mo29371P() + i3, iM29344f);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: F */
        protected final String mo29353F(Charset charset) {
            return new String(this.f36636g, mo29371P(), size(), charset);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: M */
        final void mo29355M(ByteOutput byteOutput) {
            byteOutput.mo29252i(this.f36636g, mo29371P(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        /* JADX INFO: renamed from: O */
        final boolean mo29374O(ByteString byteString, int i3, int i4) {
            if (i4 > byteString.size()) {
                throw new IllegalArgumentException("Length too large: " + i4 + size());
            }
            int i5 = i3 + i4;
            if (i5 > byteString.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i3 + ", " + i4 + ", " + byteString.size());
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.mo29350B(i3, i5).equals(mo29350B(0, i4));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = this.f36636g;
            byte[] bArr2 = literalByteString.f36636g;
            int iMo29371P = mo29371P() + i4;
            int iMo29371P2 = mo29371P();
            int iMo29371P3 = literalByteString.mo29371P() + i3;
            while (iMo29371P2 < iMo29371P) {
                if (bArr[iMo29371P2] != bArr2[iMo29371P3]) {
                    return false;
                }
                iMo29371P2++;
                iMo29371P3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: P */
        protected int mo29371P() {
            return 0;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: b */
        public final ByteBuffer mo29357b() {
            return ByteBuffer.wrap(this.f36636g, mo29371P(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: d */
        public byte mo29358d(int i3) {
            return this.f36636g[i3];
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int iM29368z = m29368z();
            int iM29368z2 = literalByteString.m29368z();
            if (iM29368z == 0 || iM29368z2 == 0 || iM29368z == iM29368z2) {
                return mo29374O(literalByteString, 0, size());
            }
            return false;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: n */
        protected void mo29360n(byte[] bArr, int i3, int i4, int i5) {
            System.arraycopy(this.f36636g, i3, bArr, i4, i5);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: p */
        byte mo29362p(int i3) {
            return this.f36636g[i3];
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: s */
        public final boolean mo29363s() {
            int iMo29371P = mo29371P();
            return Utf8.m30214u(this.f36636g, iMo29371P, size() + iMo29371P);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        public int size() {
            return this.f36636g.length;
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: w */
        public final CodedInputStream mo29365w() {
            return CodedInputStream.m29385k(this.f36636g, mo29371P(), size(), true);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: x */
        protected final int mo29366x(int i3, int i4, int i5) {
            return Internal.m29755i(i3, this.f36636g, mo29371P() + i4, i5);
        }

        @Override // androidx.content.preferences.protobuf.ByteString
        /* JADX INFO: renamed from: y */
        protected final int mo29367y(int i3, int i4, int i5) {
            int iMo29371P = mo29371P() + i4;
            return Utf8.m30216w(i3, this.f36636g, iMo29371P, i5 + iMo29371P);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Output extends OutputStream {

        /* JADX INFO: renamed from: h */
        private static final byte[] f36637h = new byte[0];

        /* JADX INFO: renamed from: b */
        private final int f36638b;

        /* JADX INFO: renamed from: c */
        private final ArrayList f36639c;

        /* JADX INFO: renamed from: d */
        private int f36640d;

        /* JADX INFO: renamed from: f */
        private byte[] f36641f;

        /* JADX INFO: renamed from: g */
        private int f36642g;

        /* JADX INFO: renamed from: a */
        private void m29375a(int i3) {
            this.f36639c.add(new LiteralByteString(this.f36641f));
            int length = this.f36640d + this.f36641f.length;
            this.f36640d = length;
            this.f36641f = new byte[Math.max(this.f36638b, Math.max(i3, length >>> 1))];
            this.f36642g = 0;
        }

        /* JADX INFO: renamed from: b */
        public synchronized int m29376b() {
            return this.f36640d + this.f36642g;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m29376b()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i3) {
            try {
                if (this.f36642g == this.f36641f.length) {
                    m29375a(1);
                }
                byte[] bArr = this.f36641f;
                int i4 = this.f36642g;
                this.f36642g = i4 + 1;
                bArr[i4] = (byte) i3;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i3, int i4) {
            try {
                byte[] bArr2 = this.f36641f;
                int length = bArr2.length;
                int i5 = this.f36642g;
                if (i4 <= length - i5) {
                    System.arraycopy(bArr, i3, bArr2, i5, i4);
                    this.f36642g += i4;
                } else {
                    int length2 = bArr2.length - i5;
                    System.arraycopy(bArr, i3, bArr2, i5, length2);
                    int i6 = i4 - length2;
                    m29375a(i6);
                    System.arraycopy(bArr, i3 + length2, this.f36641f, 0, i6);
                    this.f36642g = i6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class SystemByteArrayCopier implements ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bArr, int i3, int i4) {
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            return bArr2;
        }
    }

    static {
        f36626d = Android.m29147c() ? new SystemByteArrayCopier() : new ArraysByteArrayCopier();
        f36627f = new Comparator<ByteString>() { // from class: androidx.datastore.preferences.protobuf.ByteString.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ByteString byteString, ByteString byteString2) {
                ByteIterator it = byteString.iterator();
                ByteIterator it2 = byteString2.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    int iCompare = Integer.compare(ByteString.m29338D(it.nextByte()), ByteString.m29338D(it2.nextByte()));
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return Integer.compare(byteString.size(), byteString2.size());
            }
        };
    }

    ByteString() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static int m29338D(byte b3) {
        return b3 & 255;
    }

    /* JADX INFO: renamed from: H */
    static ByteString m29339H(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new NioByteString(byteBuffer);
        }
        return m29341L(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: I */
    static ByteString m29340I(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    /* JADX INFO: renamed from: L */
    static ByteString m29341L(byte[] bArr, int i3, int i4) {
        return new BoundedByteString(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: e */
    static void m29343e(int i3, int i4) {
        if (((i4 - (i3 + 1)) | i3) < 0) {
            if (i3 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i3);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i3 + ", " + i4);
        }
    }

    /* JADX INFO: renamed from: f */
    static int m29344f(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i3 + " < 0");
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i3 + ", " + i4);
        }
        throw new IndexOutOfBoundsException("End index: " + i4 + " >= " + i5);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString m29345g(byte[] bArr) {
        return m29346j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static ByteString m29346j(byte[] bArr, int i3, int i4) {
        m29344f(i3, i3 + i4, bArr.length);
        return new LiteralByteString(f36626d.copyFrom(bArr, i3, i4));
    }

    /* JADX INFO: renamed from: k */
    public static ByteString m29347k(String str) {
        return new LiteralByteString(str.getBytes(Internal.f36896a));
    }

    /* JADX INFO: renamed from: v */
    static CodedBuilder m29348v(int i3) {
        return new CodedBuilder(i3);
    }

    /* JADX INFO: renamed from: A */
    public final ByteString m29349A(int i3) {
        return mo29350B(i3, size());
    }

    /* JADX INFO: renamed from: B */
    public abstract ByteString mo29350B(int i3, int i4);

    /* JADX INFO: renamed from: C */
    public final byte[] m29351C() {
        int size = size();
        if (size == 0) {
            return Internal.f36898c;
        }
        byte[] bArr = new byte[size];
        mo29360n(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: E */
    public final String m29352E(Charset charset) {
        return size() == 0 ? "" : mo29353F(charset);
    }

    /* JADX INFO: renamed from: F */
    protected abstract String mo29353F(Charset charset);

    /* JADX INFO: renamed from: G */
    public final String m29354G() {
        return m29352E(Internal.f36896a);
    }

    /* JADX INFO: renamed from: M */
    abstract void mo29355M(ByteOutput byteOutput);

    /* JADX INFO: renamed from: N */
    abstract void mo29356N(ByteOutput byteOutput);

    /* JADX INFO: renamed from: b */
    public abstract ByteBuffer mo29357b();

    /* JADX INFO: renamed from: d */
    public abstract byte mo29358d(int i3);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo29366x = this.f36628b;
        if (iMo29366x == 0) {
            int size = size();
            iMo29366x = mo29366x(size, 0, size);
            if (iMo29366x == 0) {
                iMo29366x = 1;
            }
            this.f36628b = iMo29366x;
        }
        return iMo29366x;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m29359m(byte[] bArr, int i3, int i4, int i5) {
        m29344f(i3, i3 + i5, size());
        m29344f(i4, i4 + i5, bArr.length);
        if (i5 > 0) {
            mo29360n(bArr, i3, i4, i5);
        }
    }

    /* JADX INFO: renamed from: n */
    protected abstract void mo29360n(byte[] bArr, int i3, int i4, int i5);

    /* JADX INFO: renamed from: o */
    protected abstract int mo29361o();

    /* JADX INFO: renamed from: p */
    abstract byte mo29362p(int i3);

    /* JADX INFO: renamed from: s */
    public abstract boolean mo29363s();

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ByteIterator iterator() {
        return new AbstractByteIterator() { // from class: androidx.datastore.preferences.protobuf.ByteString.1

            /* JADX INFO: renamed from: b */
            private int f36629b = 0;

            /* JADX INFO: renamed from: c */
            private final int f36630c;

            {
                this.f36630c = ByteString.this.size();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f36629b < this.f36630c;
            }

            @Override // androidx.datastore.preferences.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                int i3 = this.f36629b;
                if (i3 >= this.f36630c) {
                    throw new NoSuchElementException();
                }
                this.f36629b = i3 + 1;
                return ByteString.this.mo29362p(i3);
            }
        };
    }

    /* JADX INFO: renamed from: w */
    public abstract CodedInputStream mo29365w();

    /* JADX INFO: renamed from: x */
    protected abstract int mo29366x(int i3, int i4, int i5);

    /* JADX INFO: renamed from: y */
    protected abstract int mo29367y(int i3, int i4, int i5);

    /* JADX INFO: renamed from: z */
    protected final int m29368z() {
        return this.f36628b;
    }
}
