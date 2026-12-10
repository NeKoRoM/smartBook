package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21306b2 {

    /* JADX INFO: renamed from: a */
    private final boolean f150171a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final EnumC22870z1 f150172b;

    /* JADX INFO: renamed from: c */
    private final long f150173c;

    /* JADX INFO: renamed from: d */
    private final int f150174d;

    public C21306b2(boolean z2, @NotNull EnumC22870z1 requestPolicy, long j3, int i3) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f150171a = z2;
        this.f150172b = requestPolicy;
        this.f150173c = j3;
        this.f150174d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m134153a() {
        return this.f150174d;
    }

    /* JADX INFO: renamed from: b */
    public final long m134154b() {
        return this.f150173c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final EnumC22870z1 m134155c() {
        return this.f150172b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m134156d() {
        return this.f150171a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21306b2)) {
            return false;
        }
        C21306b2 c21306b2 = (C21306b2) obj;
        return this.f150171a == c21306b2.f150171a && this.f150172b == c21306b2.f150172b && this.f150173c == c21306b2.f150173c && this.f150174d == c21306b2.f150174d;
    }

    public final int hashCode() {
        return this.f150174d + ((AbstractC3742q.m42684a(this.f150173c) + ((this.f150172b.hashCode() + (AbstractC0536a.m3176a(this.f150171a) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "AdBlockerState(wasDetected=" + this.f150171a + ", requestPolicy=" + this.f150172b + ", lastUpdateTime=" + this.f150173c + ", failedRequestsCount=" + this.f150174d + ")";
    }
}
