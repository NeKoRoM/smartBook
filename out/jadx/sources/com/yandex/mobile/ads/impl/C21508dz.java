package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivCustom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dz */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C21508dz implements DivCustomViewAdapter {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final DivCustomViewAdapter[] f151737a;

    public C21508dz(@NotNull DivCustomViewAdapter... divCustomViewAdapters) {
        Intrinsics.m151744j(divCustomViewAdapters, "divCustomViewAdapters");
        this.f151737a = divCustomViewAdapters;
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final void bindView(@NotNull View view, @NotNull DivCustom div, @NotNull Div2View divView) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divView, "divView");
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public final View createView(@NotNull DivCustom divCustom, @NotNull Div2View div2View) {
        DivCustomViewAdapter divCustomViewAdapter;
        View viewCreateView;
        Intrinsics.m151744j(divCustom, "divCustom");
        Intrinsics.m151744j(div2View, "div2View");
        DivCustomViewAdapter[] divCustomViewAdapterArr = this.f151737a;
        int length = divCustomViewAdapterArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                divCustomViewAdapter = null;
                break;
            }
            divCustomViewAdapter = divCustomViewAdapterArr[i3];
            if (divCustomViewAdapter.isCustomTypeSupported(divCustom.customType)) {
                break;
            }
            i3++;
        }
        return (divCustomViewAdapter == null || (viewCreateView = divCustomViewAdapter.createView(divCustom, div2View)) == null) ? new View(div2View.getContext()) : viewCreateView;
    }

    @Override // com.yandex.div.core.DivCustomViewAdapter
    public final boolean isCustomTypeSupported(@NotNull String customType) {
        Intrinsics.m151744j(customType, "customType");
        for (DivCustomViewAdapter divCustomViewAdapter : this.f151737a) {
            if (divCustomViewAdapter.isCustomTypeSupported(customType)) {
                return true;
            }
        }
        return false;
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
