package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.json.C14170v8;
import com.monetization.ads.nativeads.CustomizableMediaView;
import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fz */
/* JADX INFO: loaded from: classes.dex */
public final class C21632fz implements DivCustomViewAdapter {
    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void bindView(@NotNull View view, @NotNull DivCustom divCustom, @NotNull Div2View div2View) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divCustom, "divCustom");
        Intrinsics.m151744j(div2View, "div2View");
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public final View createView(@NotNull DivCustom divCustom, @NotNull Div2View div2View) {
        Intrinsics.m151744j(divCustom, "divCustom");
        Intrinsics.m151744j(div2View, "div2View");
        Context context = div2View.getContext();
        Intrinsics.m151741g(context);
        return new CustomizableMediaView(context);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final boolean isCustomTypeSupported(@NotNull String customType) {
        Intrinsics.m151744j(customType, "customType");
        return Intrinsics.m151739e(C14170v8.h.f104142I0, customType);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public /* bridge */ /* synthetic */ DivPreloader.PreloadReference preload(@NotNull DivCustom divCustom, @NotNull DivPreloader.Callback callback) {
        return AbstractC18874e.m120351a(this, divCustom, callback);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void release(@NotNull View view, @NotNull DivCustom divCustom) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(divCustom, "divCustom");
    }
}
