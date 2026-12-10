package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.function.p306h.C16785a;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.imodel.IPlayModel;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import com.mbridge.msdk.newreward.player.iview.IPlayTempleView;
import com.mbridge.msdk.newreward.player.model.PlayTempleModel;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import java.io.File;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class PlayTemplePresenter extends BaseTemplatePresenter implements IPresenter {
    private final String TAG;

    public PlayTemplePresenter(IPlayTempleView iPlayTempleView) {
        super(iPlayTempleView);
        this.TAG = "PlayTemplePresenter";
        this.iView = (IPlayTempleView) Proxy.newProxyInstance(iPlayTempleView.getClass().getClassLoader(), new Class[]{IPlayTempleView.class, IBaseView.class}, new C16784e(iPlayTempleView, this.adapterModel, this.commandManager));
        this.playTempleModel = (IPlayModel) Proxy.newProxyInstance(PlayTempleModel.class.getClassLoader(), new Class[]{IPlayModel.class}, new C16784e(new PlayTempleModel(this.commandManager, this.rewardVideoListener), this.adapterModel, this.commandManager));
        this.TEMPLATE_MARK_TYPE = 2;
    }

    private void addPrivacy() {
        C16494ak.m113033a(1, this.iView.getPrivacyButton(), this.campaignEx, this.context, false, new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.3
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void close() {
                PlayTemplePresenter.this.resume();
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void showed() {
                PlayTemplePresenter.this.onPause();
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void summit(String str) {
                PlayTemplePresenter.this.resume();
            }
        });
    }

    private void initPlayer() {
        try {
            if (this.campaignEx.getVideoUrlEncode() != null) {
                File fileM113735g = this.adapterModel.m113735g(this.campaignEx.getRequestIdNotice());
                C16727c c16727c = this.commandManager;
                Object objM114009d = c16727c.m114009d(c16727c.m113995a("fullScreenWidth", Float.valueOf(C16494ak.m113078j(this.context)), "fullScreenHeight", Float.valueOf(C16494ak.m113075i(this.context)), "campaign", this.campaignEx, "orientation", Integer.valueOf(this.context.getResources().getConfiguration().orientation)), EnumC16730f.TEMP_PLAYER_INIT);
                if (objM114009d instanceof Map) {
                    Map map = (Map) objM114009d;
                    this.iView.setPlayerSize(((Integer) map.get("gravity")).intValue(), ((Integer) map.get("width")).intValue(), ((Integer) map.get("height")).intValue());
                }
                if (fileM113735g == null || !fileM113735g.exists()) {
                    this.iView.play(this.campaignEx.getVideoUrlEncode(), getBufferTimeout());
                } else {
                    this.iView.play(fileM113735g.getAbsolutePath(), getBufferTimeout());
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
            adShowFail(C16308a.m111939a(890004), 890004);
        }
    }

    private boolean parseRemoteViewData(C17247a c17247a) {
        boolean zInitViews = false;
        if (c17247a == null) {
            return false;
        }
        try {
            boolean zM115108c = c17247a.m115108c();
            this.is_dy = zM115108c;
            C16673e c16673e = this.adapterModel;
            if (c16673e != null) {
                c16673e.m113737g(zM115108c);
                this.campaignEx.setTemplateRenderSucc(this.is_dy);
            }
            if (c17247a.m115103a() == null) {
                return false;
            }
            c17247a.m115103a().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            try {
                this.iView.addViewToCurrentViewGroup(c17247a.m115103a());
                if (c17247a.m115107b() != null) {
                    Iterator<View> it = c17247a.m115107b().iterator();
                    while (it.hasNext()) {
                        it.next().setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.2
                            @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                            protected void onNoDoubleClick(View view) {
                                CampaignEx campaignEx = PlayTemplePresenter.this.campaignEx;
                                if (campaignEx != null) {
                                    campaignEx.setClickTempSource(C16453a.f123352g);
                                    if (view instanceof TextView) {
                                        PlayTemplePresenter.this.campaignEx.setTriggerClickSource(C16453a.f123358m);
                                    } else {
                                        PlayTemplePresenter.this.campaignEx.setTriggerClickSource(C16453a.f123359n);
                                    }
                                }
                                PlayTemplePresenter playTemplePresenter = PlayTemplePresenter.this;
                                playTemplePresenter.playTempleModel.onAdClick(playTemplePresenter.mBridgeIds);
                                PlayTemplePresenter playTemplePresenter2 = PlayTemplePresenter.this;
                                playTemplePresenter2.playTempleModel.eventClickUrl(playTemplePresenter2.redirectModel);
                                PlayTemplePresenter playTemplePresenter3 = PlayTemplePresenter.this;
                                playTemplePresenter3.playTempleModel.eventTrackingForClick(playTemplePresenter3.redirectModel);
                            }
                        });
                    }
                }
                zInitViews = this.iView.initViews(this.is_dy);
                return zInitViews;
            } catch (Exception e3) {
                C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
                return false;
            }
        } catch (Exception e4) {
            C16489af.m112967b("PlayTemplePresenter", e4.getMessage());
            return zInitViews;
        }
    }

    private void preLoadECMoreOfferData() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getendcard_url()) || !C16787c.m114221b(this.campaignEx.getendcard_url())) {
            return;
        }
        String strM113098a = C16500aq.m113098a(this.campaignEx.getendcard_url(), "mof");
        if (TextUtils.isEmpty(strM113098a)) {
            return;
        }
        try {
            if (Integer.parseInt(strM113098a) == 1) {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("retry", "2");
                this.playTempleModel.modelReport("m_mof_initiate", c16458e);
                C16727c c16727c = this.commandManager;
                c16727c.m114014e(c16727c.m113995a("campaign", this.campaignEx, "command_type", EnumC16730f.REQ_MORE_OFFER_CAMPAIGN, "more_offer_type", 2, "adapter_model", this.adapterModel), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.4
                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public void reqFailed(C16309b c16309b) {
                        C16458e c16458e2 = new C16458e();
                        c16458e2.m112758a("result", "2");
                        c16458e2.m112758a("code", Integer.valueOf(c16309b.m111943a()));
                        c16458e2.m112758a("retry", "2");
                        PlayTemplePresenter.this.playTempleModel.modelReport("m_mof_req_result", c16458e2);
                    }

                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public void reqSuccessful(Object obj) {
                        PlayTemplePresenter playTemplePresenter = PlayTemplePresenter.this;
                        playTemplePresenter.commandManager.m114001a(playTemplePresenter.adapterModel, "MoreOfferPreSendTrackingReceiver");
                        C16458e c16458e2 = new C16458e();
                        c16458e2.m112758a("result", "1");
                        c16458e2.m112758a("retry", "2");
                        PlayTemplePresenter.this.playTempleModel.modelReport("m_mof_req_result", c16458e2);
                    }
                });
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void preRenderEc() {
        try {
            C16673e c16673e = this.adapterModel;
            if (c16673e == null || !c16673e.m113708aj().equals("WEB_EC")) {
                return;
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114019i(c16727c.m113995a("web_resource_action", 1, "parent_temple", this.data.getRootViewGroup(), "adapter_model", this.adapterModel, "bridge_ids", this.campaignEx.getRequestIdNotice()), EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
        } catch (Exception e3) {
            C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume() {
        this.iView.resume();
        this.playTempleModel.eventTrackingForResume(this.redirectModel);
    }

    public void addBaitClickView() {
        try {
            IPlayTempleView iPlayTempleView = this.iView;
            if (iPlayTempleView == null || iPlayTempleView.getBaitClickView() == null) {
                return;
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114012e(c16727c.m113995a("campaign", this.campaignEx, "template_model", this.playTempleModel, "template_redirect_model", this.redirectModel, "bait_click_view", this.iView.getBaitClickView(), "mbridge_ids", this.mBridgeIds), EnumC16730f.ADD_BAIT_CLICK);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    public void addMoreOfferView(ViewGroup viewGroup) {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(this.campaignEx.getRewardTemplateMode().m112255e())) {
            return;
        }
        try {
            String strM113098a = C16500aq.m113098a(this.campaignEx.getRewardTemplateMode().m112255e(), "mof");
            if (TextUtils.isEmpty(strM113098a) || Integer.parseInt(strM113098a) != 1) {
                return;
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114011d(c16727c.m113995a("add_temple", 295, "parent_temple", viewGroup, "more_offer_type", 1, "command_type", EnumC16730f.SHOW_ADD_TEMPLE), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.6
                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public void reqFailed(C16309b c16309b) {
                }

                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                public void reqSuccessful(Object obj) {
                    try {
                        View view = (View) obj;
                        PlayTemplePresenter.this.moreOfferTemp = view;
                        view.setVisibility(0);
                        new C17268b().m115210a(PlayTemplePresenter.this.moreOfferTemp, 0, C16494ak.m113066f(C16315c.m112030m().m111984c()), 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f), 500L);
                        PlayTemplePresenter.this.iView.setTemplateWidthAndHeight(C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f));
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        super.click(view);
        if (view.getId() == filterFindViewId(this.is_dy, "mbridge_rl_playing_close")) {
            onCloseButtonClick();
            return;
        }
        if (view.getId() == filterFindViewId(this.is_dy, "mbridge_sound_switch")) {
            if (this.iView.getMuteState()) {
                this.iView.setMuteState(false);
                this.playTempleModel.eventTrackingForMute(this.redirectModel);
            } else {
                this.iView.setMuteState(true);
                this.playTempleModel.eventTrackingForUnMute(this.redirectModel);
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
        try {
            releaseSource();
            if (z2) {
                ((Activity) this.context).finish();
                C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
            }
            C16751d.m114091a().m114094a(this.adapterModel.m113662G());
        } catch (Throwable th) {
            C16489af.m112967b("PlayTemplePresenter", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() {
        C17249b.m115109a().m115110a(new C17276c().m115272a(this.rootParentView, this.campaignEx), new InterfaceC17262h() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterFail(EnumC17253a enumC17253a) {
                PlayTemplePresenter playTemplePresenter = PlayTemplePresenter.this;
                if (playTemplePresenter.playTempleModel == null) {
                    return;
                }
                playTemplePresenter.adShowFail(C16308a.m111939a(890008), 890008);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterSuccess(C17247a c17247a) {
                PlayTemplePresenter.this.initDataForView(c17247a);
            }
        });
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        try {
            preRenderEc();
            if (!parseRemoteViewData(c17247a)) {
                this.playTemplateRanderSuccess = false;
                closeAdOrShowEndCard();
            } else {
                initPlayer();
                addPrivacy();
                preLoadECMoreOfferData();
            }
        } catch (Exception e3) {
            C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
            adShowFail(C16308a.m111939a(890009), 890009);
        }
    }

    public void onBackPressed() {
        if (this.isAlertShowing || this.dialogContinueClicked || !this.closeBtnVisible) {
            return;
        }
        onCloseButtonClick();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void onDestroy() {
        super.onDestroy();
        try {
            releaseSource();
            C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
            C16751d.m114091a().m114094a(this.adapterModel.m113662G());
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
        if (!this.adapterModel.m113701ac()) {
            this.adapterModel.m113750n(true);
            this.playTempleModel.modelReport("2000146");
        }
        this.iView.release();
    }

    public void removeCurrPlayTemplateMoreOfferView(ViewGroup viewGroup) {
        View view;
        if (viewGroup == null || (view = this.moreOfferTemp) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public void setBackGrandImage() {
        try {
            C16404b.m112516a(this.context.getApplicationContext()).m112518a(this.campaignEx.getImageUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.5
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onSuccessLoad(Bitmap bitmap, String str) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    C16785a.m114211a(bitmap, new C16785a.a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayTemplePresenter.5.1
                        @Override // com.mbridge.msdk.newreward.function.p306h.C16785a.a
                        public void blurFailCallBack() {
                        }

                        @Override // com.mbridge.msdk.newreward.function.p306h.C16785a.a
                        public void blurSuccessCallBack(Bitmap bitmap2) {
                            PlayTemplePresenter.this.iView.setBackGroundImage(bitmap2);
                        }
                    });
                }
            });
        } catch (Exception e3) {
            C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
        }
    }

    public void windowFocusChanged() {
        int iM113064e;
        int iM113066f;
        try {
            if (!isHalfScreenOffer()) {
                C16727c c16727c = this.commandManager;
                Object objM114009d = c16727c.m114009d(c16727c.m113995a("fullScreenWidth", Float.valueOf(C16494ak.m113078j(this.context)), "fullScreenHeight", Float.valueOf(C16494ak.m113075i(this.context)), "campaign", this.campaignEx, "orientation", Integer.valueOf(this.context.getResources().getConfiguration().orientation)), EnumC16730f.TEMP_PLAYER_INIT);
                if (objM114009d instanceof Map) {
                    Map map = (Map) objM114009d;
                    this.iView.setPlayerSize(((Integer) map.get("gravity")).intValue(), ((Integer) map.get("width")).intValue(), ((Integer) map.get("height")).intValue());
                    return;
                }
                return;
            }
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
        } catch (Exception e3) {
            C16489af.m112967b("PlayTemplePresenter", e3.getMessage());
        }
    }
}
