package com.mbridge.msdk.newreward.player.presenter;

import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.newreward.function.p303e.C16774f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.player.iview.ICusTemplateView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public class PlayPresenter102 extends PlayTemplePresenter {
    ICusTemplateView iTemplateView;
    int interactiveType;
    MBridgeClickCTAView mClickCTAView;
    C16774f settingModel;

    public PlayPresenter102(IPlayTempleView iPlayTempleView) {
        super(iPlayTempleView);
        this.iTemplateView = (ICusTemplateView) Proxy.newProxyInstance(iPlayTempleView.getClass().getClassLoader(), new Class[]{ICusTemplateView.class}, new C16784e(iPlayTempleView, this.adapterModel, this.commandManager));
        C16774f c16774fM113764x = this.adapterModel.m113764x();
        this.settingModel = c16774fM113764x;
        this.interactiveType = c16774fM113764x.m114171b().m115834g();
    }

    private void addCTAView() {
        if (this.interactiveType < -1) {
            return;
        }
        if (this.mClickCTAView == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(this.context);
            this.mClickCTAView = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.campaignEx);
            this.mClickCTAView.setUnitId(this.adapterModel.m113663H());
            this.mClickCTAView.preLoadData(null);
            this.mClickCTAView.setCtaClickCallBack(new MBridgeClickCTAView.InterfaceC17302a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenter102.1
                @Override // com.mbridge.msdk.video.module.MBridgeClickCTAView.InterfaceC17302a
                public void ctaClick() {
                    CampaignEx campaignEx = PlayPresenter102.this.campaignEx;
                    if (campaignEx != null) {
                        campaignEx.setClickTempSource(C16453a.f123352g);
                        PlayPresenter102.this.campaignEx.setTriggerClickSource(C16453a.f123358m);
                    }
                    PlayPresenter102 playPresenter102 = PlayPresenter102.this;
                    playPresenter102.playTempleModel.onAdClick(playPresenter102.mBridgeIds);
                    PlayPresenter102 playPresenter103 = PlayPresenter102.this;
                    playPresenter103.playTempleModel.eventClickUrl(playPresenter103.redirectModel);
                    PlayPresenter102 playPresenter104 = PlayPresenter102.this;
                    playPresenter104.playTempleModel.eventTrackingForClick(playPresenter104.redirectModel);
                }
            });
        }
        int i3 = this.interactiveType;
        if (i3 >= 0) {
            this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
            return;
        }
        if (i3 == -1) {
            if (this.iTemplateView.getCTAViewState() == 0) {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 8);
            } else {
                this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
                this.rootParentView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenter102.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PlayPresenter102 playPresenter102 = PlayPresenter102.this;
                        playPresenter102.iTemplateView.addCTAViewToLayout(playPresenter102.mClickCTAView, 8);
                    }
                }, 3000L);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        super.click(view);
        if (view.getId() == filterFindViewId(this.is_dy, "mbridge_vfpv")) {
            addCTAView();
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i3, int i4) {
        super.onPlayProgress(i3, i4);
        int i5 = this.interactiveType;
        if (i5 == -1 || i3 != i5) {
            return;
        }
        addCTAView();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i3) {
        super.onPlayStarted(i3);
        if (this.interactiveType == 0) {
            addCTAView();
        }
    }
}
