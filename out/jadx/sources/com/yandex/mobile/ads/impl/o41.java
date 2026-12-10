package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class o41 implements AbstractC21410ci.a<s11> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c31 f156163a;

    public /* synthetic */ o41() {
        this(new p21());
    }

    public o41(@NotNull c31 nativeCommonReportDataProvider) {
        Intrinsics.m151744j(nativeCommonReportDataProvider, "nativeCommonReportDataProvider");
        this.f156163a = nativeCommonReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21410ci.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo134939a(@Nullable kk1<C21976l7<s11>> kk1Var, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        C21976l7<s11> c21976l7 = kk1Var != null ? kk1Var.f154708a : null;
        return this.f156163a.mo134697a(c21976l7, adConfiguration, c21976l7 != null ? c21976l7.m138399E() : null);
    }
}
