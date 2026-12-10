package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes2.dex */
public final class kq1 implements g02 {

    /* JADX INFO: renamed from: a */
    private final jq1 f154755a;

    /* JADX INFO: renamed from: b */
    private final ca1 f154756b = new ca1(32);

    /* JADX INFO: renamed from: c */
    private int f154757c;

    /* JADX INFO: renamed from: d */
    private int f154758d;

    /* JADX INFO: renamed from: e */
    private boolean f154759e;

    /* JADX INFO: renamed from: f */
    private boolean f154760f;

    public kq1(jq1 jq1Var) {
        this.f154755a = jq1Var;
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136507a() {
        this.f154760f = true;
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136508a(int i3, ca1 ca1Var) {
        int iM134763d;
        boolean z2 = (i3 & 1) != 0;
        if (z2) {
            iM134763d = ca1Var.m134763d() + ca1Var.m134782t();
        } else {
            iM134763d = -1;
        }
        if (this.f154760f) {
            if (!z2) {
                return;
            }
            this.f154760f = false;
            ca1Var.m134766e(iM134763d);
            this.f154758d = 0;
        }
        while (ca1Var.m134753a() > 0) {
            int i4 = this.f154758d;
            if (i4 < 3) {
                if (i4 == 0) {
                    int iM134782t = ca1Var.m134782t();
                    ca1Var.m134766e(ca1Var.m134763d() - 1);
                    if (iM134782t == 255) {
                        this.f154760f = true;
                        return;
                    }
                }
                int iMin = Math.min(ca1Var.m134753a(), 3 - this.f154758d);
                ca1Var.m134758a(this.f154756b.m134762c(), this.f154758d, iMin);
                int i5 = this.f154758d + iMin;
                this.f154758d = i5;
                if (i5 == 3) {
                    this.f154756b.m134766e(0);
                    this.f154756b.m134764d(3);
                    this.f154756b.m134768f(1);
                    int iM134782t2 = this.f154756b.m134782t();
                    int iM134782t3 = this.f154756b.m134782t();
                    this.f154759e = (iM134782t2 & 128) != 0;
                    this.f154757c = (((iM134782t2 & 15) << 8) | iM134782t3) + 3;
                    int iM134759b = this.f154756b.m134759b();
                    int i6 = this.f154757c;
                    if (iM134759b < i6) {
                        this.f154756b.m134755a(Math.min(4098, Math.max(i6, this.f154756b.m134759b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(ca1Var.m134753a(), this.f154757c - this.f154758d);
                ca1Var.m134758a(this.f154756b.m134762c(), this.f154758d, iMin2);
                int i7 = this.f154758d + iMin2;
                this.f154758d = i7;
                int i8 = this.f154757c;
                if (i7 != i8) {
                    continue;
                } else {
                    if (this.f154759e) {
                        if (u12.m141278a(this.f154757c, this.f154756b.m134762c()) != 0) {
                            this.f154760f = true;
                            return;
                        }
                        this.f154756b.m134764d(this.f154757c - 4);
                    } else {
                        this.f154756b.m134764d(i8);
                    }
                    this.f154756b.m134766e(0);
                    this.f154755a.mo136060a(this.f154756b);
                    this.f154758d = 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136509a(jy1 jy1Var, i40 i40Var, g02.C21638d c21638d) {
        this.f154755a.mo136061a(jy1Var, i40Var, c21638d);
        this.f154760f = true;
    }
}
