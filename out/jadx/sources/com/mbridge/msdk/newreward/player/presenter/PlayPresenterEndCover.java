package com.mbridge.msdk.newreward.player.presenter;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16488ae;
import com.mbridge.msdk.newreward.player.iview.IECoverTemplateView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;

/* JADX INFO: loaded from: classes8.dex */
public class PlayPresenterEndCover extends PlayTemplePresenter {
    IECoverTemplateView ieCoverTemplateView;

    public PlayPresenterEndCover(IPlayTempleView iPlayTempleView) {
        super(iPlayTempleView);
        if (iPlayTempleView instanceof IECoverTemplateView) {
            this.ieCoverTemplateView = (IECoverTemplateView) iPlayTempleView;
        }
    }

    private void setViewSourceInfo() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null) {
            return;
        }
        try {
            IECoverTemplateView iECoverTemplateView = this.ieCoverTemplateView;
            if (iECoverTemplateView instanceof IECoverTemplateView) {
                iECoverTemplateView.setTitle(campaignEx.getAppName());
                this.ieCoverTemplateView.setCtaBtn(this.campaignEx.getAdCall());
                this.ieCoverTemplateView.setDesc(this.campaignEx.getAppDesc());
                if (TextUtils.isEmpty(this.campaignEx.getIconUrl())) {
                    return;
                }
                C16404b.m112516a(this.context.getApplicationContext()).m112518a(this.campaignEx.getIconUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenterEndCover.1
                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onFailedLoad(String str, String str2) {
                    }

                    @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                    public void onSuccessLoad(Bitmap bitmap, String str) {
                        if (bitmap == null) {
                            return;
                        }
                        try {
                            if (bitmap.isRecycled()) {
                                return;
                            }
                            PlayPresenterEndCover.this.ieCoverTemplateView.setIconImageView(C16488ae.m112962a(bitmap, 1, 8));
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                e3.printStackTrace();
                            }
                        }
                    }
                });
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        try {
            if (view.getId() == filterFindViewId(false, "mbridge_vec_iv_close")) {
                finish(true);
                return;
            }
            if (view.getId() == filterFindViewId(false, "mbridge_vec_btn")) {
                CampaignEx campaignEx = this.campaignEx;
                if (campaignEx != null) {
                    campaignEx.setClickTempSource(C16453a.f123352g);
                    this.campaignEx.setTriggerClickSource(C16453a.f123358m);
                }
                this.playTempleModel.onAdClick(this.mBridgeIds);
                this.playTempleModel.eventClickUrl(this.redirectModel);
                this.playTempleModel.eventTrackingForClick(this.redirectModel);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            finish(true);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() {
        this.iView.initViews(false);
        setViewSourceInfo();
    }
}
