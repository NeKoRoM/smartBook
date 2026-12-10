package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class lt0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22013lo f155228a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c31 f155229b;

    public /* synthetic */ lt0() {
        this(new C22013lo(), new p21());
    }

    public lt0(@NotNull C22013lo commonReportDataProvider, @NotNull c31 nativeCommonReportDataProvider) {
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        Intrinsics.m151744j(nativeCommonReportDataProvider, "nativeCommonReportDataProvider");
        this.f155228a = commonReportDataProvider;
        this.f155229b = nativeCommonReportDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m138651a(@Nullable C21976l7<?> c21976l7, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        if ((c21976l7 != null ? c21976l7.m138433v() : null) != EnumC22707wp.f160603c) {
            return this.f155228a.m138622a(c21976l7, adConfiguration);
        }
        Object objM138399E = c21976l7.m138399E();
        return this.f155229b.mo134697a(c21976l7, adConfiguration, objM138399E instanceof s11 ? (s11) objM138399E : null);
    }
}
