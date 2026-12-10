package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.ac */
/* JADX INFO: loaded from: classes6.dex */
public final class C4131ac implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final String f52886a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f52887b;

    /* JADX INFO: renamed from: c */
    private final C5353zg f52888c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4883qo f52889d;

    /* JADX INFO: renamed from: e */
    private String f52890e;

    /* JADX INFO: renamed from: f */
    private C4318e9 f52891f;

    /* JADX INFO: renamed from: g */
    private int f52892g;

    /* JADX INFO: renamed from: h */
    private int f52893h;

    /* JADX INFO: renamed from: i */
    private int f52894i;

    /* JADX INFO: renamed from: j */
    private int f52895j;

    /* JADX INFO: renamed from: k */
    private long f52896k;

    /* JADX INFO: renamed from: l */
    private boolean f52897l;

    /* JADX INFO: renamed from: m */
    private int f52898m;

    /* JADX INFO: renamed from: n */
    private int f52899n;

    /* JADX INFO: renamed from: o */
    private int f52900o;

    /* JADX INFO: renamed from: p */
    private boolean f52901p;

    /* JADX INFO: renamed from: q */
    private long f52902q;

    /* JADX INFO: renamed from: r */
    private int f52903r;

    /* JADX INFO: renamed from: s */
    private long f52904s;

    /* JADX INFO: renamed from: t */
    private int f52905t;

    /* JADX INFO: renamed from: u */
    private String f52906u;

    public C4131ac(String str) {
        this.f52886a = str;
        C4177ah c4177ah = new C4177ah(1024);
        this.f52887b = c4177ah;
        this.f52888c = new C5353zg(c4177ah.m46087c());
        this.f52896k = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static long m45842a(C5353zg c5353zg) {
        return c5353zg.m54469a((c5353zg.m54469a(2) + 1) * 8);
    }

    /* JADX INFO: renamed from: a */
    private void m45843a(int i3) {
        this.f52887b.m46089d(i3);
        this.f52888c.m54473a(this.f52887b.m46087c());
    }

    /* JADX INFO: renamed from: a */
    private void m45844a(C5353zg c5353zg, int i3) {
        int iM54483e = c5353zg.m54483e();
        if ((iM54483e & 7) == 0) {
            this.f52887b.m46093f(iM54483e >> 3);
        } else {
            c5353zg.m54475a(this.f52887b.m46087c(), 0, i3 * 8);
            this.f52887b.m46093f(0);
        }
        this.f52889d.mo46618a(this.f52887b, i3);
        long j3 = this.f52896k;
        if (j3 != C16907C.TIME_UNSET) {
            this.f52889d.mo46617a(j3, 1, i3, 0, null);
            this.f52896k += this.f52904s;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m45845b(C5353zg c5353zg) throws C4250ch {
        if (!c5353zg.m54485f()) {
            this.f52897l = true;
            m45849f(c5353zg);
        } else if (!this.f52897l) {
            return;
        }
        if (this.f52898m != 0) {
            throw C4250ch.m46849a(null, null);
        }
        if (this.f52899n != 0) {
            throw C4250ch.m46849a(null, null);
        }
        m45844a(c5353zg, m45848e(c5353zg));
        if (this.f52901p) {
            c5353zg.m54482d((int) this.f52902q);
        }
    }

    /* JADX INFO: renamed from: c */
    private int m45846c(C5353zg c5353zg) throws C4250ch {
        int iM54476b = c5353zg.m54476b();
        AbstractC4118a.b bVarM45717a = AbstractC4118a.m45717a(c5353zg, true);
        this.f52906u = bVarM45717a.f52795c;
        this.f52903r = bVarM45717a.f52793a;
        this.f52905t = bVarM45717a.f52794b;
        return iM54476b - c5353zg.m54476b();
    }

    /* JADX INFO: renamed from: d */
    private void m45847d(C5353zg c5353zg) {
        int iM54469a = c5353zg.m54469a(3);
        this.f52900o = iM54469a;
        if (iM54469a == 0) {
            c5353zg.m54482d(8);
            return;
        }
        if (iM54469a == 1) {
            c5353zg.m54482d(9);
            return;
        }
        if (iM54469a == 3 || iM54469a == 4 || iM54469a == 5) {
            c5353zg.m54482d(6);
        } else {
            if (iM54469a != 6 && iM54469a != 7) {
                throw new IllegalStateException();
            }
            c5353zg.m54482d(1);
        }
    }

    /* JADX INFO: renamed from: e */
    private int m45848e(C5353zg c5353zg) throws C4250ch {
        int iM54469a;
        if (this.f52900o != 0) {
            throw C4250ch.m46849a(null, null);
        }
        int i3 = 0;
        do {
            iM54469a = c5353zg.m54469a(8);
            i3 += iM54469a;
        } while (iM54469a == 255);
        return i3;
    }

    /* JADX INFO: renamed from: f */
    private void m45849f(C5353zg c5353zg) throws C4250ch {
        boolean zM54485f;
        int iM54469a = c5353zg.m54469a(1);
        int iM54469a2 = iM54469a == 1 ? c5353zg.m54469a(1) : 0;
        this.f52898m = iM54469a2;
        if (iM54469a2 != 0) {
            throw C4250ch.m46849a(null, null);
        }
        if (iM54469a == 1) {
            m45842a(c5353zg);
        }
        if (!c5353zg.m54485f()) {
            throw C4250ch.m46849a(null, null);
        }
        this.f52899n = c5353zg.m54469a(6);
        int iM54469a3 = c5353zg.m54469a(4);
        int iM54469a4 = c5353zg.m54469a(3);
        if (iM54469a3 != 0 || iM54469a4 != 0) {
            throw C4250ch.m46849a(null, null);
        }
        if (iM54469a == 0) {
            int iM54483e = c5353zg.m54483e();
            int iM45846c = m45846c(c5353zg);
            c5353zg.m54480c(iM54483e);
            byte[] bArr = new byte[(iM45846c + 7) / 8];
            c5353zg.m54475a(bArr, 0, iM45846c);
            C4318e9 c4318e9M47549a = new C4318e9.b().m47554c(this.f52890e).m47560f(MimeTypes.AUDIO_AAC).m47546a(this.f52906u).m47553c(this.f52905t).m47568n(this.f52903r).m47547a(Collections.singletonList(bArr)).m47558e(this.f52886a).m47549a();
            if (!c4318e9M47549a.equals(this.f52891f)) {
                this.f52891f = c4318e9M47549a;
                this.f52904s = 1024000000 / ((long) c4318e9M47549a.f54128A);
                this.f52889d.mo46621a(c4318e9M47549a);
            }
        } else {
            c5353zg.m54482d(((int) m45842a(c5353zg)) - m45846c(c5353zg));
        }
        m45847d(c5353zg);
        boolean zM54485f2 = c5353zg.m54485f();
        this.f52901p = zM54485f2;
        this.f52902q = 0L;
        if (zM54485f2) {
            if (iM54469a == 1) {
                this.f52902q = m45842a(c5353zg);
            } else {
                do {
                    zM54485f = c5353zg.m54485f();
                    this.f52902q = (this.f52902q << 8) + ((long) c5353zg.m54469a(8));
                } while (zM54485f);
            }
        }
        if (c5353zg.m54485f()) {
            c5353zg.m54482d(8);
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f52892g = 0;
        this.f52896k = C16907C.TIME_UNSET;
        this.f52897l = false;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f52896k = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) throws C4250ch {
        AbstractC4198b1.m46368b(this.f52889d);
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f52892g;
            if (i3 != 0) {
                if (i3 == 1) {
                    int iM46111w = c4177ah.m46111w();
                    if ((iM46111w & 224) == 224) {
                        this.f52895j = iM46111w;
                        this.f52892g = 2;
                    } else if (iM46111w != 86) {
                        this.f52892g = 0;
                    }
                } else if (i3 == 2) {
                    int iM46111w2 = ((this.f52895j & (-225)) << 8) | c4177ah.m46111w();
                    this.f52894i = iM46111w2;
                    if (iM46111w2 > this.f52887b.m46087c().length) {
                        m45843a(this.f52894i);
                    }
                    this.f52893h = 0;
                    this.f52892g = 3;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c4177ah.m46076a(), this.f52894i - this.f52893h);
                    c4177ah.m46083a(this.f52888c.f60903a, this.f52893h, iMin);
                    int i4 = this.f52893h + iMin;
                    this.f52893h = i4;
                    if (i4 == this.f52894i) {
                        this.f52888c.m54480c(0);
                        m45845b(this.f52888c);
                        this.f52892g = 0;
                    }
                }
            } else if (c4177ah.m46111w() == 86) {
                this.f52892g = 1;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f52889d = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
        this.f52890e = dVar.m47384b();
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
