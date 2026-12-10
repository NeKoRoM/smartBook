package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21771i5 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private AdsLoader.EventListener f153467a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private AdPlaybackState f153468b;

    @JvmOverloads
    public C21771i5(@Nullable AdsLoader.EventListener eventListener) {
        this.f153467a = eventListener;
        AdPlaybackState NONE = AdPlaybackState.f77312i;
        Intrinsics.m151743i(NONE, "NONE");
        this.f153468b = NONE;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdPlaybackState m137226a() {
        return this.f153468b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137227a(@NotNull AdPlaybackState adPlaybackState) {
        Intrinsics.m151744j(adPlaybackState, "adPlaybackState");
        this.f153468b = adPlaybackState;
        AdsLoader.EventListener eventListener = this.f153467a;
        if (eventListener != null) {
            eventListener.mo71077a(adPlaybackState);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137228a(@Nullable AdsLoader.EventListener eventListener) {
        this.f153467a = eventListener;
    }

    /* JADX INFO: renamed from: b */
    public final void m137229b() {
        this.f153467a = null;
        AdPlaybackState NONE = AdPlaybackState.f77312i;
        Intrinsics.m151743i(NONE, "NONE");
        this.f153468b = NONE;
    }
}
