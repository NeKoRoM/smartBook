package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.reward.ClientSideReward;
import com.monetization.ads.base.model.reward.RewardData;
import com.monetization.ads.base.model.reward.ServerSideReward;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class am1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bm1 f150005a;

    public am1(@NotNull ng1 rewardedListener) {
        Intrinsics.m151744j(rewardedListener, "rewardedListener");
        this.f150005a = rewardedListener;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final zl1 m134029a(@NotNull Context context, @Nullable C21976l7 c21976l7, @NotNull C21645g3 adConfiguration) {
        RewardData rewardDataM138400F;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        if (c21976l7 == null || (rewardDataM138400F = c21976l7.m138400F()) == null) {
            return null;
        }
        if (rewardDataM138400F.getServerSideRewardType()) {
            ServerSideReward serverSideReward = rewardDataM138400F.getServerSideReward();
            if (serverSideReward != null) {
                return new xq1(context, adConfiguration, serverSideReward, new C22428s8(context, adConfiguration));
            }
            return null;
        }
        ClientSideReward clientSideReward = rewardDataM138400F.getClientSideReward();
        if (clientSideReward != null) {
            return new C22770xm(clientSideReward, this.f150005a, new vp1(clientSideReward.getRewardAmount(), clientSideReward.getRewardType()));
        }
        return null;
    }
}
