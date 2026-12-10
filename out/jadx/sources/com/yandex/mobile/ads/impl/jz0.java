package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.monetization.ads.nativeads.CustomizableMediaView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class jz0 implements iz0 {
    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final View mo135270a(@NotNull View container, @NotNull String assetName) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(assetName, "assetName");
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final TextView mo135271a(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.body);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final CheckBox mo135272b(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: c */
    public final CustomizableMediaView mo135273c(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (CustomizableMediaView) container.findViewById(C21220R.id.media);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: d */
    public final TextView mo135274d(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.price);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: e */
    public final TextView mo135275e(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.call_to_action);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: f */
    public final TextView mo135276f(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.warning);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: g */
    public final ImageView mo135277g(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (ImageView) container.findViewById(C21220R.id.favicon);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: h */
    public final TextView mo135278h(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.age);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: i */
    public final View mo135279i(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return container.findViewById(C21220R.id.rating);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: j */
    public final TextView mo135280j(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.title);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: k */
    public final ProgressBar mo135281k(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: l */
    public final ImageView mo135282l(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (ImageView) container.findViewById(C21220R.id.feedback);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: m */
    public final TextView mo135283m(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.sponsored);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: n */
    public final TextView mo135284n(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.domain);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: o */
    public final ImageView mo135285o(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (ImageView) container.findViewById(C21220R.id.icon);
    }

    @Override // com.yandex.mobile.ads.impl.iz0
    @Nullable
    /* JADX INFO: renamed from: p */
    public final TextView mo135286p(@NotNull View container) {
        Intrinsics.m151744j(container, "container");
        return (TextView) container.findViewById(C21220R.id.review_count);
    }
}
