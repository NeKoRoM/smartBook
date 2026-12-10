package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class zi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aj0 f161925a;

    public zi0(@NotNull C22577uq coreInstreamAdBreak, @NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f161925a = new aj0(coreInstreamAdBreak, videoAdInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m143578a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        uiElements.m142609a().setTag(this.f161925a.m134003a());
    }
}
