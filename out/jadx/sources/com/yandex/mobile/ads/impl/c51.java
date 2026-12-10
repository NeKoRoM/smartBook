package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c51 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final k32 f150774a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final b51 f150775b;

    public /* synthetic */ c51(Context context, m32 m32Var) {
        this(context, m32Var, m32Var.mo136684a(context), new b51());
    }

    public c51(@NotNull Context context, @NotNull m32 verificationResourcesLoaderProvider, @Nullable k32 k32Var, @NotNull b51 verificationPresenceValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(verificationResourcesLoaderProvider, "verificationResourcesLoaderProvider");
        Intrinsics.m151744j(verificationPresenceValidator, "verificationPresenceValidator");
        this.f150774a = k32Var;
        this.f150775b = verificationPresenceValidator;
    }

    /* JADX INFO: renamed from: a */
    public final void m134712a() {
        k32 k32Var = this.f150774a;
        if (k32Var != null) {
            k32Var.mo136170a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134713a(@NotNull rz0 nativeAdBlock, @NotNull l32 listener) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(listener, "listener");
        if (this.f150774a == null || !this.f150775b.m134219a(nativeAdBlock)) {
            ((j41) listener).mo135689b();
        } else {
            this.f150774a.mo136171a(listener);
        }
    }
}
