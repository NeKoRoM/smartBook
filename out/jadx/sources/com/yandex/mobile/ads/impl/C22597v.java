package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C22597v implements p10 {

    /* JADX INFO: renamed from: a */
    private final ba1 f159651a;

    /* JADX INFO: renamed from: b */
    private final ca1 f159652b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f159653c;

    /* JADX INFO: renamed from: d */
    private String f159654d;

    /* JADX INFO: renamed from: e */
    private ty1 f159655e;

    /* JADX INFO: renamed from: f */
    private int f159656f;

    /* JADX INFO: renamed from: g */
    private int f159657g;

    /* JADX INFO: renamed from: h */
    private boolean f159658h;

    /* JADX INFO: renamed from: i */
    private boolean f159659i;

    /* JADX INFO: renamed from: j */
    private long f159660j;

    /* JADX INFO: renamed from: k */
    private k80 f159661k;

    /* JADX INFO: renamed from: l */
    private int f159662l;

    /* JADX INFO: renamed from: m */
    private long f159663m;

    public C22597v() {
        this(null);
    }

    public C22597v(@Nullable String str) {
        byte[] bArr = new byte[16];
        this.f159651a = new ba1(bArr);
        this.f159652b = new ca1(bArr);
        this.f159656f = 0;
        this.f159657g = 0;
        this.f159658h = false;
        this.f159659i = false;
        this.f159663m = C16907C.TIME_UNSET;
        this.f159653c = str;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f159656f = 0;
        this.f159657g = 0;
        this.f159658h = false;
        this.f159659i = false;
        this.f159663m = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f159663m = j3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        if (this.f159655e == null) {
            throw new IllegalStateException();
        }
        while (ca1Var.m134753a() > 0) {
            int i3 = this.f159656f;
            if (i3 == 0) {
                while (ca1Var.m134753a() > 0) {
                    if (this.f159658h) {
                        int iM134782t = ca1Var.m134782t();
                        this.f159658h = iM134782t == 172;
                        if (iM134782t == 64 || iM134782t == 65) {
                            this.f159659i = iM134782t == 65;
                            this.f159656f = 1;
                            this.f159652b.m134762c()[0] = -84;
                            this.f159652b.m134762c()[1] = (byte) (this.f159659i ? 65 : 64);
                            this.f159657g = 2;
                            break;
                        }
                    } else {
                        this.f159658h = ca1Var.m134782t() == 172;
                    }
                }
            } else if (i3 == 1) {
                byte[] bArrM134762c = this.f159652b.m134762c();
                int iMin = Math.min(ca1Var.m134753a(), 16 - this.f159657g);
                ca1Var.m134758a(bArrM134762c, this.f159657g, iMin);
                int i4 = this.f159657g + iMin;
                this.f159657g = i4;
                if (i4 == 16) {
                    this.f159651a.m134272c(0);
                    C22665w.a aVarM142270a = C22665w.m142270a(this.f159651a);
                    k80 k80Var = this.f159661k;
                    if (k80Var == null || 2 != k80Var.f154468z || aVarM142270a.f160369a != k80Var.f154437A || !"audio/ac4".equals(k80Var.f154455m)) {
                        k80 k80VarM138026a = new k80.C21912a().m138031b(this.f159654d).m138037e("audio/ac4").m138032c(2).m138044l(aVarM142270a.f160369a).m138035d(this.f159653c).m138026a();
                        this.f159661k = k80VarM138026a;
                        this.f159655e.mo136066a(k80VarM138026a);
                    }
                    this.f159662l = aVarM142270a.f160370b;
                    this.f159660j = (((long) aVarM142270a.f160371c) * 1000000) / ((long) this.f159661k.f154437A);
                    this.f159652b.m134766e(0);
                    this.f159655e.mo136064a(16, this.f159652b);
                    this.f159656f = 2;
                }
            } else if (i3 == 2) {
                int iMin2 = Math.min(ca1Var.m134753a(), this.f159662l - this.f159657g);
                this.f159655e.mo136064a(iMin2, ca1Var);
                int i5 = this.f159657g + iMin2;
                this.f159657g = i5;
                int i6 = this.f159662l;
                if (i5 == i6) {
                    long j3 = this.f159663m;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f159655e.mo136065a(j3, 1, i6, 0, null);
                        this.f159663m += this.f159660j;
                    }
                    this.f159656f = 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f159654d = c21638d.m136513b();
        this.f159655e = i40Var.mo135627a(c21638d.m136514c(), 1);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
