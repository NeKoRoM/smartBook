package com.yandex.mobile.ads.impl;

import com.yandex.div.core.AbstractC18874e;
import com.yandex.div.core.DivPreloader;
import com.yandex.div2.DivCustom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ez */
/* JADX INFO: loaded from: classes.dex */
public final class C21575ez extends AbstractC21757hz {
    @Override // com.yandex.mobile.ads.impl.AbstractC21757hz, com.yandex.div.core.DivCustomViewAdapter
    public final boolean isCustomTypeSupported(@NotNull String customType) {
        Intrinsics.m151744j(customType, "customType");
        return Intrinsics.m151739e("linear_progress_view", customType);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21757hz, com.yandex.div.core.DivCustomViewAdapter
    @NotNull
    public /* bridge */ /* synthetic */ DivPreloader.PreloadReference preload(@NotNull DivCustom divCustom, @NotNull DivPreloader.Callback callback) {
        return AbstractC18874e.m120351a(this, divCustom, callback);
    }
}
