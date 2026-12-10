package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class yt0 implements at0<MediatedNativeAdapter> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ft0<MediatedNativeAdapter> f161569a;

    public yt0(@NotNull ft0<MediatedNativeAdapter> mediatedAdProvider) {
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        this.f161569a = mediatedAdProvider;
    }

    @Override // com.yandex.mobile.ads.impl.at0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<MediatedNativeAdapter> mo134089a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f161569a.m136462a(context, MediatedNativeAdapter.class);
    }
}
