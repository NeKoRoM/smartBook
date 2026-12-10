package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.l7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C4574l7 implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final List f56037a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4883qo[] f56038b;

    /* JADX INFO: renamed from: c */
    private boolean f56039c;

    /* JADX INFO: renamed from: d */
    private int f56040d;

    /* JADX INFO: renamed from: e */
    private int f56041e;

    /* JADX INFO: renamed from: f */
    private long f56042f = C16907C.TIME_UNSET;

    public C4574l7(List list) {
        this.f56037a = list;
        this.f56038b = new InterfaceC4883qo[list.size()];
    }

    /* JADX INFO: renamed from: a */
    private boolean m49461a(C4177ah c4177ah, int i3) {
        if (c4177ah.m46076a() == 0) {
            return false;
        }
        if (c4177ah.m46111w() != i3) {
            this.f56039c = false;
        }
        this.f56040d--;
        return this.f56039c;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f56039c = false;
        this.f56042f = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f56039c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f56042f = j3;
        }
        this.f56041e = 0;
        this.f56040d = 2;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        if (this.f56039c) {
            if (this.f56040d != 2 || m49461a(c4177ah, 32)) {
                if (this.f56040d != 1 || m49461a(c4177ah, 0)) {
                    int iM46088d = c4177ah.m46088d();
                    int iM46076a = c4177ah.m46076a();
                    for (InterfaceC4883qo interfaceC4883qo : this.f56038b) {
                        c4177ah.m46093f(iM46088d);
                        interfaceC4883qo.mo46618a(c4177ah, iM46076a);
                    }
                    this.f56041e += iM46076a;
                }
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        for (int i3 = 0; i3 < this.f56038b.length; i3++) {
            InterfaceC4297dp.a aVar = (InterfaceC4297dp.a) this.f56037a.get(i3);
            dVar.m47383a();
            InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 3);
            interfaceC4883qoMo46151a.mo46621a(new C4318e9.b().m47554c(dVar.m47384b()).m47560f(MimeTypes.APPLICATION_DVBSUBS).m47547a(Collections.singletonList(aVar.f54027c)).m47558e(aVar.f54025a).m47549a());
            this.f56038b[i3] = interfaceC4883qoMo46151a;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
        if (this.f56039c) {
            if (this.f56042f != C16907C.TIME_UNSET) {
                for (InterfaceC4883qo interfaceC4883qo : this.f56038b) {
                    interfaceC4883qo.mo46617a(this.f56042f, 1, this.f56041e, 0, null);
                }
            }
            this.f56039c = false;
        }
    }
}
