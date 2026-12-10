package net.p414sf.jazzlib;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class ZipEntry implements ZipConstants, Cloneable {

    /* JADX INFO: renamed from: n */
    private static int f183910n = 1;

    /* JADX INFO: renamed from: o */
    private static int f183911o = 2;

    /* JADX INFO: renamed from: p */
    private static int f183912p = 4;

    /* JADX INFO: renamed from: q */
    private static int f183913q = 8;

    /* JADX INFO: renamed from: r */
    private static Calendar f183914r;

    /* JADX INFO: renamed from: b */
    private final String f183915b;

    /* JADX INFO: renamed from: c */
    private int f183916c;

    /* JADX INFO: renamed from: d */
    private int f183917d;

    /* JADX INFO: renamed from: f */
    private int f183918f;

    /* JADX INFO: renamed from: g */
    private int f183919g;

    /* JADX INFO: renamed from: h */
    private short f183920h = 0;

    /* JADX INFO: renamed from: i */
    private short f183921i = -1;

    /* JADX INFO: renamed from: j */
    private byte[] f183922j = null;

    /* JADX INFO: renamed from: k */
    private String f183923k = null;

    /* JADX INFO: renamed from: l */
    int f183924l;

    /* JADX INFO: renamed from: m */
    int f183925m;

    public ZipEntry(String str) {
        int length = str.length();
        if (length <= 65535) {
            this.f183915b = str;
            return;
        }
        throw new IllegalArgumentException("name length is " + length);
    }

    /* JADX INFO: renamed from: a */
    private static synchronized Calendar m161689a() {
        try {
            if (f183914r == null) {
                f183914r = Calendar.getInstance();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f183914r;
    }

    /* JADX INFO: renamed from: b */
    public String m161690b() {
        return this.f183923k;
    }

    /* JADX INFO: renamed from: c */
    public long m161691c() {
        if ((this.f183920h & f183911o) != 0) {
            return ((long) this.f183917d) & 4294967295L;
        }
        return -1L;
    }

    public Object clone() {
        try {
            ZipEntry zipEntry = (ZipEntry) super.clone();
            byte[] bArr = this.f183922j;
            if (bArr != null) {
                zipEntry.f183922j = (byte[]) bArr.clone();
            }
            return zipEntry;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    /* JADX INFO: renamed from: d */
    public long m161692d() {
        if ((this.f183920h & f183912p) != 0) {
            return ((long) this.f183918f) & 4294967295L;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: e */
    final int m161693e() {
        if ((this.f183920h & f183913q) == 0) {
            return 0;
        }
        return this.f183919g;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m161694f() {
        return this.f183922j;
    }

    /* JADX INFO: renamed from: h */
    public int m161695h() {
        return this.f183921i;
    }

    public int hashCode() {
        return this.f183915b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public String m161696i() {
        return this.f183915b;
    }

    /* JADX INFO: renamed from: l */
    public long m161697l() {
        if ((this.f183920h & f183910n) != 0) {
            return ((long) this.f183916c) & 4294967295L;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: m */
    public boolean m161698m() {
        int length = this.f183915b.length();
        return length > 0 && this.f183915b.charAt(length - 1) == '/';
    }

    /* JADX INFO: renamed from: n */
    public void m161699n(String str) {
        if (str != null && str.length() > 65535) {
            throw new IllegalArgumentException();
        }
        this.f183923k = str;
    }

    /* JADX INFO: renamed from: o */
    public void m161700o(long j3) {
        if (((-4294967296L) & j3) != 0) {
            throw new IllegalArgumentException();
        }
        this.f183917d = (int) j3;
        this.f183920h = (short) (this.f183920h | f183911o);
    }

    /* JADX INFO: renamed from: p */
    public void m161701p(long j3) {
        if (((-4294967296L) & j3) != 0) {
            throw new IllegalArgumentException();
        }
        this.f183918f = (int) j3;
        this.f183920h = (short) (this.f183920h | f183912p);
    }

    /* JADX INFO: renamed from: q */
    final void m161702q(int i3) {
        this.f183919g = i3;
        this.f183920h = (short) (this.f183920h | f183913q);
    }

    /* JADX INFO: renamed from: r */
    public void m161703r(byte[] bArr) {
        if (bArr == null) {
            this.f183922j = null;
            return;
        }
        if (bArr.length > 65535) {
            throw new IllegalArgumentException();
        }
        this.f183922j = bArr;
        int i3 = 0;
        while (i3 < bArr.length) {
            try {
                int i4 = ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
                int i5 = i3 + 4;
                int i6 = ((bArr[i3 + 3] & 255) << 8) | (bArr[i3 + 2] & 255);
                if (i4 == 21589 && (bArr[i5] & 1) != 0) {
                    m161706u(((bArr[i3 + 8] & 255) << 24) | (bArr[i3 + 5] & 255) | ((bArr[i3 + 6] & 255) << 8) | ((bArr[i3 + 7] & 255) << 16));
                }
                i3 = i5 + i6;
            } catch (ArrayIndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m161704s(int i3) {
        if (i3 != 0 && i3 != 8) {
            throw new IllegalArgumentException();
        }
        this.f183921i = (short) i3;
    }

    /* JADX INFO: renamed from: t */
    public void m161705t(long j3) {
        if (((-4294967296L) & j3) != 0) {
            throw new IllegalArgumentException();
        }
        this.f183916c = (int) j3;
        this.f183920h = (short) (this.f183920h | f183910n);
    }

    public String toString() {
        return this.f183915b;
    }

    /* JADX INFO: renamed from: u */
    public void m161706u(long j3) {
        int i3;
        Calendar calendarM161689a = m161689a();
        synchronized (calendarM161689a) {
            calendarM161689a.setTime(new Date(j3 * 1000));
            i3 = (calendarM161689a.get(13) >> 1) | (((calendarM161689a.get(1) - 1980) & 127) << 25) | ((calendarM161689a.get(2) + 1) << 21) | (calendarM161689a.get(5) << 16) | (calendarM161689a.get(11) << 11) | (calendarM161689a.get(12) << 5);
        }
        this.f183919g = (int) (((long) i3) / 1000);
        this.f183920h = (short) (this.f183920h | f183913q);
    }
}
