package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.nj */
/* JADX INFO: loaded from: classes13.dex */
public final class C4761nj {

    /* JADX INFO: renamed from: a */
    private final List f56956a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4883qo[] f56957b;

    public C4761nj(List list) {
        this.f56956a = list;
        this.f56957b = new InterfaceC4883qo[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public void m50284a(long j3, C4177ah c4177ah) {
        AbstractC4236c3.m46758a(j3, c4177ah, this.f56957b);
    }

    /* JADX INFO: renamed from: a */
    public void m50285a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        for (int i3 = 0; i3 < this.f56957b.length; i3++) {
            dVar.m47383a();
            InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 3);
            C4318e9 c4318e9 = (C4318e9) this.f56956a.get(i3);
            String str = c4318e9.f54146m;
            AbstractC4198b1.m46367a(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            String strM47384b = c4318e9.f54135a;
            if (strM47384b == null) {
                strM47384b = dVar.m47384b();
            }
            interfaceC4883qoMo46151a.mo46621a(new C4318e9.b().m47554c(strM47384b).m47560f(str).m47569o(c4318e9.f54138d).m47558e(c4318e9.f54137c).m47541a(c4318e9.f54132E).m47547a(c4318e9.f54148o).m47549a());
            this.f56957b[i3] = interfaceC4883qoMo46151a;
        }
    }
}
