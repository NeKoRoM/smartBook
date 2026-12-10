package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x4 */
/* JADX INFO: loaded from: classes14.dex */
public final class C22730x4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC22809y4 f160771a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Map<String, Object> f160772b;

    public C22730x4(@NotNull EnumC22809y4 adLoadingPhaseType, @NotNull Map<String, ? extends Object> reportParameters) {
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(reportParameters, "reportParameters");
        this.f160771a = adLoadingPhaseType;
        this.f160772b = reportParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC22809y4 m142659a() {
        return this.f160771a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, Object> m142660b() {
        return this.f160772b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22730x4)) {
            return false;
        }
        C22730x4 c22730x4 = (C22730x4) obj;
        return this.f160771a == c22730x4.f160771a && Intrinsics.m151739e(this.f160772b, c22730x4.f160772b);
    }

    public final int hashCode() {
        return this.f160772b.hashCode() + (this.f160771a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "AdLoadingPhase(adLoadingPhaseType=" + this.f160771a + ", reportParameters=" + this.f160772b + ")";
    }
}
