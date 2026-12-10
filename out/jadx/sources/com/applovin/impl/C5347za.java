package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: com.applovin.impl.za */
/* JADX INFO: loaded from: classes9.dex */
public final class C5347za implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: b */
    private InterfaceC4883qo f60876b;

    /* JADX INFO: renamed from: c */
    private boolean f60877c;

    /* JADX INFO: renamed from: e */
    private int f60879e;

    /* JADX INFO: renamed from: f */
    private int f60880f;

    /* JADX INFO: renamed from: a */
    private final C4177ah f60875a = new C4177ah(10);

    /* JADX INFO: renamed from: d */
    private long f60878d = C16907C.TIME_UNSET;

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f60877c = false;
        this.f60878d = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f60877c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f60878d = j3;
        }
        this.f60879e = 0;
        this.f60880f = 0;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f60876b);
        if (this.f60877c) {
            int iM46076a = c4177ah.m46076a();
            int i3 = this.f60880f;
            if (i3 < 10) {
                int iMin = Math.min(iM46076a, 10 - i3);
                System.arraycopy(c4177ah.m46087c(), c4177ah.m46088d(), this.f60875a.m46087c(), this.f60880f, iMin);
                if (this.f60880f + iMin == 10) {
                    this.f60875a.m46093f(0);
                    if (73 != this.f60875a.m46111w() || 68 != this.f60875a.m46111w() || 51 != this.f60875a.m46111w()) {
                        AbstractC4791oc.m50452d("Id3Reader", "Discarding invalid ID3 tag");
                        this.f60877c = false;
                        return;
                    } else {
                        this.f60875a.m46095g(3);
                        this.f60879e = this.f60875a.m46110v() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM46076a, this.f60879e - this.f60880f);
            this.f60876b.mo46618a(c4177ah, iMin2);
            this.f60880f += iMin2;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 5);
        this.f60876b = interfaceC4883qoMo46151a;
        interfaceC4883qoMo46151a.mo46621a(new C4318e9.b().m47554c(dVar.m47384b()).m47560f(MimeTypes.APPLICATION_ID3).m47549a());
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
        int i3;
        AbstractC4198b1.m46368b(this.f60876b);
        if (this.f60877c && (i3 = this.f60879e) != 0 && this.f60880f == i3) {
            long j3 = this.f60878d;
            if (j3 != C16907C.TIME_UNSET) {
                this.f60876b.mo46617a(j3, 1, i3, 0, null);
            }
            this.f60877c = false;
        }
    }
}
