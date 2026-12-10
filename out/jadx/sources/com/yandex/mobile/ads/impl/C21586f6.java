package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21586f6 {

    /* JADX INFO: renamed from: a */
    private final long f152299a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C21653g6 f152300b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final EnumC21717h6 f152301c;

    public C21586f6(long j3, @Nullable C21653g6 c21653g6, @Nullable EnumC21717h6 enumC21717h6) {
        this.f152299a = j3;
        this.f152300b = c21653g6;
        this.f152301c = enumC21717h6;
    }

    /* JADX INFO: renamed from: a */
    public final long m136100a() {
        return this.f152299a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C21653g6 m136101b() {
        return this.f152300b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final EnumC21717h6 m136102c() {
        return this.f152301c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21586f6)) {
            return false;
        }
        C21586f6 c21586f6 = (C21586f6) obj;
        return this.f152299a == c21586f6.f152299a && Intrinsics.m151739e(this.f152300b, c21586f6.f152300b) && this.f152301c == c21586f6.f152301c;
    }

    public final int hashCode() {
        int iM42684a = AbstractC3742q.m42684a(this.f152299a) * 31;
        C21653g6 c21653g6 = this.f152300b;
        int iHashCode = (iM42684a + (c21653g6 == null ? 0 : c21653g6.hashCode())) * 31;
        EnumC21717h6 enumC21717h6 = this.f152301c;
        return iHashCode + (enumC21717h6 != null ? enumC21717h6.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "AdPodItem(duration=" + this.f152299a + ", skip=" + this.f152300b + ", transitionPolicy=" + this.f152301c + ")";
    }
}
