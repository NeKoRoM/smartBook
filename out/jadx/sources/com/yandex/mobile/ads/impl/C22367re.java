package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.re */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C22367re {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f157692a;

    public C22367re(@NotNull InterfaceC22567um clickListenerFactory, @NotNull List<? extends C22061me<?>> assets, @NotNull C21238a3 adClickHandler, @NotNull a21 viewAdapter, @NotNull li1 renderedTimer, @NotNull dg0 impressionEventsObservable, @Nullable fn0 fn0Var) {
        Intrinsics.m151744j(clickListenerFactory, "clickListenerFactory");
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(adClickHandler, "adClickHandler");
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(assets, 10)), 16));
        for (C22061me<?> c22061me : assets) {
            String strM138845b = c22061me.m138845b();
            fn0 fn0VarM138844a = c22061me.m138844a();
            Pair pairM150704a = TuplesKt.m150704a(strM138845b, clickListenerFactory.mo139903a(c22061me, fn0VarM138844a == null ? fn0Var : fn0VarM138844a, adClickHandler, viewAdapter, renderedTimer, impressionEventsObservable));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        this.f157692a = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final void m140295a(@NotNull View view, @NotNull String assetName) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(assetName, "assetName");
        View.OnClickListener onClickListener = (View.OnClickListener) this.f157692a.get(assetName);
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
