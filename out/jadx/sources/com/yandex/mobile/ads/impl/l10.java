package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class l10 implements p10 {

    /* JADX INFO: renamed from: a */
    private final List<g02.C21635a> f154847a;

    /* JADX INFO: renamed from: b */
    private final ty1[] f154848b;

    /* JADX INFO: renamed from: c */
    private boolean f154849c;

    /* JADX INFO: renamed from: d */
    private int f154850d;

    /* JADX INFO: renamed from: e */
    private int f154851e;

    /* JADX INFO: renamed from: f */
    private long f154852f = C16907C.TIME_UNSET;

    public l10(List<g02.C21635a> list) {
        this.f154847a = list;
        this.f154848b = new ty1[list.size()];
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f154849c = false;
        this.f154852f = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f154849c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f154852f = j3;
        }
        this.f154851e = 0;
        this.f154850d = 2;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        if (this.f154849c) {
            if (this.f154850d == 2) {
                if (ca1Var.m134753a() == 0) {
                    return;
                }
                if (ca1Var.m134782t() != 32) {
                    this.f154849c = false;
                }
                this.f154850d--;
                if (!this.f154849c) {
                    return;
                }
            }
            if (this.f154850d == 1) {
                if (ca1Var.m134753a() == 0) {
                    return;
                }
                if (ca1Var.m134782t() != 0) {
                    this.f154849c = false;
                }
                this.f154850d--;
                if (!this.f154849c) {
                    return;
                }
            }
            int iM134763d = ca1Var.m134763d();
            int iM134753a = ca1Var.m134753a();
            for (ty1 ty1Var : this.f154848b) {
                ca1Var.m134766e(iM134763d);
                ty1Var.mo136064a(iM134753a, ca1Var);
            }
            this.f154851e += iM134753a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        for (int i3 = 0; i3 < this.f154848b.length; i3++) {
            g02.C21635a c21635a = this.f154847a.get(i3);
            c21638d.m136512a();
            ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 3);
            ty1VarMo135627a.mo136066a(new k80.C21912a().m138031b(c21638d.m136513b()).m138037e(MimeTypes.APPLICATION_DVBSUBS).m138024a(Collections.singletonList(c21635a.f152586b)).m138035d(c21635a.f152585a).m138026a());
            this.f154848b[i3] = ty1VarMo135627a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
        if (this.f154849c) {
            if (this.f154852f != C16907C.TIME_UNSET) {
                for (ty1 ty1Var : this.f154848b) {
                    ty1Var.mo136065a(this.f154852f, 1, this.f154851e, 0, null);
                }
            }
            this.f154849c = false;
        }
    }
}
