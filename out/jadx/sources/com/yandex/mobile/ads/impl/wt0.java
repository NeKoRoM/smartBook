package com.yandex.mobile.ads.impl;

import android.view.View;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class wt0 extends ps0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt0(@NotNull CustomizableMediaView mediaView, @NotNull ws0 mediaViewRenderController) {
        super(mediaView, mediaViewRenderController);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136780a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136783a(@NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaValue, "mediaValue");
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, ms0 ms0Var) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ps0, com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, ms0 ms0Var) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ps0.EnumC22268a mo136784d() {
        return ps0.EnumC22268a.f156863g;
    }
}
