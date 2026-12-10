package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.k0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C4530k0 implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: v */
    private static final byte[] f55621v = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    private final boolean f55622a;

    /* JADX INFO: renamed from: b */
    private final C5353zg f55623b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f55624c;

    /* JADX INFO: renamed from: d */
    private final String f55625d;

    /* JADX INFO: renamed from: e */
    private String f55626e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4883qo f55627f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4883qo f55628g;

    /* JADX INFO: renamed from: h */
    private int f55629h;

    /* JADX INFO: renamed from: i */
    private int f55630i;

    /* JADX INFO: renamed from: j */
    private int f55631j;

    /* JADX INFO: renamed from: k */
    private boolean f55632k;

    /* JADX INFO: renamed from: l */
    private boolean f55633l;

    /* JADX INFO: renamed from: m */
    private int f55634m;

    /* JADX INFO: renamed from: n */
    private int f55635n;

    /* JADX INFO: renamed from: o */
    private int f55636o;

    /* JADX INFO: renamed from: p */
    private boolean f55637p;

    /* JADX INFO: renamed from: q */
    private long f55638q;

    /* JADX INFO: renamed from: r */
    private int f55639r;

    /* JADX INFO: renamed from: s */
    private long f55640s;

    /* JADX INFO: renamed from: t */
    private InterfaceC4883qo f55641t;

    /* JADX INFO: renamed from: u */
    private long f55642u;

    public C4530k0(boolean z2) {
        this(z2, null);
    }

    public C4530k0(boolean z2, String str) {
        this.f55623b = new C5353zg(new byte[7]);
        this.f55624c = new C4177ah(Arrays.copyOf(f55621v, 10));
        m49168i();
        this.f55634m = -1;
        this.f55635n = -1;
        this.f55638q = C16907C.TIME_UNSET;
        this.f55640s = C16907C.TIME_UNSET;
        this.f55622a = z2;
        this.f55625d = str;
    }

    /* JADX INFO: renamed from: a */
    private void m49154a(InterfaceC4883qo interfaceC4883qo, long j3, int i3, int i4) {
        this.f55629h = 4;
        this.f55630i = i3;
        this.f55641t = interfaceC4883qo;
        this.f55642u = j3;
        this.f55639r = i4;
    }

    /* JADX INFO: renamed from: a */
    private boolean m49155a(byte b3, byte b4) {
        return m49156a(((b3 & 255) << 8) | (b4 & 255));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49156a(int i3) {
        return (i3 & 65526) == 65520;
    }

    /* JADX INFO: renamed from: a */
    private boolean m49157a(C4177ah c4177ah, int i3) {
        c4177ah.m46093f(i3 + 1);
        if (!m49160b(c4177ah, this.f55623b.f60903a, 1)) {
            return false;
        }
        this.f55623b.m54480c(4);
        int iM54469a = this.f55623b.m54469a(1);
        int i4 = this.f55634m;
        if (i4 != -1 && iM54469a != i4) {
            return false;
        }
        if (this.f55635n != -1) {
            if (!m49160b(c4177ah, this.f55623b.f60903a, 1)) {
                return true;
            }
            this.f55623b.m54480c(2);
            if (this.f55623b.m54469a(4) != this.f55635n) {
                return false;
            }
            c4177ah.m46093f(i3 + 2);
        }
        if (!m49160b(c4177ah, this.f55623b.f60903a, 4)) {
            return true;
        }
        this.f55623b.m54480c(14);
        int iM54469a2 = this.f55623b.m54469a(13);
        if (iM54469a2 < 7) {
            return false;
        }
        byte[] bArrM46087c = c4177ah.m46087c();
        int iM46090e = c4177ah.m46090e();
        int i5 = i3 + iM54469a2;
        if (i5 >= iM46090e) {
            return true;
        }
        byte b3 = bArrM46087c[i5];
        if (b3 == -1) {
            int i6 = i5 + 1;
            if (i6 == iM46090e) {
                return true;
            }
            return m49155a((byte) -1, bArrM46087c[i6]) && ((bArrM46087c[i6] & 8) >> 3) == iM54469a;
        }
        if (b3 != 73) {
            return false;
        }
        int i7 = i5 + 1;
        if (i7 == iM46090e) {
            return true;
        }
        if (bArrM46087c[i7] != 68) {
            return false;
        }
        int i8 = i5 + 2;
        return i8 == iM46090e || bArrM46087c[i8] == 51;
    }

    /* JADX INFO: renamed from: a */
    private boolean m49158a(C4177ah c4177ah, byte[] bArr, int i3) {
        int iMin = Math.min(c4177ah.m46076a(), i3 - this.f55630i);
        c4177ah.m46083a(bArr, this.f55630i, iMin);
        int i4 = this.f55630i + iMin;
        this.f55630i = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: b */
    private void m49159b(C4177ah c4177ah) {
        if (c4177ah.m46076a() == 0) {
            return;
        }
        this.f55623b.f60903a[0] = c4177ah.m46087c()[c4177ah.m46088d()];
        this.f55623b.m54480c(2);
        int iM54469a = this.f55623b.m54469a(4);
        int i3 = this.f55635n;
        if (i3 != -1 && iM54469a != i3) {
            m49166g();
            return;
        }
        if (!this.f55633l) {
            this.f55633l = true;
            this.f55634m = this.f55636o;
            this.f55635n = iM54469a;
        }
        m49169j();
    }

    /* JADX INFO: renamed from: b */
    private boolean m49160b(C4177ah c4177ah, byte[] bArr, int i3) {
        if (c4177ah.m46076a() < i3) {
            return false;
        }
        c4177ah.m46083a(bArr, 0, i3);
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m49161c() {
        AbstractC4198b1.m46363a(this.f55627f);
        AbstractC5288xp.m53932a(this.f55641t);
        AbstractC5288xp.m53932a(this.f55628g);
    }

    /* JADX INFO: renamed from: c */
    private void m49162c(C4177ah c4177ah) {
        byte[] bArrM46087c = c4177ah.m46087c();
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        while (iM46088d < iM46090e) {
            int i3 = iM46088d + 1;
            byte b3 = bArrM46087c[iM46088d];
            int i4 = b3 & 255;
            if (this.f55631j == 512 && m49155a((byte) -1, (byte) i4) && (this.f55633l || m49157a(c4177ah, iM46088d - 1))) {
                this.f55636o = (b3 & 8) >> 3;
                this.f55632k = (b3 & 1) == 0;
                if (this.f55633l) {
                    m49169j();
                } else {
                    m49167h();
                }
                c4177ah.m46093f(i3);
                return;
            }
            int i5 = this.f55631j;
            int i6 = i4 | i5;
            if (i6 == 329) {
                this.f55631j = 768;
            } else if (i6 == 511) {
                this.f55631j = 512;
            } else if (i6 == 836) {
                this.f55631j = 1024;
            } else if (i6 == 1075) {
                m49170k();
                c4177ah.m46093f(i3);
                return;
            } else if (i5 != 256) {
                this.f55631j = 256;
            }
            iM46088d = i3;
        }
        c4177ah.m46093f(iM46088d);
    }

    /* JADX INFO: renamed from: d */
    private void m49163d(C4177ah c4177ah) {
        int iMin = Math.min(c4177ah.m46076a(), this.f55639r - this.f55630i);
        this.f55641t.mo46618a(c4177ah, iMin);
        int i3 = this.f55630i + iMin;
        this.f55630i = i3;
        int i4 = this.f55639r;
        if (i3 == i4) {
            long j3 = this.f55640s;
            if (j3 != C16907C.TIME_UNSET) {
                this.f55641t.mo46617a(j3, 1, i4, 0, null);
                this.f55640s += this.f55642u;
            }
            m49168i();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m49164e() {
        this.f55623b.m54480c(0);
        if (this.f55637p) {
            this.f55623b.m54482d(10);
        } else {
            int i3 = 2;
            int iM54469a = this.f55623b.m54469a(2) + 1;
            if (iM54469a != 2) {
                AbstractC4791oc.m50452d("AdtsReader", "Detected audio object type: " + iM54469a + ", but assuming AAC LC.");
            } else {
                i3 = iM54469a;
            }
            this.f55623b.m54482d(5);
            byte[] bArrM45720a = AbstractC4118a.m45720a(i3, this.f55635n, this.f55623b.m54469a(3));
            AbstractC4118a.b bVarM45718a = AbstractC4118a.m45718a(bArrM45720a);
            C4318e9 c4318e9M47549a = new C4318e9.b().m47554c(this.f55626e).m47560f(MimeTypes.AUDIO_AAC).m47546a(bVarM45718a.f52795c).m47553c(bVarM45718a.f52794b).m47568n(bVarM45718a.f52793a).m47547a(Collections.singletonList(bArrM45720a)).m47558e(this.f55625d).m47549a();
            this.f55638q = 1024000000 / ((long) c4318e9M47549a.f54128A);
            this.f55627f.mo46621a(c4318e9M47549a);
            this.f55637p = true;
        }
        this.f55623b.m54482d(4);
        int iM54469a2 = this.f55623b.m54469a(13);
        int i4 = iM54469a2 - 7;
        if (this.f55632k) {
            i4 = iM54469a2 - 9;
        }
        m49154a(this.f55627f, this.f55638q, 0, i4);
    }

    /* JADX INFO: renamed from: f */
    private void m49165f() {
        this.f55628g.mo46618a(this.f55624c, 10);
        this.f55624c.m46093f(6);
        m49154a(this.f55628g, 0L, 10, this.f55624c.m46110v() + 10);
    }

    /* JADX INFO: renamed from: g */
    private void m49166g() {
        this.f55633l = false;
        m49168i();
    }

    /* JADX INFO: renamed from: h */
    private void m49167h() {
        this.f55629h = 1;
        this.f55630i = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m49168i() {
        this.f55629h = 0;
        this.f55630i = 0;
        this.f55631j = 256;
    }

    /* JADX INFO: renamed from: j */
    private void m49169j() {
        this.f55629h = 3;
        this.f55630i = 0;
    }

    /* JADX INFO: renamed from: k */
    private void m49170k() {
        this.f55629h = 2;
        this.f55630i = f55621v.length;
        this.f55639r = 0;
        this.f55624c.m46093f(0);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f55640s = C16907C.TIME_UNSET;
        m49166g();
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f55640s = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        m49161c();
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f55629h;
            if (i3 == 0) {
                m49162c(c4177ah);
            } else if (i3 == 1) {
                m49159b(c4177ah);
            } else if (i3 != 2) {
                if (i3 == 3) {
                    if (m49158a(c4177ah, this.f55623b.f60903a, this.f55632k ? 7 : 5)) {
                        m49164e();
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    m49163d(c4177ah);
                }
            } else if (m49158a(c4177ah, this.f55624c.m46087c(), 10)) {
                m49165f();
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f55626e = dVar.m47384b();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
        this.f55627f = interfaceC4883qoMo46151a;
        this.f55641t = interfaceC4883qoMo46151a;
        if (!this.f55622a) {
            this.f55628g = new C4427h7();
            return;
        }
        dVar.m47383a();
        InterfaceC4883qo interfaceC4883qoMo46151a2 = interfaceC4575l8.mo46151a(dVar.m47385c(), 5);
        this.f55628g = interfaceC4883qoMo46151a2;
        interfaceC4883qoMo46151a2.mo46621a(new C4318e9.b().m47554c(dVar.m47384b()).m47560f(MimeTypes.APPLICATION_ID3).m47549a());
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }

    /* JADX INFO: renamed from: d */
    public long m49171d() {
        return this.f55638q;
    }
}
