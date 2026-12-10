package com.mbridge.msdk.video.p315bt.p316a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13474fc;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.C16389m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.p252db.C16336n;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16503at;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.p315bt.module.BTBaseView;
import com.mbridge.msdk.video.p315bt.module.MBTempContainer;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTNativeEC;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTVideoView;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTWebView;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.a.a */
/* JADX INFO: loaded from: classes13.dex */
public class C17197a {

    /* JADX INFO: renamed from: a */
    private static ConcurrentHashMap<String, LinkedHashMap<String, View>> f125762a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private static LinkedHashMap<String, String> f125763b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c */
    private static LinkedHashMap<String, CampaignEx> f125764c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: d */
    private static LinkedHashMap<String, C17519c> f125765d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: e */
    private static LinkedHashMap<String, String> f125766e = new LinkedHashMap<>();

    /* JADX INFO: renamed from: f */
    private static LinkedHashMap<String, Integer> f125767f = new LinkedHashMap<>();

    /* JADX INFO: renamed from: g */
    private static LinkedHashMap<String, Activity> f125768g = new LinkedHashMap<>();

    /* JADX INFO: renamed from: h */
    private static volatile int f125769h = 10000;

    /* JADX INFO: renamed from: i */
    private static int f125770i = 0;

    /* JADX INFO: renamed from: j */
    private static int f125771j = 1;

    /* JADX INFO: renamed from: k */
    private static String f125772k = "";

    /* JADX INFO: renamed from: l */
    private static int f125773l;

    /* JADX INFO: renamed from: m */
    private static int f125774m;

    /* JADX INFO: renamed from: n */
    private static int f125775n;

    /* JADX INFO: renamed from: o */
    private static int f125776o;

    /* JADX INFO: renamed from: p */
    private static int f125777p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX INFO: renamed from: a */
    private ViewGroup.LayoutParams m114876a(ViewGroup.LayoutParams layoutParams, Rect rect, int i3, int i4) {
        if (rect == null) {
            rect = new Rect(-999, -999, -999, -999);
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c == null) {
            return layoutParams;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            int i5 = rect.left;
            if (i5 != -999) {
                layoutParams2.leftMargin = C16494ak.m113019a(contextM111984c, i5);
            }
            int i6 = rect.top;
            if (i6 != -999) {
                layoutParams2.topMargin = C16494ak.m113019a(contextM111984c, i6);
            }
            int i7 = rect.right;
            if (i7 != -999) {
                layoutParams2.rightMargin = C16494ak.m113019a(contextM111984c, i7);
            }
            int i8 = rect.bottom;
            if (i8 != -999) {
                layoutParams2.bottomMargin = C16494ak.m113019a(contextM111984c, i8);
            }
            if (i3 > 0) {
                layoutParams2.width = C16494ak.m113019a(contextM111984c, i3);
            }
            if (i4 > 0) {
                layoutParams2.height = C16494ak.m113019a(contextM111984c, i4);
            }
            return layoutParams2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            int i9 = rect.left;
            if (i9 != -999) {
                layoutParams3.leftMargin = C16494ak.m113019a(contextM111984c, i9);
            }
            int i10 = rect.top;
            if (i10 != -999) {
                layoutParams3.topMargin = C16494ak.m113019a(contextM111984c, i10);
            }
            int i11 = rect.right;
            if (i11 != -999) {
                layoutParams3.rightMargin = C16494ak.m113019a(contextM111984c, i11);
            }
            int i12 = rect.bottom;
            if (i12 != -999) {
                layoutParams3.bottomMargin = C16494ak.m113019a(contextM111984c, i12);
            }
            if (i3 > 0) {
                layoutParams3.width = C16494ak.m113019a(contextM111984c, i3);
            }
            if (i4 > 0) {
                layoutParams3.height = C16494ak.m113019a(contextM111984c, i4);
            }
            return layoutParams3;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams = new LinearLayout.LayoutParams(-1, -1);
            int i13 = rect.left;
            if (i13 != -999) {
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = C16494ak.m113019a(contextM111984c, i13);
            }
            int i14 = rect.top;
            if (i14 != -999) {
                ((LinearLayout.LayoutParams) layoutParams).topMargin = C16494ak.m113019a(contextM111984c, i14);
            }
            int i15 = rect.right;
            if (i15 != -999) {
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = C16494ak.m113019a(contextM111984c, i15);
            }
            int i16 = rect.bottom;
            if (i16 != -999) {
                ((LinearLayout.LayoutParams) layoutParams).bottomMargin = C16494ak.m113019a(contextM111984c, i16);
            }
            if (i3 > 0) {
                ((LinearLayout.LayoutParams) layoutParams).width = C16494ak.m113019a(contextM111984c, i3);
            }
            if (i4 > 0) {
                ((LinearLayout.LayoutParams) layoutParams).height = C16494ak.m113019a(contextM111984c, i4);
            }
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114877a(C17197a c17197a, String str, CampaignEx campaignEx) {
        if (C16395b.f123115j == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        C16395b.m112477a(str, campaignEx, "reward");
    }

    /* JADX INFO: renamed from: a */
    private void m114878a(Object obj, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125770i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            C16633g.m113557a().m113561a(obj, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            m114880c(obj, e3.getMessage());
            C16489af.m112964a("OperateViews", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m114880c(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125771j);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112964a("OperateViews", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    private String m114881h(String str) {
        return f125763b.containsKey(str) ? f125763b.get(str) : "";
    }

    /* JADX INFO: renamed from: A */
    public final void m114882A(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exit");
                C16489af.m112964a("OperateViews", "playerStop failed instanceId not exit instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view instanceof MBridgeBTVideoView) {
                ((MBridgeBTVideoView) view).stop();
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "playerStop success");
            } else {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerStop failed instanceId is not player instanceId = " + strOptString2);
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerStop failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m114883B(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m114884C(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "playerMute failed: instanceId is not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTVideoView)) {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerMute failed: instanceId is not player");
            } else if (((MBridgeBTVideoView) view).playMute()) {
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "playerMute success");
            } else {
                m114880c(obj, "set mute failed");
                C16489af.m112964a("OperateViews", "playerMute failed set mute failed");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerMute failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m114885D(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exit");
                C16489af.m112964a("OperateViews", "playerUnmute failed: instanceId not exit");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTVideoView)) {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerUnmute failed: instanceId is not player");
            } else if (!((MBridgeBTVideoView) view).playUnMute()) {
                m114902a(obj, "set unmute failed");
                C16489af.m112964a("OperateViews", "playerUnmute failed: set unmute failed");
            } else {
                m114902a(obj, strOptString2);
                m114878a(obj, "onUnmute", strOptString2);
                C16489af.m112964a("OperateViews", "playerUnmute successed");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerUnmute failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m114886E(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "playerGetMuteState failed instanceId not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTVideoView)) {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerGetMuteState failed instanceId is not player");
                return;
            }
            int mute = ((MBridgeBTVideoView) view).getMute();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", f125770i);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", strOptString2);
            jSONObject3.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, mute);
            jSONObject2.put("data", jSONObject3);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            C16489af.m112964a("OperateViews", "playerGetMuteState successed mute = " + mute);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerGetMuteState failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m114887F(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m114888G(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
            } else {
                m114880c(obj, "android mediaPlayer not support setScaleType");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m114889H(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBTempContainer)) {
                m114880c(obj, "view not exist");
            } else {
                ((MBTempContainer) view).preload();
                m114902a(obj, strOptString2);
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "preloadSubPlayTemplateView failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m114890I(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (linkedHashMapM114909b.size() <= 0) {
                m114880c(obj, "unitId or instanceId not exist");
                C16489af.m112964a("OperateViews", "closeAd failed: unitId or instanceId not exist unitId = " + strOptString);
                return;
            }
            MBridgeBTContainer mBridgeBTContainer = null;
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTContainer) {
                    mBridgeBTContainer = (MBridgeBTContainer) view;
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onDestory();
                } else if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).getInstanceId();
                    C17198b unused = C17198b.a.f125795a;
                    ((MBridgeBTVideoView) view).onDestory();
                } else if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onDestroy();
                }
            }
            if (mBridgeBTContainer == null) {
                m114880c(obj, "not found MBridgeBTContainer");
                C16489af.m112964a("OperateViews", "closeAd successed");
                return;
            }
            mBridgeBTContainer.onAdClose();
            f125762a.remove(linkedHashMapM114909b);
            linkedHashMapM114909b.clear();
            f125762a.remove(strOptString + "_" + strM114881h);
            m114902a(obj, strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "closeAd failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m114891J(Object obj, JSONObject jSONObject) {
        try {
            WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString(C14170v8.h.f104181j0);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, rid);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                m114880c(obj, "unitId not exist");
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).broadcast(strOptString2, jSONObjectOptJSONObject);
                }
                if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).broadcast(strOptString2, jSONObjectOptJSONObject);
                }
            }
            m114902a(obj, "");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "broadcast failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m114892K(Object obj, JSONObject jSONObject) {
        C17513c c17513c;
        String strOptString;
        try {
            WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString3 = jSONObject.optString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString4 = jSONObjectOptJSONObject.optString("userId");
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("expired");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward");
            String strOptString5 = jSONObjectOptJSONObject.optString("extra");
            if (jSONObjectOptJSONObject2 != null) {
                c17513c = new C17513c(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optInt("amount"));
                strOptString = jSONObjectOptJSONObject2.optString("id");
            } else {
                c17513c = null;
                strOptString = "";
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString2, rid);
            if (linkedHashMapM114909b.size() <= 0 || !f125766e.containsKey(strOptString3)) {
                m114880c(obj, "unitId not exist");
                C16489af.m112964a("OperateViews", "setSubPlayTemplateInfo failed: unitId not exist instanceId = " + strOptString3);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString3);
            if (!(view instanceof MBTempContainer)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "setSubPlayTemplateInfo failed: instanceId not exist instanceId = " + strOptString3);
                return;
            }
            MBTempContainer mBTempContainer = (MBTempContainer) view;
            mBTempContainer.setReward(c17513c);
            mBTempContainer.setUserId(strOptString4);
            mBTempContainer.setRewardId(strOptString);
            mBTempContainer.setCampaignExpired(zOptBoolean);
            if (!TextUtils.isEmpty(strOptString5)) {
                mBTempContainer.setDeveloperExtraData(strOptString5);
            }
            m114902a(obj, strOptString3);
            C16489af.m112964a("OperateViews", "setSubPlayTemplateInfo success instanceId = " + strOptString3);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "setSubPlayTemplateInfo failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m114893L(Object obj, JSONObject jSONObject) {
        try {
            WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
            String rid = windVaneWebView != null ? windVaneWebView.getRid() : "";
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString3 = jSONObjectOptJSONObject.optString(C14170v8.h.f104181j0);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("eventData");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, rid);
            if (linkedHashMapM114909b.size() <= 0) {
                m114880c(obj, "unitId not exist");
                C16489af.m112964a("OperateViews", "webviewFireEvent failed: unitId not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (childAt instanceof WindVaneWebView) {
                        C16633g.m113557a().m113559a((WebView) childAt, strOptString3, Base64.encodeToString(jSONObjectOptJSONObject2.toString().getBytes(), 2));
                        m114902a(obj, strOptString2);
                        C16489af.m112964a("OperateViews", "webviewFireEvent instanceId = " + strOptString2);
                        return;
                    }
                }
            }
            m114880c(obj, "instanceId not exist");
            C16489af.m112964a("OperateViews", "webviewFireEvent failed: instanceId not exist instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "webviewFireEvent failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m114894M(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            final CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject);
            if (campaignWithBackData == null) {
                m114880c(obj, "data camapign is empty");
            } else {
                new Thread(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.a.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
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
                            C17197a.m114877a(C17197a.this, campaignWithBackData.getCampaignUnitId(), campaignWithBackData);
                        } catch (Throwable th) {
                            C16489af.m112968b("OperateViews", th.getMessage(), th);
                        }
                    }
                }).start();
                m114902a(obj, "");
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: N */
    public final void m114895N(Object obj, JSONObject jSONObject) {
        ?? r3;
        String str;
        String str2;
        String str3;
        int i3;
        String str4;
        String str5;
        ?? jSONObject2 = new JSONObject();
        String str6 = PglCryptUtils.KEY_MESSAGE;
        String str7 = "code";
        int i4 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e3) {
                C16489af.m112964a("OperateViews", e3.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray == null) {
                str = "code";
                r3 = 1;
                jSONObject2.put(str, 1);
                str5 = PglCryptUtils.KEY_MESSAGE;
                jSONObject2.put(str5, "resource is null");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                r3 = str5;
                return;
            }
            try {
                if (jSONArray.length() > 0) {
                    ?? jSONArray2 = new JSONArray();
                    int length = jSONArray.length();
                    int i5 = 0;
                    while (i5 < length) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
                        String strOptString = jSONObject3.optString("ref", "");
                        int i6 = jSONObject3.getInt("type");
                        ?? jSONObject4 = new JSONObject();
                        JSONArray jSONArray3 = jSONArray;
                        if (i6 != i4 || TextUtils.isEmpty(strOptString)) {
                            str2 = str6;
                            str3 = str7;
                            i3 = length;
                            if (i6 == 2 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("type", 2);
                                jSONObject5.put("path", H5DownLoadManager.getInstance().getH5ResAddress(strOptString) == null ? "" : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                jSONObject4.put(strOptString, jSONObject5);
                                jSONArray2.put(jSONObject4);
                            } else if (i6 == 3 && !TextUtils.isEmpty(strOptString)) {
                                try {
                                    File file = new File(strOptString);
                                    if (file.exists() && file.isFile() && file.canRead()) {
                                        C16489af.m112964a("OperateViews", "getFileInfo Mraid file " + strOptString);
                                        str4 = "file:////" + strOptString;
                                    } else {
                                        str4 = "";
                                    }
                                } catch (Throwable th) {
                                    if (MBridgeConstans.DEBUG) {
                                        th.printStackTrace();
                                    }
                                }
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("type", 3);
                                jSONObject6.put("path", str4);
                                jSONObject4.put(strOptString, jSONObject6);
                                jSONArray2.put(jSONObject4);
                            } else if (i6 == 4 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("type", 4);
                                jSONObject7.put("path", C16493aj.m113000a(strOptString) == null ? "" : C16493aj.m113000a(strOptString));
                                jSONObject4.put(strOptString, jSONObject7);
                                jSONArray2.put(jSONObject4);
                            }
                        } else {
                            JSONObject jSONObject8 = new JSONObject();
                            C16389m c16389mM112227a = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112227a(strOptString);
                            if (c16389mM112227a != null) {
                                i3 = length;
                                C16489af.m112964a("OperateViews", "VideoBean not null");
                                jSONObject8.put("type", 1);
                                str2 = str6;
                                try {
                                    jSONObject8.put("videoDataLength", c16389mM112227a.m112408d());
                                    String strM112409e = c16389mM112227a.m112409e();
                                    str3 = str7;
                                    if (TextUtils.isEmpty(strM112409e)) {
                                        try {
                                            C16489af.m112964a("OperateViews", "VideoPath null");
                                            jSONObject8.put("path", "");
                                            jSONObject8.put("path4Web", "");
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r3 = str2;
                                            str = str3;
                                            jSONObject2.put(str, 1);
                                            jSONObject2.put(r3, th.getLocalizedMessage());
                                            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                        }
                                    } else {
                                        C16489af.m112964a("OperateViews", "VideoPath not null");
                                        jSONObject8.put("path", strM112409e);
                                        jSONObject8.put("path4Web", strM112409e);
                                    }
                                    if (c16389mM112227a.m112403b() == 5) {
                                        jSONObject8.put("downloaded", 1);
                                    } else {
                                        jSONObject8.put("downloaded", 0);
                                    }
                                    jSONObject4.put(strOptString, jSONObject8);
                                    jSONArray2.put(jSONObject4);
                                } catch (Throwable th3) {
                                    th = th3;
                                    str3 = str7;
                                    r3 = str2;
                                    str = str3;
                                    jSONObject2.put(str, 1);
                                    jSONObject2.put(r3, th.getLocalizedMessage());
                                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                }
                            } else {
                                str2 = str6;
                                str3 = str7;
                                i3 = length;
                                C16489af.m112964a("OperateViews", "VideoBean null");
                            }
                        }
                        i5++;
                        jSONArray = jSONArray3;
                        length = i3;
                        str6 = str2;
                        str7 = str3;
                        i4 = 1;
                    }
                    str2 = str6;
                    str3 = str7;
                    jSONObject2.put("resource", jSONArray2);
                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                }
                str = "code";
                r3 = 1;
                try {
                    try {
                        jSONObject2.put(str, 1);
                        str5 = PglCryptUtils.KEY_MESSAGE;
                        try {
                            jSONObject2.put(str5, "resource is null");
                            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            r3 = str5;
                        } catch (JSONException e4) {
                            e = e4;
                            C16489af.m112964a("OperateViews", e.getMessage());
                            r3 = str5;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str5 = PglCryptUtils.KEY_MESSAGE;
                } catch (Throwable th5) {
                    th = th5;
                    r3 = PglCryptUtils.KEY_MESSAGE;
                }
                return;
            } catch (Throwable th6) {
                th = th6;
                str2 = str6;
            }
        } catch (Throwable th7) {
            th = th7;
            r3 = PglCryptUtils.KEY_MESSAGE;
            str = "code";
        }
        try {
            jSONObject2.put(str, 1);
            jSONObject2.put(r3, th.getLocalizedMessage());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e6) {
            C16489af.m112964a("OperateViews", e6.getMessage());
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m114896O(Object obj, JSONObject jSONObject) {
        C16489af.m112964a("OperateViews", "createNativeEC:" + jSONObject);
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String rid = "";
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject.optJSONObject("campaign"));
                if (campaignWithBackData != null && !TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                    rid = campaignWithBackData.getRequestId();
                }
                C17519c c17519cM115806a = C17519c.m115806a(jSONObjectOptJSONObject.optJSONObject("unitSetting"));
                if (c17519cM115806a != null) {
                    c17519cM115806a.m115820a(strOptString);
                }
                MBridgeBTNativeEC mBridgeBTNativeEC = new MBridgeBTNativeEC(C16315c.m112030m().m111984c());
                mBridgeBTNativeEC.setCampaign(campaignWithBackData);
                C17397k c17397k = new C17397k(null, campaignWithBackData);
                c17397k.mo115523a(strOptString);
                mBridgeBTNativeEC.setJSCommon(c17397k);
                mBridgeBTNativeEC.setUnitId(strOptString);
                mBridgeBTNativeEC.setRewardUnitSetting(c17519cM115806a);
                WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                if (windVaneWebView != null) {
                    rid = windVaneWebView.getRid();
                    mBridgeBTNativeEC.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, rid);
                String strM114898a = m114898a();
                f125763b.put(strM114898a, rid);
                mBridgeBTNativeEC.setInstanceId(strM114898a);
                linkedHashMapM114909b.put(strM114898a, mBridgeBTNativeEC);
                mBridgeBTNativeEC.preLoadData();
                if (campaignWithBackData == null) {
                    m114880c(obj, "campaign is null");
                    C16489af.m112964a("OperateViews", "createNativeEC failed");
                    return;
                }
                m114902a(obj, strM114898a);
                C16489af.m112964a("OperateViews", "createNativeEC instanceId = " + strM114898a);
                return;
            }
            m114880c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "createNativeEC failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final CampaignEx m114897a(String str) {
        if (f125764c.containsKey(str)) {
            return f125764c.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final String m114898a() {
        f125769h++;
        return String.valueOf(f125769h);
    }

    /* JADX INFO: renamed from: a */
    public final void m114899a(int i3, int i4, int i5, int i6, int i7) {
        C16489af.m112964a("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7)));
        f125772k = C16521s.m113169a(i3, i4, i5, i6, i7);
        f125773l = i3;
        f125774m = i4;
        f125775n = i5;
        f125776o = i6;
        f125777p = i7;
    }

    /* JADX INFO: renamed from: a */
    public final void m114900a(WebView webView, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125771j);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113560a(webView, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112964a("OperateViews", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114901a(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125770i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            C16633g.m113557a().m113559a(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            m114900a(webView, e3.getMessage());
            C16489af.m112964a("OperateViews", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114902a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f125770i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            m114880c(obj, e3.getMessage());
            C16489af.m112964a("OperateViews", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114903a(final Object obj, JSONObject jSONObject) {
        final Rect rect;
        final int i3;
        final int iOptInt;
        try {
            final String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            if (TextUtils.isEmpty(strOptString)) {
                m114880c(obj, "unitId is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("delay", 0);
            jSONObjectOptJSONObject.optString("fileURL");
            jSONObjectOptJSONObject.optString(C13474fc.c.f100191c);
            jSONObjectOptJSONObject.optString("html");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect3 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                int iOptInt3 = jSONObjectOptJSONObject2.optInt("width");
                iOptInt = jSONObjectOptJSONObject2.optInt("height");
                rect = rect3;
                i3 = iOptInt3;
            } else {
                rect = rect2;
                i3 = 0;
                iOptInt = 0;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    String rid;
                    WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                    if (windVaneWebView != null) {
                        rid = windVaneWebView.getRid();
                    } else {
                        rid = "";
                        windVaneWebView = null;
                    }
                    LinkedHashMap<String, View> linkedHashMapM114909b = C17197a.this.m114909b(strOptString, rid);
                    String strM114898a = C17197a.this.m114898a();
                    C17197a.f125763b.put(strM114898a, rid);
                    MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(C16315c.m112030m().m111984c());
                    linkedHashMapM114909b.put(strM114898a, mBridgeBTLayout);
                    mBridgeBTLayout.setInstanceId(strM114898a);
                    mBridgeBTLayout.setUnitId(strOptString);
                    mBridgeBTLayout.setWebView(windVaneWebView);
                    mBridgeBTLayout.setRect(rect);
                    int i4 = i3;
                    if (i4 > 0 || iOptInt > 0) {
                        mBridgeBTLayout.setLayout(i4, iOptInt);
                    }
                    C17197a.this.m114902a(obj, strM114898a);
                    C16489af.m112964a("OperateViews", "create view instanceId = " + strM114898a);
                }
            }, iOptInt2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "create view failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114904a(Object obj, JSONObject jSONObject, boolean z2) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2) || !linkedHashMapM114909b.containsKey(strOptString3)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            View view2 = linkedHashMapM114909b.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + strOptString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                iOptInt = 0;
                rect = null;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams layoutParamsM114876a = m114876a(layoutParams, rect, iOptInt, iOptInt2);
            if (z2) {
                C16503at.m113117a(view);
            }
            viewGroup.addView(view, iIndexOfChild + 1, layoutParamsM114876a);
            m114902a(obj, strOptString2);
            m114878a(obj, "onInsertViewAbove", strOptString2);
            C16489af.m112964a("OperateViews", "insertViewAbove instanceId = " + strOptString2 + " brotherId = " + strOptString3);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "insertViewAbove failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114905a(String str, int i3) {
        f125767f.put(str, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public final void m114906a(String str, Activity activity) {
        f125768g.put(str, activity);
    }

    /* JADX INFO: renamed from: a */
    public final void m114907a(String str, String str2) {
        f125763b.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final C17519c m114908b(String str) {
        if (f125765d.containsKey(str)) {
            return f125765d.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized LinkedHashMap<String, View> m114909b(String str, String str2) {
        if (f125762a.containsKey(str + "_" + str2)) {
            return f125762a.get(str + "_" + str2);
        }
        LinkedHashMap<String, View> linkedHashMap = new LinkedHashMap<>();
        f125762a.put(str + "_" + str2, linkedHashMap);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m114910b(Object obj, String str) {
        C16489af.m112964a("OperateViews", "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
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
            try {
                m114902a(obj, "");
            } catch (Throwable th) {
                th = th;
                C16489af.m112968b("OperateViews", "reportUrls", th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114911b(final Object obj, JSONObject jSONObject) {
        final Rect rect;
        final int i3;
        final int iOptInt;
        try {
            final String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            if (TextUtils.isEmpty(strOptString)) {
                m114880c(obj, "unitId is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("delay", 0);
            final String strOptString2 = jSONObjectOptJSONObject.optString("fileURL");
            final String strOptString3 = jSONObjectOptJSONObject.optString(C13474fc.c.f100191c);
            final String strOptString4 = jSONObjectOptJSONObject.optString("html");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect3 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                int iOptInt3 = jSONObjectOptJSONObject2.optInt("width");
                iOptInt = jSONObjectOptJSONObject2.optInt("height");
                rect = rect3;
                i3 = iOptInt3;
            } else {
                rect = rect2;
                i3 = 0;
                iOptInt = 0;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    String rid;
                    WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                    if (windVaneWebView != null) {
                        rid = windVaneWebView.getRid();
                    } else {
                        rid = "";
                        windVaneWebView = null;
                    }
                    LinkedHashMap<String, View> linkedHashMapM114909b = C17197a.this.m114909b(strOptString, rid);
                    String strM114898a = C17197a.this.m114898a();
                    C17197a.f125763b.put(strM114898a, rid);
                    MBridgeBTWebView mBridgeBTWebView = new MBridgeBTWebView(C16315c.m112030m().m111984c());
                    linkedHashMapM114909b.put(strM114898a, mBridgeBTWebView);
                    mBridgeBTWebView.setInstanceId(strM114898a);
                    mBridgeBTWebView.setUnitId(strOptString);
                    mBridgeBTWebView.setFileURL(strOptString2);
                    mBridgeBTWebView.setFilePath(strOptString3);
                    mBridgeBTWebView.setHtml(strOptString4);
                    mBridgeBTWebView.setRect(rect);
                    mBridgeBTWebView.setWebViewRid(rid);
                    mBridgeBTWebView.setCreateWebView(windVaneWebView);
                    int i4 = i3;
                    if (i4 > 0 || iOptInt > 0) {
                        mBridgeBTWebView.setLayout(i4, iOptInt);
                    }
                    mBridgeBTWebView.preload();
                    C17197a.this.m114902a(obj, strM114898a);
                    C16489af.m112964a("OperateViews", "createWebview instanceId = " + strM114898a);
                }
            }, iOptInt2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "createWebview failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114912b(Object obj, JSONObject jSONObject, boolean z2) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2) || !linkedHashMapM114909b.containsKey(strOptString3)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "insertViewBelow failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            View view2 = linkedHashMapM114909b.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "insertViewBelow failed: view not exist instanceId = " + strOptString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                rect = null;
                iOptInt = 0;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            ViewGroup.LayoutParams layoutParamsM114876a = m114876a(layoutParams, rect, iOptInt, iOptInt2);
            if (z2) {
                C16503at.m113117a(view);
            }
            int i3 = iIndexOfChild - 1;
            viewGroup.addView(view, i3 > -1 ? i3 : 0, layoutParamsM114876a);
            m114902a(obj, strOptString2);
            m114878a(obj, "onInsertViewBelow", strOptString2);
            C16489af.m112964a("OperateViews", "insertViewBelow instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "insertViewBelow failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m114913c(String str) {
        return f125766e.containsKey(str) ? f125766e.get(str) : "";
    }

    /* JADX INFO: renamed from: c */
    public final void m114914c(Object obj, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String rid = "";
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject.optJSONObject("campaign"));
                if (campaignWithBackData != null && !TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                    rid = campaignWithBackData.getRequestId();
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("show_time", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("show_mute", 0);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("show_close", 0);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("orientation", 1);
                int iOptInt5 = jSONObjectOptJSONObject.optInt("show_pgb", 0);
                MBridgeBTVideoView mBridgeBTVideoView = new MBridgeBTVideoView(C16315c.m112030m().m111984c());
                try {
                    C17397k c17397k = (C17397k) ((C16627a) obj).f124143b.getObject();
                    mBridgeBTVideoView.setAdEvents(c17397k.m115544l());
                    mBridgeBTVideoView.setAdSession(c17397k.m115542j());
                    mBridgeBTVideoView.setVideoEvents(c17397k.m115543k());
                } catch (Exception e3) {
                    C16489af.m112967b("OperateViews", e3.getMessage());
                }
                mBridgeBTVideoView.setCampaign(campaignWithBackData);
                mBridgeBTVideoView.setUnitId(strOptString);
                mBridgeBTVideoView.setShowMute(iOptInt2);
                mBridgeBTVideoView.setShowTime(iOptInt);
                mBridgeBTVideoView.setShowClose(iOptInt3);
                mBridgeBTVideoView.setOrientation(iOptInt4);
                mBridgeBTVideoView.setProgressBarState(iOptInt5);
                WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                if (windVaneWebView != null) {
                    rid = windVaneWebView.getRid();
                    mBridgeBTVideoView.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, rid);
                String strM114898a = m114898a();
                f125763b.put(strM114898a, rid);
                mBridgeBTVideoView.setInstanceId(strM114898a);
                linkedHashMapM114909b.put(strM114898a, mBridgeBTVideoView);
                mBridgeBTVideoView.preLoadData();
                if (campaignWithBackData == null) {
                    m114880c(obj, "campaign is null");
                    C16489af.m112964a("OperateViews", "createPlayerView failed");
                } else {
                    m114902a(obj, strM114898a);
                    C16489af.m112964a("OperateViews", "createPlayerView instanceId = " + strM114898a);
                }
                C17198b unused = C17198b.a.f125795a;
                return;
            }
            m114880c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "createPlayerView failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114915d(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                int iOptInt = jSONObjectOptJSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                String rid = "";
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject.optJSONObject("campaign"));
                if (campaignWithBackData != null && !TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                    rid = campaignWithBackData.getRequestId();
                }
                C17519c c17519cM115806a = C17519c.m115806a(jSONObjectOptJSONObject.optJSONObject("unitSetting"));
                if (c17519cM115806a != null) {
                    c17519cM115806a.m115820a(strOptString);
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("userId");
                if (TextUtils.isEmpty(rid) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                    rid = windVaneWebView.getRid();
                }
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, rid);
                String strM114898a = m114898a();
                f125763b.put(strM114898a, rid);
                MBTempContainer mBTempContainer = new MBTempContainer(C16315c.m112030m().m111984c());
                try {
                    C17397k c17397k = (C17397k) ((C16627a) obj).f124143b.getObject();
                    mBTempContainer.setAdEvents(c17397k.m115544l());
                    mBTempContainer.setAdSession(c17397k.m115542j());
                    mBTempContainer.setVideoEvents(c17397k.m115543k());
                } catch (Exception e3) {
                    C16489af.m112967b("OperateViews", e3.getMessage());
                }
                mBTempContainer.setInstanceId(strM114898a);
                mBTempContainer.setUnitId(strOptString);
                mBTempContainer.setCampaign(campaignWithBackData);
                mBTempContainer.setRewardUnitSetting(c17519cM115806a);
                mBTempContainer.setBigOffer(true);
                if (!TextUtils.isEmpty(strOptString2)) {
                    mBTempContainer.setUserId(strOptString2);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString3 = jSONObjectOptJSONObject2.optString("id");
                    C17513c c17513c = new C17513c(jSONObjectOptJSONObject2.optString("name"), jSONObjectOptJSONObject2.optInt("amount"));
                    if (!TextUtils.isEmpty(strOptString3)) {
                        mBTempContainer.setRewardId(strOptString3);
                    }
                    if (!TextUtils.isEmpty(c17513c.m115751a())) {
                        mBTempContainer.setReward(c17513c);
                    }
                }
                String strOptString4 = jSONObjectOptJSONObject.optString("extra");
                if (!TextUtils.isEmpty(strOptString4)) {
                    mBTempContainer.setDeveloperExtraData(strOptString4);
                }
                mBTempContainer.setMute(iOptInt);
                linkedHashMapM114909b.put(strM114898a, mBTempContainer);
                f125766e.put(strM114898a, strOptString);
                f125764c.put(strM114898a, campaignWithBackData);
                f125765d.put(strM114898a, c17519cM115806a);
                m114902a(obj, strM114898a);
                C16489af.m112964a("OperateViews", "createSubPlayTemplateView instanceId = " + strM114898a);
                return;
            }
            m114880c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "createSubPlayTemplateView failed：" + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114916d(String str) {
        f125768g.remove(str);
    }

    /* JADX INFO: renamed from: e */
    public final int m114917e(String str) {
        if (f125767f.containsKey(str)) {
            return f125767f.get(str).intValue();
        }
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public final void m114918e(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") != null && !TextUtils.isEmpty(strOptString)) {
                String strM114881h = m114881h(strOptString2);
                if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                    strM114881h = windVaneWebView.getRid();
                }
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
                if (linkedHashMapM114909b == null || !linkedHashMapM114909b.containsKey(strOptString2)) {
                    m114880c(obj, "unitId or instanceId not exist");
                    C16489af.m112964a("OperateViews", "destroyComponent failed");
                    return;
                }
                View view = linkedHashMapM114909b.get(strOptString2);
                linkedHashMapM114909b.remove(strOptString2);
                if (view != null && view.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                    }
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) view;
                        if (viewGroup2.getChildCount() > 0) {
                            int childCount = viewGroup2.getChildCount();
                            for (int i3 = 0; i3 < childCount; i3++) {
                                View childAt = viewGroup2.getChildAt(i3);
                                if (childAt instanceof MBridgeBTWebView) {
                                    linkedHashMapM114909b.remove(((MBridgeBTWebView) childAt).getInstanceId());
                                    ((MBridgeBTWebView) childAt).onDestory();
                                } else if (childAt instanceof MBridgeBTVideoView) {
                                    linkedHashMapM114909b.remove(((MBridgeBTVideoView) childAt).getInstanceId());
                                    ((MBridgeBTVideoView) childAt).onDestory();
                                } else if (childAt instanceof MBTempContainer) {
                                    linkedHashMapM114909b.remove(((MBTempContainer) childAt).getInstanceId());
                                    ((MBTempContainer) childAt).onDestroy();
                                }
                            }
                        }
                    }
                }
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onDestroy();
                }
                if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onDestory();
                }
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onDestory();
                }
                m114902a(obj, strOptString2);
                m114878a(obj, "onComponentDestroy", strOptString2);
                C16489af.m112964a("OperateViews", "destroyComponent instanceId = " + strOptString2);
                return;
            }
            m114880c(obj, "unidId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "destroyComponent failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m114919f(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
            } else {
                m114902a(obj, strOptString);
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m114920f(String str) {
        if (f125766e.containsKey(str)) {
            f125766e.remove(str);
        }
        if (f125765d.containsKey(str)) {
            f125765d.remove(str);
        }
        if (f125764c.containsKey(str)) {
            f125764c.remove(str);
        }
        if (f125763b.containsKey(str)) {
            f125763b.remove(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m114921g(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            if (jSONObjectOptJSONObject2 == null) {
                m114880c(obj, "rect not exist");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            Rect rect = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
            int iOptInt = jSONObjectOptJSONObject2.optInt("width");
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "setViewRect failed: instanceId not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view is null");
                C16489af.m112964a("OperateViews", "setViewRect failed: view is null");
                return;
            }
            if (view.getParent() != null) {
                view.setLayoutParams(m114876a(view.getLayoutParams(), rect, iOptInt, iOptInt2));
                view.requestLayout();
            } else {
                if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).setRect(rect);
                    ((MBridgeBTWebView) view).setLayout(iOptInt, iOptInt2);
                }
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).setRect(rect);
                    ((MBridgeBTVideoView) view).setLayout(iOptInt, iOptInt2);
                }
            }
            m114902a(obj, strOptString2);
            m114878a(obj, "onViewRectChanged", strOptString2);
            C16489af.m112964a("OperateViews", "setViewRect instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "setViewRect failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m114922g(String str) {
        if (f125767f.containsKey(str)) {
            f125767f.remove(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m114923h(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "params not enough");
                C16489af.m112964a("OperateViews", "removeFromSuperView failed: params not enough instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null || view.getParent() == null) {
                m114880c(obj, "view is null");
                C16489af.m112964a("OperateViews", "removeFromSuperView failed: view is null instanceId = " + strOptString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup == null) {
                m114880c(obj, "parent is null");
                C16489af.m112964a("OperateViews", "removeFromSuperView failed: parent is null instanceId = " + strOptString2);
                return;
            }
            viewGroup.removeView(view);
            m114902a(obj, strOptString2);
            m114878a(obj, "onRemoveFromView", strOptString2);
            C16489af.m112964a("OperateViews", "removeFromSuperView instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "removeFromSuperView failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m114924i(Object obj, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString3) || !linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId is not exist");
                C16489af.m112964a("OperateViews", "appendSubView failed: instanceId is not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) linkedHashMapM114909b.get(strOptString2);
            View view = linkedHashMapM114909b.get(strOptString3);
            C16503at.m113117a(view);
            if (viewGroup != null && view != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                if (view instanceof MBTempContainer) {
                    C16489af.m112967b("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(f125773l), Integer.valueOf(f125774m), Integer.valueOf(f125775n), Integer.valueOf(f125776o), Integer.valueOf(f125777p)));
                    ((MBTempContainer) view).setNotchPadding(f125773l, f125774m, f125775n, f125776o, f125777p);
                    for (View view2 : linkedHashMapM114909b.values()) {
                        if (view2 instanceof MBridgeBTContainer) {
                            C16503at.m113117a(view);
                            try {
                                MBTempContainer mBTempContainer = (MBTempContainer) view;
                                C17397k c17397k = (C17397k) ((C16627a) obj).f124143b.getObject();
                                mBTempContainer.setAdEvents(c17397k.m115544l());
                                mBTempContainer.setAdSession(c17397k.m115542j());
                                mBTempContainer.setVideoEvents(c17397k.m115543k());
                            } catch (Exception e3) {
                                C16489af.m112967b("OperateViews", e3.getMessage());
                            }
                            ((MBridgeBTContainer) view2).appendSubView((MBridgeBTContainer) view2, (MBTempContainer) view, jSONObjectOptJSONObject2);
                            break;
                        }
                    }
                } else {
                    if (jSONObjectOptJSONObject2 != null) {
                        Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                        iOptInt = jSONObjectOptJSONObject2.optInt("width");
                        iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                        rect = rect2;
                    } else if (view instanceof BTBaseView) {
                        rect = ((BTBaseView) view).getRect();
                        iOptInt = ((BTBaseView) view).getViewWidth();
                        iOptInt2 = ((BTBaseView) view).getViewHeight();
                    } else {
                        rect = null;
                        iOptInt = 0;
                        iOptInt2 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    ViewGroup.LayoutParams layoutParamsM114876a = m114876a(layoutParams, rect, iOptInt, iOptInt2);
                    C16503at.m113117a(view);
                    viewGroup.addView(view, layoutParamsM114876a);
                }
                m114902a(obj, strOptString2);
                m114878a(obj, "onAppendView", strOptString2);
                C16489af.m112964a("OperateViews", "appendSubView parentId = " + strOptString2 + " childId = " + strOptString3);
                return;
            }
            m114880c(obj, "view is not exist");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "appendSubView failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m114925j(Object obj, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String strOptString3 = jSONObjectOptJSONObject.optString("id");
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
                if (!linkedHashMapM114909b.containsKey(strOptString2) || !linkedHashMapM114909b.containsKey(strOptString3)) {
                    m114880c(obj, "instanceId is not exist");
                    C16489af.m112964a("OperateViews", "appendViewTo failed: instanceId is not exist");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) linkedHashMapM114909b.get(strOptString3);
                View view = linkedHashMapM114909b.get(strOptString2);
                C16503at.m113117a(view);
                if (viewGroup != null && view != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                    if (view instanceof MBTempContainer) {
                        for (View view2 : linkedHashMapM114909b.values()) {
                            if (view2 instanceof MBridgeBTContainer) {
                                C16503at.m113117a(view);
                                ((MBridgeBTContainer) view2).appendSubView((MBridgeBTContainer) view2, (MBTempContainer) view, jSONObjectOptJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (jSONObjectOptJSONObject2 != null) {
                            Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                            iOptInt = jSONObjectOptJSONObject2.optInt("width");
                            iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                            rect = rect2;
                        } else if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            iOptInt = ((BTBaseView) view).getViewWidth();
                            iOptInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            iOptInt = 0;
                            rect = null;
                            iOptInt2 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        ViewGroup.LayoutParams layoutParamsM114876a = m114876a(layoutParams, rect, iOptInt, iOptInt2);
                        C16503at.m113117a(view);
                        viewGroup.addView(view, layoutParamsM114876a);
                    }
                    m114902a(obj, strOptString2);
                    m114878a(obj, "onAppendViewTo", strOptString2);
                    C16489af.m112964a("OperateViews", "appendViewTo parentId = " + strOptString3 + " childId = " + strOptString2);
                    return;
                }
                m114880c(obj, "view is not exist");
                return;
            }
            m114880c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "appendViewTo failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m114926k(Object obj, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString3) || !linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId is not exist");
                C16489af.m112964a("OperateViews", "appendSubView failed: instanceId is not exist");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) linkedHashMapM114909b.get(strOptString2);
            View view = linkedHashMapM114909b.get(strOptString3);
            if (viewGroup != null && view != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                if (view instanceof MBTempContainer) {
                    C16489af.m112967b("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(f125773l), Integer.valueOf(f125774m), Integer.valueOf(f125775n), Integer.valueOf(f125776o), Integer.valueOf(f125777p)));
                    ((MBTempContainer) view).setNotchPadding(f125773l, f125774m, f125775n, f125776o, f125777p);
                    for (View view2 : linkedHashMapM114909b.values()) {
                        if (view2 instanceof MBridgeBTContainer) {
                            C16503at.m113117a(view);
                            ((MBridgeBTContainer) view2).appendSubView((MBridgeBTContainer) view2, (MBTempContainer) view, jSONObjectOptJSONObject2);
                            break;
                        }
                    }
                } else {
                    if (jSONObjectOptJSONObject2 != null) {
                        Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                        iOptInt = jSONObjectOptJSONObject2.optInt("width");
                        iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                        rect = rect2;
                    } else if (view instanceof BTBaseView) {
                        rect = ((BTBaseView) view).getRect();
                        iOptInt = ((BTBaseView) view).getViewWidth();
                        iOptInt2 = ((BTBaseView) view).getViewHeight();
                    } else {
                        rect = null;
                        iOptInt = 0;
                        iOptInt2 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    viewGroup.addView(view, m114876a(layoutParams, rect, iOptInt, iOptInt2));
                }
                m114902a(obj, strOptString2);
                m114878a(obj, "onAppendView", strOptString2);
                C16489af.m112964a("OperateViews", "appendSubView parentId = " + strOptString2 + " childId = " + strOptString3);
                return;
            }
            m114880c(obj, "view is not exist");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "appendSubView failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m114927l(Object obj, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(strOptString)) {
                String strOptString3 = jSONObjectOptJSONObject.optString("id");
                LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
                if (!linkedHashMapM114909b.containsKey(strOptString2) || !linkedHashMapM114909b.containsKey(strOptString3)) {
                    m114880c(obj, "instanceId is not exist");
                    C16489af.m112964a("OperateViews", "appendViewTo failed: instanceId is not exist");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) linkedHashMapM114909b.get(strOptString3);
                View view = linkedHashMapM114909b.get(strOptString2);
                if (viewGroup != null && view != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
                    if (view instanceof MBTempContainer) {
                        for (View view2 : linkedHashMapM114909b.values()) {
                            if (view2 instanceof MBridgeBTContainer) {
                                C16503at.m113117a(view);
                                ((MBridgeBTContainer) view2).appendSubView((MBridgeBTContainer) view2, (MBTempContainer) view, jSONObjectOptJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (jSONObjectOptJSONObject2 != null) {
                            Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                            iOptInt = jSONObjectOptJSONObject2.optInt("width");
                            iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                            rect = rect2;
                        } else if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            iOptInt = ((BTBaseView) view).getViewWidth();
                            iOptInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            iOptInt = 0;
                            rect = null;
                            iOptInt2 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        viewGroup.addView(view, m114876a(layoutParams, rect, iOptInt, iOptInt2));
                    }
                    m114902a(obj, strOptString2);
                    m114878a(obj, "onAppendViewTo", strOptString2);
                    C16489af.m112964a("OperateViews", "appendViewTo parentId = " + strOptString3 + " childId = " + strOptString2);
                    return;
                }
                m114880c(obj, "view is not exist");
                return;
            }
            m114880c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "appendViewTo failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m114928m(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId is not exist");
                C16489af.m112964a("OperateViews", "bringViewToFront failed: instanceId is not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null || view.getParent() == null) {
                m114880c(obj, "view is null");
                C16489af.m112964a("OperateViews", "bringViewToFront failed: view is null");
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup == null) {
                m114880c(obj, "parent is null");
                C16489af.m112964a("OperateViews", "bringViewToFront failed: parent is null");
                return;
            }
            viewGroup.bringChildToFront(view);
            m114902a(obj, strOptString2);
            m114878a(obj, "onBringViewToFront", strOptString2);
            C16489af.m112964a("OperateViews", "bringViewToFront instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "bringViewToFront failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m114929n(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "hideView failed: instanceId not exist");
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "hideView failed: view not exist");
                return;
            }
            view.setVisibility(8);
            m114902a(obj, strOptString2);
            m114878a(obj, "onHideView", strOptString2);
            C16489af.m112964a("OperateViews", "hideView instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "hideView failed: + " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m114930o(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "showView failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "showView failed: view not exist instanceId = " + strOptString2);
                return;
            }
            view.setVisibility(0);
            m114902a(obj, strOptString2);
            m114878a(obj, "onShowView", strOptString2);
            C16489af.m112964a("OperateViews", "showView instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "showView failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m114931p(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("color");
            if (TextUtils.isEmpty(strOptString3)) {
                m114880c(obj, "color is not exist");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "setViewBgColor failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "setViewBgColor failed: view not exist instanceId = " + strOptString2);
                return;
            }
            m114902a(obj, strOptString2);
            view.setBackgroundColor(Color.parseColor(strOptString3));
            m114878a(obj, "onViewBgColorChanged", strOptString2);
            C16489af.m112964a("OperateViews", "setViewBgColor instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "setViewBgColor failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m114932q(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("alpha", 1.0d);
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "setViewAlpha failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "setViewAlpha failed: view not exist instanceId = " + strOptString2);
                return;
            }
            view.setAlpha((float) dOptDouble);
            m114902a(obj, strOptString2);
            m114878a(obj, "onViewAlphaChanged", strOptString2);
            C16489af.m112964a("OperateViews", "setViewAlpha instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "setViewAlpha failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m114933r(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("vertical", 1.0d);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("horizon", 1.0d);
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "setViewScale failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "setViewScale failed: view not exist instanceId = " + strOptString2);
                return;
            }
            view.setScaleX((float) dOptDouble2);
            view.setScaleY((float) dOptDouble);
            m114902a(obj, strOptString2);
            m114878a(obj, "onViewScaleChanged", strOptString2);
            C16489af.m112964a("OperateViews", "setViewScale instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "setViewScale failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m114934s(Object obj, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        Rect rect;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj, "data is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject.optString("targetComponentId");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2) || !linkedHashMapM114909b.containsKey(strOptString3)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            View view2 = linkedHashMapM114909b.get(strOptString3);
            if (view2 == null || view2.getParent() == null) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + strOptString2);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(view2);
            if (jSONObjectOptJSONObject2 != null) {
                Rect rect2 = new Rect(jSONObjectOptJSONObject2.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject2.optInt("top", -999), jSONObjectOptJSONObject2.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject2.optInt("bottom", -999));
                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                iOptInt2 = jSONObjectOptJSONObject2.optInt("height");
                rect = rect2;
            } else if (view instanceof BTBaseView) {
                rect = ((BTBaseView) view).getRect();
                iOptInt = ((BTBaseView) view).getViewWidth();
                iOptInt2 = ((BTBaseView) view).getViewHeight();
            } else {
                iOptInt = 0;
                rect = null;
                iOptInt2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (viewGroup instanceof FrameLayout) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof RelativeLayout) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            } else if (viewGroup instanceof LinearLayout) {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            viewGroup.addView(view, iIndexOfChild + 1, m114876a(layoutParams, rect, iOptInt, iOptInt2));
            m114902a(obj, strOptString2);
            m114878a(obj, "onInsertViewAbove", strOptString2);
            C16489af.m112964a("OperateViews", "insertViewAbove instanceId = " + strOptString2 + " brotherId = " + strOptString3);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "insertViewAbove failed: " + th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX INFO: renamed from: t */
    public final void m114935t(Object obj, JSONObject jSONObject) {
        String str;
        Object obj2;
        String str2;
        int iOptInt;
        Rect rect;
        Object obj3;
        int i3;
        WindVaneWebView windVaneWebView;
        Object obj4 = obj;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj4).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m114880c(obj4, "data is empty");
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject2 == null) {
                m114880c(obj4, "content is empty");
                return;
            }
            String strOptString3 = jSONObjectOptJSONObject2.optString("fileURL");
            String strOptString4 = jSONObjectOptJSONObject2.optString(C13474fc.c.f100191c);
            String strOptString5 = jSONObjectOptJSONObject2.optString("html");
            if (TextUtils.isEmpty(strOptString3) && TextUtils.isEmpty(strOptString4) && TextUtils.isEmpty(strOptString5)) {
                m114880c(obj4, "url is empty");
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("campaigns");
            List<CampaignEx> arrayList = new ArrayList<>();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONArrayOptJSONArray.getJSONObject(i4));
                    if (campaignWithBackData != null) {
                        campaignWithBackData.setCampaignUnitId(strOptString);
                        arrayList.add(campaignWithBackData);
                    }
                    i4++;
                    jSONArrayOptJSONArray = jSONArray;
                }
            }
            String strOptString6 = jSONObjectOptJSONObject2.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            C17519c c17519cM115806a = C17519c.m115806a(jSONObjectOptJSONObject2.optJSONObject("unitSetting"));
            if (c17519cM115806a != null) {
                c17519cM115806a.m115820a(strOptString6);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (jSONObjectOptJSONObject3 != null) {
                try {
                    str2 = "OperateViews";
                    try {
                        Rect rect3 = new Rect(jSONObjectOptJSONObject3.optInt(TtmlNode.LEFT, -999), jSONObjectOptJSONObject3.optInt("top", -999), jSONObjectOptJSONObject3.optInt(TtmlNode.RIGHT, -999), jSONObjectOptJSONObject3.optInt("bottom", -999));
                        int iOptInt2 = jSONObjectOptJSONObject3.optInt("width");
                        iOptInt = jSONObjectOptJSONObject3.optInt("height");
                        rect = rect3;
                        i3 = iOptInt2;
                    } catch (Throwable th) {
                        th = th;
                        obj3 = obj;
                        str = str2;
                        obj2 = obj3;
                        m114880c(obj2, th.getMessage());
                        C16489af.m112964a(str, "webviewLoad failed: " + th.getMessage());
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = "OperateViews";
                    obj3 = obj;
                    str = str2;
                    obj2 = obj3;
                    m114880c(obj2, th.getMessage());
                    C16489af.m112964a(str, "webviewLoad failed: " + th.getMessage());
                }
            } else {
                str2 = "OperateViews";
                iOptInt = 0;
                i3 = 0;
                rect = rect2;
            }
            int iOptInt3 = jSONObjectOptJSONObject2.optInt("refreshCache", 0);
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            try {
                if (linkedHashMapM114909b.containsKey(strOptString2)) {
                    View view = linkedHashMapM114909b.get(strOptString2);
                    if (view instanceof MBridgeBTWebView) {
                        MBridgeBTWebView mBridgeBTWebView = (MBridgeBTWebView) view;
                        mBridgeBTWebView.setHtml(strOptString5);
                        mBridgeBTWebView.setFilePath(strOptString4);
                        mBridgeBTWebView.setFileURL(strOptString3);
                        mBridgeBTWebView.setRect(rect);
                        mBridgeBTWebView.setLayout(i3, iOptInt);
                        mBridgeBTWebView.setCampaigns(arrayList);
                        mBridgeBTWebView.setRewardUnitSetting(c17519cM115806a);
                        mBridgeBTWebView.webviewLoad(iOptInt3);
                        Object obj5 = obj;
                        try {
                            m114902a(obj5, strOptString2);
                            String str3 = str2;
                            C16489af.m112964a(str3, "webviewLoad instanceId = " + strOptString2);
                            i3 = obj5;
                            rect = str3;
                        } catch (Throwable th3) {
                            th = th3;
                            obj3 = obj5;
                            str = str2;
                            obj2 = obj3;
                            m114880c(obj2, th.getMessage());
                            C16489af.m112964a(str, "webviewLoad failed: " + th.getMessage());
                        }
                    } else {
                        Object obj6 = obj;
                        String str4 = str2;
                        m114880c(obj6, "view not exist");
                        C16489af.m112964a(str4, "webviewLoad failed: view not exist instanceId = " + strOptString2);
                        i3 = obj6;
                        rect = str4;
                    }
                } else {
                    Object obj7 = obj;
                    String str5 = str2;
                    m114880c(obj7, "instanceId not exist");
                    C16489af.m112964a(str5, "webviewLoad failed: instanceId not exist instanceId = " + strOptString2);
                    i3 = obj7;
                    rect = str5;
                }
            } catch (Throwable th4) {
                th = th4;
                obj2 = i3;
                str = rect;
                m114880c(obj2, th.getMessage());
                C16489af.m112964a(str, "webviewLoad failed: " + th.getMessage());
            }
        } catch (Throwable th5) {
            th = th5;
            str = "OperateViews";
            obj2 = obj4;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m114936u(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "webviewReload failed instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTWebView)) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "webviewReload failed view not exist instanceId = " + strOptString2);
                return;
            }
            if (((MBridgeBTWebView) view).webviewReload()) {
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "webviewReload instanceId = " + strOptString2);
                return;
            }
            m114880c(obj, "reload failed");
            C16489af.m112964a("OperateViews", "webviewReload failed reload failed instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "webviewReload failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m114937v(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "webviewGoBack failed instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTWebView)) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "webviewGoBack failed view not exist instanceId = " + strOptString2);
                return;
            }
            if (((MBridgeBTWebView) view).webviewGoBack()) {
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "webviewGoBack instanceId = " + strOptString2);
                return;
            }
            m114880c(obj, "webviewGoBack failed");
            C16489af.m112964a("OperateViews", "webviewGoBack failed instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "webviewGoBack failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m114938w(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exist");
                C16489af.m112964a("OperateViews", "webviewGoForward failed instanceId not exist instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTWebView)) {
                m114880c(obj, "view not exist");
                C16489af.m112964a("OperateViews", "webviewGoForward failed view not exist instanceId = " + strOptString2);
                return;
            }
            if (((MBridgeBTWebView) view).webviewGoForward()) {
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "webviewGoForward instanceId = " + strOptString2);
                return;
            }
            m114880c(obj, "webviewGoForward failed");
            C16489af.m112964a("OperateViews", "webviewGoForward failed instanceId = " + strOptString2);
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "webviewGoForward failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m114939x(Object obj, JSONObject jSONObject) {
        MBridgeBTContainer mBridgeBTContainer;
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exit");
                C16489af.m112964a("OperateViews", "playerPlay failed instanceId not exit instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (!(view instanceof MBridgeBTVideoView)) {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerPlay failed instanceId is not player instanceId = " + strOptString2);
                return;
            }
            MBridgeBTVideoView mBridgeBTVideoView = (MBridgeBTVideoView) view;
            LinkedHashMap<String, View> linkedHashMapM114909b2 = m114909b(strOptString, strM114881h);
            if (linkedHashMapM114909b2.size() <= 0) {
                mBridgeBTContainer = null;
                break;
            }
            Iterator<View> it = linkedHashMapM114909b2.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    mBridgeBTContainer = null;
                    break;
                }
                View next = it.next();
                if (next instanceof MBridgeBTContainer) {
                    mBridgeBTContainer = (MBridgeBTContainer) next;
                    break;
                }
            }
            if (mBridgeBTContainer != null) {
                mBridgeBTVideoView.setAdEvents(mBridgeBTContainer.getAdEvents());
                mBridgeBTVideoView.setAdSession(mBridgeBTContainer.getAdSession());
                mBridgeBTVideoView.setVideoEvents(mBridgeBTContainer.getVideoEvents());
            }
            mBridgeBTVideoView.play();
            m114902a(obj, strOptString2);
            C16489af.m112964a("OperateViews", "playerPlay success");
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerPlay failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m114940y(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exit");
                C16489af.m112964a("OperateViews", "playerPause failed instanceId not exit instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view instanceof MBridgeBTVideoView) {
                ((MBridgeBTVideoView) view).pause();
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "playerPause success");
            } else {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerPause failed instanceId is not player instanceId = " + strOptString2);
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerPause failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m114941z(Object obj, JSONObject jSONObject) {
        WindVaneWebView windVaneWebView;
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            String strOptString2 = jSONObject.optString("id");
            String strM114881h = m114881h(strOptString2);
            if (TextUtils.isEmpty(strM114881h) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                strM114881h = windVaneWebView.getRid();
            }
            if (jSONObject.optJSONObject("data") == null) {
                m114880c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> linkedHashMapM114909b = m114909b(strOptString, strM114881h);
            if (!linkedHashMapM114909b.containsKey(strOptString2)) {
                m114880c(obj, "instanceId not exit");
                C16489af.m112964a("OperateViews", "playerResume failed instanceId not exit instanceId = " + strOptString2);
                return;
            }
            View view = linkedHashMapM114909b.get(strOptString2);
            if (view instanceof MBridgeBTVideoView) {
                ((MBridgeBTVideoView) view).resume();
                m114902a(obj, strOptString2);
                C16489af.m112964a("OperateViews", "playerResume success");
            } else {
                m114880c(obj, "instanceId is not player");
                C16489af.m112964a("OperateViews", "playerResume failed instanceId is not player instanceId = " + strOptString2);
            }
        } catch (Throwable th) {
            m114880c(obj, th.getMessage());
            C16489af.m112964a("OperateViews", "playerResume failed: " + th.getMessage());
        }
    }
}
