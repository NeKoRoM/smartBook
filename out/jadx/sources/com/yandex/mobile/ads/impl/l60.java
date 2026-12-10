package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.div.core.view2.Div2View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class l60 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final te1 f154900a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22345qz f154901b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hj1 f154902c;

    public l60(@NotNull te1 preloadedDivKitDesign, @NotNull C22345qz divKitActionAdapter, @NotNull hj1 reporter) {
        Intrinsics.m151744j(preloadedDivKitDesign, "preloadedDivKitDesign");
        Intrinsics.m151744j(divKitActionAdapter, "divKitActionAdapter");
        Intrinsics.m151744j(reporter, "reporter");
        this.f154900a = preloadedDivKitDesign;
        this.f154901b = divKitActionAdapter;
        this.f154902c = reporter;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView container = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(container, "container");
        try {
            container.removeAllViews();
            Div2View div2ViewM141069b = this.f154900a.m141069b();
            Intrinsics.m151744j(div2ViewM141069b, "<this>");
            ViewParent parent = div2ViewM141069b.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(div2ViewM141069b);
            }
            C22912zy.m143646a(div2ViewM141069b).m136794a(this.f154901b);
            container.addView(div2ViewM141069b);
        } catch (Throwable th) {
            dl0.m135497b(new Object[0]);
            this.f154902c.reportError("Failed to bind DivKit Feed Preloaded Ad", th);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        Div2View div2ViewM141069b = this.f154900a.m141069b();
        C22912zy.m143646a(div2ViewM141069b).m136794a((C22345qz) null);
        Intrinsics.m151744j(div2ViewM141069b, "<this>");
        ViewParent parent = div2ViewM141069b.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(div2ViewM141069b);
    }
}
