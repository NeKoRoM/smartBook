package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class aj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22577uq f149968a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i42<tj0> f149969b;

    public aj0(@NotNull C22577uq adBreak, @NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f149968a = adBreak;
        this.f149969b = videoAdInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134003a() {
        int iM135698a = this.f149969b.m137222d().m141110b().m135698a();
        return "yma_" + this.f149968a + "_position_" + iM135698a;
    }
}
