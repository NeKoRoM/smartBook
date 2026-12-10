package kotlin.reflect.jvm.internal.impl.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ByteString implements Iterable<Byte> {

    /* JADX INFO: renamed from: b */
    public static final ByteString f178886b = new LiteralByteString(new byte[0]);

    /* JADX INFO: loaded from: classes9.dex */
    public interface ByteIterator extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Output extends OutputStream {

        /* JADX INFO: renamed from: h */
        private static final byte[] f178887h = new byte[0];

        /* JADX INFO: renamed from: b */
        private final int f178888b;

        /* JADX INFO: renamed from: c */
        private final ArrayList f178889c;

        /* JADX INFO: renamed from: d */
        private int f178890d;

        /* JADX INFO: renamed from: f */
        private byte[] f178891f;

        /* JADX INFO: renamed from: g */
        private int f178892g;

        Output(int i3) {
            if (i3 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f178888b = i3;
            this.f178889c = new ArrayList();
            this.f178891f = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        private byte[] m155754a(byte[] bArr, int i3) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i3));
            return bArr2;
        }

        /* JADX INFO: renamed from: b */
        private void m155755b(int i3) {
            this.f178889c.add(new LiteralByteString(this.f178891f));
            int length = this.f178890d + this.f178891f.length;
            this.f178890d = length;
            this.f178891f = new byte[Math.max(this.f178888b, Math.max(i3, length >>> 1))];
            this.f178892g = 0;
        }

        /* JADX INFO: renamed from: c */
        private void m155756c() {
            int i3 = this.f178892g;
            byte[] bArr = this.f178891f;
            if (i3 >= bArr.length) {
                this.f178889c.add(new LiteralByteString(this.f178891f));
                this.f178891f = f178887h;
            } else if (i3 > 0) {
                this.f178889c.add(new LiteralByteString(m155754a(bArr, i3)));
            }
            this.f178890d += this.f178892g;
            this.f178892g = 0;
        }

        /* JADX INFO: renamed from: d */
        public synchronized int m155757d() {
            return this.f178890d + this.f178892g;
        }

        /* JADX INFO: renamed from: e */
        public synchronized ByteString m155758e() {
            m155756c();
            return ByteString.m155735d(this.f178889c);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m155757d()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i3) {
            try {
                if (this.f178892g == this.f178891f.length) {
                    m155755b(1);
                }
                byte[] bArr = this.f178891f;
                int i4 = this.f178892g;
                this.f178892g = i4 + 1;
                bArr[i4] = (byte) i3;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i3, int i4) {
            try {
                byte[] bArr2 = this.f178891f;
                int length = bArr2.length;
                int i5 = this.f178892g;
                if (i4 <= length - i5) {
                    System.arraycopy(bArr, i3, bArr2, i5, i4);
                    this.f178892g += i4;
                } else {
                    int length2 = bArr2.length - i5;
                    System.arraycopy(bArr, i3, bArr2, i5, length2);
                    int i6 = i4 - length2;
                    m155755b(i6);
                    System.arraycopy(bArr, i3 + length2, this.f178891f, 0, i6);
                    this.f178892g = i6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    ByteString() {
    }

    /* JADX INFO: renamed from: a */
    private static ByteString m155734a(Iterator it, int i3) {
        if (i3 == 1) {
            return (ByteString) it.next();
        }
        int i4 = i3 >>> 1;
        return m155734a(it, i4).m155741b(m155734a(it, i3 - i4));
    }

    /* JADX INFO: renamed from: d */
    public static ByteString m155735d(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((ByteString) it.next());
            }
        }
        return arrayList.isEmpty() ? f178886b : m155734a(arrayList.iterator(), arrayList.size());
    }

    /* JADX INFO: renamed from: e */
    public static ByteString m155736e(byte[] bArr) {
        return m155737f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static ByteString m155737f(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        return new LiteralByteString(bArr2);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString m155738g(String str) {
        try {
            return new LiteralByteString(str.getBytes(C16907C.UTF8_NAME));
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("UTF-8 not supported?", e3);
        }
    }

    /* JADX INFO: renamed from: p */
    public static Output m155739p() {
        return new Output(128);
    }

    /* JADX INFO: renamed from: A */
    abstract void mo155740A(OutputStream outputStream, int i3, int i4);

    /* JADX INFO: renamed from: b */
    public ByteString m155741b(ByteString byteString) {
        int size = size();
        int size2 = byteString.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return RopeByteString.m155978E(this, byteString);
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append("+");
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: h */
    public void m155742h(byte[] bArr, int i3, int i4, int i5) {
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i4 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i4);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i5 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i5);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i6 = i3 + i5;
        if (i6 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i6);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i7 = i4 + i5;
        if (i7 <= bArr.length) {
            if (i5 > 0) {
                mo155731j(bArr, i3, i4, i5);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i7);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    protected abstract void mo155731j(byte[] bArr, int i3, int i4, int i5);

    /* JADX INFO: renamed from: k */
    protected abstract int mo155743k();

    /* JADX INFO: renamed from: l */
    protected abstract boolean mo155744l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo155745m();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public abstract ByteIterator iterator();

    /* JADX INFO: renamed from: o */
    public abstract CodedInputStream mo155746o();

    /* JADX INFO: renamed from: s */
    protected abstract int mo155747s(int i3, int i4, int i5);

    public abstract int size();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: u */
    protected abstract int mo155748u(int i3, int i4, int i5);

    /* JADX INFO: renamed from: v */
    protected abstract int mo155749v();

    /* JADX INFO: renamed from: w */
    public byte[] m155750w() {
        int size = size();
        if (size == 0) {
            return Internal.f178942a;
        }
        byte[] bArr = new byte[size];
        mo155731j(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public abstract String mo155751x(String str);

    /* JADX INFO: renamed from: y */
    public String m155752y() {
        try {
            return mo155751x(C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("UTF-8 not supported?", e3);
        }
    }

    /* JADX INFO: renamed from: z */
    void m155753z(OutputStream outputStream, int i3, int i4) {
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i4 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i4);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i5 = i3 + i4;
        if (i5 <= size()) {
            if (i4 > 0) {
                mo155740A(outputStream, i3, i4);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i5);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }
}
