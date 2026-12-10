package com.mbridge.msdk.newreward.player.presenter;

import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.player.iview.ICusTemplateView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public class PlayPresenter902 extends PlayTemplePresenter {
    ICusTemplateView iTemplateView;
    int iaTp;
    int interactiveType;
    MBridgeClickCTAView mClickCTAView;
    C16774f settingModel;
    String templateUrl;

    public PlayPresenter902(IPlayTempleView iPlayTempleView) {
        super(iPlayTempleView);
        this.iTemplateView = (ICusTemplateView) Proxy.newProxyInstance(iPlayTempleView.getClass().getClassLoader(), new Class[]{ICusTemplateView.class}, new C16784e(iPlayTempleView, this.adapterModel, this.commandManager));
        C16774f c16774fM113764x = this.adapterModel.m113764x();
        this.settingModel = c16774fM113764x;
        this.interactiveType = c16774fM113764x.m114171b().m115834g();
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            this.templateUrl = campaignEx.getRewardTemplateMode().m112255e();
        }
        this.iaTp = C16494ak.m113021a(this.templateUrl, "ia_tp", -5);
    }

    private void addCTAView() {
        if (this.mClickCTAView == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(this.context);
            this.mClickCTAView = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.campaignEx);
            this.mClickCTAView.setUnitId(this.adapterModel.m113663H());
            this.mClickCTAView.preLoadData(null);
            this.mClickCTAView.setCtaClickCallBack(new MBridgeClickCTAView.InterfaceC17302a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenter902.1
                @Override // com.mbridge.msdk.video.module.MBridgeClickCTAView.InterfaceC17302a
                public void ctaClick() {
                    CampaignEx campaignEx = PlayPresenter902.this.campaignEx;
                    if (campaignEx != null) {
                        campaignEx.setClickTempSource(C16453a.f123352g);
                        PlayPresenter902.this.campaignEx.setTriggerClickSource(C16453a.f123358m);
                    }
                    PlayPresenter902 playPresenter902 = PlayPresenter902.this;
                    playPresenter902.playTempleModel.onAdClick(playPresenter902.mBridgeIds);
                    PlayPresenter902 playPresenter903 = PlayPresenter902.this;
                    playPresenter903.playTempleModel.eventClickUrl(playPresenter903.redirectModel);
                    PlayPresenter902 playPresenter904 = PlayPresenter902.this;
                    playPresenter904.playTempleModel.eventTrackingForClick(playPresenter904.redirectModel);
                }
            });
        }
        int i3 = this.iaTp;
        if (i3 == -5) {
            if (this.iTemplateView.getCTAViewState() == 0) {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 8);
                return;
            } else {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
                this.rootParentView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenter902.3
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayPresenter902 playPresenter902 = PlayPresenter902.this;
                        playPresenter902.iTemplateView.addCTAViewToLayout(playPresenter902.mClickCTAView, 8);
                    }
                }, 3000L);
                return;
            }
        }
        if (i3 == -3) {
            return;
        }
        if (i3 == -1) {
            if (this.iTemplateView.getCTAViewState() != 0) {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
                this.rootParentView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenter902.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayPresenter902 playPresenter902 = PlayPresenter902.this;
                        playPresenter902.iTemplateView.addCTAViewToLayout(playPresenter902.mClickCTAView, 8);
                    }
                }, 3000L);
            } else {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 8);
            }
        }
        if (this.iaTp >= 0) {
            this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        super.click(view);
        addCTAView();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i3, int i4) {
        super.onPlayProgress(i3, i4);
        int i5 = this.iaTp;
        if (i5 != -5) {
            this.interactiveType = i5;
        }
        int i6 = this.interactiveType;
        if (i6 == -1 || i3 != i6) {
            return;
        }
        addCTAView();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i3) {
        super.onPlayStarted(i3);
        if (this.iaTp == 0 || this.interactiveType == 0) {
            addCTAView();
        }
    }
}
