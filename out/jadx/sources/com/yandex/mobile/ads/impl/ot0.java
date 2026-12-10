package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.banner.MediatedBannerAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ot0 implements at0<MediatedBannerAdapter> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ft0<MediatedBannerAdapter> f156463a;

    public ot0(@NotNull ft0<MediatedBannerAdapter> mediatedAdProvider) {
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        this.f156463a = mediatedAdProvider;
    }

    @Override // com.yandex.mobile.ads.impl.at0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<MediatedBannerAdapter> mo134089a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f156463a.m136462a(context, MediatedBannerAdapter.class);
    }
}
