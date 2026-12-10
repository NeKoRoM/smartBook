package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ac */
/* JADX INFO: loaded from: classes2.dex */
public final class C23969ac implements InterfaceC24489u4, InterfaceC24150h5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24150h5
    /* JADX INFO: renamed from: a */
    public final InterfaceC23632Ma mo144703a(Context context, C23937Z4 c23937z4, C23384C4 c23384c4, C23401Cl c23401Cl) {
        return new C24076ec(context, c23401Cl.m144049e(), c23937z4, c23384c4, C24235ka.f165164C.m145386r(), C24235ka.f165164C.m145375f(), new C23876Wf(c23401Cl));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24489u4
    /* JADX INFO: renamed from: a */
    public final InterfaceC24463t4 mo144033a(Context context, C24282m5 c24282m5, C24068e4 c24068e4, C23409D4 c23409d4) {
        C23780Sf c23780Sf;
        C24023cc c24023cc = new C24023cc(c24068e4.f164638b, c24068e4.f164637a);
        C23804Tf c23804Tf = new C23804Tf(this);
        synchronized (c24282m5) {
            c23780Sf = (C23780Sf) c24282m5.m145451a(c24023cc, c23409d4, c23804Tf, c24282m5.f165295a);
        }
        return new C23996bc(context, c23780Sf);
    }
}
