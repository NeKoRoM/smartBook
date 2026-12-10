package com.yandex.mobile.ads.impl;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C21767i3 {

    /* JADX INFO: renamed from: a */
    private final qf2 f153445a;

    private C21767i3(qf2 qf2Var) {
        this.f153445a = qf2Var;
    }

    /* JADX INFO: renamed from: a */
    public static C21767i3 m137206a(qf2 qf2Var) {
        if (qf2Var.m140058j().m135265c() != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        if (qf2Var.m140059k()) {
            throw new IllegalStateException("AdSession is finished");
        }
        C21767i3 c21767i3 = new C21767i3(qf2Var);
        qf2Var.m140058j().m135253a(c21767i3);
        return c21767i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m137207a() {
        if (this.f153445a.m140059k()) {
            throw new IllegalStateException("AdSession is finished");
        }
        if (!this.f153445a.m140060l()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (!this.f153445a.m140055g()) {
            try {
                this.f153445a.mo140051b();
            } catch (Exception unused) {
            }
        }
        if (this.f153445a.m140055g()) {
            this.f153445a.m140053e();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137208a(@NonNull t22 t22Var) {
        sg2.m140723a(this.f153445a);
        if (!this.f153445a.m140060l()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        this.f153445a.m140050a(t22Var.m140944a());
    }
}
