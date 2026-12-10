package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class nt0 implements at0<MediatedAppOpenAdAdapter> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ft0<MediatedAppOpenAdAdapter> f156005a;

    public nt0(@NotNull ft0<MediatedAppOpenAdAdapter> mediatedAdProvider) {
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        this.f156005a = mediatedAdProvider;
    }

    @Override // com.yandex.mobile.ads.impl.at0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<MediatedAppOpenAdAdapter> mo134089a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f156005a.m136462a(context, MediatedAppOpenAdAdapter.class);
    }
}
