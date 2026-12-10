package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jz */
/* JADX INFO: loaded from: classes11.dex */
public final class C21892jz implements DivCustomViewAdapter {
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
        return new fh1(context);
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final boolean isCustomTypeSupported(@NotNull String customType) {
        Intrinsics.m151744j(customType, "customType");
        return Intrinsics.m151739e(CampaignEx.JSON_KEY_STAR, customType);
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
