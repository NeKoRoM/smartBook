package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class nq0 implements InterfaceC21891jy {

    /* JADX INFO: renamed from: a */
    private final int f155984a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hq0 f155985b;

    @JvmOverloads
    public nq0(@NotNull C21563er nativeAdAssets, int i3, @NotNull hq0 mediaAspectRatioProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(mediaAspectRatioProvider, "mediaAspectRatioProvider");
        this.f155984a = i3;
        this.f155985b = mediaAspectRatioProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21891jy
    /* JADX INFO: renamed from: a */
    public final boolean mo136505a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = w92.f160460b;
        Intrinsics.m151744j(context, "context");
        int i4 = context.getResources().getDisplayMetrics().heightPixels;
        Intrinsics.m151744j(context, "context");
        int i5 = context.getResources().getDisplayMetrics().widthPixels;
        Float fM137088a = this.f155985b.m137088a();
        return i5 - (fM137088a != null ? MathKt.m151831d(fM137088a.floatValue() * ((float) i4)) : 0) >= this.f155984a;
    }
}
