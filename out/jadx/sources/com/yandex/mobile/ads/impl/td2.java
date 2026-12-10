package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.yandex.mobile.ads.common.ImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class td2 implements ImpressionData {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AdImpressionData f158746a;

    public td2(@NotNull AdImpressionData impressionData) {
        Intrinsics.m151744j(impressionData, "impressionData");
        this.f158746a = impressionData;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof td2) && Intrinsics.m151739e(((td2) obj).f158746a, this.f158746a);
    }

    @Override // com.yandex.mobile.ads.common.ImpressionData
    @NotNull
    public final String getRawData() {
        return this.f158746a.getRawData();
    }

    public final int hashCode() {
        return this.f158746a.hashCode();
    }
}
