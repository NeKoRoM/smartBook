package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Wg */
/* JADX INFO: loaded from: classes2.dex */
public class C23877Wg implements InterfaceC24489u4, InterfaceC24150h5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC24489u4
    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC24463t4 mo144033a(@NonNull Context context, @NonNull C24282m5 c24282m5, @NonNull C24068e4 c24068e4, @NonNull C23409D4 c23409d4) {
        C23780Sf c23780Sf;
        C23937Z4 c23937z4 = new C23937Z4(c24068e4.f164638b, c24068e4.f164637a);
        C23804Tf c23804Tf = new C23804Tf(this);
        synchronized (c24282m5) {
            c23780Sf = (C23780Sf) c24282m5.m145451a(c23937z4, c23409d4, c23804Tf, c24282m5.f165295a);
        }
        return new C23756Rf(context, c23780Sf);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24150h5
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C24123g5 mo144703a(@NonNull Context context, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull C23401Cl c23401Cl) {
        return new C23901Xg(context, c23937z4, c23384c4, C24235ka.f165164C.m145375f(), c23401Cl.m144049e(), new C23876Wf(c23401Cl));
    }
}
