package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.reward.ClientSideReward;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xm */
/* JADX INFO: loaded from: classes6.dex */
public final class C22770xm implements zl1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bm1 f160997a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vp1 f160998b;

    @JvmOverloads
    public C22770xm(@NotNull ClientSideReward clientSideReward, @NotNull bm1 rewardedListener, @NotNull vp1 reward) {
        Intrinsics.m151744j(clientSideReward, "clientSideReward");
        Intrinsics.m151744j(rewardedListener, "rewardedListener");
        Intrinsics.m151744j(reward, "reward");
        this.f160997a = rewardedListener;
        this.f160998b = reward;
    }

    @Override // com.yandex.mobile.ads.impl.zl1
    /* JADX INFO: renamed from: a */
    public final void mo142796a() {
        this.f160997a.mo134537a(this.f160998b);
    }
}
