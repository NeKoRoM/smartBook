package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.vp */
/* JADX INFO: loaded from: classes11.dex */
final class C5214vp {

    /* JADX INFO: renamed from: a */
    private final List f59872a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4883qo[] f59873b;

    public C5214vp(List list) {
        this.f59872a = list;
        this.f59873b = new InterfaceC4883qo[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m53225a(long j3, C4177ah c4177ah) {
        if (c4177ah.m46076a() < 9) {
            return;
        }
        int iM46098j = c4177ah.m46098j();
        int iM46098j2 = c4177ah.m46098j();
        int iM46111w = c4177ah.m46111w();
        if (iM46098j == 434 && iM46098j2 == 1195456820 && iM46111w == 3) {
            AbstractC4236c3.m46759b(j3, c4177ah, this.f59873b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53226a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        for (int i3 = 0; i3 < this.f59873b.length; i3++) {
            dVar.m47383a();
            InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 3);
            C4318e9 c4318e9 = (C4318e9) this.f59872a.get(i3);
            String str = c4318e9.f54146m;
            AbstractC4198b1.m46367a(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            interfaceC4883qoMo46151a.mo46621a(new C4318e9.b().m47554c(dVar.m47384b()).m47560f(str).m47569o(c4318e9.f54138d).m47558e(c4318e9.f54137c).m47541a(c4318e9.f54132E).m47547a(c4318e9.f54148o).m47549a());
            this.f59873b[i3] = interfaceC4883qoMo46151a;
        }
    }
}
