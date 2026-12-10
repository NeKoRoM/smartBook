package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zb1 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u51 f161865a;

    public zb1(@NotNull u51 nativeVideoPlaybackEventListener) {
        Intrinsics.m151744j(nativeVideoPlaybackEventListener, "nativeVideoPlaybackEventListener");
        this.f161865a = nativeVideoPlaybackEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        this.f161865a.mo134727a(j3, j4);
    }
}
