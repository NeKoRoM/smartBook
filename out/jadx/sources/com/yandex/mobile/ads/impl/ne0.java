package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes11.dex */
public final class ne0 implements p10 {

    /* JADX INFO: renamed from: b */
    private ty1 f155883b;

    /* JADX INFO: renamed from: c */
    private boolean f155884c;

    /* JADX INFO: renamed from: e */
    private int f155886e;

    /* JADX INFO: renamed from: f */
    private int f155887f;

    /* JADX INFO: renamed from: a */
    private final ca1 f155882a = new ca1(10);

    /* JADX INFO: renamed from: d */
    private long f155885d = C16907C.TIME_UNSET;

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f155884c = false;
        this.f155885d = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f155884c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f155885d = j3;
        }
        this.f155886e = 0;
        this.f155887f = 0;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        if (this.f155883b == null) {
            throw new IllegalStateException();
        }
        if (this.f155884c) {
            int iM134753a = ca1Var.m134753a();
            int i3 = this.f155887f;
            if (i3 < 10) {
                int iMin = Math.min(iM134753a, 10 - i3);
                System.arraycopy(ca1Var.m134762c(), ca1Var.m134763d(), this.f155882a.m134762c(), this.f155887f, iMin);
                if (this.f155887f + iMin == 10) {
                    this.f155882a.m134766e(0);
                    if (73 != this.f155882a.m134782t() || 68 != this.f155882a.m134782t() || 51 != this.f155882a.m134782t()) {
                        oo0.m139506d("Id3Reader", "Discarding invalid ID3 tag");
                        this.f155884c = false;
                        return;
                    } else {
                        this.f155882a.m134768f(3);
                        this.f155886e = this.f155882a.m134781s() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM134753a, this.f155886e - this.f155887f);
            this.f155883b.mo136064a(iMin2, ca1Var);
            this.f155887f += iMin2;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 5);
        this.f155883b = ty1VarMo135627a;
        ty1VarMo135627a.mo136066a(new k80.C21912a().m138031b(c21638d.m136513b()).m138037e(MimeTypes.APPLICATION_ID3).m138026a());
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
        int i3;
        ty1 ty1Var = this.f155883b;
        if (ty1Var == null) {
            throw new IllegalStateException();
        }
        if (this.f155884c && (i3 = this.f155886e) != 0 && this.f155887f == i3) {
            long j3 = this.f155885d;
            if (j3 != C16907C.TIME_UNSET) {
                ty1Var.mo136065a(j3, 1, i3, 0, null);
            }
            this.f155884c = false;
        }
    }
}
