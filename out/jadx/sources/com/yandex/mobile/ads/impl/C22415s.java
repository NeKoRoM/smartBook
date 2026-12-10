package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s */
/* JADX INFO: loaded from: classes14.dex */
public final class C22415s implements p10 {

    /* JADX INFO: renamed from: a */
    private final ba1 f158146a;

    /* JADX INFO: renamed from: b */
    private final ca1 f158147b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f158148c;

    /* JADX INFO: renamed from: d */
    private String f158149d;

    /* JADX INFO: renamed from: e */
    private ty1 f158150e;

    /* JADX INFO: renamed from: f */
    private int f158151f;

    /* JADX INFO: renamed from: g */
    private int f158152g;

    /* JADX INFO: renamed from: h */
    private boolean f158153h;

    /* JADX INFO: renamed from: i */
    private long f158154i;

    /* JADX INFO: renamed from: j */
    private k80 f158155j;

    /* JADX INFO: renamed from: k */
    private int f158156k;

    /* JADX INFO: renamed from: l */
    private long f158157l;

    public C22415s() {
        this(null);
    }

    public C22415s(@Nullable String str) {
        byte[] bArr = new byte[128];
        this.f158146a = new ba1(bArr);
        this.f158147b = new ca1(bArr);
        this.f158151f = 0;
        this.f158157l = C16907C.TIME_UNSET;
        this.f158148c = str;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f158151f = 0;
        this.f158152g = 0;
        this.f158153h = false;
        this.f158157l = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f158157l = j3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        if (this.f158150e == null) {
            throw new IllegalStateException();
        }
        while (ca1Var.m134753a() > 0) {
            int i3 = this.f158151f;
            if (i3 == 0) {
                while (ca1Var.m134753a() > 0) {
                    if (this.f158153h) {
                        int iM134782t = ca1Var.m134782t();
                        if (iM134782t == 119) {
                            this.f158153h = false;
                            this.f158151f = 1;
                            this.f158147b.m134762c()[0] = Ascii.f52493VT;
                            this.f158147b.m134762c()[1] = 119;
                            this.f158152g = 2;
                            break;
                        }
                        this.f158153h = iM134782t == 11;
                    } else {
                        this.f158153h = ca1Var.m134782t() == 11;
                    }
                }
            } else if (i3 == 1) {
                byte[] bArrM134762c = this.f158147b.m134762c();
                int iMin = Math.min(ca1Var.m134753a(), 128 - this.f158152g);
                ca1Var.m134758a(bArrM134762c, this.f158152g, iMin);
                int i4 = this.f158152g + iMin;
                this.f158152g = i4;
                if (i4 == 128) {
                    this.f158146a.m134272c(0);
                    C22473t.a aVarM140912a = C22473t.m140912a(this.f158146a);
                    k80 k80Var = this.f158155j;
                    if (k80Var == null || aVarM140912a.f158545c != k80Var.f154468z || aVarM140912a.f158544b != k80Var.f154437A || !u12.m141302a(aVarM140912a.f158543a, k80Var.f154455m)) {
                        k80 k80VarM138026a = new k80.C21912a().m138031b(this.f158149d).m138037e(aVarM140912a.f158543a).m138032c(aVarM140912a.f158545c).m138044l(aVarM140912a.f158544b).m138035d(this.f158148c).m138026a();
                        this.f158155j = k80VarM138026a;
                        this.f158150e.mo136066a(k80VarM138026a);
                    }
                    this.f158156k = aVarM140912a.f158546d;
                    this.f158154i = (((long) aVarM140912a.f158547e) * 1000000) / ((long) this.f158155j.f154437A);
                    this.f158147b.m134766e(0);
                    this.f158150e.mo136064a(128, this.f158147b);
                    this.f158151f = 2;
                }
            } else if (i3 == 2) {
                int iMin2 = Math.min(ca1Var.m134753a(), this.f158156k - this.f158152g);
                this.f158150e.mo136064a(iMin2, ca1Var);
                int i5 = this.f158152g + iMin2;
                this.f158152g = i5;
                int i6 = this.f158156k;
                if (i5 == i6) {
                    long j3 = this.f158157l;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f158150e.mo136065a(j3, 1, i6, 0, null);
                        this.f158157l += this.f158154i;
                    }
                    this.f158151f = 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f158149d = c21638d.m136513b();
        this.f158150e = i40Var.mo135627a(c21638d.m136514c(), 1);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
