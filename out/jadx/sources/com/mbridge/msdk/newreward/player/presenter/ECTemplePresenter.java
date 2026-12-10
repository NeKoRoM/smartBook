package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.function.p306h.C16785a;
import com.mbridge.msdk.newreward.player.imodel.IECModel;
import com.mbridge.msdk.newreward.player.iview.IBaseView;
import com.mbridge.msdk.newreward.player.iview.IECTempleView;
import com.mbridge.msdk.newreward.player.model.ECTempleModel;
import com.mbridge.msdk.newreward.player.redirect.RedirectModel;
import com.mbridge.msdk.newreward.player.redirect.UrlReDirectController;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ECTemplePresenter extends AbsPresenter {
    public static final int MIN_CLICK_DELAY_TIME = 2000;
    final int END_CARD_BUILD_TYPE;
    private final String TAG;
    Runnable alacRunnable;
    IECModel ecTempleModel;
    IECTempleView iecView;
    private long lastClickTime;
    Handler mHandler;
    Runnable miniCardRunnable;
    int nLogo;

    public ECTemplePresenter(IECTempleView iECTempleView) {
        super(iECTempleView);
        this.TAG = "ECTemplePresenter";
        this.END_CARD_BUILD_TYPE = 1;
        this.nLogo = 1;
        this.lastClickTime = 0L;
        this.iecView = (IECTempleView) Proxy.newProxyInstance(iECTempleView.getClass().getClassLoader(), new Class[]{IECTempleView.class, IBaseView.class}, new C16784e(iECTempleView, this.adapterModel, this.commandManager));
        this.ecTempleModel = (IECModel) Proxy.newProxyInstance(ECTempleModel.class.getClassLoader(), new Class[]{IECModel.class}, new C16784e(new ECTempleModel(this.commandManager, this.rewardVideoListener), this.adapterModel, this.commandManager));
        this.TEMPLATE_MARK_TYPE = 3;
    }

    private void closeViewClick() {
        try {
            this.iecView.removeTempleFromSuperView(this.data.getRootViewGroup());
            if (isIVRewardEnable()) {
                this.rewardVideoListener.onAdCloseWithIVReward(this.mBridgeIds, this.adapterModel.m113700ab(), this.adapterModel.m113763w());
            }
            adClosed();
            this.ecTempleModel.onCloseViewClick(1);
            if (!this.isIV && !this.adapterModel.m113679X() && this.adapterModel.m113700ab()) {
                this.adapterModel.m113741i(true);
                this.ecTempleModel.eventAddReward(this.redirectModel);
            }
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
        finish(true);
    }

    private void doClickJump() {
        try {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            if (timeInMillis - this.lastClickTime < 2000) {
                return;
            }
            this.lastClickTime = timeInMillis;
            new UrlReDirectController().setCommandManager(this.commandManager);
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx != null) {
                campaignEx.setClickTempSource(C16453a.f123353h);
                this.campaignEx.setTriggerClickSource(C16453a.f123358m);
            }
            this.ecTempleModel.eventClickUrl(this.redirectModel);
            this.ecTempleModel.eventTrackingForClick(this.redirectModel);
            this.ecTempleModel.onAdClick(this.mBridgeIds);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private void initPrivacyButton() {
        C16494ak.m113033a(2, this.iecView.getNoticeIV(), this.campaignEx, this.context, true, new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.2
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void close() {
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void showed() {
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void summit(String str) {
            }
        });
    }

    private void loadBigImageAndBlurBG() {
        try {
            C16404b.m112516a(this.context.getApplicationContext()).m112518a(this.campaignEx.getImageUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.4
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onSuccessLoad(Bitmap bitmap, String str) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        ECTemplePresenter eCTemplePresenter = ECTemplePresenter.this;
                        ECTemplePresenter.this.iecView.setImageBitMap(eCTemplePresenter.filterFindViewId(eCTemplePresenter.is_dy, "mbridge_iv_adbanner"), bitmap);
                        C16785a.m114211a(bitmap, new C16785a.a() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.4.1
                            @Override // com.mbridge.msdk.newreward.function.p306h.C16785a.a
                            public void blurFailCallBack() {
                            }

                            @Override // com.mbridge.msdk.newreward.function.p306h.C16785a.a
                            public void blurSuccessCallBack(Bitmap bitmap2) {
                                ECTemplePresenter.this.iecView.setBlurBackGround(bitmap2);
                            }
                        });
                    } catch (Exception e3) {
                        C16489af.m112967b("ECTemplePresenter", e3.getMessage());
                    }
                }
            });
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    private void loadIconImage() {
        try {
            C16404b.m112516a(this.context.getApplicationContext()).m112518a(this.campaignEx.getIconUrl(), new InterfaceC16405c() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.3
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public void onSuccessLoad(Bitmap bitmap, String str) {
                    try {
                        ECTemplePresenter eCTemplePresenter = ECTemplePresenter.this;
                        ECTemplePresenter.this.iecView.setImageBitMap(eCTemplePresenter.filterFindViewId(eCTemplePresenter.is_dy, "mbridge_iv_icon"), bitmap);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    private void setNLogo() {
        Drawable drawable;
        String str;
        try {
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                drawable = this.context.getResources().getDrawable(this.context.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C16315c.m112030m().m111993g()));
                str = "AD";
            } else {
                drawable = this.context.getResources().getDrawable(this.context.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C16315c.m112030m().m111993g()));
                str = "广告";
            }
            this.iecView.setNLogo(this.nLogo, str, drawable);
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adClosed() {
        if (this.adapterModel.m113699aa()) {
            return;
        }
        this.adapterModel.m113747l(true);
        if (this.reward != null) {
            this.ecTempleModel.onAdClose(this.mBridgeIds, new RewardInfo(this.adapterModel.m113700ab(), this.reward.m115751a(), String.valueOf(this.reward.m115754b())), 2);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowFail(String str, int i3) {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        super.adShowFail(str, i3);
        this.ecTempleModel.onShowFail(this.mBridgeIds, str, i3);
        finish(true);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowSuccess() {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        super.adShowSuccess();
        this.adapterModel.m113742j(true);
        this.ecTempleModel.onAdShow(this.mBridgeIds);
        this.ecTempleModel.eventImpression(this.redirectModel);
        this.ecTempleModel.eventOnlyImpression(this.redirectModel);
        this.ecTempleModel.eventPvUrls(this.redirectModel);
        this.ecTempleModel.eventTrackingForImpression(this.redirectModel);
    }

    public void addBaitClickView() {
        try {
            IECTempleView iECTempleView = this.iecView;
            if (iECTempleView == null || iECTempleView.getBaitClickView() == null) {
                return;
            }
            C16727c c16727c = this.commandManager;
            c16727c.m114012e(c16727c.m113995a("campaign", this.campaignEx, "template_model", this.ecTempleModel, "template_redirect_model", this.redirectModel, "bait_click_view", this.iecView.getBaitClickView(), "mbridge_ids", this.mBridgeIds), EnumC16730f.ADD_BAIT_CLICK);
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    public void addShakeView() {
        try {
            C16727c c16727c = this.commandManager;
            Object objM114012e = c16727c.m114012e(c16727c.m113995a("campaign", this.campaignEx, "template_model", this.ecTempleModel, "template_redirect_model", this.redirectModel, "mbridge_ids", this.mBridgeIds), EnumC16730f.ADD_SHAKE_VIEW);
            if (objM114012e instanceof View) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                if (this.context.getResources().getConfiguration().orientation != 2) {
                    layoutParams.addRule(2, filterFindViewId(this.is_dy, "mbridge_iv_logo"));
                    layoutParams.addRule(14);
                    ((View) objM114012e).setPadding(0, 0, 0, C16494ak.m113019a(this.context, 20.0f));
                } else {
                    layoutParams.addRule(13);
                }
                ((View) objM114012e).setLayoutParams(layoutParams);
                this.iecView.addShakeView((View) objM114012e);
            }
        } catch (Exception e3) {
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        if (view.getId() == filterFindViewId(this.is_dy, "mbridge_iv_close")) {
            closeViewClick();
            return;
        }
        if (view.getId() == filterFindViewId(this.is_dy, "mbridge_tv_cta")) {
            doClickJump();
            return;
        }
        if (view.getId() != filterFindViewId(this.is_dy, "mbridge_native_ec_layout")) {
            if (view.getId() == filterFindViewId(this.is_dy, "mbridge_iv_adbanner")) {
                doClickJump();
                return;
            } else {
                if (view.getId() == filterFindViewId(this.is_dy, "mbridge_iv_icon")) {
                    doClickJump();
                    return;
                }
                return;
            }
        }
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getendcard_url()) || !this.campaignEx.getendcard_url().contains("alecfc=1")) {
            return;
        }
        RedirectModel redirectModel = this.redirectModel;
        if (redirectModel != null) {
            redirectModel.setClickSenario(1);
        }
        doClickJump();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.alacRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            Runnable runnable2 = this.miniCardRunnable;
            if (runnable2 != null) {
                this.mHandler.removeCallbacks(runnable2);
            }
        }
        if (z2) {
            ((Activity) this.context).finish();
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() throws Throwable {
        C17252c c17252cM115270a = new C17276c().m115270a(this.context, this.campaignEx, -1, C16299b.m111872a() ? "cn_" : "en_");
        this.nLogo = c17252cM115270a.m115130n();
        C17249b.m115109a().m115110a(c17252cM115270a, new InterfaceC17262h() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterFail(EnumC17253a enumC17253a) {
                ECTemplePresenter.this.adShowFail(C16308a.m111939a(890008), 890008);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterSuccess(C17247a c17247a) {
                ECTemplePresenter.this.initDataForView(c17247a);
            }
        });
    }

    public void handleInterceptTouchEvent(MotionEvent motionEvent) {
        RedirectModel redirectModel = this.redirectModel;
        if (redirectModel == null || motionEvent == null) {
            return;
        }
        redirectModel.setxInScreen(motionEvent.getRawX());
        this.redirectModel.setyInScreen(motionEvent.getRawY());
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        try {
            if (c17247a == null) {
                adShowFail(C16308a.m111939a(890008), 890008);
                closeViewClick();
                return;
            }
            this.iecView.addViewToCurrentViewGroup(c17247a.m115103a());
            boolean zM115108c = c17247a.m115108c();
            this.is_dy = zM115108c;
            this.adapterModel.m113737g(zM115108c);
            this.campaignEx.setECTemplateRenderSucc(this.is_dy);
            this.iecView.initViews(this.is_dy);
            loadBigImageAndBlurBG();
            loadIconImage();
            initPrivacyButton();
            setNLogo();
            double rating = this.campaignEx.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            this.iecView.setRatingAndUser(rating, this.campaignEx.getNumberRating());
            this.iecView.setHeatCount(this.campaignEx.getNumberRating());
            this.iecView.setCTAText(this.campaignEx.getAdCall());
            this.iecView.setTextByID(filterFindViewId(this.is_dy, "mbridge_tv_apptitle"), this.campaignEx.getAppName());
            this.iecView.setTextByID(filterFindViewId(this.is_dy, "mbridge_tv_appdesc"), this.campaignEx.getAppDesc());
            this.iecView.setTextByID(filterFindViewId(this.is_dy, "mbridge_tv_number"), String.valueOf(this.campaignEx.getNumberRating()));
            adShowSuccess();
        } catch (Exception e3) {
            adShowFail(e3.getMessage(), -1);
            C16489af.m112967b("ECTemplePresenter", e3.getMessage());
        }
    }

    public boolean isHalfScreenOffer() {
        CampaignEx campaignEx = this.campaignEx;
        return campaignEx != null && campaignEx.getAdSpaceT() == 2;
    }

    public void onBackPressed() {
        closeViewClick();
    }

    public void onEndCardShow() {
        if (this.ecTempleModel == null || this.adapterModel.m113681Z()) {
            return;
        }
        this.ecTempleModel.onEndCardShow(this.mBridgeIds, 1);
        this.ecTempleModel.eventTrackingForEndCardShow(this.redirectModel, 1);
        this.adapterModel.m113745k(true);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
    }

    public void setAutoRedirect() {
        try {
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx == null) {
                return;
            }
            String endScreenUrl = campaignEx.getendcard_url();
            if (TextUtils.isEmpty(endScreenUrl)) {
                endScreenUrl = this.campaignEx.getEndScreenUrl();
            }
            String strM113098a = C16500aq.m113098a(endScreenUrl, "alac");
            if (TextUtils.isEmpty(strM113098a) || !strM113098a.equals("1") || this.campaignEx.getAutoShowStoreMiniCard() == 1) {
                return;
            }
            if (this.alacRunnable == null) {
                this.alacRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.5
                    @Override // java.lang.Runnable
                    public void run() {
                        CampaignEx campaignEx2 = ECTemplePresenter.this.campaignEx;
                        if (campaignEx2 != null) {
                            campaignEx2.setClickTempSource(C16453a.f123353h);
                            ECTemplePresenter.this.campaignEx.setTriggerClickSource(C16453a.f123359n);
                            ECTemplePresenter.this.campaignEx.setClickType(C16453a.f123354i);
                        }
                        ECTemplePresenter eCTemplePresenter = ECTemplePresenter.this;
                        eCTemplePresenter.ecTempleModel.eventClickUrl(eCTemplePresenter.redirectModel);
                        ECTemplePresenter eCTemplePresenter2 = ECTemplePresenter.this;
                        eCTemplePresenter2.ecTempleModel.eventTrackingForClick(eCTemplePresenter2.redirectModel);
                        ECTemplePresenter eCTemplePresenter3 = ECTemplePresenter.this;
                        eCTemplePresenter3.ecTempleModel.onAdClick(eCTemplePresenter3.mBridgeIds);
                    }
                };
            }
            if (this.mHandler == null) {
                this.mHandler = new Handler();
            }
            this.mHandler.postDelayed(this.alacRunnable, 1000L);
        } catch (Throwable th) {
            C16489af.m112967b("ECTemplePresenter", th.getMessage());
        }
    }

    public void setCloseViewShow() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null) {
            this.iecView.setCloseViewBtnDelayShow(1000);
            return;
        }
        boolean zM113039a = C16494ak.m113039a(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int iM113053c = C16494ak.m113053c(this.campaignEx.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        if (!zM113039a || iM113053c < 0) {
            if (this.campaignEx.getCbd() > -2) {
                iM113053c = this.campaignEx.getCbd();
            } else {
                iM113053c = (this.adapterModel.m113764x() == null || this.adapterModel.m113764x().m114171b() == null) ? 1 : this.adapterModel.m113764x().m114171b().m115852p();
            }
        }
        this.iecView.setCloseViewBtnDelayShow(iM113053c * 1000);
    }

    public void showStoreMiniCard() {
        try {
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx == null || campaignEx.getAutoShowStoreMiniCard() == 0 || TextUtils.isEmpty(this.campaignEx.getDeepLinkURL())) {
                return;
            }
            long showStoreMiniCardDelayTime = this.campaignEx.getShowStoreMiniCardDelayTime();
            if (showStoreMiniCardDelayTime == 0) {
                showStoreMiniCardDelayTime = 1;
            }
            if (this.miniCardRunnable == null) {
                this.miniCardRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter.6
                    @Override // java.lang.Runnable
                    public void run() {
                        CampaignEx campaignEx2 = ECTemplePresenter.this.campaignEx;
                        if (campaignEx2 != null) {
                            campaignEx2.setClickTempSource(C16453a.f123353h);
                            ECTemplePresenter.this.campaignEx.setTriggerClickSource(C16453a.f123359n);
                            ECTemplePresenter.this.campaignEx.setClickType(C16453a.f123354i);
                        }
                        ECTemplePresenter eCTemplePresenter = ECTemplePresenter.this;
                        eCTemplePresenter.ecTempleModel.eventClickUrl(eCTemplePresenter.redirectModel);
                        ECTemplePresenter eCTemplePresenter2 = ECTemplePresenter.this;
                        eCTemplePresenter2.ecTempleModel.eventTrackingForClick(eCTemplePresenter2.redirectModel);
                        ECTemplePresenter eCTemplePresenter3 = ECTemplePresenter.this;
                        eCTemplePresenter3.ecTempleModel.onAdClick(eCTemplePresenter3.mBridgeIds);
                    }
                };
            }
            if (this.mHandler == null) {
                this.mHandler = new Handler();
            }
            this.mHandler.postDelayed(this.miniCardRunnable, showStoreMiniCardDelayTime * 1000);
        } catch (Throwable th) {
            C16489af.m112967b("ECTemplePresenter", th.getMessage());
        }
    }
}
