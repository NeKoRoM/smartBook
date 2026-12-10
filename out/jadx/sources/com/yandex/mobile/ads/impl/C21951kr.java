package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kr */
/* JADX INFO: loaded from: classes4.dex */
public final class C21951kr {

    /* JADX INFO: renamed from: a */
    private final float f154764a;

    public C21951kr(float f3) {
        this.f154764a = f3;
    }

    /* JADX INFO: renamed from: a */
    public final float m138305a() {
        return this.f154764a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21951kr) && Float.compare(this.f154764a, ((C21951kr) obj).f154764a) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f154764a);
    }

    @NotNull
    public final String toString() {
        return "CoreNativeAdMedia(aspectRatio=" + this.f154764a + ")";
    }
}
