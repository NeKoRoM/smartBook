package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class na1 implements jq1 {

    /* JADX INFO: renamed from: a */
    private k80 f155854a;

    /* JADX INFO: renamed from: b */
    private jy1 f155855b;

    /* JADX INFO: renamed from: c */
    private ty1 f155856c;

    public na1(String str) {
        this.f155854a = new k80.C21912a().m138037e(str).m138026a();
    }

    @Override // com.yandex.mobile.ads.impl.jq1
    /* JADX INFO: renamed from: a */
    public final void mo136060a(ca1 ca1Var) {
        jy1 jy1Var = this.f155855b;
        if (jy1Var == null) {
            throw new IllegalStateException();
        }
        int i3 = u12.f159069a;
        long jM137877b = jy1Var.m137877b();
        long jM137879c = this.f155855b.m137879c();
        if (jM137877b == C16907C.TIME_UNSET || jM137879c == C16907C.TIME_UNSET) {
            return;
        }
        k80 k80Var = this.f155854a;
        if (jM137879c != k80Var.f154459q) {
            k80 k80VarM138026a = k80Var.m137954a().m138019a(jM137879c).m138026a();
            this.f155854a = k80VarM138026a;
            this.f155856c.mo136066a(k80VarM138026a);
        }
        int iM134753a = ca1Var.m134753a();
        this.f155856c.mo136064a(iM134753a, ca1Var);
        this.f155856c.mo136065a(jM137877b, 1, iM134753a, 0, null);
    }

    @Override // com.yandex.mobile.ads.impl.jq1
    /* JADX INFO: renamed from: a */
    public final void mo136061a(jy1 jy1Var, i40 i40Var, g02.C21638d c21638d) {
        this.f155855b = jy1Var;
        c21638d.m136512a();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 5);
        this.f155856c = ty1VarMo135627a;
        ty1VarMo135627a.mo136066a(this.f155854a);
    }
}
