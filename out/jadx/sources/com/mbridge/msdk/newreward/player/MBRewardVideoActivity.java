package com.mbridge.msdk.newreward.player;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.command.retention.BridgeParameter;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.iview.IMetaData;
import com.mbridge.msdk.newreward.player.presenter.ActivityPresenter;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes8.dex */
public class MBRewardVideoActivity extends BaseActivity implements IMetaData {
    Object data;
    ViewGroup viewGroup;

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public void activityReport(String str) {
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public void activityReport(String str, C16458e c16458e) {
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public Object getDate() {
        return this.data;
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public ViewGroup getRootViewGroup() {
        return this.viewGroup;
    }

    @Override // com.mbridge.msdk.newreward.player.BaseActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(C16526x.m113181a(getApplicationContext(), "mbridge_activity", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        this.viewGroup = viewGroup;
        setContentView(viewGroup);
        this.activityPresenter = new ActivityPresenter(this, getIntent().getStringExtra(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public void onShowFail(@BridgeParameter(key = "reason") String str, @BridgeParameter(key = "code") int i3) {
        try {
            C16673e c16673eM114021a = C16728d.m114020a().m114021a(getIntent().getStringExtra(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID));
            if (c16673eM114021a != null && !c16673eM114021a.m113680Y()) {
                c16673eM114021a.m113742j(true);
                if (c16673eM114021a.m113666K() != null) {
                    c16673eM114021a.m113666K().onShowFail(c16673eM114021a.m113674S(), str);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        finish();
    }

    @Override // com.mbridge.msdk.newreward.player.iview.IMetaData
    public void setDate(Object obj) {
        this.data = obj;
    }
}
