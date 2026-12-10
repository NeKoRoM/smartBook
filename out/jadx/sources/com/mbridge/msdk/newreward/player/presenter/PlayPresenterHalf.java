package com.mbridge.msdk.newreward.player.presenter;

import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.newreward.player.iview.ICusTemplateView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
public class PlayPresenterHalf extends PlayTemplePresenter {
    private ICusTemplateView iTemplateView;
    private MBridgeClickCTAView mClickCTAView;
    private String templateUrl;

    public PlayPresenterHalf(IPlayTempleView iPlayTempleView) {
        super(iPlayTempleView);
        this.iTemplateView = (ICusTemplateView) Proxy.newProxyInstance(iPlayTempleView.getClass().getClassLoader(), new Class[]{ICusTemplateView.class}, new C16784e(iPlayTempleView, this.adapterModel, this.commandManager));
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            this.templateUrl = campaignEx.getRewardTemplateMode().m112255e();
        }
    }

    private void addCTAView() {
        if (this.mClickCTAView == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(this.context);
            this.mClickCTAView = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.campaignEx);
            this.mClickCTAView.setUnitId(this.adapterModel.m113663H());
            this.mClickCTAView.preLoadData(null);
            this.mClickCTAView.setCtaClickCallBack(new MBridgeClickCTAView.InterfaceC17302a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenterHalf.2
                @Override // com.mbridge.msdk.video.module.MBridgeClickCTAView.InterfaceC17302a
                public void ctaClick() {
                    CampaignEx campaignEx = PlayPresenterHalf.this.campaignEx;
                    if (campaignEx != null) {
                        campaignEx.setClickTempSource(C16453a.f123352g);
                        PlayPresenterHalf.this.campaignEx.setTriggerClickSource(C16453a.f123358m);
                    }
                    PlayPresenterHalf playPresenterHalf = PlayPresenterHalf.this;
                    playPresenterHalf.playTempleModel.onAdClick(playPresenterHalf.mBridgeIds);
                    PlayPresenterHalf playPresenterHalf2 = PlayPresenterHalf.this;
                    playPresenterHalf2.playTempleModel.eventClickUrl(playPresenterHalf2.redirectModel);
                    PlayPresenterHalf playPresenterHalf3 = PlayPresenterHalf.this;
                    playPresenterHalf3.playTempleModel.eventTrackingForClick(playPresenterHalf3.redirectModel);
                }
            });
        }
        this.iTemplateView.addCTAViewToLayout(this.mClickCTAView, 0);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        super.click(view);
        try {
            if (view.getId() == filterFindViewId(this.is_dy, "mbridge_rl_playing_close")) {
                if (this.ivRewardMode == C16393a.f123060H) {
                    showIVRewardDialogOnCloseMode();
                } else {
                    C16727c c16727c = this.commandManager;
                    c16727c.m114017g(c16727c.m113995a("add_temple", "HALF_TEMPLATE_EC", "adapter_model", this.adapterModel, "parent_temple", this.data.getRootViewGroup()), EnumC16730f.SHOW_ADD_TEMPLE);
                    this.iView.removeTempleFromSuperView(this.data.getRootViewGroup());
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() throws Throwable {
        C17249b.m115109a().m115110a(new C17276c().m115273a(this.rootParentView, this.campaignEx, C16787c.m114221b(this.templateUrl)), new InterfaceC17262h() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayPresenterHalf.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterFail(EnumC17253a enumC17253a) {
                PlayPresenterHalf playPresenterHalf = PlayPresenterHalf.this;
                if (playPresenterHalf.playTempleModel == null) {
                    return;
                }
                playPresenterHalf.adShowFail(C16308a.m111939a(890008), 890008);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterSuccess(C17247a c17247a) {
                PlayPresenterHalf.this.initDataForView(c17247a);
            }
        });
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i3) {
        super.onPlayStarted(i3);
        addCTAView();
    }

    public void setHalfWH() {
        int iM113064e;
        int iM113066f;
        this.data.getRootViewGroup().setBackgroundColor(-1728053248);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.data.getRootViewGroup().getLayoutParams();
        layoutParams.gravity = 17;
        if ((this.campaignEx.getRewardTemplateMode() != null ? this.campaignEx.getRewardTemplateMode().m112251b() : C16526x.m113182a(this.context).getConfiguration().orientation) == 1) {
            iM113064e = (int) (C16494ak.m113064e(this.context) * 0.55f);
            iM113066f = (int) (C16494ak.m113066f(this.context) * 0.65f);
        } else {
            iM113064e = (int) (C16494ak.m113064e(this.context) * 0.6f);
            iM113066f = (int) (C16494ak.m113066f(this.context) * 0.6f);
        }
        layoutParams.height = iM113064e;
        layoutParams.width = iM113066f;
        this.iView.setPlayerSize(17, iM113066f, iM113064e);
        this.data.getRootViewGroup().setLayoutParams(layoutParams);
    }
}
