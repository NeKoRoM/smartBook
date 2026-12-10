package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class dj0 implements j91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jj0 f151521a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tj0 f151522b;

    public dj0(@NotNull jj0 instreamInteractionTracker, @NotNull tj0 videoAd, @NotNull C21704gx customAdClickHandler) {
        Intrinsics.m151744j(instreamInteractionTracker, "instreamInteractionTracker");
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(customAdClickHandler, "customAdClickHandler");
        this.f151521a = instreamInteractionTracker;
        this.f151522b = videoAd;
    }

    @Override // com.yandex.mobile.ads.impl.j91
    /* JADX INFO: renamed from: a */
    public final void mo135475a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        new cj0(this.f151521a);
        throw null;
    }
}
