package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class t12 {

    /* JADX INFO: renamed from: a */
    private final List<k80> f158561a;

    /* JADX INFO: renamed from: b */
    private final ty1[] f158562b;

    public t12(List<k80> list) {
        this.f158561a = list;
        this.f158562b = new ty1[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public final void m140929a(long j3, ca1 ca1Var) {
        if (ca1Var.m134753a() < 9) {
            return;
        }
        int iM134770h = ca1Var.m134770h();
        int iM134770h2 = ca1Var.m134770h();
        int iM134782t = ca1Var.m134782t();
        if (iM134770h == 434 && iM134770h2 == 1195456820 && iM134782t == 3) {
            C22845yl.m143262b(j3, ca1Var, this.f158562b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140930a(i40 i40Var, g02.C21638d c21638d) {
        for (int i3 = 0; i3 < this.f158562b.length; i3++) {
            c21638d.m136512a();
            ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 3);
            k80 k80Var = this.f158561a.get(i3);
            String str = k80Var.f154455m;
            C21988le.m138530a("Invalid closed caption mime type provided: " + str, MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str));
            ty1VarMo135627a.mo136066a(new k80.C21912a().m138031b(c21638d.m136513b()).m138037e(str).m138045m(k80Var.f154447e).m138035d(k80Var.f154446d).m138018a(k80Var.f154441E).m138024a(k80Var.f154457o).m138026a());
            this.f158562b[i3] = ty1VarMo135627a;
        }
    }
}
