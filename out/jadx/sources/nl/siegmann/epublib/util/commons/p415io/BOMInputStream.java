package nl.siegmann.epublib.util.commons.p415io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class BOMInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: b */
    private final boolean f184297b;

    /* JADX INFO: renamed from: c */
    private final List f184298c;

    /* JADX INFO: renamed from: d */
    private ByteOrderMark f184299d;

    /* JADX INFO: renamed from: f */
    private int[] f184300f;

    /* JADX INFO: renamed from: g */
    private int f184301g;

    /* JADX INFO: renamed from: h */
    private int f184302h;

    /* JADX INFO: renamed from: i */
    private int f184303i;

    /* JADX INFO: renamed from: j */
    private boolean f184304j;

    public BOMInputStream(InputStream inputStream, boolean z2, ByteOrderMark... byteOrderMarkArr) {
        super(inputStream);
        if (byteOrderMarkArr == null || byteOrderMarkArr.length == 0) {
            throw new IllegalArgumentException("No BOMs specified");
        }
        this.f184297b = z2;
        this.f184298c = Arrays.asList(byteOrderMarkArr);
    }

    /* JADX INFO: renamed from: d */
    private ByteOrderMark m161910d() {
        for (ByteOrderMark byteOrderMark : this.f184298c) {
            if (m161911h(byteOrderMark)) {
                return byteOrderMark;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private boolean m161911h(ByteOrderMark byteOrderMark) {
        if (byteOrderMark.m161917c() != this.f184301g) {
            return false;
        }
        for (int i3 = 0; i3 < byteOrderMark.m161917c(); i3++) {
            if (byteOrderMark.m161915a(i3) != this.f184300f[i3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private int m161912i() {
        m161913e();
        int i3 = this.f184302h;
        if (i3 >= this.f184301g) {
            return -1;
        }
        int[] iArr = this.f184300f;
        this.f184302h = i3 + 1;
        return iArr[i3];
    }

    /* JADX INFO: renamed from: e */
    public ByteOrderMark m161913e() {
        if (this.f184300f == null) {
            Iterator it = this.f184298c.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, ((ByteOrderMark) it.next()).m161917c());
            }
            this.f184300f = new int[iMax];
            int i3 = 0;
            while (true) {
                int[] iArr = this.f184300f;
                if (i3 >= iArr.length) {
                    break;
                }
                iArr[i3] = ((FilterInputStream) this).in.read();
                this.f184301g++;
                if (this.f184300f[i3] < 0) {
                    break;
                }
                ByteOrderMark byteOrderMarkM161910d = m161910d();
                this.f184299d = byteOrderMarkM161910d;
                if (byteOrderMarkM161910d != null) {
                    if (!this.f184297b) {
                        this.f184301g = 0;
                        break;
                    }
                    break;
                }
                i3++;
            }
        }
        return this.f184299d;
    }

    /* JADX INFO: renamed from: g */
    public String m161914g() {
        m161913e();
        ByteOrderMark byteOrderMark = this.f184299d;
        if (byteOrderMark == null) {
            return null;
        }
        return byteOrderMark.m161916b();
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        this.f184303i = this.f184302h;
        this.f184304j = this.f184300f == null;
        ((FilterInputStream) this).in.mark(i3);
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int iM161912i = m161912i();
        return iM161912i >= 0 ? iM161912i : ((FilterInputStream) this).in.read();
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int iM161912i = 0;
        int i5 = 0;
        while (i4 > 0 && iM161912i >= 0) {
            iM161912i = m161912i();
            if (iM161912i >= 0) {
                bArr[i3] = (byte) (iM161912i & 255);
                i4--;
                i5++;
                i3++;
            }
        }
        int i6 = ((FilterInputStream) this).in.read(bArr, i3, i4);
        if (i6 >= 0) {
            return i5 + i6;
        }
        if (i5 > 0) {
            return i5;
        }
        return -1;
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            this.f184302h = this.f184303i;
            if (this.f184304j) {
                this.f184300f = null;
            }
            ((FilterInputStream) this).in.reset();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // nl.siegmann.epublib.util.commons.p415io.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        while (j3 > 0 && m161912i() >= 0) {
            j3--;
        }
        return ((FilterInputStream) this).in.skip(j3);
    }
}
