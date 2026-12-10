package com.yandex.metrica.impl.p356ob;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C20492a {

    /* JADX INFO: renamed from: a */
    private final byte[] f146973a;

    /* JADX INFO: renamed from: b */
    private int f146974b;

    /* JADX INFO: renamed from: c */
    private int f146975c;

    /* JADX INFO: renamed from: d */
    private int f146976d;

    /* JADX INFO: renamed from: e */
    private int f146977e;

    /* JADX INFO: renamed from: f */
    private int f146978f;

    /* JADX INFO: renamed from: g */
    private int f146979g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    private int f146980h;

    private C20492a(byte[] bArr, int i3, int i4) {
        this.f146973a = bArr;
        this.f146974b = i3;
        this.f146975c = i4 + i3;
        this.f146977e = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C20492a m131747a(byte[] bArr, int i3, int i4) {
        return new C20492a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: m */
    private void m131748m() {
        int i3 = this.f146975c + this.f146976d;
        this.f146975c = i3;
        int i4 = this.f146979g;
        if (i3 <= i4) {
            this.f146976d = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f146976d = i5;
        this.f146975c = i3 - i5;
    }

    /* JADX INFO: renamed from: a */
    public int m131749a() {
        int i3 = this.f146979g;
        if (i3 == Integer.MAX_VALUE) {
            return -1;
        }
        return i3 - this.f146977e;
    }

    /* JADX INFO: renamed from: a */
    public void m131750a(int i3) throws C20576d {
        if (this.f146978f != i3) {
            throw new C20576d("Protocol message end-group tag did not match expected tag.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131751a(AbstractC20603e abstractC20603e) throws IOException {
        int iM131764h = m131764h();
        if (this.f146980h >= 64) {
            throw new C20576d("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iM131754c = m131754c(iM131764h);
        this.f146980h++;
        abstractC20603e.mo130517a(this);
        m131750a(0);
        this.f146980h--;
        this.f146979g = iM131754c;
        m131748m();
    }

    /* JADX INFO: renamed from: b */
    public int m131752b() {
        return this.f146977e - this.f146974b;
    }

    /* JADX INFO: renamed from: b */
    public void m131753b(int i3) {
        this.f146979g = i3;
        m131748m();
    }

    /* JADX INFO: renamed from: c */
    public int m131754c(int i3) throws C20576d {
        if (i3 < 0) {
            throw C20576d.m131900a();
        }
        int i4 = i3 + this.f146977e;
        int i5 = this.f146979g;
        if (i4 > i5) {
            throw C20576d.m131901b();
        }
        this.f146979g = i4;
        m131748m();
        return i5;
    }

    /* JADX INFO: renamed from: c */
    public boolean m131755c() throws IOException {
        return m131764h() != 0;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m131756d() throws IOException {
        int iM131764h = m131764h();
        int i3 = this.f146975c;
        int i4 = this.f146977e;
        if (iM131764h > i3 - i4 || iM131764h <= 0) {
            return m131757d(iM131764h);
        }
        byte[] bArr = new byte[iM131764h];
        System.arraycopy(this.f146973a, i4, bArr, 0, iM131764h);
        this.f146977e += iM131764h;
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m131757d(int i3) throws IOException {
        if (i3 < 0) {
            throw C20576d.m131900a();
        }
        int i4 = this.f146977e;
        int i5 = i4 + i3;
        int i6 = this.f146979g;
        if (i5 > i6) {
            m131763g(i6 - i4);
            throw C20576d.m131901b();
        }
        if (i3 > this.f146975c - i4) {
            throw C20576d.m131901b();
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.f146973a, i4, bArr, 0, i3);
        this.f146977e += i3;
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public byte m131758e() throws IOException {
        int i3 = this.f146977e;
        if (i3 == this.f146975c) {
            throw C20576d.m131901b();
        }
        byte[] bArr = this.f146973a;
        this.f146977e = i3 + 1;
        return bArr[i3];
    }

    /* JADX INFO: renamed from: e */
    public void m131759e(int i3) {
        int i4 = this.f146977e;
        int i5 = this.f146974b;
        if (i3 > i4 - i5) {
            throw new IllegalArgumentException("Position " + i3 + " is beyond current " + (this.f146977e - this.f146974b));
        }
        if (i3 >= 0) {
            this.f146977e = i5 + i3;
            return;
        }
        throw new IllegalArgumentException("Bad position " + i3);
    }

    /* JADX INFO: renamed from: f */
    public int m131760f() throws IOException {
        return (m131758e() & 255) | ((m131758e() & 255) << 8) | ((m131758e() & 255) << 16) | ((m131758e() & 255) << 24);
    }

    /* JADX INFO: renamed from: f */
    public boolean m131761f(int i3) throws IOException {
        int iM131768l;
        int i4 = i3 & 7;
        if (i4 == 0) {
            m131764h();
            return true;
        }
        if (i4 == 1) {
            m131762g();
            return true;
        }
        if (i4 == 2) {
            m131763g(m131764h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw new C20576d("Protocol message tag had invalid wire type.");
            }
            m131760f();
            return true;
        }
        do {
            iM131768l = m131768l();
            if (iM131768l == 0) {
                break;
            }
        } while (m131761f(iM131768l));
        m131750a(C20657g.m132134a(i3 >>> 3, 4));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public long m131762g() throws IOException {
        byte bM131758e = m131758e();
        return ((((long) m131758e()) & 255) << 8) | (((long) bM131758e) & 255) | ((((long) m131758e()) & 255) << 16) | ((((long) m131758e()) & 255) << 24) | ((((long) m131758e()) & 255) << 32) | ((((long) m131758e()) & 255) << 40) | ((((long) m131758e()) & 255) << 48) | ((((long) m131758e()) & 255) << 56);
    }

    /* JADX INFO: renamed from: g */
    public void m131763g(int i3) throws IOException {
        if (i3 < 0) {
            throw C20576d.m131900a();
        }
        int i4 = this.f146977e;
        int i5 = i4 + i3;
        int i6 = this.f146979g;
        if (i5 > i6) {
            m131763g(i6 - i4);
            throw C20576d.m131901b();
        }
        if (i3 > this.f146975c - i4) {
            throw C20576d.m131901b();
        }
        this.f146977e = i5;
    }

    /* JADX INFO: renamed from: h */
    public int m131764h() throws IOException {
        int i3;
        byte bM131758e = m131758e();
        if (bM131758e >= 0) {
            return bM131758e;
        }
        int i4 = bM131758e & Ascii.DEL;
        byte bM131758e2 = m131758e();
        if (bM131758e2 >= 0) {
            i3 = bM131758e2 << 7;
        } else {
            i4 |= (bM131758e2 & Ascii.DEL) << 7;
            byte bM131758e3 = m131758e();
            if (bM131758e3 >= 0) {
                i3 = bM131758e3 << Ascii.f52490SO;
            } else {
                i4 |= (bM131758e3 & Ascii.DEL) << 14;
                byte bM131758e4 = m131758e();
                if (bM131758e4 < 0) {
                    int i5 = i4 | ((bM131758e4 & Ascii.DEL) << 21);
                    byte bM131758e5 = m131758e();
                    int i6 = i5 | (bM131758e5 << Ascii.f52483FS);
                    if (bM131758e5 >= 0) {
                        return i6;
                    }
                    for (int i7 = 0; i7 < 5; i7++) {
                        if (m131758e() >= 0) {
                            return i6;
                        }
                    }
                    throw new C20576d("CodedInputStream encountered a malformed varint.");
                }
                i3 = bM131758e4 << Ascii.NAK;
            }
        }
        return i4 | i3;
    }

    /* JADX INFO: renamed from: i */
    public long m131765i() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte bM131758e = m131758e();
            j3 |= ((long) (bM131758e & Ascii.DEL)) << i3;
            if ((bM131758e & 128) == 0) {
                return j3;
            }
        }
        throw new C20576d("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: j */
    public int m131766j() throws IOException {
        int iM131764h = m131764h();
        return (-(iM131764h & 1)) ^ (iM131764h >>> 1);
    }

    /* JADX INFO: renamed from: k */
    public String m131767k() throws IOException {
        int iM131764h = m131764h();
        int i3 = this.f146975c;
        int i4 = this.f146977e;
        if (iM131764h > i3 - i4 || iM131764h <= 0) {
            return new String(m131757d(iM131764h), C16907C.UTF8_NAME);
        }
        String str = new String(this.f146973a, i4, iM131764h, C16907C.UTF8_NAME);
        this.f146977e += iM131764h;
        return str;
    }

    /* JADX INFO: renamed from: l */
    public int m131768l() throws IOException {
        if (this.f146977e == this.f146975c) {
            this.f146978f = 0;
            return 0;
        }
        int iM131764h = m131764h();
        this.f146978f = iM131764h;
        if (iM131764h != 0) {
            return iM131764h;
        }
        throw new C20576d("Protocol message contained an invalid tag (zero).");
    }
}
