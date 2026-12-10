package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fx */
/* JADX INFO: loaded from: classes7.dex */
public final class C21630fx {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bj0 f152559a;

    public C21630fx(@NotNull zc1 playerVolumeProvider) {
        Intrinsics.m151744j(playerVolumeProvider, "playerVolumeProvider");
        bj0.C21347a c21347a = new bj0.C21347a();
        float volume = playerVolumeProvider.getVolume();
        if (volume == 0.0f) {
            c21347a.m134502a(1.0f);
            c21347a.m134506b(true);
        } else {
            c21347a.m134502a(volume);
            c21347a.m134506b(false);
        }
        this.f152559a = c21347a.m134503a();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final bj0 m136475a() {
        return this.f152559a;
    }
}
