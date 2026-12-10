package net.p414sf.jazzlib;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class ZipOutputStream extends DeflaterOutputStream implements ZipConstants {

    /* JADX INFO: renamed from: d */
    private Vector f183943d;

    /* JADX INFO: renamed from: f */
    private final CRC32 f183944f;

    /* JADX INFO: renamed from: g */
    private ZipEntry f183945g;

    /* JADX INFO: renamed from: h */
    private int f183946h;

    /* JADX INFO: renamed from: i */
    private int f183947i;

    /* JADX INFO: renamed from: j */
    private int f183948j;

    /* JADX INFO: renamed from: k */
    private byte[] f183949k;

    /* JADX INFO: renamed from: d */
    private final void m161724d(int i3) throws IOException {
        m161725e(i3);
        m161725e(i3 >> 16);
    }

    /* JADX INFO: renamed from: e */
    private final void m161725e(int i3) throws IOException {
        ((FilterOutputStream) this).out.write(i3 & 255);
        ((FilterOutputStream) this).out.write((i3 >> 8) & 255);
    }

    @Override // net.p414sf.jazzlib.DeflaterOutputStream
    /* JADX INFO: renamed from: b */
    public void mo161641b() throws IOException {
        if (this.f183943d == null) {
            return;
        }
        if (this.f183945g != null) {
            m161726c();
        }
        Enumeration enumerationElements = this.f183943d.elements();
        int i3 = 0;
        int length = 0;
        while (enumerationElements.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) enumerationElements.nextElement();
            int iM161695h = zipEntry.m161695h();
            m161724d(33639248);
            m161725e(iM161695h == 0 ? 10 : 20);
            m161725e(iM161695h == 0 ? 10 : 20);
            m161725e(zipEntry.f183924l);
            m161725e(iM161695h);
            m161724d(zipEntry.m161693e());
            m161724d((int) zipEntry.m161692d());
            m161724d((int) zipEntry.m161691c());
            m161724d((int) zipEntry.m161697l());
            byte[] bytes = zipEntry.m161696i().getBytes();
            if (bytes.length > 65535) {
                throw new ZipException("Name too long.");
            }
            byte[] bArrM161694f = zipEntry.m161694f();
            if (bArrM161694f == null) {
                bArrM161694f = new byte[0];
            }
            String strM161690b = zipEntry.m161690b();
            byte[] bytes2 = strM161690b != null ? strM161690b.getBytes() : new byte[0];
            if (bytes2.length > 65535) {
                throw new ZipException("Comment too long.");
            }
            m161725e(bytes.length);
            m161725e(bArrM161694f.length);
            m161725e(bytes2.length);
            m161725e(0);
            m161725e(0);
            m161724d(0);
            m161724d(zipEntry.f183925m);
            ((FilterOutputStream) this).out.write(bytes);
            ((FilterOutputStream) this).out.write(bArrM161694f);
            ((FilterOutputStream) this).out.write(bytes2);
            i3++;
            length += bytes.length + 46 + bArrM161694f.length + bytes2.length;
        }
        m161724d(101010256);
        m161725e(0);
        m161725e(0);
        m161725e(i3);
        m161725e(i3);
        m161724d(length);
        m161724d(this.f183948j);
        m161725e(this.f183949k.length);
        ((FilterOutputStream) this).out.write(this.f183949k);
        ((FilterOutputStream) this).out.flush();
        this.f183943d = null;
    }

    /* JADX INFO: renamed from: c */
    public void m161726c() throws IOException {
        if (this.f183945g == null) {
            throw new ZipException("No open entry");
        }
        if (this.f183946h == 8) {
            super.mo161641b();
        }
        int iM161603f = this.f183946h == 8 ? this.f183849c.m161603f() : this.f183947i;
        if (this.f183945g.m161697l() < 0) {
            this.f183945g.m161705t(this.f183947i);
        } else if (this.f183945g.m161697l() != this.f183947i) {
            throw new ZipException("size was " + this.f183947i + ", but I expected " + this.f183945g.m161697l());
        }
        if (this.f183945g.m161691c() < 0) {
            this.f183945g.m161700o(iM161603f);
        } else if (this.f183945g.m161691c() != iM161603f) {
            throw new ZipException("compressed size was " + iM161603f + ", but I expected " + this.f183945g.m161697l());
        }
        if (this.f183945g.m161692d() < 0) {
            this.f183945g.m161701p(this.f183944f.m161596a());
        } else if (this.f183945g.m161692d() != this.f183944f.m161596a()) {
            throw new ZipException("crc was " + Long.toHexString(this.f183944f.m161596a()) + ", but I expected " + Long.toHexString(this.f183945g.m161692d()));
        }
        this.f183948j += iM161603f;
        if (this.f183946h == 8 && (this.f183945g.f183924l & 8) != 0) {
            m161724d(134695760);
            m161724d((int) this.f183945g.m161692d());
            m161724d((int) this.f183945g.m161691c());
            m161724d((int) this.f183945g.m161697l());
            this.f183948j += 16;
        }
        this.f183943d.addElement(this.f183945g);
        this.f183945g = null;
    }

    @Override // net.p414sf.jazzlib.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f183945g == null) {
            throw new ZipException("No open entry.");
        }
        int i5 = this.f183946h;
        if (i5 == 0) {
            ((FilterOutputStream) this).out.write(bArr, i3, i4);
        } else if (i5 == 8) {
            super.write(bArr, i3, i4);
        }
        this.f183944f.update(bArr, i3, i4);
        this.f183947i += i4;
    }
}
