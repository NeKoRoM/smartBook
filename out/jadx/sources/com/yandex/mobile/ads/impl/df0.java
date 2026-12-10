package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes9.dex */
final class df0 implements kk1.InterfaceC21938a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f151503a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ff0 f151504b;

    df0(ff0 ff0Var, String str) {
        this.f151504b = ff0Var;
        this.f151503a = str;
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(sa2 sa2Var) {
        ff0 ff0Var = this.f151504b;
        String str = this.f151503a;
        ff0.C21601a c21601a = (ff0.C21601a) ff0Var.f152373c.remove(str);
        if (c21601a != null) {
            c21601a.f152379c = sa2Var;
            ff0Var.f152374d.put(str, c21601a);
            if (ff0Var.f152376f == null) {
                ef0 ef0Var = new ef0(ff0Var);
                ff0Var.f152376f = ef0Var;
                ff0Var.f152375e.postDelayed(ef0Var, 100);
            }
        }
    }
}
