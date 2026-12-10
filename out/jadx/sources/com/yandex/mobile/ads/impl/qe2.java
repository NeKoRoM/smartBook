package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.NativeAdMedia;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class qe2 implements NativeAdMedia {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21951kr f157280a;

    public qe2(@NotNull C21951kr media) {
        Intrinsics.m151744j(media, "media");
        this.f157280a = media;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qe2) && Intrinsics.m151739e(this.f157280a, ((qe2) obj).f157280a);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdMedia
    public final float getAspectRatio() {
        return this.f157280a.m138305a();
    }

    public final int hashCode() {
        return this.f157280a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexNativeAdMediaAdapter(media=" + this.f157280a + ")";
    }
}
