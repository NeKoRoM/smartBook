package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o7 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22165o7 implements AbstractC21410ci.a<String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22013lo f156189a;

    public /* synthetic */ C22165o7() {
        this(new C22013lo());
    }

    @JvmOverloads
    public C22165o7(@NotNull C22013lo commonReportDataProvider) {
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        this.f156189a = commonReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21410ci.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo134939a(@Nullable kk1<C21976l7<String>> kk1Var, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        return this.f156189a.m138622a(kk1Var != null ? kk1Var.f154708a : null, adConfiguration);
    }
}
