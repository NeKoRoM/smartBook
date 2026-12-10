package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class j01 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22061me<?> f153983a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21308b3 f153984b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a21 f153985c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final li1 f153986d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final fn0 f153987e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final i80 f153988f;

    public j01(@NotNull C22061me asset, @Nullable fn0 fn0Var, @NotNull InterfaceC21308b3 adClickable, @NotNull a21 nativeAdViewAdapter, @NotNull li1 renderedTimer, @NotNull i80 forceImpressionTrackingListener) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(adClickable, "adClickable");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
        this.f153983a = asset;
        this.f153984b = adClickable;
        this.f153985c = nativeAdViewAdapter;
        this.f153986d = renderedTimer;
        this.f153987e = fn0Var;
        this.f153988f = forceImpressionTrackingListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        long jMo138588b = this.f153986d.mo138588b();
        fn0 fn0Var = this.f153987e;
        if (fn0Var == null || jMo138588b < fn0Var.m136247b() || !this.f153983a.m138848e()) {
            return;
        }
        this.f153988f.mo135446a();
        this.f153984b.mo133703a(view, this.f153983a, this.f153987e, this.f153985c);
    }
}
