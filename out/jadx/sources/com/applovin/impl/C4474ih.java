package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.ih */
/* JADX INFO: loaded from: classes11.dex */
public final class C4474ih implements InterfaceC4297dp {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4823p7 f55227a;

    /* JADX INFO: renamed from: b */
    private final C5353zg f55228b = new C5353zg(new byte[10]);

    /* JADX INFO: renamed from: c */
    private int f55229c = 0;

    /* JADX INFO: renamed from: d */
    private int f55230d;

    /* JADX INFO: renamed from: e */
    private C4444ho f55231e;

    /* JADX INFO: renamed from: f */
    private boolean f55232f;

    /* JADX INFO: renamed from: g */
    private boolean f55233g;

    /* JADX INFO: renamed from: h */
    private boolean f55234h;

    /* JADX INFO: renamed from: i */
    private int f55235i;

    /* JADX INFO: renamed from: j */
    private int f55236j;

    /* JADX INFO: renamed from: k */
    private boolean f55237k;

    /* JADX INFO: renamed from: l */
    private long f55238l;

    public C4474ih(InterfaceC4823p7 interfaceC4823p7) {
        this.f55227a = interfaceC4823p7;
    }

    /* JADX INFO: renamed from: a */
    private void m48819a(int i3) {
        this.f55229c = i3;
        this.f55230d = 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m48820a(C4177ah c4177ah, byte[] bArr, int i3) {
        int iMin = Math.min(c4177ah.m46076a(), i3 - this.f55230d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c4177ah.m46095g(iMin);
        } else {
            c4177ah.m46083a(bArr, this.f55230d, iMin);
        }
        int i4 = this.f55230d + iMin;
        this.f55230d = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m48821b() {
        this.f55228b.m54480c(0);
        int iM54469a = this.f55228b.m54469a(24);
        if (iM54469a != 1) {
            AbstractC4791oc.m50452d("PesReader", "Unexpected start code prefix: " + iM54469a);
            this.f55236j = -1;
            return false;
        }
        this.f55228b.m54482d(8);
        int iM54469a2 = this.f55228b.m54469a(16);
        this.f55228b.m54482d(5);
        this.f55237k = this.f55228b.m54485f();
        this.f55228b.m54482d(2);
        this.f55232f = this.f55228b.m54485f();
        this.f55233g = this.f55228b.m54485f();
        this.f55228b.m54482d(6);
        int iM54469a3 = this.f55228b.m54469a(8);
        this.f55235i = iM54469a3;
        if (iM54469a2 == 0) {
            this.f55236j = -1;
        } else {
            int i3 = (iM54469a2 - 3) - iM54469a3;
            this.f55236j = i3;
            if (i3 < 0) {
                AbstractC4791oc.m50452d("PesReader", "Found negative packet payload size: " + this.f55236j);
                this.f55236j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m48822c() {
        this.f55228b.m54480c(0);
        this.f55238l = C16907C.TIME_UNSET;
        if (this.f55232f) {
            this.f55228b.m54482d(4);
            long jM54469a = ((long) this.f55228b.m54469a(3)) << 30;
            this.f55228b.m54482d(1);
            long jM54469a2 = jM54469a | ((long) (this.f55228b.m54469a(15) << 15));
            this.f55228b.m54482d(1);
            long jM54469a3 = jM54469a2 | ((long) this.f55228b.m54469a(15));
            this.f55228b.m54482d(1);
            if (!this.f55234h && this.f55233g) {
                this.f55228b.m54482d(4);
                long jM54469a4 = ((long) this.f55228b.m54469a(3)) << 30;
                this.f55228b.m54482d(1);
                long jM54469a5 = jM54469a4 | ((long) (this.f55228b.m54469a(15) << 15));
                this.f55228b.m54482d(1);
                long jM54469a6 = jM54469a5 | ((long) this.f55228b.m54469a(15));
                this.f55228b.m54482d(1);
                this.f55231e.m48597b(jM54469a6);
                this.f55234h = true;
            }
            this.f55238l = this.f55231e.m48597b(jM54469a3);
        }
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public final void mo47377a() {
        this.f55229c = 0;
        this.f55230d = 0;
        this.f55234h = false;
        this.f55227a.mo45850a();
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public final void mo47378a(C4177ah c4177ah, int i3) {
        AbstractC4198b1.m46368b(this.f55231e);
        if ((i3 & 1) != 0) {
            int i4 = this.f55229c;
            if (i4 != 0 && i4 != 1) {
                if (i4 == 2) {
                    AbstractC4791oc.m50452d("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f55236j != -1) {
                        AbstractC4791oc.m50452d("PesReader", "Unexpected start indicator: expected " + this.f55236j + " more bytes");
                    }
                    this.f55227a.mo45854b();
                }
            }
            m48819a(1);
        }
        while (c4177ah.m46076a() > 0) {
            int i5 = this.f55229c;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        if (m48820a(c4177ah, this.f55228b.f60903a, Math.min(10, this.f55235i)) && m48820a(c4177ah, (byte[]) null, this.f55235i)) {
                            m48822c();
                            i3 |= this.f55237k ? 4 : 0;
                            this.f55227a.mo45851a(this.f55238l, i3);
                            m48819a(3);
                        }
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException();
                        }
                        int iM46076a = c4177ah.m46076a();
                        int i6 = this.f55236j;
                        int i7 = i6 != -1 ? iM46076a - i6 : 0;
                        if (i7 > 0) {
                            iM46076a -= i7;
                            c4177ah.m46091e(c4177ah.m46088d() + iM46076a);
                        }
                        this.f55227a.mo45852a(c4177ah);
                        int i8 = this.f55236j;
                        if (i8 != -1) {
                            int i9 = i8 - iM46076a;
                            this.f55236j = i9;
                            if (i9 == 0) {
                                this.f55227a.mo45854b();
                                m48819a(1);
                            }
                        }
                    }
                } else if (m48820a(c4177ah, this.f55228b.f60903a, 9)) {
                    m48819a(m48821b() ? 2 : 0);
                }
            } else {
                c4177ah.m46095g(c4177ah.m46076a());
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4297dp
    /* JADX INFO: renamed from: a */
    public void mo47379a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        this.f55231e = c4444ho;
        this.f55227a.mo45853a(interfaceC4575l8, dVar);
    }
}
