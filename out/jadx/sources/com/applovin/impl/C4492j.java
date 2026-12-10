package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.j */
/* JADX INFO: loaded from: classes9.dex */
public final class C4492j implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final C5353zg f55314a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f55315b;

    /* JADX INFO: renamed from: c */
    private final String f55316c;

    /* JADX INFO: renamed from: d */
    private String f55317d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4883qo f55318e;

    /* JADX INFO: renamed from: f */
    private int f55319f;

    /* JADX INFO: renamed from: g */
    private int f55320g;

    /* JADX INFO: renamed from: h */
    private boolean f55321h;

    /* JADX INFO: renamed from: i */
    private long f55322i;

    /* JADX INFO: renamed from: j */
    private C4318e9 f55323j;

    /* JADX INFO: renamed from: k */
    private int f55324k;

    /* JADX INFO: renamed from: l */
    private long f55325l;

    public C4492j() {
        this(null);
    }

    public C4492j(String str) {
        C5353zg c5353zg = new C5353zg(new byte[128]);
        this.f55314a = c5353zg;
        this.f55315b = new C4177ah(c5353zg.f60903a);
        this.f55319f = 0;
        this.f55325l = C16907C.TIME_UNSET;
        this.f55316c = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m48880a(C4177ah c4177ah, byte[] bArr, int i3) {
        int iMin = Math.min(c4177ah.m46076a(), i3 - this.f55320g);
        c4177ah.m46083a(bArr, this.f55320g, iMin);
        int i4 = this.f55320g + iMin;
        this.f55320g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m48881b(C4177ah c4177ah) {
        while (true) {
            if (c4177ah.m46076a() <= 0) {
                return false;
            }
            if (this.f55321h) {
                int iM46111w = c4177ah.m46111w();
                if (iM46111w == 119) {
                    this.f55321h = false;
                    return true;
                }
                this.f55321h = iM46111w == 11;
            } else {
                this.f55321h = c4177ah.m46111w() == 11;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m48882c() {
        this.f55314a.m54480c(0);
        AbstractC4529k.b bVarM49150a = AbstractC4529k.m49150a(this.f55314a);
        C4318e9 c4318e9 = this.f55323j;
        if (c4318e9 == null || bVarM49150a.f55618d != c4318e9.f54159z || bVarM49150a.f55617c != c4318e9.f54128A || !AbstractC5288xp.m53949a((Object) bVarM49150a.f55615a, (Object) c4318e9.f54146m)) {
            C4318e9 c4318e9M47549a = new C4318e9.b().m47554c(this.f55317d).m47560f(bVarM49150a.f55615a).m47553c(bVarM49150a.f55618d).m47568n(bVarM49150a.f55617c).m47558e(this.f55316c).m47549a();
            this.f55323j = c4318e9M47549a;
            this.f55318e.mo46621a(c4318e9M47549a);
        }
        this.f55324k = bVarM49150a.f55619e;
        this.f55322i = (((long) bVarM49150a.f55620f) * 1000000) / ((long) this.f55323j.f54128A);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f55319f = 0;
        this.f55320g = 0;
        this.f55321h = false;
        this.f55325l = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f55325l = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f55318e);
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f55319f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(c4177ah.m46076a(), this.f55324k - this.f55320g);
                        this.f55318e.mo46618a(c4177ah, iMin);
                        int i4 = this.f55320g + iMin;
                        this.f55320g = i4;
                        int i5 = this.f55324k;
                        if (i4 == i5) {
                            long j3 = this.f55325l;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f55318e.mo46617a(j3, 1, i5, 0, null);
                                this.f55325l += this.f55322i;
                            }
                            this.f55319f = 0;
                        }
                    }
                } else if (m48880a(c4177ah, this.f55315b.m46087c(), 128)) {
                    m48882c();
                    this.f55315b.m46093f(0);
                    this.f55318e.mo46618a(this.f55315b, 128);
                    this.f55319f = 2;
                }
            } else if (m48881b(c4177ah)) {
                this.f55319f = 1;
                this.f55315b.m46087c()[0] = Ascii.f52493VT;
                this.f55315b.m46087c()[1] = 119;
                this.f55320g = 2;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f55317d = dVar.m47384b();
        this.f55318e = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
