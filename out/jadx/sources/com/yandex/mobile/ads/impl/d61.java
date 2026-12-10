package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class d61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22906zs f151302a;

    public /* synthetic */ d61() {
        this(new C22906zs());
    }

    public d61(@NotNull C22906zs customizableMediaViewManager) {
        Intrinsics.m151744j(customizableMediaViewManager, "customizableMediaViewManager");
        this.f151302a = customizableMediaViewManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final z72 m135236a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f151302a.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        z72 videoScaleType = mediaView.getVideoScaleType();
        return videoScaleType == null ? z72.f161844b : videoScaleType;
    }
}
