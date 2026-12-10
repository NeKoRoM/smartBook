package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.parser.offset.VastTimeOffset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ez1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152216a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152217b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final VastTimeOffset f152218c;

    public ez1(@NotNull String event, @NotNull String trackingUrl, @Nullable VastTimeOffset vastTimeOffset) {
        Intrinsics.m151744j(event, "event");
        Intrinsics.m151744j(trackingUrl, "trackingUrl");
        this.f152216a = event;
        this.f152217b = trackingUrl;
        this.f152218c = vastTimeOffset;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136033a() {
        return this.f152216a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final VastTimeOffset m136034b() {
        return this.f152218c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m136035c() {
        return this.f152217b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ez1)) {
            return false;
        }
        ez1 ez1Var = (ez1) obj;
        return Intrinsics.m151739e(this.f152216a, ez1Var.f152216a) && Intrinsics.m151739e(this.f152217b, ez1Var.f152217b) && Intrinsics.m151739e(this.f152218c, ez1Var.f152218c);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f152217b, this.f152216a.hashCode() * 31, 31);
        VastTimeOffset vastTimeOffset = this.f152218c;
        return iM139341a + (vastTimeOffset == null ? 0 : vastTimeOffset.hashCode());
    }

    @NotNull
    public final String toString() {
        return "TrackingEvent(event=" + this.f152216a + ", trackingUrl=" + this.f152217b + ", offset=" + this.f152218c + ")";
    }
}
