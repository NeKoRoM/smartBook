package com.yandex.mobile.ads.impl;

import android.widget.FrameLayout;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class qg0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final List<c22.EnumC21385a> f157297b = CollectionsKt.m151045q(c22.EnumC21385a.f150742c, c22.EnumC21385a.f150743d, c22.EnumC21385a.f150748i);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rg0 f157298a;

    public /* synthetic */ qg0() {
        this(new rg0());
    }

    public qg0(@NotNull rg0 renderer) {
        Intrinsics.m151744j(renderer, "renderer");
        this.f157298a = renderer;
    }

    /* JADX INFO: renamed from: a */
    public final void m140062a(@NotNull FrameLayout adView) {
        Intrinsics.m151744j(adView, "adView");
        this.f157298a.m140309a(adView);
    }

    /* JADX INFO: renamed from: a */
    public final void m140063a(@NotNull c22 validationResult, @NotNull FrameLayout adView) {
        Intrinsics.m151744j(validationResult, "validationResult");
        Intrinsics.m151744j(adView, "adView");
        this.f157298a.m140310a(adView, validationResult, !f157297b.contains(validationResult.m134693b()));
    }
}
