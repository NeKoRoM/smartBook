package com.mbridge.msdk.video.p315bt.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.p338a.C17397k;

/* JADX INFO: loaded from: classes10.dex */
public class MBridgeBTNativeECDiff extends BTBaseView {
    public View ctaView;

    public MBridgeBTNativeECDiff(Context context) {
        super(context);
    }

    public MBridgeBTNativeECDiff(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean checkChinaProgressBarStatus() {
        return false;
    }

    public void doChinaJumpClick(Context context, C17397k c17397k) {
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.p315bt.module.BTBaseView
    public void onDestory() {
    }

    public void setChinaCTAData(CampaignEx campaignEx) {
    }
}
