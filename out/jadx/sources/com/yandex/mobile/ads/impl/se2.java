package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.video.InterfaceC22935b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class se2 implements InterfaceC22935b {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22018lr f158332a;

    public se2(@NotNull C22018lr nativeAdVideoController) {
        Intrinsics.m151744j(nativeAdVideoController, "nativeAdVideoController");
        this.f158332a = nativeAdVideoController;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof se2) && Intrinsics.m151739e(this.f158332a, ((se2) obj).f158332a);
    }

    public final int hashCode() {
        return this.f158332a.hashCode();
    }

    @Override // com.yandex.mobile.ads.nativeads.video.InterfaceC22935b, com.yandex.mobile.ads.nativeads.video.NativeAdVideoController
    public final void pauseAd() {
        this.f158332a.m138633a();
    }

    @Override // com.yandex.mobile.ads.nativeads.video.InterfaceC22935b, com.yandex.mobile.ads.nativeads.video.NativeAdVideoController
    public final void resumeAd() {
        this.f158332a.m138634b();
    }

    @NotNull
    public final String toString() {
        return "YandexNativeAdVideoControllerAdapter(nativeAdVideoController=" + this.f158332a + ")";
    }
}
