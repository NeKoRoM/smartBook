package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zy1 {

    /* JADX INFO: renamed from: a */
    public final int f162079a;

    /* JADX INFO: renamed from: b */
    public final pi1[] f162080b;

    /* JADX INFO: renamed from: c */
    public final o30[] f162081c;

    /* JADX INFO: renamed from: d */
    public final sz1 f162082d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Object f162083e;

    public zy1(pi1[] pi1VarArr, o30[] o30VarArr, sz1 sz1Var, @Nullable mp0.C22083a c22083a) {
        this.f162080b = pi1VarArr;
        this.f162081c = (o30[]) o30VarArr.clone();
        this.f162082d = sz1Var;
        this.f162083e = c22083a;
        this.f162079a = pi1VarArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m143647a(int i3) {
        return this.f162080b[i3] != null;
    }
}
