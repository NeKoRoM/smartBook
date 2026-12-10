package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes9.dex */
final class cf0 implements kk1.InterfaceC21939b<Bitmap> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f150958a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ff0 f150959b;

    cf0(ff0 ff0Var, String str) {
        this.f150959b = ff0Var;
        this.f150958a = str;
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ff0 ff0Var = this.f150959b;
        String str = this.f150958a;
        ff0Var.f152372b.mo136164a(str, bitmap);
        ff0.C21601a c21601a = (ff0.C21601a) ff0Var.f152373c.remove(str);
        if (c21601a != null) {
            c21601a.f152378b = bitmap;
            ff0Var.f152374d.put(str, c21601a);
            if (ff0Var.f152376f == null) {
                ef0 ef0Var = new ef0(ff0Var);
                ff0Var.f152376f = ef0Var;
                ff0Var.f152375e.postDelayed(ef0Var, 100);
            }
        }
    }
}
