package com.mbridge.msdk.newreward.player.view.hybrid.communicator;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.p306h.C16786b;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class HybridCommunicatorImpl implements HybridCommunicator {
    private final String TAG = "HybridCommunicatorImpl";

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void appendSubView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void appendViewTo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void bringViewToFront(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void broadcast(CommunicatorParameter communicatorParameter) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "NOT IMPLEMENTATION");
            jSONObject.put("data", new JSONObject());
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112964a("HybridCommunicatorImpl", e3.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void cai(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void callFailure(WebView webView, String str, String str2) {
        if (webView != null) {
            MBCommunicatorUtil.callFailure(webView, str, str2);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void callNotSupportMethod(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getScheme()) || !communicatorParameter.getScheme().equals(CampaignEx.JSON_KEY_MRAID)) {
            return;
        }
        MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), communicatorParameter.getPath());
        MRAIDCommunicatorUtil.fireErrorEvent(communicatorParameter.getWebView(), communicatorParameter.getPath(), "Specified command is not implemented");
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void callSuccess(WebView webView, String str, String str2) {
        if (webView != null) {
            MBCommunicatorUtil.callSuccess(webView, str, str2);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void clearAllCache(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void click(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void close(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void closeAd(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void closeVideoOperte(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void closeWeb(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void createNativeEC(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void createPlayerView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void createSubPlayTemplateView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void createView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void createWebview(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void destroyComponent(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void expand(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), "expand");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackLayoutOperate(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), "");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackOperate(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), "");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void feedbackPopupOperate(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), "");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void fireEvent(WebView webView, String str, String str2) {
        if (webView != null) {
            MBCommunicatorUtil.fireEvent(webView, str, str2);
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getAllCache(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getAppSetting(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getComponentOptions(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getCurrentProgress(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getCutout(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getEncryptPrice(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getEndScreenInfo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getFileInfo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getNetstat(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getRewardSetting(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getRewardUnitSetting(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getSDKInfo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void getUnitSetting(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void gial(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void handleNativeObject(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void handlerH5Exception(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void handlerPlayableException(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void hideView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void increaseOfferFrequence(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            if (jSONObject.optJSONObject("data") == null) {
                callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), "H5 transfer data is empty");
                return;
            }
            final CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObject);
            if (campaignWithBackData == null) {
                MBCommunicatorUtil.callException(communicatorParameter.getWebView(), communicatorParameter.getToken(), "H5 transfer campaign is empty");
            } else {
                C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicatorImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                        if (c16332jM112201a != null) {
                            if (c16332jM112201a.m112206b(campaignWithBackData.getId())) {
                                c16332jM112201a.m112205a(campaignWithBackData.getId());
                            } else {
                                C16383g c16383g = new C16383g();
                                c16383g.m112316a(campaignWithBackData.getId());
                                c16383g.m112318b(campaignWithBackData.getFca());
                                c16383g.m112320c(campaignWithBackData.getFcb());
                                c16383g.m112314a(0);
                                c16383g.m112322d(1);
                                c16383g.m112315a(System.currentTimeMillis());
                                c16332jM112201a.m112204a(c16383g);
                            }
                        }
                        if (C16395b.f123115j == null || TextUtils.isEmpty(campaignWithBackData.getId())) {
                            return;
                        }
                        C16395b.m112477a(campaignWithBackData.getCampaignUnitId(), campaignWithBackData, "reward");
                    }
                });
                callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), "");
            }
        } catch (Throwable th) {
            MBCommunicatorUtil.callException(communicatorParameter.getWebView(), communicatorParameter.getToken(), th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void init(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void insertViewAbove(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void insertViewBelow(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void install(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void isSystemResume(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void ivRewardAdsWithoutVideo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void loadads(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void loadingResourceStatus(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void notifyCloseBtn(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onJSBridgeConnect(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onSignalCommunicationConnected(WebView webView) {
        String strM113184a = C16528z.m113184a("YFPpVTzBLkxgHVfXYrPQDbxQHv==");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api_version", "1.0.0");
            fireEvent(webView, strM113184a, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception unused) {
            fireEvent(webView, strM113184a, "");
        } catch (Throwable unused2) {
            fireEvent(webView, strM113184a, "");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onlyAppendSubView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onlyAppendViewTo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onlyInsertViewAbove(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void onlyInsertViewBelow(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void open(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), "open");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void openURL(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                C16191c.m111609d(C16315c.m112030m().m111984c(), strOptString);
            } else if (iOptInt == 2) {
                C16191c.m111611f(C16315c.m112030m().m111984c(), strOptString);
            }
        } catch (Throwable th) {
            C16489af.m112967b("HybridCommunicatorImpl", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playVideoFinishOperate(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerGetMuteState(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerMute(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerPause(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerPlay(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerResume(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerSetRenderType(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerSetSource(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerStop(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerUnmute(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void playerUpdateFrame(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void preloadSubPlayTemplateView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void progressBarOperate(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void progressOperate(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void reactDeveloper(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void readyStatus(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void removeCacheItem(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void removeFromSuperView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void reportData(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void reportUrls(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter == null || TextUtils.isEmpty(communicatorParameter.getQuery())) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(communicatorParameter.getQuery());
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                int iOptInt = jSONObject.optInt("type");
                String strM113029a = C16494ak.m113029a(jSONObject.optString("url"), "&tun=", C16485ab.m112922q() + "");
                int iOptInt2 = jSONObject.optInt("report");
                if (iOptInt2 == 0) {
                    C16185a.m111527a(C16315c.m112030m().m111984c(), (CampaignEx) null, "", strM113029a, false, iOptInt != 0);
                } else {
                    C16185a.m111528a(C16315c.m112030m().m111984c(), (CampaignEx) null, "", strM113029a, false, iOptInt != 0, iOptInt2);
                }
            }
            callSuccess(communicatorParameter.getWebView(), communicatorParameter.getToken(), "");
        } catch (Throwable th) {
            C16489af.m112968b("HybridCommunicatorImpl", "reportUrls", th);
            callFailure(communicatorParameter.getWebView(), communicatorParameter.getToken(), C16786b.m114215a(1));
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void resetCountdown(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void sendImpressions(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void sendNotchData(WebView webView, String str) {
        MBCommunicatorUtil.notifyNotchData(webView, str);
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setCacheItem(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setOrientation(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setOrientationProperties(CommunicatorParameter communicatorParameter) {
        String str;
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), "setOrientationProperties");
            if (communicatorParameter.getQuery() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(communicatorParameter.getQuery());
                    String strOptString = jSONObject.optString("allowOrientationChange");
                    String strOptString2 = jSONObject.optString("forceOrientation");
                    C16489af.m112967b("HybridCommunicatorImpl", "MRAID setOrientationProperties");
                    if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                        return;
                    }
                    strOptString.toLowerCase().equals(C13781a.f101796g);
                    String lowerCase = strOptString2.toLowerCase();
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode == 729267099) {
                        str = C14170v8.h.f104131D;
                    } else if (iHashCode != 1430647483) {
                        return;
                    } else {
                        str = C14170v8.h.f104129C;
                    }
                    lowerCase.equals(str);
                } catch (Throwable th) {
                    C16489af.m112968b("HybridCommunicatorImpl", "MRAID setOrientationProperties", th);
                }
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setScaleFitXY(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setSubPlayTemplateInfo(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setViewAlpha(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setViewBgColor(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setViewRect(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void setViewScale(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showAlertView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showVideoClickView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showVideoLocation(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void showView(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void soundOperate(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void statistics(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void toggleCloseBtn(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void triggerCloseBtn(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void unload(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), "unload");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void useCustomClose(CommunicatorParameter communicatorParameter) {
        if (communicatorParameter != null) {
            MRAIDCommunicatorUtil.fireNativeMethodCompleteEvent(communicatorParameter.getWebView(), "useCustomClose");
        }
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void videoOperate(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webViewShow(WebView webView, String str) {
        fireEvent(webView, "webviewshow", str);
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webviewFireEvent(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webviewGoBack(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webviewGoForward(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webviewLoad(CommunicatorParameter communicatorParameter) {
    }

    @Override // com.mbridge.msdk.newreward.player.view.hybrid.communicator.HybridCommunicator
    public void webviewReload(CommunicatorParameter communicatorParameter) {
    }
}
