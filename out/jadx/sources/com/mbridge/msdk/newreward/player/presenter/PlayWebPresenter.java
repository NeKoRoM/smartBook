package com.mbridge.msdk.newreward.player.presenter;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.command.receiver.C16751d;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.function.p306h.C16786b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.imodel.IPlayModel;
import com.mbridge.msdk.newreward.player.iview.IWebTemplateView;
import com.mbridge.msdk.newreward.player.model.WebTemplateModel;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C17247a;
import java.io.File;
import java.lang.reflect.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PlayWebPresenter extends BaseTemplatePresenter implements InterfaceC16657b {
    final int CLOSE_BUILD_TYPE;
    private final String TAG;
    InterfaceC16318a feedbackDialogEventListener;
    boolean mCanResponseBackPress;
    Handler mHandler;
    boolean mNativeHandleClick;
    float mTouchX;
    float mTouchY;
    IWebTemplateView mWebTemplateView;
    private boolean muteState;
    public Runnable nativeCloseBtnVisibleRunnable;
    int webCloseViewStatus;

    public PlayWebPresenter(IWebTemplateView iWebTemplateView) {
        super(iWebTemplateView);
        this.TAG = "PlayWebPresenter";
        this.muteState = true;
        this.mNativeHandleClick = false;
        this.mCanResponseBackPress = false;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.webCloseViewStatus = -1;
        this.CLOSE_BUILD_TYPE = 2;
        this.nativeCloseBtnVisibleRunnable = new Runnable() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayWebPresenter.2
            @Override // java.lang.Runnable
            public void run() {
                PlayWebPresenter playWebPresenter = PlayWebPresenter.this;
                if (playWebPresenter.webCloseViewStatus != -1) {
                    return;
                }
                playWebPresenter.mWebTemplateView.setNativeCloseButtonVisibility(0);
            }
        };
        this.feedbackDialogEventListener = new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayWebPresenter.3
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void close() {
                PlayWebPresenter.this.firePrivacyFeedbackEvent(2);
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void showed() {
                PlayWebPresenter.this.firePrivacyFeedbackEvent(1);
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void summit(String str) {
                PlayWebPresenter.this.firePrivacyFeedbackEvent(2);
            }
        };
        IWebTemplateView iWebTemplateView2 = (IWebTemplateView) Proxy.newProxyInstance(iWebTemplateView.getClass().getClassLoader(), new Class[]{IWebTemplateView.class}, new C16784e(iWebTemplateView, this.adapterModel, this.commandManager));
        this.mWebTemplateView = iWebTemplateView2;
        this.iView = iWebTemplateView2;
        this.TEMPLATE_MARK_TYPE = 2;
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
            C16489af.m112968b("PlayWebPresenter", th.getMessage(), th);
            strEncodeToString = "";
        }
        MBCommunicatorUtil.fireEvent(this.mWebTemplateView.getWebView(), "onFeedbackAlertStatusNotify", strEncodeToString);
    }

    private void showCTAOrMiniEndCard(int i3) {
        if (i3 == -1) {
            this.mWebTemplateView.hideCTAView();
        }
        if (i3 == 1) {
            this.mWebTemplateView.showCTAView(this.adapterModel.m113663H(), this.adapterModel.m113676U());
        }
        if (i3 == 2) {
            this.mWebTemplateView.showMiniCard();
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void adShowSuccess() {
        super.adShowSuccess();
    }

    public void changeNativeCloseButton() {
        int cbd = this.adapterModel.m113676U().getCbd();
        if (cbd < 0) {
            cbd = this.adapterModel.m113764x().m114171b().m115852p();
        }
        this.mHandler.postDelayed(this.nativeCloseBtnVisibleRunnable, ((long) cbd) * 1000);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void click(View view) {
        if (view.getId() == filterFindViewId(false, "mbridge_alertview_close_button")) {
            onClick(8);
        } else if (view.getId() == filterFindViewId(false, "mbridge_alertview_continue_button")) {
            onClick(6);
        }
        super.click(view);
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
            C16489af.m112967b("PlayWebPresenter", th.getMessage());
        }
    }

    public int getCampaignOrientation() {
        try {
            if (this.adapterModel.m113676U() != null) {
                return this.adapterModel.m113676U().getRewardTemplateMode().m112251b();
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112967b("PlayWebPresenter", th.getMessage());
            return 0;
        }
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

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter
    public void handleInterceptTouchEvent(MotionEvent motionEvent) {
        this.mTouchX = motionEvent.getRawX();
        this.mTouchY = motionEvent.getRawY();
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void initDataForView(C17247a c17247a) {
        this.mWebTemplateView.initViews(false);
        if (this.campaignEx.getVideoUrlEncode() != null) {
            File fileM113735g = this.adapterModel.m113735g(this.campaignEx.getRequestIdNotice());
            if (this.campaignEx.getVst() > -2) {
                ((BaseTemplatePresenter) this).videoSkipTime = this.campaignEx.getVst();
            } else {
                ((BaseTemplatePresenter) this).videoSkipTime = this.adapterModel.m113764x().m114171b().m115830e();
            }
            this.videoCompleteTime = this.campaignEx.getVideoCompleteTime();
            if (fileM113735g == null || !fileM113735g.exists()) {
                this.mWebTemplateView.play(this.campaignEx.getVideoUrlEncode(), getBufferTimeout());
            } else {
                this.mWebTemplateView.play(fileM113735g.getAbsolutePath(), getBufferTimeout());
            }
        }
        C16494ak.m113033a(1, this.mWebTemplateView.getPrivacyButton(), this.adapterModel.m113676U(), this.context, false, new InterfaceC16318a() { // from class: com.mbridge.msdk.newreward.player.presenter.PlayWebPresenter.1
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void close() {
                PlayWebPresenter.this.mWebTemplateView.playOrPauseVideo(1);
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void showed() {
                PlayWebPresenter.this.onPause();
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public void summit(String str) {
                PlayWebPresenter.this.mWebTemplateView.playOrPauseVideo(1);
            }
        });
        C16673e c16673e = this.adapterModel;
        if (c16673e == null || !c16673e.m113708aj().equals("WEB_EC")) {
            return;
        }
        C16727c c16727c = this.commandManager;
        c16727c.m114019i(c16727c.m113995a("web_resource_action", 1, "parent_temple", this.data.getRootViewGroup(), "adapter_model", this.adapterModel, "bridge_ids", this.campaignEx.getRequestIdNotice()), EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
    }

    public void onBackPressed() {
        if (this.mCanResponseBackPress) {
            onClick(2);
        }
    }

    public void onClick(int i3) {
        if (isIVRewardEnable()) {
            this.adapterModel.m113713b(this.ivRewardAlertViewStatus);
        }
        if (i3 == 2) {
            onCloseButtonClick();
        }
        if (i3 == 5) {
            if (this.iView.getMuteState()) {
                this.playTempleModel.eventTrackingForUnMute(this.redirectModel);
                this.muteState = false;
            } else {
                this.playTempleModel.eventTrackingForMute(this.redirectModel);
                this.muteState = true;
            }
            this.mWebTemplateView.setMuteState(this.muteState);
        }
        if ((i3 != 1 && i3 != 3) || !this.mNativeHandleClick) {
            MBCommunicatorUtil.notifyClick(this.mWebTemplateView.getWebView(), i3, C16786b.m114214a(this.mTouchX, this.mTouchY, 0));
            return;
        }
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx != null) {
            campaignEx.setClickTempSource(C16453a.f123352g);
            if (i3 == 1) {
                this.campaignEx.setTriggerClickSource(C16453a.f123359n);
            } else {
                this.campaignEx.setTriggerClickSource(C16453a.f123358m);
            }
        }
        this.playTempleModel.onAdClick(this.mBridgeIds);
        this.playTempleModel.eventClickUrl(this.redirectModel);
        this.playTempleModel.eventTrackingForClick(this.redirectModel);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void onDestroy() {
        super.onDestroy();
        try {
            releaseSource();
            C16751d.m114091a().m114094a(this.adapterModel.m113662G());
            C16751d.m114091a().m114097d(EnumC16730f.SHOW_OR_PRELOAD_WEB_EC);
        } catch (Throwable th) {
            C16489af.m112967b("PlayWebPresenter", th.getMessage());
        }
    }

    public void onDetachedFromWindow() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.nativeCloseBtnVisibleRunnable);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        super.onPlayCompleted();
        MBCommunicatorUtil.notifyVideoStatus(this.mWebTemplateView.getWebView(), 1);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(String str) {
        super.onPlayError(str);
        MBCommunicatorUtil.notifyVideoStatus(this.mWebTemplateView.getWebView(), 2);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i3, int i4) {
        super.onPlayProgress(i3, i4);
        try {
            JSONObject jSONObject = new JSONObject();
            if (i4 == 0) {
                i4 = this.campaignEx.getVideoLength();
            }
            if (i4 == 0) {
                i4 = 1;
            }
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, (int) (i3 / i4));
            jSONObject.put("time", i3);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, i4);
            IPlayModel iPlayModel = this.playTempleModel;
            if (iPlayModel instanceof WebTemplateModel) {
                ((WebTemplateModel) iPlayModel).setVideoProgressString(jSONObject.toString());
            }
            MBCommunicatorUtil.notifyVideoProgress(this.mWebTemplateView.getWebView(), i3, i4);
        } catch (Throwable th) {
            C16489af.m112967b("PlayWebPresenter", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.BaseTemplatePresenter, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i3) {
        super.onPlayStarted(i3);
        MBCommunicatorUtil.notifyVideoStatus(this.mWebTemplateView.getWebView(), 0);
    }

    public void onWebContentError() {
        this.mWebTemplateView.onDestroyWebContent(this.TEMPLATE_MARK_TYPE);
        if (this.adapterModel.m113680Y()) {
            this.webCloseViewStatus = -1;
            this.mNativeHandleClick = true;
            this.mHandler.post(this.nativeCloseBtnVisibleRunnable);
        } else {
            this.mWebTemplateView.removeTempleFromSuperView(this.data.getRootViewGroup());
        }
        C16751d.m114091a().m114094a(this.adapterModel.m113662G());
    }

    public void onWebViewShow() {
        this.mWebTemplateView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void releaseSource() {
        if (!this.adapterModel.m113701ac()) {
            this.adapterModel.m113750n(true);
            this.playTempleModel.modelReport("2000146");
        }
        this.iView.release();
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqFailed(C16309b c16309b) {
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
    public void reqSuccessful(Object obj) {
        byte b3;
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    String string = jSONObject.getString("action");
                    int i3 = 8;
                    switch (string.hashCode()) {
                        case -1765453640:
                            if (!string.equals("toggleCloseBtn")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        case -1488920312:
                            if (!string.equals("onReceivedError")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case -1410229111:
                            if (!string.equals("videoOperate")) {
                                b3 = -1;
                            } else {
                                b3 = 6;
                            }
                            break;
                        case -1258199123:
                            if (!string.equals("notifyCloseBtn")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case 94750088:
                            if (!string.equals("click")) {
                                b3 = -1;
                            } else {
                                b3 = 10;
                            }
                            break;
                        case 94756344:
                            if (!string.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        case 96046965:
                            if (!string.equals("readyStatus")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 131169903:
                            if (!string.equals("showVideoClickView")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52493VT;
                            }
                            break;
                        case 181688693:
                            if (!string.equals("soundOperate")) {
                                b3 = -1;
                            } else {
                                b3 = 7;
                            }
                            break;
                        case 1691567443:
                            if (!string.equals("showVideoLocation")) {
                                b3 = -1;
                            } else {
                                b3 = 5;
                            }
                            break;
                        case 1779467262:
                            if (!string.equals("progressBarOperate")) {
                                b3 = -1;
                            } else {
                                b3 = 9;
                            }
                            break;
                        case 1843897919:
                            if (!string.equals("feedbackOperate")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52482FF;
                            }
                            break;
                        case 1941013143:
                            if (!string.equals("progressOperate")) {
                                b3 = -1;
                            } else {
                                b3 = 8;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    switch (b3) {
                        case 0:
                            if (jSONObject.optInt("status", 1) != 1) {
                                onWebContentError();
                            } else {
                                this.mWebTemplateView.onWebViewShow(this.TEMPLATE_MARK_TYPE);
                            }
                            break;
                        case 1:
                            int iOptInt = jSONObject.optInt("status", 1);
                            this.webCloseViewStatus = iOptInt;
                            this.mHandler.removeCallbacks(this.nativeCloseBtnVisibleRunnable);
                            this.mWebTemplateView.setNativeCloseButtonVisibility(iOptInt == 1 ? 0 : 4);
                            break;
                        case 2:
                            int iOptInt2 = jSONObject.optInt("status", -1);
                            this.webCloseViewStatus = iOptInt2;
                            if (iOptInt2 == 0 || iOptInt2 == 1) {
                                this.mHandler.removeCallbacks(this.nativeCloseBtnVisibleRunnable);
                            }
                            if (iOptInt2 == 1) {
                                this.mCanResponseBackPress = true;
                            }
                            break;
                        case 3:
                            this.mWebTemplateView.onCloseViewClick(2);
                            break;
                        case 4:
                            onWebContentError();
                            break;
                        case 5:
                            String strOptString = jSONObject.optString("status");
                            if (!TextUtils.isEmpty(strOptString)) {
                                this.mWebTemplateView.changeVideoViewPosition(new JSONObject(strOptString));
                            }
                            break;
                        case 6:
                            this.mWebTemplateView.playOrPauseVideo(jSONObject.optInt("status", -999));
                            break;
                        case 7:
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("status");
                            if (jSONObjectOptJSONObject != null) {
                                this.mWebTemplateView.setMuteState(jSONObjectOptJSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE, 2), jSONObjectOptJSONObject.optInt("view_visible", 2));
                            }
                            break;
                        case 8:
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("status");
                            if (jSONObjectOptJSONObject2 != null) {
                                int iOptInt3 = jSONObjectOptJSONObject2.optInt(NotificationCompat.CATEGORY_PROGRESS, -1);
                                int iOptInt4 = jSONObjectOptJSONObject2.optInt("view_visible", 2);
                                if (iOptInt3 != -1) {
                                    this.mWebTemplateView.seekToPlay(iOptInt3);
                                }
                                this.mWebTemplateView.getCountDownView().setVisibility(iOptInt4 == 2 ? 0 : 4);
                            }
                            break;
                        case 9:
                            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("status");
                            if (jSONObjectOptJSONObject3 != null) {
                                int iOptInt5 = jSONObjectOptJSONObject3.optInt("view_visible", 2);
                                IWebTemplateView iWebTemplateView = this.mWebTemplateView;
                                if (iOptInt5 != 1) {
                                    i3 = 0;
                                }
                                iWebTemplateView.setSegmentsProgressBar(i3);
                            }
                            break;
                        case 10:
                            CampaignEx campaignEx = this.campaignEx;
                            if (campaignEx != null) {
                                campaignEx.setClickTempSource(C16453a.f123352g);
                            }
                            this.playTempleModel.onAdClick(this.mBridgeIds);
                            this.playTempleModel.eventTrackingForClick(this.redirectModel);
                            break;
                        case 11:
                            showCTAOrMiniEndCard(jSONObject.optInt("type", -999));
                            break;
                        case 12:
                            String strOptString2 = jSONObject.optString("type", "");
                            String strOptString3 = jSONObject.optString("status", "");
                            if (!TextUtils.isEmpty(strOptString2)) {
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
                                    c16320bM112084a.m112092a(strOptString4, i3, this.mWebTemplateView.getWebView());
                                }
                                if (strOptString2.equals(TtmlNode.TAG_LAYOUT)) {
                                    C16320b.m112084a().m112090a(jSONObject2.optString(C14170v8.h.f104159W, ""), jSONObject2.optInt("width", -1), jSONObject2.optInt("height", -1), jSONObject2.optInt("radius", 20), jSONObject2.optInt(TtmlNode.LEFT, -1), jSONObject2.optInt("top", -1), (float) jSONObject2.optDouble("opacity", 1.0d), jSONObject2.optString("fontColor", ""), jSONObject2.optString("bgColor", ""), (float) jSONObject2.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, -1.0d), jSONObject2.optJSONArray("padding"));
                                }
                            }
                            break;
                    }
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("PlayWebPresenter", th.getMessage());
        }
    }

    public void setCanResponseBack(boolean z2) {
        this.mCanResponseBackPress = z2;
    }

    public void setNotchData(String str) {
        MBCommunicatorUtil.notifyNotchData(this.mWebTemplateView.getWebView(), str);
    }

    public void setTemplateModel(IPlayModel iPlayModel) {
        if (iPlayModel == null) {
            WebTemplateModel webTemplateModel = new WebTemplateModel(this.commandManager, this.adapterModel);
            webTemplateModel.setRenderType(this.TEMPLATE_MARK_TYPE);
            this.playTempleModel = (IPlayModel) Proxy.newProxyInstance(WebTemplateModel.class.getClassLoader(), WebTemplateModel.class.getInterfaces(), new C16784e(webTemplateModel, this.adapterModel, this.commandManager));
        } else {
            if (iPlayModel instanceof WebTemplateModel) {
                WebTemplateModel webTemplateModel2 = (WebTemplateModel) iPlayModel;
                webTemplateModel2.setCommandManager(this.commandManager);
                webTemplateModel2.setCallbackListener(this);
                webTemplateModel2.setRewardVideoListener(this.adapterModel.m113666K());
            }
            this.playTempleModel = (IPlayModel) Proxy.newProxyInstance(iPlayModel.getClass().getClassLoader(), iPlayModel.getClass().getInterfaces(), new C16784e(iPlayModel, this.adapterModel, this.commandManager));
        }
    }
}
