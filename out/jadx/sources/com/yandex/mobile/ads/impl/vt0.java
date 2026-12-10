package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class vt0 implements at0<MediatedInterstitialAdapter> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ft0<MediatedInterstitialAdapter> f160295a;

    public vt0(@NotNull ft0<MediatedInterstitialAdapter> mediatedAdProvider) {
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        this.f160295a = mediatedAdProvider;
    }

    @Override // com.yandex.mobile.ads.impl.at0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<MediatedInterstitialAdapter> mo134089a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f160295a.m136462a(context, MediatedInterstitialAdapter.class);
    }
}
