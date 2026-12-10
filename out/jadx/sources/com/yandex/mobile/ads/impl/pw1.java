package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class pw1 extends AbstractC21504dw implements kw1 {

    /* JADX INFO: renamed from: d */
    @Nullable
    private kw1 f156995d;

    /* JADX INFO: renamed from: e */
    private long f156996e;

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        kw1 kw1Var = this.f156995d;
        kw1Var.getClass();
        return kw1Var.mo135110a();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        kw1 kw1Var = this.f156995d;
        kw1Var.getClass();
        return kw1Var.mo135111a(j3 - this.f156996e);
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        kw1 kw1Var = this.f156995d;
        kw1Var.getClass();
        return kw1Var.mo135112a(i3) + this.f156996e;
    }

    /* JADX INFO: renamed from: a */
    public final void m139912a(long j3, kw1 kw1Var, long j4) {
        this.f151690c = j3;
        this.f156995d = kw1Var;
        if (j4 != Long.MAX_VALUE) {
            j3 = j4;
        }
        this.f156996e = j3;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        kw1 kw1Var = this.f156995d;
        kw1Var.getClass();
        return kw1Var.mo135113b(j3 - this.f156996e);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21348bk
    /* JADX INFO: renamed from: b */
    public final void mo134512b() {
        super.mo134512b();
        this.f156995d = null;
    }
}
