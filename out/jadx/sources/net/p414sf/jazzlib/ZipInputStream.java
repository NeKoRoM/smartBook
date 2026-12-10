package net.p414sf.jazzlib;

import com.kursx.smartbook.p211db.model.Word;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes14.dex */
public class ZipInputStream extends InflaterInputStream implements ZipConstants {

    /* JADX INFO: renamed from: g */
    private CRC32 f183935g;

    /* JADX INFO: renamed from: h */
    private ZipEntry f183936h;

    /* JADX INFO: renamed from: i */
    private int f183937i;

    /* JADX INFO: renamed from: j */
    private int f183938j;

    /* JADX INFO: renamed from: k */
    private int f183939k;

    /* JADX INFO: renamed from: l */
    private int f183940l;

    /* JADX INFO: renamed from: m */
    private int f183941m;

    /* JADX INFO: renamed from: n */
    private boolean f183942n;

    /* JADX INFO: renamed from: b */
    private void m161718b() throws IOException {
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f183892c;
        int i3 = inputStream.read(bArr, 0, bArr.length);
        this.f183893d = i3;
        this.f183941m = i3;
    }

    /* JADX INFO: renamed from: c */
    private int m161719c(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f183941m <= 0) {
            m161718b();
            if (this.f183941m <= 0) {
                return -1;
            }
        }
        int i5 = this.f183941m;
        if (i4 > i5) {
            i4 = i5;
        }
        System.arraycopy(this.f183892c, this.f183893d - i5, bArr, i3, i4);
        this.f183941m -= i4;
        return i4;
    }

    /* JADX INFO: renamed from: d */
    private void m161720d() throws ZipException {
        if (m161722g() != 134695760) {
            throw new ZipException("Data descriptor signature not found");
        }
        this.f183936h.m161701p(((long) m161722g()) & 4294967295L);
        this.f183937i = m161722g();
        int iM161722g = m161722g();
        this.f183938j = iM161722g;
        this.f183936h.m161705t(((long) iM161722g) & 4294967295L);
        this.f183936h.m161700o(((long) this.f183937i) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    private final int m161721e() throws IOException {
        if (this.f183941m <= 0) {
            m161718b();
            if (this.f183941m <= 0) {
                throw new ZipException("EOF in header");
            }
        }
        byte[] bArr = this.f183892c;
        int i3 = this.f183893d;
        int i4 = this.f183941m;
        this.f183941m = i4 - 1;
        return bArr[i3 - i4] & 255;
    }

    /* JADX INFO: renamed from: g */
    private final int m161722g() {
        return m161723h() | (m161723h() << 16);
    }

    /* JADX INFO: renamed from: h */
    private final int m161723h() {
        return m161721e() | (m161721e() << 8);
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return !this.f183942n ? 1 : 0;
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.f183935g = null;
        this.f183936h = null;
        this.f183942n = true;
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) <= 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        boolean z2 = false;
        if (i4 == 0) {
            return 0;
        }
        if (this.f183935g == null) {
            throw new IOException("Stream closed.");
        }
        if (this.f183936h == null) {
            return -1;
        }
        int i5 = this.f183939k;
        if (i5 == 0) {
            int i6 = this.f183937i;
            if (i4 > i6 && i6 >= 0) {
                i4 = i6;
            }
            i4 = m161719c(bArr, i3, i4);
            if (i4 > 0) {
                this.f183937i -= i4;
                this.f183938j -= i4;
            }
            if (this.f183937i == 0) {
                z2 = true;
            } else if (i4 < 0) {
                throw new ZipException("EOF in stored block");
            }
        } else if (i5 == 8 && (i4 = super.read(bArr, i3, i4)) < 0) {
            if (!this.f183891b.m161649f()) {
                throw new ZipException("Inflater not finished!?");
            }
            this.f183941m = this.f183891b.m161650g();
            if ((this.f183940l & 8) != 0) {
                m161720d();
            }
            if (this.f183891b.m161651h() != this.f183937i || this.f183891b.m161652i() != this.f183938j) {
                throw new ZipException("size mismatch: " + this.f183937i + Word.TAGS_SPLITTER + this.f183938j + " <-> " + this.f183891b.m161651h() + Word.TAGS_SPLITTER + this.f183891b.m161652i());
            }
            this.f183891b.m161656m();
            z2 = true;
        }
        if (i4 > 0) {
            this.f183935g.update(bArr, i3, i4);
        }
        if (z2) {
            long jM161692d = this.f183936h.m161692d();
            if (jM161692d >= 0 && (this.f183935g.m161596a() & 4294967295L) != jM161692d) {
                throw new ZipException("CRC mismatch");
            }
            this.f183935g.m161597c();
            this.f183936h = null;
            this.f183942n = true;
        }
        return i4;
    }
}
