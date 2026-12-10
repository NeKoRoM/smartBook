package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hi */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC21736hi implements InterfaceC21568et {

    /* JADX INFO: renamed from: a */
    private final boolean f153215a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<uz1> f153216b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c */
    private int f153217c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21884jt f153218d;

    protected AbstractC21736hi(boolean z2) {
        this.f153215a = z2;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final void mo135983a(uz1 uz1Var) {
        uz1Var.getClass();
        if (this.f153216b.contains(uz1Var)) {
            return;
        }
        this.f153216b.add(uz1Var);
        this.f153217c++;
    }

    /* JADX INFO: renamed from: b */
    protected final void m137023b(C21884jt c21884jt) {
        for (int i3 = 0; i3 < this.f153217c; i3++) {
            this.f153216b.get(i3).getClass();
        }
    }

    /* JADX INFO: renamed from: c */
    protected final void m137024c(int i3) {
        C21884jt c21884jt = this.f153218d;
        int i4 = u12.f159069a;
        for (int i5 = 0; i5 < this.f153217c; i5++) {
            this.f153216b.get(i5).mo141241a(c21884jt, this.f153215a, i3);
        }
    }

    /* JADX INFO: renamed from: c */
    protected final void m137025c(C21884jt c21884jt) {
        this.f153218d = c21884jt;
        for (int i3 = 0; i3 < this.f153217c; i3++) {
            this.f153216b.get(i3).mo141243b(c21884jt, this.f153215a);
        }
    }

    /* JADX INFO: renamed from: e */
    protected final void m137026e() {
        C21884jt c21884jt = this.f153218d;
        int i3 = u12.f159069a;
        for (int i4 = 0; i4 < this.f153217c; i4++) {
            this.f153216b.get(i4).mo141240a(c21884jt, this.f153215a);
        }
        this.f153218d = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public /* synthetic */ Map getResponseHeaders() {
        return ck2.m134962a(this);
    }
}
