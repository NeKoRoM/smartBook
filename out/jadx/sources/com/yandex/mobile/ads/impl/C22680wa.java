package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wa */
/* JADX INFO: loaded from: classes.dex */
public final class C22680wa {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c40 f160463a;

    public C22680wa(@NotNull v32 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f160463a = new c40(videoAd.m141885l());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142377a() {
        return this.f160463a.m134709a();
    }
}
