package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class xr1 implements bq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bq0.C21359a f161040a;

    public /* synthetic */ xr1() {
        this(new bq0.C21359a());
    }

    public xr1(@NotNull bq0.C21359a measureSpecHolder) {
        Intrinsics.m151744j(measureSpecHolder, "measureSpecHolder");
        this.f161040a = measureSpecHolder;
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        bq0.C21359a c21359a = this.f161040a;
        c21359a.f150584a = i3;
        c21359a.f150585b = i4;
        return c21359a;
    }
}
