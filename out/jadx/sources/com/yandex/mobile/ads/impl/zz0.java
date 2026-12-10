package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ProgressBar;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zz0 implements xz0 {
    @Override // com.yandex.mobile.ads.impl.xz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ProgressBar mo142921a(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (ProgressBar) container.findViewWithTag("close_progress_view");
    }

    @Override // com.yandex.mobile.ads.impl.xz0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final View mo142922b(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return container.findViewWithTag("skip_button");
    }

    @Override // com.yandex.mobile.ads.impl.xz0
    @Nullable
    /* JADX INFO: renamed from: c */
    public final View mo142923c(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return container.findViewWithTag(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
    }
}
