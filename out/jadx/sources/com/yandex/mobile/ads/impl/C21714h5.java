package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h5 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21714h5 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private AdsLoader.EventListener f153078a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private AdPlaybackState f153079b;

    @JvmOverloads
    public C21714h5(@Nullable AdsLoader.EventListener eventListener) {
        this.f153078a = eventListener;
        AdPlaybackState NONE = AdPlaybackState.f38783i;
        Intrinsics.m151743i(NONE, "NONE");
        this.f153079b = NONE;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdPlaybackState m136899a() {
        return this.f153079b;
    }

    /* JADX INFO: renamed from: a */
    public final void m136900a(@NotNull AdPlaybackState adPlaybackState) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        this.f153079b = adPlaybackState;
        AdsLoader.EventListener eventListener = this.f153078a;
        if (eventListener != null) {
            eventListener.mo36228a(adPlaybackState);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136901a(@Nullable AdsLoader.EventListener eventListener) {
        this.f153078a = eventListener;
    }

    /* JADX INFO: renamed from: b */
    public final void m136902b() {
        this.f153078a = null;
        AdPlaybackState NONE = AdPlaybackState.f38783i;
        Intrinsics.m151743i(NONE, "NONE");
        this.f153079b = NONE;
    }
}
