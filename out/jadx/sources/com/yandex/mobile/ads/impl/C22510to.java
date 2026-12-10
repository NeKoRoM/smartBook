package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.to */
/* JADX INFO: loaded from: classes14.dex */
public final class C22510to implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bq0.C21359a f158851a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bq0[] f158852b;

    public C22510to(@NotNull bq0... measureSpecProviders) {
        Intrinsics.m151744j(measureSpecProviders, "measureSpecProviders");
        this.f158851a = new bq0.C21359a();
        this.f158852b = measureSpecProviders;
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        bq0[] bq0VarArr = this.f158852b;
        int length = bq0VarArr.length;
        int i5 = 0;
        while (i5 < length) {
            bq0.C21359a c21359aMo134078a = bq0VarArr[i5].mo134078a(i3, i4);
            int i6 = c21359aMo134078a.f150584a;
            i5++;
            i4 = c21359aMo134078a.f150585b;
            i3 = i6;
        }
        bq0.C21359a c21359a = this.f158851a;
        c21359a.f150584a = i3;
        c21359a.f150585b = i4;
        return c21359a;
    }
}
