package com.mbridge.msdk.newreward.player.model;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.p306h.C16786b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.view.hybrid.communicator.CommunicatorParameter;
import com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl;
import com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class BaseWebContentModel extends HybridCommunicatorImpl implements WebViewEventListener {
    C16673e mAdapterModel;
    C16727c mCommandManager;
    String mInitCallbackParameter;
    InterfaceC16657b mReqCallBack;
    int renderStatus;
    int renderType;
    private final String TAG = "BaseWebContentModel";
    String mLifeCycleString = JsonUtils.EMPTY_JSON;
    String mVideoProgressString = JsonUtils.EMPTY_JSON;

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void click(CommunicatorParameter communicatorParameter) {
        super.click(communicatorParameter);
        if (communicatorParameter != null) {
            try {
                if (!TextUtils.isEmpty(communicatorParameter.getQuery()) && this.mAdapterModel != null) {
                    String strOptString = "";
                    try {
                        strOptString = new JSONObject(communicatorParameter.getQuery()).optString("pt");
                    } catch (Throwable th) {
                        C16489af.m112967b("BaseWebContentModel", th.getMessage());
                    }
                    CampaignEx campaignExM114213a = C16786b.m114213a(strOptString, this.mAdapterModel.m113659D().m114133a().get(0));
                    campaignExM114213a.setClickTempSource(this.renderType == 3 ? C16453a.f123353h : C16453a.f123352g);
                    campaignExM114213a.setTriggerClickSource(C16453a.f123358m);
                    new C16185a(C16315c.m112030m().m111984c(), this.mAdapterModel.m113663H()).m111555a(campaignExM114213a);
                }
            } catch (Throwable th2) {
                C16489af.m112967b("BaseWebContentModel", th2.getMessage());
                return;
            }
        }
        if (this.mReqCallBack != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "click");
            jSONObject.put("status", 0);
            this.mReqCallBack.reqSuccessful(jSONObject);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void close(CommunicatorParameter communicatorParameter) {
        super.close(communicatorParameter);
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("state");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void expand(CommunicatorParameter communicatorParameter) {
        super.expand(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            C16489af.m112967b("BaseWebContentModel", "MRAID expand " + strOptString + " " + strOptString2);
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return;
            }
            boolean zEqualsIgnoreCase = strOptString2.equalsIgnoreCase(C13781a.f101796g);
            if (this.mReqCallBack != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", "expand");
                jSONObject2.put("url", strOptString);
                jSONObject2.put("shouldUseCustomClose", zEqualsIgnoreCase ? 1 : 2);
                this.mReqCallBack.reqSuccessful(jSONObject2);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "MRAID expand", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackLayoutOperate(CommunicatorParameter communicatorParameter) {
        super.feedbackLayoutOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "feedbackOperate");
                jSONObject.put("type", TtmlNode.TAG_LAYOUT);
                jSONObject.put("status", communicatorParameter.getQuery());
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "feedbackLayoutOperate", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackOperate(CommunicatorParameter communicatorParameter) {
        super.feedbackOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "feedbackOperate");
                jSONObject.put("type", "visibility");
                jSONObject.put("status", communicatorParameter.getQuery());
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "feedbackOperate", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackPopupOperate(CommunicatorParameter communicatorParameter) {
        super.feedbackPopupOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "feedbackOperate");
                jSONObject.put("type", "popup");
                jSONObject.put("status", communicatorParameter.getQuery());
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "feedbackPopupOperate", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getCurrentProgress(CommunicatorParameter communicatorParameter) {
        super.getCurrentProgress(communicatorParameter);
        if (communicatorParameter != null) {
            try {
                if (TextUtils.isEmpty(this.mVideoProgressString)) {
                    return;
                }
                callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), Base64.encodeToString(this.mVideoProgressString.getBytes(), 2));
            } catch (Throwable th) {
                C16489af.m112968b("BaseWebContentModel", "isSystemResume", th);
                callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getEndScreenInfo(CommunicatorParameter communicatorParameter) {
        super.getEndScreenInfo(communicatorParameter);
        String strM114216a = C16786b.m114216a(this.mAdapterModel.m113663H(), this.mAdapterModel.m113659D().m114133a(), this.mAdapterModel.m113751n(), this.mAdapterModel.m113670O());
        if (TextUtils.isEmpty(strM114216a)) {
            return;
        }
        callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), Base64.encodeToString(strM114216a.getBytes(), 2));
    }

    public String getH5InitCallbackParameter() {
        return this.mInitCallbackParameter;
    }

    public int getRenderStatus() {
        return this.renderStatus;
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void handlerH5Exception(CommunicatorParameter communicatorParameter) {
        super.handlerH5Exception(communicatorParameter);
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "onReceivedError");
                jSONObject.put("status", 0);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            this.renderStatus = 1;
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebContentModel", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void init(CommunicatorParameter communicatorParameter) {
        super.init(communicatorParameter);
        String strM114216a = C16786b.m114216a(this.mAdapterModel.m113663H(), this.mAdapterModel.m113659D().m114133a(), this.mAdapterModel.m113751n(), this.mAdapterModel.m113670O());
        if (!TextUtils.isEmpty(strM114216a)) {
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), Base64.encodeToString(strM114216a.getBytes(), 2));
        }
        if (TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            this.mInitCallbackParameter = communicatorParameter.getQuery();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", communicatorParameter.getPath());
            jSONObject.put(MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, communicatorParameter.getQuery());
            InterfaceC16657b interfaceC16657b = this.mReqCallBack;
            if (interfaceC16657b != null) {
                interfaceC16657b.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", C14170v8.a.f103990e, th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void install(CommunicatorParameter communicatorParameter) {
        super.install(communicatorParameter);
        if (communicatorParameter != null) {
            try {
                if (!TextUtils.isEmpty(communicatorParameter.getQuery()) && this.mAdapterModel != null) {
                    CampaignEx campaignExM114213a = C16786b.m114213a(communicatorParameter.getQuery(), this.mAdapterModel.m113659D().m114133a().get(0));
                    campaignExM114213a.setClickTempSource(this.renderType == 3 ? C16453a.f123353h : C16453a.f123352g);
                    campaignExM114213a.setTriggerClickSource(C16453a.f123358m);
                    new C16185a(C16315c.m112030m().m111984c(), this.mAdapterModel.m113663H()).m111555a(campaignExM114213a);
                }
            } catch (Throwable th) {
                C16489af.m112967b("BaseWebContentModel", th.getMessage());
                return;
            }
        }
        if (this.mReqCallBack != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "click");
            jSONObject.put("status", 0);
            this.mReqCallBack.reqSuccessful(jSONObject);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void isSystemResume(CommunicatorParameter communicatorParameter) {
        super.isSystemResume(communicatorParameter);
        if (communicatorParameter != null) {
            try {
                if (TextUtils.isEmpty(this.mLifeCycleString)) {
                    return;
                }
                callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), Base64.encodeToString(this.mLifeCycleString.getBytes(), 2));
            } catch (Throwable th) {
                C16489af.m112968b("BaseWebContentModel", "isSystemResume", th);
                callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void ivRewardAdsWithoutVideo(CommunicatorParameter communicatorParameter) {
        super.ivRewardAdsWithoutVideo(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "ivRewardAdsWithoutVideo");
                if (!TextUtils.isEmpty(communicatorParameter.getQuery())) {
                    JSONObject jSONObject2 = new JSONObject(communicatorParameter.getQuery());
                    int iOptInt = jSONObject2.optInt("type");
                    int iOptInt2 = jSONObject2.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    jSONObject.put("type", iOptInt);
                    jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, iOptInt2);
                }
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "ivRewardAdsWithoutVideo", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void loadingResourceStatus(WebView webView, int i3) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void loadingResourceStatus(CommunicatorParameter communicatorParameter) {
        super.loadingResourceStatus(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("isReady", 1);
            this.renderStatus = iOptInt == 1 ? 3 : 4;
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", communicatorParameter.getPath());
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "readyStatus", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void notifyCloseBtn(CommunicatorParameter communicatorParameter) {
        super.notifyCloseBtn(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("state");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", communicatorParameter.getPath());
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "notifyCloseBtn", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onJSBridgeConnect(CommunicatorParameter communicatorParameter) {
        super.onJSBridgeConnect(communicatorParameter);
        onSignalCommunicationConnected(communicatorParameter.getWebView());
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onPageFinished(WebView webView, String str) {
        onSignalCommunicationConnected(webView);
        try {
            if (this.renderStatus != 1) {
                this.renderStatus = 2;
            }
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "onPageFinished");
                jSONObject.put("status", 0);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebContentModel", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onProgressChanged(WebView webView, int i3) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "onReceivedError");
                jSONObject.put("status", 0);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            this.renderStatus = 1;
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebContentModel", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public void onRenderProcessGone(WebView webView) {
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "onReceivedError");
                jSONObject.put("status", 0);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            this.renderStatus = 1;
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebContentModel", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void open(CommunicatorParameter communicatorParameter) {
        super.open(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            String strOptString = new JSONObject(communicatorParameter.getQuery()).optString("url");
            if (!TextUtils.isEmpty(strOptString)) {
                if (this.mAdapterModel.m113659D().m114137b().m113914u().size() > 1) {
                    C16315c.m112030m().m111984c().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
                } else {
                    JSONObject jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(this.mAdapterModel.m113676U());
                    if (jSONObjectCampaignToJsonObject != null) {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
                        campaignWithBackData.setClickURL(strOptString);
                        campaignWithBackData.setClickTempSource(C16453a.f123353h);
                        campaignWithBackData.setTriggerClickSource(C16453a.f123359n);
                        new C16185a(C16315c.m112030m().m111984c(), this.mAdapterModel.m113663H()).m111555a(campaignWithBackData);
                    }
                }
            }
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "click");
                jSONObject.put("status", 0);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "open", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void progressBarOperate(CommunicatorParameter communicatorParameter) {
        super.progressBarOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            if (this.mReqCallBack != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", "progressBarOperate");
                jSONObject2.put("status", jSONObject);
                this.mReqCallBack.reqSuccessful(jSONObject2);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "progressBarOperate", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void progressOperate(CommunicatorParameter communicatorParameter) {
        super.progressOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            if (this.mReqCallBack != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", "progressOperate");
                jSONObject2.put("status", jSONObject);
                this.mReqCallBack.reqSuccessful(jSONObject2);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "progressOperate", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void readyStatus(CommunicatorParameter communicatorParameter) {
        super.readyStatus(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int i3 = 1;
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("isReady", 1);
            this.renderStatus = iOptInt == 1 ? 3 : 4;
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", communicatorParameter.getPath());
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            C16458e c16458e = new C16458e();
            if (iOptInt != 1) {
                i3 = 2;
            }
            c16458e.m112758a("result", Integer.valueOf(i3));
            c16458e.m112758a("type", Integer.valueOf(this.renderType));
            this.mAdapterModel.m113766z().m114151a(this.mAdapterModel, c16458e.m112756a(), "2000155");
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "readyStatus", th);
        }
    }

    public void setAdapterModel(C16673e c16673e) {
        this.mAdapterModel = c16673e;
    }

    public void setCallbackListener(InterfaceC16657b interfaceC16657b) {
        this.mReqCallBack = interfaceC16657b;
    }

    public void setCommandManager(C16727c c16727c) {
        this.mCommandManager = c16727c;
    }

    public void setLifeCycleString(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLifeCycleString = str;
    }

    public void setRenderStatus(int i3) {
        this.renderStatus = i3;
    }

    public void setRenderType(int i3) {
        this.renderType = i3;
    }

    public void setVideoProgressString(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mVideoProgressString = str;
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.listener.WebViewEventListener
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showVideoClickView(CommunicatorParameter communicatorParameter) {
        super.showVideoClickView(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("type");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "showVideoClickView");
                jSONObject.put("type", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "showVideoClickView", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showVideoLocation(CommunicatorParameter communicatorParameter) {
        super.showVideoLocation(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "showVideoLocation");
                jSONObject.put("status", communicatorParameter.getQuery());
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "showVideoLocation", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void soundOperate(CommunicatorParameter communicatorParameter) {
        super.soundOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            if (this.mReqCallBack != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", "soundOperate");
                jSONObject2.put("status", jSONObject);
                this.mReqCallBack.reqSuccessful(jSONObject2);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "soundOperate", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void statistics(CommunicatorParameter communicatorParameter) {
        super.statistics(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            final String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT);
            final String strOptString2 = jSONObject.optString("template", "-1");
            final String strOptString3 = jSONObject.optString(TtmlNode.TAG_LAYOUT, "-1");
            final String strOptString4 = jSONObject.optString(MBridgeConstans.PROPERTIES_UNIT_ID, this.mAdapterModel.m113663H());
            final int iM112914m = C16485ab.m112914m(C16315c.m112030m().m111984c());
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.newreward.player.model.BaseWebContentModel.1
                @Override // java.lang.Runnable
                public void run() {
                    C16337o.m112232a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112234a(new C16390n("2000039", strOptString, strOptString2, strOptString3, strOptString4, BaseWebContentModel.this.mAdapterModel.m113676U().getId(), iM112914m, C16485ab.m112890a(C16315c.m112030m().m111984c(), iM112914m)));
                }
            });
        } catch (Throwable th) {
            C16489af.m112967b("BaseWebContentModel", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void toggleCloseBtn(CommunicatorParameter communicatorParameter) {
        super.toggleCloseBtn(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("state");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", communicatorParameter.getPath());
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "toggleCloseBtn", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void triggerCloseBtn(CommunicatorParameter communicatorParameter) {
        super.triggerCloseBtn(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("state");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "triggerCloseBtn", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void unload(CommunicatorParameter communicatorParameter) {
        super.unload(communicatorParameter);
        close(communicatorParameter);
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void useCustomClose(CommunicatorParameter communicatorParameter) {
        super.useCustomClose(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            String strOptString = new JSONObject(communicatorParameter.getQuery()).optString("shouldUseCustomClose");
            C16489af.m112967b("BaseWebContentModel", "MRAID useCustomClose " + strOptString);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            boolean zEqualsIgnoreCase = strOptString.equalsIgnoreCase(C13781a.f101796g);
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "toggleCloseBtn");
                jSONObject.put("status", zEqualsIgnoreCase ? 1 : 2);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "MRAID useCustomClose", th);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl, com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void videoOperate(CommunicatorParameter communicatorParameter) {
        super.videoOperate(communicatorParameter);
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            int iOptInt = new JSONObject(communicatorParameter.getQuery()).optInt("pause_or_resume");
            if (this.mReqCallBack != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", "videoOperate");
                jSONObject.put("status", iOptInt);
                this.mReqCallBack.reqSuccessful(jSONObject);
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BaseWebContentModel", "videoOperate", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }
}
