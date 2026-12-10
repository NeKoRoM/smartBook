package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class r11 extends AbstractC21410ci<s11> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final v11 f157525c;

    public /* synthetic */ r11() {
        this(new o41(), new v11());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r11(@NotNull o41 nativeResponseReportDataProvider, @NotNull v11 nativeAdResponseDataProvider) {
        super(nativeResponseReportDataProvider);
        Intrinsics.m151744j(nativeResponseReportDataProvider, "nativeResponseReportDataProvider");
        Intrinsics.m151744j(nativeAdResponseDataProvider, "nativeAdResponseDataProvider");
        this.f157525c = nativeAdResponseDataProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.AbstractC21410ci
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final ej1 mo134938a(int i3, @NotNull C21645g3 adConfiguration, @Nullable kk1 kk1Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarMo134938a = super.mo134938a(i3, adConfiguration, kk1Var);
        dj1.EnumC21484c enumC21484c = null;
        C21976l7 adResponse = kk1Var != null ? (C21976l7) kk1Var.f154708a : null;
        if (204 == i3) {
            enumC21484c = dj1.EnumC21484c.f151580e;
        } else if (adResponse == null || i3 != 200) {
            enumC21484c = dj1.EnumC21484c.f151579d;
        } else {
            this.f157525c.getClass();
            Intrinsics.m151744j(adResponse, "adResponse");
            s11 s11Var = (s11) adResponse.m138399E();
            if (s11Var != null) {
                enumC21484c = (dj1.EnumC21484c) s11Var.m140600f().get("status");
            } else if (adResponse.m138396B() == null) {
                enumC21484c = dj1.EnumC21484c.f151579d;
            }
        }
        if (enumC21484c != null) {
            ej1VarMo134938a.m135833b(enumC21484c.m135480a(), "status");
        }
        return ej1VarMo134938a;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21410ci
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final ej1 mo140217a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarMo140217a = super.mo140217a(adConfiguration);
        ej1VarMo140217a.m135833b(Boolean.valueOf(adConfiguration.m136577u()), "image_loading_automatically");
        List<String> listM136569m = adConfiguration.m136569m();
        if (!listM136569m.isEmpty()) {
            ej1VarMo140217a.m135833b(listM136569m, "image_sizes");
        }
        return ej1VarMo140217a;
    }
}
