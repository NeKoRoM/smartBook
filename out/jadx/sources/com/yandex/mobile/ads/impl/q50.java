package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.div.core.view2.Div2View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class q50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final p50 f157117a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f157118b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21301az f157119c;

    public q50(@NotNull p50 feedDivContextProvider, @NotNull hj1 reporter, @NotNull C21301az div2ViewFactory) {
        Intrinsics.m151744j(feedDivContextProvider, "feedDivContextProvider");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(div2ViewFactory, "div2ViewFactory");
        this.f157117a = feedDivContextProvider;
        this.f157118b = reporter;
        this.f157119c = div2ViewFactory;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final te1 m139959a(@NotNull d00 divKitDesign, @NotNull ht1 ad) {
        Intrinsics.m151744j(divKitDesign, "divKitDesign");
        Intrinsics.m151744j(ad, "ad");
        try {
            n50 div2Context = this.f157117a.m139745a();
            div2Context.m139035a(divKitDesign.m135174b(), ad);
            this.f157119c.getClass();
            Intrinsics.m151744j(div2Context, "div2Context");
            Div2View div2View = new Div2View(div2Context, null, 0, 6, null);
            div2View.m121000j0(divKitDesign.m135174b(), divKitDesign.m135175c());
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            div2View.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            return new te1(divKitDesign, div2View);
        } catch (Throwable th) {
            dl0.m135497b(new Object[0]);
            this.f157118b.reportError("Failed to preload feed view", th);
            return null;
        }
    }
}
