package com.mbridge.msdk.newout;

import android.content.Context;
import com.mbridge.msdk.newreward.p292b.C16679d;
import com.mbridge.msdk.newreward.p292b.InterfaceC16678c;

/* JADX INFO: loaded from: classes11.dex */
public class MBRewardVideoHandler implements IMBRRewardVideoHandler {
    private InterfaceC16678c controller;
    private String unitId;

    public MBRewardVideoHandler(Context context, String str, String str2) {
        this.controller = null;
        this.controller = new C16679d(94, str, str2, false);
        this.unitId = str2;
    }

    @Override // com.mbridge.msdk.newout.IMBRRewardVideoHandler
    public boolean isReady() {
        return this.controller.mo113785a(true);
    }

    @Override // com.mbridge.msdk.newout.IMBRRewardVideoHandler
    public void load() {
        this.controller.mo113784a(true, "");
    }

    @Override // com.mbridge.msdk.newout.IMBRRewardVideoHandler
    public void load(String str) {
        this.controller.mo113784a(true, str);
    }

    @Override // com.mbridge.msdk.newout.IMBRRewardVideoHandler
    public void setRewardVideoListener(RewardVideoListener rewardVideoListener) {
        this.controller.mo113782a(rewardVideoListener);
    }

    @Override // com.mbridge.msdk.newout.IMBRRewardVideoHandler
    public void show(String str) {
        this.controller.mo113783a(str, "", "");
    }
}
