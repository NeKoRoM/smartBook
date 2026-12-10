package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class d81 implements iz0 {

    /* JADX INFO: renamed from: a */
    private final int f151328a;

    public d81(int i3) {
        this.f151328a = i3;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final View mo135270a(@NotNull View container, @NotNull String assetName) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(assetName, "assetName");
        View viewFindViewWithTag = container.findViewWithTag(assetName + "_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("body_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("mute_button_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("media_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("price_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("call_to_action_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("warning_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("favicon_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("age_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("rating_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("title_" + this.f151328a);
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
        return (ProgressBar) container.findViewWithTag("video_progress_" + this.f151328a);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: l */
    public final ImageView mo135282l(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        View viewFindViewWithTag = container.findViewWithTag("feedback_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("sponsored_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("domain_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("icon_" + this.f151328a);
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
        View viewFindViewWithTag = container.findViewWithTag("review_count_" + this.f151328a);
        if (viewFindViewWithTag instanceof TextView) {
            return (TextView) viewFindViewWithTag;
        }
        return null;
    }
}
