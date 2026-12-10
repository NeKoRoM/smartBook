package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C4603m implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final C5353zg f56188a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f56189b;

    /* JADX INFO: renamed from: c */
    private final String f56190c;

    /* JADX INFO: renamed from: d */
    private String f56191d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4883qo f56192e;

    /* JADX INFO: renamed from: f */
    private int f56193f;

    /* JADX INFO: renamed from: g */
    private int f56194g;

    /* JADX INFO: renamed from: h */
    private boolean f56195h;

    /* JADX INFO: renamed from: i */
    private boolean f56196i;

    /* JADX INFO: renamed from: j */
    private long f56197j;

    /* JADX INFO: renamed from: k */
    private C4318e9 f56198k;

    /* JADX INFO: renamed from: l */
    private int f56199l;

    /* JADX INFO: renamed from: m */
    private long f56200m;

    public C4603m() {
        this(null);
    }

    public C4603m(String str) {
        C5353zg c5353zg = new C5353zg(new byte[16]);
        this.f56188a = c5353zg;
        this.f56189b = new C4177ah(c5353zg.f60903a);
        this.f56193f = 0;
        this.f56194g = 0;
        this.f56195h = false;
        this.f56196i = false;
        this.f56200m = C16907C.TIME_UNSET;
        this.f56190c = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m49619a(C4177ah c4177ah, byte[] bArr, int i3) {
        int iMin = Math.min(c4177ah.m46076a(), i3 - this.f56194g);
        c4177ah.m46083a(bArr, this.f56194g, iMin);
        int i4 = this.f56194g + iMin;
        this.f56194g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m49620b(C4177ah c4177ah) {
        while (true) {
            if (c4177ah.m46076a() <= 0) {
                return false;
            }
            if (this.f56195h) {
                int iM46111w = c4177ah.m46111w();
                this.f56195h = iM46111w == 172;
                if (iM46111w == 64 || iM46111w == 65) {
                    this.f56196i = iM46111w == 65;
                    return true;
                }
            } else {
                this.f56195h = c4177ah.m46111w() == 172;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m49621c() {
        this.f56188a.m54480c(0);
        AbstractC4741n.b bVarM50188a = AbstractC4741n.m50188a(this.f56188a);
        C4318e9 c4318e9 = this.f56198k;
        if (c4318e9 == null || bVarM50188a.f56833c != c4318e9.f54159z || bVarM50188a.f56832b != c4318e9.f54128A || !"audio/ac4".equals(c4318e9.f54146m)) {
            C4318e9 c4318e9M47549a = new C4318e9.b().m47554c(this.f56191d).m47560f("audio/ac4").m47553c(bVarM50188a.f56833c).m47568n(bVarM50188a.f56832b).m47558e(this.f56190c).m47549a();
            this.f56198k = c4318e9M47549a;
            this.f56192e.mo46621a(c4318e9M47549a);
        }
        this.f56199l = bVarM50188a.f56834d;
        this.f56197j = (((long) bVarM50188a.f56835e) * 1000000) / ((long) this.f56198k.f54128A);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f56193f = 0;
        this.f56194g = 0;
        this.f56195h = false;
        this.f56196i = false;
        this.f56200m = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f56200m = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f56192e);
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f56193f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(c4177ah.m46076a(), this.f56199l - this.f56194g);
                        this.f56192e.mo46618a(c4177ah, iMin);
                        int i4 = this.f56194g + iMin;
                        this.f56194g = i4;
                        int i5 = this.f56199l;
                        if (i4 == i5) {
                            long j3 = this.f56200m;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f56192e.mo46617a(j3, 1, i5, 0, null);
                                this.f56200m += this.f56197j;
                            }
                            this.f56193f = 0;
                        }
                    }
                } else if (m49619a(c4177ah, this.f56189b.m46087c(), 16)) {
                    m49621c();
                    this.f56189b.m46093f(0);
                    this.f56192e.mo46618a(this.f56189b, 16);
                    this.f56193f = 2;
                }
            } else if (m49620b(c4177ah)) {
                this.f56193f = 1;
                this.f56189b.m46087c()[0] = -84;
                this.f56189b.m46087c()[1] = (byte) (this.f56196i ? 65 : 64);
                this.f56194g = 2;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f56191d = dVar.m47384b();
        this.f56192e = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
