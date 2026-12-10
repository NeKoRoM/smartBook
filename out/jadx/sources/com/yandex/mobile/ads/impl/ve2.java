package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.rewarded.Reward;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class ve2 implements Reward {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hl1 f159871a;

    public ve2(@NotNull hl1 rewardData) {
        Intrinsics.m151744j(rewardData, "rewardData");
        this.f159871a = rewardData;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ve2) && Intrinsics.m151739e(((ve2) obj).f159871a, this.f159871a);
    }

    @Override // com.yandex.mobile.ads.rewarded.Reward
    public final int getAmount() {
        return this.f159871a.getAmount();
    }

    @Override // com.yandex.mobile.ads.rewarded.Reward
    @NotNull
    public final String getType() {
        return this.f159871a.getType();
    }

    public final int hashCode() {
        return this.f159871a.hashCode();
    }
}
