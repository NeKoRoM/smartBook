package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class gu0 implements at0<MediatedRewardedAdapter> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ft0<MediatedRewardedAdapter> f152957a;

    public gu0(@NotNull ft0<MediatedRewardedAdapter> mediatedAdProvider) {
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        this.f152957a = mediatedAdProvider;
    }

    @Override // com.yandex.mobile.ads.impl.at0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<MediatedRewardedAdapter> mo134089a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f152957a.m136462a(context, MediatedRewardedAdapter.class);
    }
}
