package com.yandex.mobile.ads.impl;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class s10 implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bq0.C21359a f158167a = new bq0.C21359a();

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
        bq0.C21359a c21359a = this.f158167a;
        c21359a.f150584a = iMakeMeasureSpec;
        c21359a.f150585b = iMakeMeasureSpec;
        return c21359a;
    }
}
