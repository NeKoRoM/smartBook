package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lo */
/* JADX INFO: loaded from: classes2.dex */
public final class C22013lo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rk1 f155196a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22876z6 f155197b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22902zo f155198c;

    public /* synthetic */ C22013lo() {
        this(new rk1(), new C22876z6(), new C22902zo());
    }

    public C22013lo(@NotNull rk1 responseDataProvider, @NotNull C22876z6 adRequestReportDataProvider, @NotNull C22902zo configurationReportDataProvider) {
        Intrinsics.m151744j(responseDataProvider, "responseDataProvider");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(configurationReportDataProvider, "configurationReportDataProvider");
        this.f155196a = responseDataProvider;
        this.f155197b = adRequestReportDataProvider;
        this.f155198c = configurationReportDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m138622a(@Nullable C21976l7<?> c21976l7, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM140385b = this.f155196a.m140385b(c21976l7, adConfiguration);
        ej1 ej1VarM143506a = this.f155197b.m143506a(adConfiguration.m136541a());
        return fj1.m136204a(fj1.m136204a(ej1VarM140385b, ej1VarM143506a), this.f155198c.m143601a(adConfiguration));
    }
}
