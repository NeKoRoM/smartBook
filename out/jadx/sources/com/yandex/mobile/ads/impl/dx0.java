package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class dx0 implements p10 {

    /* JADX INFO: renamed from: a */
    private final ca1 f151703a;

    /* JADX INFO: renamed from: b */
    private final ex0.C21573a f151704b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f151705c;

    /* JADX INFO: renamed from: d */
    private ty1 f151706d;

    /* JADX INFO: renamed from: e */
    private String f151707e;

    /* JADX INFO: renamed from: f */
    private int f151708f = 0;

    /* JADX INFO: renamed from: g */
    private int f151709g;

    /* JADX INFO: renamed from: h */
    private boolean f151710h;

    /* JADX INFO: renamed from: i */
    private boolean f151711i;

    /* JADX INFO: renamed from: j */
    private long f151712j;

    /* JADX INFO: renamed from: k */
    private int f151713k;

    /* JADX INFO: renamed from: l */
    private long f151714l;

    public dx0(@Nullable String str) {
        ca1 ca1Var = new ca1(4);
        this.f151703a = ca1Var;
        ca1Var.m134762c()[0] = -1;
        this.f151704b = new ex0.C21573a();
        this.f151714l = C16907C.TIME_UNSET;
        this.f151705c = str;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f151708f = 0;
        this.f151709g = 0;
        this.f151711i = false;
        this.f151714l = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f151714l = j3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        if (this.f151706d == null) {
            throw new IllegalStateException();
        }
        while (ca1Var.m134753a() > 0) {
            int i3 = this.f151708f;
            if (i3 == 0) {
                byte[] bArrM134762c = ca1Var.m134762c();
                int iM134763d = ca1Var.m134763d();
                int iM134765e = ca1Var.m134765e();
                while (true) {
                    if (iM134763d >= iM134765e) {
                        ca1Var.m134766e(iM134765e);
                        break;
                    }
                    byte b3 = bArrM134762c[iM134763d];
                    boolean z2 = (b3 & 255) == 255;
                    boolean z3 = this.f151711i && (b3 & 224) == 224;
                    this.f151711i = z2;
                    if (z3) {
                        ca1Var.m134766e(iM134763d + 1);
                        this.f151711i = false;
                        this.f151703a.m134762c()[1] = bArrM134762c[iM134763d];
                        this.f151709g = 2;
                        this.f151708f = 1;
                        break;
                    }
                    iM134763d++;
                }
            } else if (i3 == 1) {
                int iMin = Math.min(ca1Var.m134753a(), 4 - this.f151709g);
                ca1Var.m134758a(this.f151703a.m134762c(), this.f151709g, iMin);
                int i4 = this.f151709g + iMin;
                this.f151709g = i4;
                if (i4 >= 4) {
                    this.f151703a.m134766e(0);
                    if (this.f151704b.m136023a(this.f151703a.m134770h())) {
                        ex0.C21573a c21573a = this.f151704b;
                        this.f151713k = c21573a.f152192c;
                        if (!this.f151710h) {
                            this.f151712j = (((long) c21573a.f152196g) * 1000000) / ((long) c21573a.f152193d);
                            this.f151706d.mo136066a(new k80.C21912a().m138031b(this.f151707e).m138037e(this.f151704b.f152191b).m138040h(4096).m138032c(this.f151704b.f152194e).m138044l(this.f151704b.f152193d).m138035d(this.f151705c).m138026a());
                            this.f151710h = true;
                        }
                        this.f151703a.m134766e(0);
                        this.f151706d.mo136064a(4, this.f151703a);
                        this.f151708f = 2;
                    } else {
                        this.f151709g = 0;
                        this.f151708f = 1;
                    }
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(ca1Var.m134753a(), this.f151713k - this.f151709g);
                this.f151706d.mo136064a(iMin2, ca1Var);
                int i5 = this.f151709g + iMin2;
                this.f151709g = i5;
                int i6 = this.f151713k;
                if (i5 >= i6) {
                    long j3 = this.f151714l;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f151706d.mo136065a(j3, 1, i6, 0, null);
                        this.f151714l += this.f151712j;
                    }
                    this.f151709g = 0;
                    this.f151708f = 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f151707e = c21638d.m136513b();
        this.f151706d = i40Var.mo135627a(c21638d.m136514c(), 1);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
