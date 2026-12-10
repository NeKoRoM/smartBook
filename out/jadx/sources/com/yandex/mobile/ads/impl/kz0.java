package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class kz0 implements iz0 {
    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final View mo135270a(@NotNull View container, @NotNull String assetName) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(assetName, "assetName");
        View viewFindViewWithTag = container.findViewWithTag(assetName);
        if (viewFindViewWithTag instanceof View) {
            return viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final TextView mo135271a(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("body");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final CheckBox mo135272b(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("mute_button");
        if (viewFindViewWithTag instanceof CheckBox) {
            return (CheckBox) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: c */
    public final CustomizableMediaView mo135273c(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag(C14170v8.h.f104142I0);
        if (viewFindViewWithTag instanceof CustomizableMediaView) {
            return (CustomizableMediaView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: d */
    public final TextView mo135274d(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("price");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: e */
    public final TextView mo135275e(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("call_to_action");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: f */
    public final TextView mo135276f(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("warning");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: g */
    public final ImageView mo135277g(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("favicon");
        if (viewFindViewWithTag instanceof ImageView) {
            return (ImageView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: h */
    public final TextView mo135278h(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag(IronSourceSegment.AGE);
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: i */
    public final View mo135279i(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag(CampaignEx.JSON_KEY_STAR);
        if (viewFindViewWithTag instanceof View) {
            return viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: j */
    public final TextView mo135280j(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("title");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: k */
    public final ProgressBar mo135281k(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("video_progress");
        if (viewFindViewWithTag instanceof ProgressBar) {
            return (ProgressBar) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: l */
    public final ImageView mo135282l(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("feedback");
        if (viewFindViewWithTag instanceof ImageView) {
            return (ImageView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: m */
    public final TextView mo135283m(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("sponsored");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: n */
    public final TextView mo135284n(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag(C14170v8.i.f104218D);
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: o */
    public final ImageView mo135285o(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("icon");
        if (viewFindViewWithTag instanceof ImageView) {
            return (ImageView) viewFindViewWithTag;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: p */
    public final TextView mo135286p(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("review_count");
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }
}
