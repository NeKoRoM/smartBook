package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.reward.ServerSideReward;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class xq1 implements zl1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ServerSideReward f161036a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22428s8 f161037b;

    @JvmOverloads
    public xq1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull ServerSideReward serverSideReward, @NotNull C22428s8 adTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(serverSideReward, "serverSideReward");
        Intrinsics.m151744j(adTracker, "adTracker");
        this.f161036a = serverSideReward;
        this.f161037b = adTracker;
    }

    @Override // com.yandex.mobile.ads.impl.zl1
    /* JADX INFO: renamed from: a */
    public final void mo142796a() {
        this.f161037b.m140665a(this.f161036a.getRewardUrl());
    }
}
