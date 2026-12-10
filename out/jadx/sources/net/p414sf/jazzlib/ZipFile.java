package net.p414sf.jazzlib;

import java.io.BufferedInputStream;
import java.io.DataInput;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
public class ZipFile implements ZipConstants {

    /* JADX INFO: renamed from: b */
    private final String f183926b;

    /* JADX INFO: renamed from: c */
    private final RandomAccessFile f183927c;

    /* JADX INFO: renamed from: d */
    private Map f183928d;

    /* JADX INFO: renamed from: f */
    private boolean f183929f = false;

    /* JADX INFO: renamed from: g */
    private final byte[] f183930g = new byte[30];

    /* JADX INFO: loaded from: classes14.dex */
    private static class PartialInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        private final RandomAccessFile f183931b;

        /* JADX INFO: renamed from: c */
        long f183932c;

        /* JADX INFO: renamed from: d */
        long f183933d;

        public PartialInputStream(RandomAccessFile randomAccessFile, long j3, long j4) {
            this.f183931b = randomAccessFile;
            this.f183932c = j3;
            this.f183933d = j3 + j4;
        }

        @Override // java.io.InputStream
        public int available() {
            long j3 = this.f183933d - this.f183932c;
            if (j3 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j3;
        }

        @Override // java.io.InputStream
        public int read() {
            int i3;
            if (this.f183932c == this.f183933d) {
                return -1;
            }
            synchronized (this.f183931b) {
                RandomAccessFile randomAccessFile = this.f183931b;
                long j3 = this.f183932c;
                this.f183932c = 1 + j3;
                randomAccessFile.seek(j3);
                i3 = this.f183931b.read();
            }
            return i3;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) {
            int i5;
            long j3 = i4;
            long j4 = this.f183933d;
            long j5 = this.f183932c;
            if (j3 > j4 - j5 && (i4 = (int) (j4 - j5)) == 0) {
                return -1;
            }
            synchronized (this.f183931b) {
                try {
                    this.f183931b.seek(this.f183932c);
                    i5 = this.f183931b.read(bArr, i3, i4);
                    if (i5 > 0) {
                        this.f183932c += (long) i4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i5;
        }

        @Override // java.io.InputStream
        public long skip(long j3) {
            if (j3 < 0) {
                throw new IllegalArgumentException();
            }
            long j4 = this.f183933d;
            long j5 = this.f183932c;
            if (j3 > j4 - j5) {
                j3 = j4 - j5;
            }
            this.f183932c = j5 + j3;
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class ZipEntryEnumeration implements Enumeration {

        /* JADX INFO: renamed from: a */
        private final Iterator f183934a;

        public ZipEntryEnumeration(Iterator it) {
            this.f183934a = it;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f183934a.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return ((ZipEntry) this.f183934a.next()).clone();
        }
    }

    public ZipFile(File file) {
        this.f183927c = new RandomAccessFile(file, "r");
        this.f183926b = file.getPath();
    }

    /* JADX INFO: renamed from: a */
    private long m161707a(ZipEntry zipEntry) {
        long length;
        synchronized (this.f183927c) {
            try {
                this.f183927c.seek(zipEntry.f183925m);
                this.f183927c.readFully(this.f183930g);
                if (m161711i(this.f183930g, 0) != 67324752) {
                    throw new ZipException("Wrong Local header signature: " + this.f183926b);
                }
                if (zipEntry.m161695h() != m161713k(this.f183930g, 8)) {
                    throw new ZipException("Compression method mismatch: " + this.f183926b);
                }
                if (zipEntry.m161696i().length() != m161713k(this.f183930g, 26)) {
                    throw new ZipException("file name length mismatch: " + this.f183926b);
                }
                length = zipEntry.f183925m + 30 + zipEntry.m161696i().length() + m161713k(this.f183930g, 28);
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: d */
    private Map m161708d() {
        Map map;
        synchronized (this.f183927c) {
            try {
                if (this.f183929f) {
                    throw new IllegalStateException("ZipFile has closed: " + this.f183926b);
                }
                if (this.f183928d == null) {
                    m161709g();
                }
                map = this.f183928d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: g */
    private void m161709g() throws IOException {
        long length = this.f183927c.length() - 22;
        byte[] bArr = new byte[46];
        while (length >= 0) {
            long j3 = length - 1;
            this.f183927c.seek(length);
            if (m161710h(this.f183927c, bArr) == 101010256) {
                if (this.f183927c.skipBytes(6) != 6) {
                    throw new EOFException(this.f183926b);
                }
                int iM161712j = m161712j(this.f183927c, bArr);
                if (this.f183927c.skipBytes(4) != 4) {
                    throw new EOFException(this.f183926b);
                }
                int iM161710h = m161710h(this.f183927c, bArr);
                this.f183928d = new HashMap((iM161712j / 2) + iM161712j);
                this.f183927c.seek(iM161710h);
                int i3 = 16;
                byte[] bArr2 = new byte[16];
                int i4 = 0;
                int i5 = 0;
                while (i5 < iM161712j) {
                    this.f183927c.readFully(bArr);
                    if (m161711i(bArr, i4) != 33639248) {
                        throw new ZipException("Wrong Central Directory signature: " + this.f183926b);
                    }
                    int iM161713k = m161713k(bArr, 10);
                    int iM161711i = m161711i(bArr, 12);
                    int iM161711i2 = m161711i(bArr, i3);
                    int iM161711i3 = m161711i(bArr, 20);
                    int iM161711i4 = m161711i(bArr, 24);
                    int iM161713k2 = m161713k(bArr, 28);
                    int iM161713k3 = m161713k(bArr, 30);
                    int iM161713k4 = m161713k(bArr, 32);
                    int iM161711i5 = m161711i(bArr, 42);
                    int iMax = Math.max(iM161713k2, iM161713k4);
                    if (bArr2.length < iMax) {
                        bArr2 = new byte[iMax];
                    }
                    this.f183927c.readFully(bArr2, 0, iM161713k2);
                    String str = new String(bArr2, 0, 0, iM161713k2);
                    ZipEntry zipEntry = new ZipEntry(str);
                    zipEntry.m161704s(iM161713k);
                    int i6 = i5;
                    zipEntry.m161701p(((long) iM161711i2) & 4294967295L);
                    zipEntry.m161705t(((long) iM161711i4) & 4294967295L);
                    zipEntry.m161700o(((long) iM161711i3) & 4294967295L);
                    zipEntry.m161702q(iM161711i);
                    if (iM161713k3 > 0) {
                        byte[] bArr3 = new byte[iM161713k3];
                        this.f183927c.readFully(bArr3);
                        zipEntry.m161703r(bArr3);
                    }
                    if (iM161713k4 > 0) {
                        this.f183927c.readFully(bArr2, 0, iM161713k4);
                        zipEntry.m161699n(new String(bArr2, 0, iM161713k4));
                    }
                    zipEntry.f183925m = iM161711i5;
                    this.f183928d.put(str, zipEntry);
                    i5 = i6 + 1;
                    i3 = 16;
                    i4 = 0;
                }
                return;
            }
            length = j3;
        }
        throw new ZipException("Unable to unzip file: central directory not found, probably not a zip file\n" + this.f183926b);
    }

    /* JADX INFO: renamed from: h */
    private final int m161710h(DataInput dataInput, byte[] bArr) throws IOException {
        dataInput.readFully(bArr, 0, 4);
        return (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16);
    }

    /* JADX INFO: renamed from: i */
    private final int m161711i(byte[] bArr, int i3) {
        return ((((bArr[i3 + 3] & 255) << 8) | (bArr[i3 + 2] & 255)) << 16) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: j */
    private final int m161712j(DataInput dataInput, byte[] bArr) throws IOException {
        dataInput.readFully(bArr, 0, 2);
        return (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    /* JADX INFO: renamed from: k */
    private final int m161713k(byte[] bArr, int i3) {
        return ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
    }

    /* JADX INFO: renamed from: b */
    public void m161714b() {
        synchronized (this.f183927c) {
            this.f183929f = true;
            this.f183928d = null;
            this.f183927c.close();
        }
    }

    /* JADX INFO: renamed from: c */
    public Enumeration m161715c() {
        return new ZipEntryEnumeration(m161708d().values().iterator());
    }

    /* JADX INFO: renamed from: e */
    public InputStream m161716e(ZipEntry zipEntry) throws ZipException {
        Map mapM161708d = m161708d();
        String strM161696i = zipEntry.m161696i();
        ZipEntry zipEntry2 = (ZipEntry) mapM161708d.get(strM161696i);
        if (zipEntry2 == null) {
            throw new NoSuchElementException(strM161696i);
        }
        long jM161707a = m161707a(zipEntry2);
        int iM161695h = zipEntry2.m161695h();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new PartialInputStream(this.f183927c, jM161707a, zipEntry2.m161691c()));
        if (iM161695h == 0) {
            return bufferedInputStream;
        }
        if (iM161695h == 8) {
            return new InflaterInputStream(bufferedInputStream, new Inflater(true));
        }
        throw new ZipException("Unknown compression method " + iM161695h);
    }

    /* JADX INFO: renamed from: f */
    public String m161717f() {
        return this.f183926b;
    }

    protected void finalize() {
        if (this.f183929f || this.f183927c == null) {
            return;
        }
        m161714b();
    }
}
