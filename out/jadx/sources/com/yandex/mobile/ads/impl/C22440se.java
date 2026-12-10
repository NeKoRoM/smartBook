package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.se */
/* JADX INFO: loaded from: classes3.dex */
public final class C22440se {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f158316a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21238a3 f158317b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final li1 f158318c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final dg0 f158319d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final fn0 f158320e;

    /* JADX WARN: Multi-variable type inference failed */
    public C22440se(@NotNull List<? extends C22061me<?>> assets, @NotNull C21238a3 adClickHandler, @NotNull li1 renderedTimer, @NotNull dg0 impressionEventsObservable, @Nullable fn0 fn0Var) {
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(adClickHandler, "adClickHandler");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        this.f158316a = assets;
        this.f158317b = adClickHandler;
        this.f158318c = renderedTimer;
        this.f158319d = impressionEventsObservable;
        this.f158320e = fn0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22367re m140701a(@NotNull InterfaceC22567um clickListenerFactory, @NotNull a21 viewAdapter) {
        Intrinsics.m151744j(clickListenerFactory, "clickListenerFactory");
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        return new C22367re(clickListenerFactory, this.f158316a, this.f158317b, viewAdapter, this.f158318c, this.f158319d, this.f158320e);
    }
}
