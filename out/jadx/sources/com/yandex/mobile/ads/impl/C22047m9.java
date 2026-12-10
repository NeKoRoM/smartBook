package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22047m9 implements z82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a21 f155408a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22453sm f155409b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final fn0 f155410c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final u92 f155411d;

    @JvmOverloads
    public C22047m9(@NotNull a21 nativeAdViewAdapter, @NotNull C22453sm clickListenerConfigurator, @Nullable fn0 fn0Var, @NotNull u92 tagCreator) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurator, "clickListenerConfigurator");
        Intrinsics.m151744j(tagCreator, "tagCreator");
        this.f155408a = nativeAdViewAdapter;
        this.f155409b = clickListenerConfigurator;
        this.f155410c = fn0Var;
        this.f155411d = tagCreator;
    }

    @Override // com.yandex.mobile.ads.impl.z82
    /* JADX INFO: renamed from: a */
    public final void mo135729a(@NotNull View view, @NotNull C22061me asset) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(view, "view");
        if (view.getTag() == null) {
            u92 u92Var = this.f155411d;
            String strM138845b = asset.m138845b();
            u92Var.getClass();
            view.setTag(u92.m141378a(strM138845b));
        }
    }

    @Override // com.yandex.mobile.ads.impl.z82
    /* JADX INFO: renamed from: a */
    public final void mo135730a(@NotNull C22061me<?> asset, @NotNull InterfaceC22381rm clickListenerConfigurable) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(clickListenerConfigurable, "clickListenerConfigurable");
        fn0 fn0VarM138844a = asset.m138844a();
        if (fn0VarM138844a == null) {
            fn0VarM138844a = this.f155410c;
        }
        this.f155409b.m140786a(asset, fn0VarM138844a, this.f155408a, clickListenerConfigurable);
    }
}
