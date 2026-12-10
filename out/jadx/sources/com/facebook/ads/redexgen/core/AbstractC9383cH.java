package com.facebook.ads.redexgen.core;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9383cH implements InterfaceC71200p {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0G();

    public abstract AbstractC71451E A0H();

    public abstract boolean A0I();

    public final void A00(int i3) {
        this.A00 = i3;
    }

    public final void A01(long j3) {
        this.A01 = j3;
    }

    public final void A02(RewardData rewardData) {
        this.A02 = rewardData;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71200p
    public final AdPlacementType A82() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
