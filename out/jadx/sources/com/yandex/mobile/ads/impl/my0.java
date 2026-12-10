package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class my0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fy0 f155744a;

    /* JADX INFO: renamed from: b */
    private final long f155745b;

    public my0(@NotNull fy0 multiBannerAutoSwipeController, long j3) {
        Intrinsics.m151744j(multiBannerAutoSwipeController, "multiBannerAutoSwipeController");
        this.f155744a = multiBannerAutoSwipeController;
        this.f155745b = j3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f155744a.m136487a(this.f155745b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f155744a.m136488b();
    }
}
