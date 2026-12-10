package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.playback.model.SkipInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class bf2 implements SkipInfo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t52 f150382a;

    public bf2(@NotNull t52 skipInfo) {
        Intrinsics.m151744j(skipInfo, "skipInfo");
        this.f150382a = skipInfo;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bf2) && Intrinsics.m151739e(this.f150382a, ((bf2) obj).f150382a);
    }

    @Override // com.yandex.mobile.ads.video.playback.model.SkipInfo
    public final long getSkipOffset() {
        return this.f150382a.m140988a();
    }

    public final int hashCode() {
        return this.f150382a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexSkipInfo(skipInfo=" + this.f150382a + ")";
    }
}
