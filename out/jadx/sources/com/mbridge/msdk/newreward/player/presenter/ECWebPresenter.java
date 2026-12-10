package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.imodel.IECModel;
import com.mbridge.msdk.newreward.player.iview.IBaseWebView;
import com.mbridge.msdk.newreward.player.model.WebViewECModel;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C17247a;
import java.lang.reflect.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ECWebPresenter extends AbsPresenter implements InterfaceC16657b {
    final int END_CARD_BUILD_TYPE;
    private final String TAG;
    IECModel ecTempleModel;
    InterfaceC16318a feedbackDialogEventListener;
    boolean isLoadResourceError;
    boolean isShown;
    boolean isWebContentLoadFinish;
    boolean mCanResponseBackPress;
    Handler mHandler;
    float mTouchX;
    float mTouchY;
    IBaseWebView mWebContentView;
    int muteState;
    public Runnable nativeCloseBtnVisibleRunnable;
    int webCloseViewStatus;

    public ECWebPresenter(IBaseWebView iBaseWebView) {
        super(iBaseWebView);
        this.TAG = "ECWebPresenter";
        this.webCloseViewStatus = -1;
        this.muteState = -1;
        this.isLoadResourceError = false;
        this.isShown = false;
        this.isWebContentLoadFinish = false;
        this.END_CARD_BUILD_TYPE = 2;
        this.mCanResponseBackPress = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.nativeCloseBtnVisibleRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.ECWebPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                CampaignEx campaignEx;
                ECWebPresenter eCWebPresenter = ECWebPresenter.this;
                if (eCWebPresenter.webCloseViewStatus == -1 || (campaignEx = eCWebPresenter.campaignEx) == null || campaignEx.getVideo_end_type() == 4) {
                    ECWebPresenter.this.mWebContentView.setNativeCloseButtonVisibility(0);
                }
            }
        };
        this.feedbackDialogEventListener = new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.ECWebPresenter.2
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void close() {
                ECWebPresenter.this.firePrivacyFeedbackEvent(2);
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void showed() {
                ECWebPresenter.this.firePrivacyFeedbackEvent(1);
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void summit(String str) {
                ECWebPresenter.this.firePrivacyFeedbackEvent(2);
            }
        };
        this.mWebContentView = (IBaseWebView) Proxy.newProxyInstance(iBaseWebView.getClass().getClassLoader(), new Class[]{IBaseWebView.class}, new C16784e(iBaseWebView, this.adapterModel, this.commandManager));
        this.TEMPLATE_MARK_TYPE = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void firePrivacyFeedbackEvent(int i3) {
        String strEncodeToString;
        try {
            JSONObject jSONObject = new JSONObject();
            if (C16315c.m112030m().m111984c() != null) {
                jSONObject.put("status", i3);
            }
            strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable th) {
            C16489af.m112968b("ECWebPresenter", th.getMessage(), th);
            strEncodeToString = "";
        }
        MBCommunicatorUtil.fireEvent(this.mWebContentView.getWebView(), "onFeedbackAlertStatusNotify", strEncodeToString);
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
    public void adShowSuccess() {
        if (this.adapterModel.m113680Y()) {
            return;
        }
        this.adapterModel.m113742j(true);
        super.adShowSuccess();
        this.ecTempleModel.onAdShow(this.mBridgeIds);
        this.ecTempleModel.eventImpression(this.redirectModel);
        this.ecTempleModel.eventOnlyImpression(this.redirectModel);
        this.ecTempleModel.eventPvUrls(this.redirectModel);
        this.ecTempleModel.eventTrackingForImpression(this.redirectModel);
    }

    public void addECModel() {
        WebViewECModel webViewECModel = new WebViewECModel(this.commandManager, this.adapterModel);
        webViewECModel.setCallbackListener(this);
        webViewECModel.setRenderType(this.TEMPLATE_MARK_TYPE);
        this.mWebContentView.getWebView().setHybridCommunicator(webViewECModel);
        this.mWebContentView.getWebView().setWebViewEventListener(webViewECModel);
        this.ecTempleModel = (IECModel) Proxy.newProxyInstance(WebViewECModel.class.getClassLoader(), new Class[]{IECModel.class}, new C16784e(webViewECModel, this.adapterModel, this.commandManager));
    }

    public void changeNativeCloseButton() {
        int cbd = this.adapterModel.m113676U().getCbd();
        if (cbd < 0) {
            cbd = this.adapterModel.m113764x().m114171b().m115852p();
        }
        this.mHandler.postDelayed(this.nativeCloseBtnVisibleRunnable, ((long) cbd) * 1000);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        this.mWebContentView.removeTempleFromSuperView(this.data.getRootViewGroup());
        if (isIVRewardEnable()) {
            this.ecTempleModel.onAdCloseWithIVReward(this.mBridgeIds, this.adapterModel.m113700ab(), this.adapterModel.m113763w());
        }
        adClosed();
        if (!this.isIV && this.adapterModel.m113700ab()) {
            this.ecTempleModel.eventAddReward(this.redirectModel);
        }
        finish(true);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void finish(boolean z2) {
        this.mWebContentView.onDestroyWebContent(this.TEMPLATE_MARK_TYPE);
        C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
        Context context = this.context;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    public int getCampaignOrientation() {
        try {
            if (this.adapterModel.m113676U() != null) {
                return this.adapterModel.m113676U().getRewardTemplateMode().m112251b();
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112967b("ECWebPresenter", th.getMessage());
            return 0;
        }
    }

    public int getRenderStatus() {
        return this.ecTempleModel.getRenderStatus();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() {
        initDataForView(null);
    }

    public String getWebViewShowExtraData() {
        if (this.reward == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", this.reward.m115751a());
            jSONObject2.put("amount", this.reward.m115754b());
            jSONObject2.put("id", "");
            jSONObject.put("userId", "");
            jSONObject.put("reward", jSONObject2);
            jSONObject.put("playVideoMute", this.muteState);
            jSONObject.put("extra", this.adapterModel.m113678W());
            return jSONObject.toString();
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    public void handleInterceptTouchEvent(MotionEvent motionEvent) {
        this.mTouchX = motionEvent.getRawX();
        this.mTouchY = motionEvent.getRawY();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        this.mWebContentView.initViews(false);
        C16494ak.m113033a(2, this.mWebContentView.getPrivacyButton(), this.adapterModel.m113676U(), this.context, false, this.feedbackDialogEventListener);
    }

    public void onActivityLifeCycleCallback(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "onDestroy":
                adClosed();
                finish(false);
                str2 = "onSystemDestory";
                break;
            case "onPause":
                str2 = "onSystemPause";
                break;
            case "onBackPressed":
                str2 = "onSystemBackPressed";
                break;
            case "onResume":
                str2 = "onSystemResume";
                break;
            default:
                str2 = "";
                break;
        }
        if (!TextUtils.isEmpty(str2)) {
            MBCommunicatorUtil.fireEvent(this.mWebContentView.getWebView(), str2, "");
        }
        if (str.equals("onBackPressed") && this.isShown && this.mCanResponseBackPress) {
            click(null);
        }
    }

    public void onAttachedToWindow() {
    }

    public void onDetachedFromWindow() {
        this.mHandler.removeCallbacks(this.nativeCloseBtnVisibleRunnable);
    }

    public void onShown() {
        adShowSuccess();
        if (this.ecTempleModel == null || this.adapterModel.m113681Z()) {
            return;
        }
        int i3 = this.videoEndType;
        if (i3 != 4 && i3 != 5) {
            this.ecTempleModel.onEndCardShow(this.mBridgeIds, 2);
            this.ecTempleModel.eventTrackingForEndCardShow(this.redirectModel, 2);
        }
        this.isShown = true;
        if (this.isWebContentLoadFinish) {
            this.mWebContentView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
        }
        this.adapterModel.m113745k(true);
        changeNativeCloseButton();
    }

    public void onWebContentError() {
        if (this.isLoadResourceError) {
            return;
        }
        this.isLoadResourceError = true;
        this.mWebContentView.onDestroyWebContent(this.TEMPLATE_MARK_TYPE);
        if (this.isShown) {
            CampaignEx campaignEx = this.campaignEx;
            long ecTemplateId = campaignEx != null ? campaignEx.getEcTemplateId() : 404L;
            C16727c c16727c = this.commandManager;
            c16727c.m114017g(c16727c.m113995a("add_temple", Long.valueOf(ecTemplateId), "template_type", 18, "adapter_model", this.adapterModel, "parent_temple", this.data.getRootViewGroup()), EnumC16730f.SHOW_ADD_TEMPLE);
            C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
        } else {
            this.ecTempleModel.setRenderStatus(1);
        }
        this.mWebContentView.removeTempleFromSuperView(this.data.getRootViewGroup());
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqFailed(C16309b c16309b) {
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqSuccessful(Object obj) {
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    int i3 = 8;
                    switch (jSONObject.getString("action")) {
                        case "readyStatus":
                        case "loadingResourceStatus":
                            if (jSONObject.optInt("status", 1) == 1) {
                                this.isWebContentLoadFinish = true;
                                break;
                            }
                            break;
                        case "onPageFinished":
                            this.isWebContentLoadFinish = true;
                            if (this.isShown) {
                                this.mWebContentView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
                                break;
                            }
                            break;
                        case "toggleCloseBtn":
                            int iOptInt = jSONObject.optInt("status", 1);
                            this.webCloseViewStatus = iOptInt;
                            this.mHandler.removeCallbacks(this.nativeCloseBtnVisibleRunnable);
                            this.mWebContentView.setNativeCloseButtonVisibility(iOptInt == 1 ? 0 : 4);
                            break;
                        case "notifyCloseBtn":
                            int iOptInt2 = jSONObject.optInt("status", -1);
                            if (iOptInt2 == 0 || iOptInt2 == 1) {
                                this.webCloseViewStatus = iOptInt2;
                            }
                            if (iOptInt2 == 1) {
                                this.mCanResponseBackPress = true;
                                break;
                            }
                            break;
                        case "close":
                            this.mWebContentView.onCloseViewClick(2);
                            break;
                        case "ivRewardAdsWithoutVideo":
                            int iOptInt3 = jSONObject.optInt("type");
                            int iOptInt4 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                            this.adapterModel.m113713b(iOptInt3 != 2 ? iOptInt3 != 3 ? C16393a.f123058F : C16393a.f123057E : C16393a.f123056D);
                            this.adapterModel.m113749m(iOptInt4 == 1);
                            this.mWebContentView.onCloseViewClick(2);
                            break;
                        case "onReceivedError":
                            onWebContentError();
                            break;
                        case "click":
                            CampaignEx campaignEx = this.campaignEx;
                            if (campaignEx != null) {
                                campaignEx.setClickTempSource(C16453a.f123353h);
                            }
                            this.ecTempleModel.eventTrackingForClick(this.redirectModel);
                            this.ecTempleModel.onAdClick(this.mBridgeIds);
                            break;
                        case "expand":
                            String strOptString = jSONObject.optString("url", "");
                            int iOptInt5 = jSONObject.optInt("shouldUseCustomClose", 1);
                            if (!TextUtils.isEmpty(strOptString)) {
                                this.mWebContentView.showMRAIDExpandView(strOptString, iOptInt5);
                                break;
                            }
                            break;
                        case "feedbackOperate":
                            String strOptString2 = jSONObject.optString("type", "");
                            String strOptString3 = jSONObject.optString("status", "");
                            if (TextUtils.isEmpty(strOptString2)) {
                                break;
                            } else {
                                JSONObject jSONObject2 = new JSONObject(strOptString3);
                                if (strOptString2.equals("popup")) {
                                    C16320b.m112084a().m112093a(jSONObject2.optString(C14170v8.h.f104159W, ""), jSONObject2.optInt("view_visible", 1), this.feedbackDialogEventListener);
                                }
                                if (strOptString2.equals("visibility")) {
                                    int iOptInt6 = jSONObject2.optInt("view_visible", 1);
                                    String strOptString4 = jSONObject2.optString(C14170v8.h.f104159W, "");
                                    C16320b c16320bM112084a = C16320b.m112084a();
                                    if (iOptInt6 != 1) {
                                        i3 = 0;
                                    }
                                    c16320bM112084a.m112092a(strOptString4, i3, this.mWebContentView.getWebView());
                                }
                                if (strOptString2.equals(TtmlNode.TAG_LAYOUT)) {
                                    C16320b.m112084a().m112090a(jSONObject2.optString(C14170v8.h.f104159W, ""), jSONObject2.optInt("width", -1), jSONObject2.optInt("height", -1), jSONObject2.optInt("radius", 20), jSONObject2.optInt(TtmlNode.LEFT, -1), jSONObject2.optInt("top", -1), (float) jSONObject2.optDouble("opacity", 1.0d), jSONObject2.optString("fontColor", ""), jSONObject2.optString("bgColor", ""), (float) jSONObject2.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, -1.0d), jSONObject2.optJSONArray("padding"));
                                }
                                break;
                            }
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("ECWebPresenter", th.getMessage());
        }
    }

    public void setCanResponseBack(boolean z2) {
        this.mCanResponseBackPress = z2;
    }

    public void setNotchData(String str) {
        MBCommunicatorUtil.notifyNotchData(this.mWebContentView.getWebView(), str);
    }

    public void setRenderError() {
        IECModel iECModel = this.ecTempleModel;
        if (iECModel != null) {
            iECModel.setRenderStatus(1);
        }
    }
}
