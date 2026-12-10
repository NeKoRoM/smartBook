package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class qq1 {

    /* JADX INFO: renamed from: a */
    private final List<k80> f157416a;

    /* JADX INFO: renamed from: b */
    private final ty1[] f157417b;

    public qq1(List<k80> list) {
        this.f157416a = list;
        this.f157417b = new ty1[list.size()];
    }

    /* JADX INFO: renamed from: a */
    public final void m140135a(long j3, ca1 ca1Var) {
        C22845yl.m143261a(j3, ca1Var, this.f157417b);
    }

    /* JADX INFO: renamed from: a */
    public final void m140136a(i40 i40Var, g02.C21638d c21638d) {
        for (int i3 = 0; i3 < this.f157417b.length; i3++) {
            c21638d.m136512a();
            ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 3);
            k80 k80Var = this.f157416a.get(i3);
            String str = k80Var.f154455m;
            C21988le.m138530a("Invalid closed caption mime type provided: " + str, MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str));
            String strM136513b = k80Var.f154444b;
            if (strM136513b == null) {
                strM136513b = c21638d.m136513b();
            }
            ty1VarMo135627a.mo136066a(new k80.C21912a().m138031b(strM136513b).m138037e(str).m138045m(k80Var.f154447e).m138035d(k80Var.f154446d).m138018a(k80Var.f154441E).m138024a(k80Var.f154457o).m138026a());
            this.f157417b[i3] = ty1VarMo135627a;
        }
    }
}
