package com.mbridge.msdk.video.signal.communication;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.C16380d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.mbsignalcommon.communication.C16618d;
import com.mbridge.msdk.mbsignalcommon.p285b.C16587a;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.video.p315bt.p316a.C17199c;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.InterfaceC17499d;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.p338a.C17396j;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BaseVideoCommunication extends AbsFeedBackForH5 implements IVideoCommunication {

    /* JADX INFO: renamed from: a */
    protected IJSFactory f126734a;

    /* JADX INFO: renamed from: e */
    private FastKV f126735e = null;

    /* JADX INFO: renamed from: a */
    private String m115600a(int i3) {
        switch (i3) {
            case 1:
                return "sdk_info";
            case 2:
                return MBridgeConstans.PROPERTIES_UNIT_ID;
            case 3:
                return "appSetting";
            case 4:
                return "unitSetting";
            case 5:
                return C14170v8.h.f104137G;
            case 6:
                return "sdkSetting";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115601a(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Exception e3) {
            C16489af.m112964a("JS-Video-Brigde", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private String m115602b(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C16489af.m112967b("JS-Video-Brigde", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendSubView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114924i(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "appendSubView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void appendViewTo(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114925j(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "appendViewTo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void bringViewToFront(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114928m(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "bringViewToFront error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void broadcast(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114891J(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "broadcast error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void cai(Object obj, String str) {
        C16489af.m112964a("JS-Video-Brigde", "cai:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                String strOptString = new JSONObject(str).optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                if (TextUtils.isEmpty(strOptString)) {
                    C16618d.m113515a(obj, "packageName is empty");
                }
                int i3 = C16494ak.m113056c(C16315c.m112030m().m111984c(), strOptString) ? 1 : 2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", C16618d.f124102b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i3);
                    jSONObject.put("data", jSONObject2);
                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e3) {
                    C16618d.m113515a(obj, e3.getMessage());
                    C16489af.m112964a("JS-Video-Brigde", e3.getMessage());
                }
            } catch (Throwable th) {
                C16618d.m113515a(obj, "exception: " + th.getLocalizedMessage());
                C16489af.m112968b("JS-Video-Brigde", "cai", th);
            }
        } catch (JSONException e4) {
            C16618d.m113515a(obj, "exception: " + e4.getLocalizedMessage());
            C16489af.m112968b("JS-Video-Brigde", "cai", e4);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void clearAllCache(Object obj, String str) {
        C16316d.m112031a();
        if (this.f126735e == null) {
            try {
                this.f126735e = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.f126735e = null;
            }
        }
        FastKV fastKV = this.f126735e;
        if (fastKV != null) {
            try {
                try {
                    fastKV.clear();
                } catch (Throwable th) {
                    C16489af.m112967b("JS-Video-Brigde", "getAllCache error " + th);
                    return;
                }
            } catch (Exception unused2) {
            }
            if (obj != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            return;
        }
        try {
            C16315c.m112030m().m111984c().getSharedPreferences("MBridgeH5CacheSP", 0).edit().clear().apply();
            if (obj != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 0);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Success");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th2) {
            C16489af.m112967b("JS-Video-Brigde", "getAllCache error " + th2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void click(Object obj, String str) {
        String strOptString;
        int iOptInt;
        C17397k c17397k;
        C16489af.m112969c("JS-Video-Brigde", "click");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                iOptInt = jSONObject.optInt("type");
                strOptString = jSONObject.optString("pt");
            } catch (JSONException e3) {
                strOptString = "";
                e3.printStackTrace();
                iOptInt = 1;
            }
            IJSFactory iJSFactory = this.f126734a;
            if (iJSFactory != null) {
                iJSFactory.getJSCommon().click(iOptInt, strOptString);
                return;
            }
            if (obj != null) {
                C16627a c16627a = (C16627a) obj;
                if (!(c16627a.f124143b.getObject() instanceof C17397k) || (c17397k = (C17397k) c16627a.f124143b.getObject()) == null) {
                    return;
                }
                c17397k.click(iOptInt, strOptString);
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "click error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeAd(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114890I(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "closeAd error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
            int iOptInt2 = jSONObject.optInt("view_visible");
            C16489af.m112969c("JS-Video-Brigde", "closeVideoOperte,close:" + iOptInt + ",viewVisible:" + iOptInt2);
            this.f126734a.getJSVideoModule().closeVideoOperate(iOptInt, iOptInt2);
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "closeOperte error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void closeWeb(Object obj, String str) {
        C16489af.m112967b("JS-Video-Brigde", "type" + str);
        try {
            if (TextUtils.isEmpty(str) || this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("status");
            this.f126734a.getJSContainerModule().hideAlertWebview();
            this.f126734a.getJSVideoModule().hideAlertView(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "closeWeb", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createNativeEC(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114896O(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "createNativeEC error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createPlayerView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114914c(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "createPlayerView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createSubPlayTemplateView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114915d(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "createSubPlayTemplateView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114903a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "createView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void createWebview(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114911b(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "createWebview error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void destroyComponent(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114918e(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "destroyComponent error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getAllCache(Object obj, String str) {
        JSONObject jSONObject;
        C16316d.m112031a();
        JSONObject jSONObject2 = null;
        Map<String, Object> all = null;
        jSONObject2 = null;
        if (this.f126735e == null) {
            try {
                this.f126735e = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.f126735e = null;
            }
        }
        String str2 = "getAllCache Success";
        if (this.f126735e != null) {
            try {
                jSONObject = new JSONObject();
                try {
                    try {
                        all = this.f126735e.getAll();
                    } catch (Exception unused2) {
                    }
                    if (all != null) {
                        for (Map.Entry<String, Object> entry : all.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    jSONObject2 = jSONObject;
                    C16489af.m112967b("JS-Video-Brigde", "getAllCache error " + th);
                    str2 = "getAllCache Error, reason is : " + th.getMessage();
                    jSONObject = jSONObject2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            try {
                SharedPreferences sharedPreferences = C16315c.m112030m().m111984c().getSharedPreferences("MBridgeH5CacheSP", 0);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    for (Map.Entry<String, ?> entry2 : sharedPreferences.getAll().entrySet()) {
                        jSONObject3.put(entry2.getKey(), entry2.getValue());
                    }
                    jSONObject = jSONObject3;
                } catch (Throwable th3) {
                    th = th3;
                    jSONObject2 = jSONObject3;
                    C16489af.m112967b("JS-Video-Brigde", "getAllCache error " + th);
                    str2 = "getAllCache Error, reason is : " + th.getMessage();
                    jSONObject = jSONObject2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("code", 0);
            jSONObject4.put(PglCryptUtils.KEY_MESSAGE, str2);
            if (jSONObject != null) {
                jSONObject4.put("data", jSONObject);
            } else {
                jSONObject4.put("data", JsonUtils.EMPTY_JSON);
            }
            if (obj != null) {
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject4.toString().getBytes(), 2));
            }
        } catch (Throwable th5) {
            C16489af.m112967b("JS-Video-Brigde", "getAllCache error " + th5);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getAppSetting(Object obj, String str) {
        JSONObject jSONObject;
        try {
            String strOptString = new JSONObject(str).optString("appid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get App Setting error, because must give a appId.");
            } else {
                String strM111500g = C16181h.m111482a().m111500g(strOptString);
                if (TextUtils.isEmpty(strM111500g)) {
                    C16181h.m111482a();
                    jSONObject = new JSONObject(C16182i.m111503a().m111481aM());
                } else {
                    jSONObject = new JSONObject(strM111500g);
                    jSONObject.put("isDefault", 0);
                }
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Success");
                    jSONObject2.put("data", jSONObject);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get App Setting error, plz try again later.");
                }
            }
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getAppSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getComponentOptions(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114919f(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getComponentOptions error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCurrentProgress(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.f126734a;
            if (iJSFactory != null) {
                String currentProgress = iJSFactory.getJSVideoModule().getCurrentProgress();
                C16489af.m112969c("JS-Video-Brigde", "getCurrentProgress:" + currentProgress);
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                C16633g.m113557a().m113560a(obj, currentProgress);
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "getCurrentProgress error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getCutout(Object obj, String str) {
        try {
            String strMo115541i = this.f126734a.getJSCommon().mo115541i();
            C16489af.m112967b("JS-Video-Brigde", strMo115541i);
            if (obj == null || TextUtils.isEmpty(strMo115541i)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "No notch data, plz try again later.");
                C16633g.m113557a().m113562b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } else {
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(strMo115541i.getBytes(), 2));
            }
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getCutout error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getEncryptPrice(Object obj, String str) {
        String str2;
        try {
            String str3 = "not replaced";
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int i3 = 1;
            if (TextUtils.isEmpty(str)) {
                str2 = "params is null";
            } else {
                JSONObject jSONObject3 = new JSONObject(str);
                String strOptString = jSONObject3.optString("unitid", "");
                String strOptString2 = jSONObject3.optString("requestId", "");
                if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                    str2 = "params parsing exception";
                } else {
                    C16380d c16380dM112481b = C16395b.m112481b(strOptString, strOptString2);
                    if (c16380dM112481b != null && c16380dM112481b.m112281c() == 1) {
                        str3 = "success";
                        jSONObject2.put("encrypt_p", c16380dM112481b.m112278b());
                        jSONObject2.put(AbstractC16378b.KEY_IRLFA, 1);
                        i3 = 0;
                    }
                    str2 = str3;
                }
            }
            jSONObject.put("code", i3);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str2);
            jSONObject.put("data", jSONObject2);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getEncryptPrice error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getFileInfo(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114895N(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "getFileInfo error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardSetting(Object obj, String str) {
        try {
            JSONObject jSONObjectM115779k = C17518b.m115780a().m115791b().m115779k();
            JSONObject jSONObject = new JSONObject();
            if (obj == null || jSONObjectM115779k == null) {
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Get Reward Setting error, plz try again later.");
            } else {
                jSONObject.put("code", 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                jSONObject.put("data", jSONObjectM115779k);
            }
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getRewardSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getRewardUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("appid", "");
            String strOptString2 = jSONObject.optString("unitid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get reward unit Setting error, because must give appId and unitId.");
            } else {
                JSONObject jSONObjectM115815E = C17518b.m115780a().m115785a(strOptString, strOptString2).m115815E();
                if (obj == null || jSONObjectM115815E == null) {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Get Reward Unit Setting error, plz try again later.");
                } else {
                    jSONObject2.put("code", 0);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "Success");
                    jSONObject2.put("data", jSONObjectM115815E);
                }
            }
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getRewardUnitSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getSDKInfo(Object obj, String str) {
        C16489af.m112969c("JS-Video-Brigde", "getSDKInfo");
        try {
            if (TextUtils.isEmpty(str)) {
                C16633g.m113557a().m113562b(obj, "params is null");
                return;
            }
            JSONArray jSONArray = new JSONObject(str).getJSONArray("type");
            JSONObject jSONObject = new JSONObject();
            int i3 = 0;
            if (this.f126734a != null) {
                while (i3 < jSONArray.length()) {
                    int i4 = jSONArray.getInt(i3);
                    jSONObject.put(m115600a(i4), this.f126734a.getJSCommon().mo115538g(i4));
                    i3++;
                }
            } else if (obj != null) {
                while (i3 < jSONArray.length()) {
                    int i5 = jSONArray.getInt(i3);
                    C16627a c16627a = (C16627a) obj;
                    if (c16627a.f124143b.getObject() instanceof C17397k) {
                        jSONObject.put(m115600a(i5), ((C17397k) c16627a.f124143b.getObject()).mo115538g(i5));
                    }
                    i3++;
                }
            }
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "getSDKInfo error", th);
            C16633g.m113557a().m113562b(obj, "exception");
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void getUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Get Unit Setting error, RV/IV can not support this method.");
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "getUnitSetting error : " + th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handleNativeObject(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17199c.m114943a().m114945a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "handleNativeObject error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            C16489af.m112969c("JS-Video-Brigde", "handlerH5Exception,params:" + str);
            this.f126734a.getJSCommon().handlerH5Exception(jSONObject.optInt("code", -999), jSONObject.optString(PglCryptUtils.KEY_MESSAGE, "h5 error"));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "handlerH5Exception", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void hideView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114929n(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "hideView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void increaseOfferFrequence(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114894M(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "increaseOfferFrequence error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void init(Object obj, String str) {
        C16489af.m112969c("JS-Video-Brigde", C14170v8.a.f103990e);
        try {
            IJSFactory iJSFactory = this.f126734a;
            int i3 = 1;
            if (iJSFactory != null) {
                String strMo115529c = iJSFactory.getJSCommon().mo115529c();
                if (!TextUtils.isEmpty(strMo115529c)) {
                    strMo115529c = Base64.encodeToString(strMo115529c.getBytes(), 2);
                }
                C16633g.m113557a().m113560a(obj, strMo115529c);
                this.f126734a.getJSCommon().mo115527b(true);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("showTransparent");
                int iOptInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                int iOptInt3 = jSONObject.optInt("closeType");
                int iOptInt4 = jSONObject.optInt("orientationType");
                int iOptInt5 = jSONObject.optInt("webfront");
                int iOptInt6 = jSONObject.optInt("showAlertRole");
                this.f126734a.getJSCommon().mo115524a(iOptInt == 1);
                this.f126734a.getJSCommon().mo115525b(iOptInt2);
                this.f126734a.getJSCommon().mo115530c(iOptInt3);
                this.f126734a.getJSCommon().mo115532d(iOptInt4);
                this.f126734a.getJSCommon().mo115534e(iOptInt5);
                InterfaceC17499d jSCommon = this.f126734a.getJSCommon();
                if (iOptInt6 != 0) {
                    i3 = iOptInt6;
                }
                jSCommon.mo115540h(i3);
                return;
            }
            if (obj != null) {
                C16627a c16627a = (C16627a) obj;
                if (c16627a.f124143b.getObject() instanceof C17397k) {
                    C17397k c17397k = (C17397k) c16627a.f124143b.getObject();
                    String strMo115529c2 = c17397k.mo115529c();
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = new JSONObject(str);
                        int iOptInt7 = jSONObject2.optInt("showTransparent");
                        int iOptInt8 = jSONObject2.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                        int iOptInt9 = jSONObject2.optInt("closeType");
                        int iOptInt10 = jSONObject2.optInt("orientationType");
                        int iOptInt11 = jSONObject2.optInt("webfront");
                        int iOptInt12 = jSONObject2.optInt("showAlertRole");
                        c17397k.mo115524a(iOptInt7 == 1);
                        c17397k.mo115525b(iOptInt8);
                        c17397k.mo115530c(iOptInt9);
                        c17397k.mo115532d(iOptInt10);
                        c17397k.mo115534e(iOptInt11);
                        if (iOptInt12 != 0) {
                            i3 = iOptInt12;
                        }
                        c17397k.mo115540h(i3);
                        C16489af.m112969c("JS-Video-Brigde", "init jsCommon.setIsShowingTransparent = " + iOptInt7);
                    }
                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(strMo115529c2.getBytes(), 2));
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "init error", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC16634h
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        super.initialize(obj, windVaneWebView);
        if (obj instanceof IJSFactory) {
            this.f126734a = (IJSFactory) obj;
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewAbove(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114904a(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "insertViewAbove error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void insertViewBelow(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114912b(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "insertViewBelow error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void isSystemResume(Object obj, String str) {
        try {
            if (this.f126734a != null) {
                C16489af.m112969c("JS-Video-Brigde", "isSystemResume,params:" + str);
                C16633g.m113557a().m113560a(obj, m115602b(this.f126734a.getActivityProxy().mo115558h()));
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "isSystemResume", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        C16489af.m112967b("JS-Video-Brigde", "ivRewardAdsWithoutVideo ： params" + str);
        try {
            if (TextUtils.isEmpty(str) || this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126734a.getJSContainerModule().ivRewardAdsWithoutVideo(str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "ivRewardAdsWithoutVideo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadads(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void loadingResourceStatus(Object obj, String str) {
        m115601a(obj, str);
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().mo113450c(windVaneWebView, iOptInt);
            } catch (Throwable th) {
                C16489af.m112967b("JS-Video-Brigde", "loadingResourceStatus error " + th);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            C16489af.m112969c("JS-Video-Brigde", "notifyCloseBtn,result:" + iOptInt);
            this.f126734a.getJSVideoModule().notifyCloseBtn(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendSubView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114926k(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "appendSubView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyAppendViewTo(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114927l(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "appendViewTo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewAbove(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114934s(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "insertViewAbove error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void onlyInsertViewBelow(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114912b(obj, new JSONObject(str), false);
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "insertViewBelow error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void openURL(Object obj, String str) {
        C16489af.m112967b("JS-Video-Brigde", "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                C16191c.m111609d(this.f124166b, strOptString);
            } else if (iOptInt == 2) {
                C16191c.m111611f(this.f124166b, strOptString);
            }
        } catch (JSONException e3) {
            C16489af.m112967b("JS-Video-Brigde", e3.getMessage());
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playVideoFinishOperate(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("type");
            C16489af.m112969c("JS-Video-Brigde", "playVideoFinishOperate,type: " + iOptInt);
            this.f126734a.getJSCommon().mo115536f(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "playVideoFinishOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerGetMuteState(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114886E(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerGetMuteState error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerMute(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114884C(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerMute error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPause(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114940y(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerPause error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerPlay(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114939x(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerPlay error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerResume(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114941z(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerResume error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetRenderType(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114888G(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerSetRenderType error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerSetSource(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114887F(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerSetSource error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerStop(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114882A(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerStop error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUnmute(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114885D(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerUnmute error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void playerUpdateFrame(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114883B(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "playerUpdateFrame error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void preloadSubPlayTemplateView(Object obj, String str) {
        m115601a(obj, str);
        try {
            if (this.f126734a != null) {
                C17200d.m114947c().m114889H(obj, new JSONObject(str));
            } else {
                WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                if (windVaneWebView instanceof WindVaneWebView) {
                    if (windVaneWebView.getWebViewListener() != null) {
                        ((C16587a) windVaneWebView.getWebViewListener()).mo113447a(obj, str);
                        C16489af.m112964a("JS-Video-Brigde", "preloadSubPlayTemplateView: RVWebViewListener");
                    } else {
                        C16489af.m112964a("JS-Video-Brigde", "preloadSubPlayTemplateView: failed");
                    }
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "preloadSubPlayTemplateView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressBarOperate(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126734a.getJSVideoModule().progressBarOperate(new JSONObject(str).optInt("view_visible"));
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void progressOperate(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS);
            int iOptInt2 = jSONObject.optInt("view_visible");
            C16489af.m112969c("JS-Video-Brigde", "progressOperate,progress:" + iOptInt + ",viewVisible:" + iOptInt2);
            this.f126734a.getJSVideoModule().progressOperate(iOptInt, iOptInt2);
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reactDeveloper(Object obj, String str) {
        C16489af.m112964a("JS-Video-Brigde", "reactDeveloper");
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                C16633g.m113557a().m113562b(obj, m115602b(1));
            } else {
                this.f126734a.getJSBTModule().reactDeveloper(obj, str);
            }
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "reactDeveloper error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                C16627a c16627a = (C16627a) obj;
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                if (c16627a.f124143b.getObject() instanceof C17397k) {
                    ((C17397k) c16627a.f124143b.getObject()).m115590i(iOptInt);
                }
                WindVaneWebView windVaneWebView = c16627a.f124143b;
                if (windVaneWebView == null || windVaneWebView.getWebViewListener() == null) {
                    return;
                }
                windVaneWebView.getWebViewListener().mo113442a(windVaneWebView, iOptInt);
            } catch (Throwable th) {
                C16489af.m112968b("JS-Video-Brigde", "readyStatus", th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void removeCacheItem(Object obj, String str) {
        C16316d.m112031a();
        if (this.f126735e == null) {
            try {
                this.f126735e = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.f126735e = null;
            }
        }
        String str2 = "Delete Success";
        int i3 = 0;
        if (this.f126735e != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str2 = "";
                } else {
                    String string = new JSONObject(str).getString(C14170v8.h.f104159W);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            this.f126735e.remove(string);
                        } catch (Exception unused2) {
                        }
                    }
                    i3 = 1;
                }
            } catch (Throwable th) {
                C16489af.m112967b("JS-Video-Brigde", "removeCacheItem error " + th);
                str2 = "Delete Error, reason is : " + th.getMessage();
            }
        } else {
            try {
                SharedPreferences sharedPreferences = C16315c.m112030m().m111984c().getSharedPreferences("MBridgeH5CacheSP", 0);
                if (TextUtils.isEmpty(str)) {
                    str2 = "";
                } else {
                    String string2 = new JSONObject(str).getString(C14170v8.h.f104159W);
                    if (!TextUtils.isEmpty(string2)) {
                        sharedPreferences.edit().remove(string2).apply();
                    }
                    i3 = 1;
                }
            } catch (Throwable th2) {
                C16489af.m112967b("JS-Video-Brigde", "removeCacheItem error " + th2);
                str2 = "Delete Error, reason is : " + th2.getMessage();
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3 ^ 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str2);
            if (obj == null || i3 == 0) {
                C16633g.m113557a().m113562b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } else {
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable unused3) {
            C16489af.m112967b("JS-Video-Brigde", "removeCacheItem error ");
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void removeFromSuperView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114923h(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "removeFromSuperView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reportData(Object obj, String str) {
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void reportUrls(Object obj, String str) {
        C16489af.m112964a("JS-Video-Brigde", "reportUrls");
        try {
            if (TextUtils.isEmpty(str)) {
                C16633g.m113557a().m113562b(obj, m115602b(1));
            } else {
                IJSFactory iJSFactory = this.f126734a;
                if (iJSFactory == null || iJSFactory.getJSBTModule() == null || !(this.f126734a.getJSBTModule() instanceof C17396j)) {
                    C17200d.m114947c().m114910b(obj, str);
                } else {
                    this.f126734a.getJSBTModule().reportUrls(obj, str);
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "reportUrls error " + th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setCacheItem(Object obj, String str) {
        C16316d.m112031a();
        if (this.f126735e == null) {
            try {
                this.f126735e = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.f126735e = null;
            }
        }
        String str2 = "Save Success";
        int i3 = 0;
        if (this.f126735e != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str2 = "";
                } else {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString(C14170v8.h.f104159W);
                    String string2 = jSONObject.getString("value");
                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                        try {
                            this.f126735e.putString(string, string2);
                        } catch (Exception unused2) {
                        }
                    }
                    i3 = 1;
                }
            } catch (Throwable th) {
                C16489af.m112967b("JS-Video-Brigde", "setCacheItem error " + th);
                str2 = "Save Error, reason is : " + th.getMessage();
            }
        } else {
            try {
                SharedPreferences sharedPreferences = C16315c.m112030m().m111984c().getSharedPreferences("MBridgeH5CacheSP", 0);
                if (TextUtils.isEmpty(str)) {
                    str2 = "";
                } else {
                    JSONObject jSONObject2 = new JSONObject(str);
                    String string3 = jSONObject2.getString(C14170v8.h.f104159W);
                    String string4 = jSONObject2.getString("value");
                    if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                        sharedPreferences.edit().putString(string3, string4).apply();
                    }
                    i3 = 1;
                }
            } catch (Throwable th2) {
                C16489af.m112967b("JS-Video-Brigde", "setCacheItem error " + th2);
                str2 = "Save Error, reason is : " + th2.getMessage();
            }
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", i3 ^ 1);
            jSONObject3.put(PglCryptUtils.KEY_MESSAGE, str2);
            if (obj == null || i3 == 0) {
                C16633g.m113557a().m113562b(obj, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } else {
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            }
        } catch (Throwable unused3) {
            C16489af.m112967b("JS-Video-Brigde", "setCacheItem error ");
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("fitxy");
            C16489af.m112969c("JS-Video-Brigde", "setScaleFitXY,type:" + iOptInt);
            this.f126734a.getJSVideoModule().setScaleFitXY(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setSubPlayTemplateInfo(Object obj, String str) {
        C16489af.m112967b("JS-Video-Brigde", "setSubPlayTemplateInfo : " + str);
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114892K(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setSubPlayTemplateInfo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewAlpha(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114932q(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setViewAlpha error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewBgColor(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114931p(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setViewBgColor error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewRect(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114921g(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setViewRect error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void setViewScale(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114933r(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setViewScale error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showAlertView(Object obj, String str) {
        C16489af.m112969c("JS-Video-Brigde", "showAlertView");
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126734a.getJSVideoModule().showIVRewardAlertView(str);
            C16633g.m113557a().m113561a(obj, "showAlertView", "");
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "showAlertView", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("type");
            C16489af.m112969c("JS-Video-Brigde", "showVideoClickView,type:" + iOptInt);
            this.f126734a.getJSContainerModule().showVideoClickView(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showVideoLocation(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("margin_top", 0);
            int iOptInt2 = jSONObject.optInt("margin_left", 0);
            int iOptInt3 = jSONObject.optInt("view_width", 0);
            int iOptInt4 = jSONObject.optInt("view_height", 0);
            int iOptInt5 = jSONObject.optInt("radius", 0);
            int iOptInt6 = jSONObject.optInt("border_top", 0);
            int iOptInt7 = jSONObject.optInt("border_left", 0);
            int iOptInt8 = jSONObject.optInt("border_width", 0);
            int iOptInt9 = jSONObject.optInt("border_height", 0);
            C16489af.m112969c("JS-Video-Brigde", "showVideoLocation,margin_top:" + iOptInt + ",marginLeft:" + iOptInt2 + ",viewWidth:" + iOptInt3 + ",viewHeight:" + iOptInt4 + ",radius:" + iOptInt5 + ",borderTop: " + iOptInt6 + ",borderLeft: " + iOptInt7 + ",borderWidth: " + iOptInt8 + ",borderHeight: " + iOptInt9);
            this.f126734a.getJSVideoModule().showVideoLocation(iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5, iOptInt6, iOptInt7, iOptInt8, iOptInt9);
            this.f126734a.getJSCommon().mo115535f();
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "showVideoLocation error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void showView(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114930o(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "showView error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void soundOperate(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
            int iOptInt2 = jSONObject.optInt("view_visible");
            String strOptString = jSONObject.optString("pt", "");
            C16489af.m112969c("JS-Video-Brigde", "soundOperate,mute:" + iOptInt + ",viewVisible:" + iOptInt2 + ",pt:" + strOptString);
            if (TextUtils.isEmpty(strOptString)) {
                this.f126734a.getJSVideoModule().soundOperate(iOptInt, iOptInt2);
            } else {
                this.f126734a.getJSVideoModule().soundOperate(iOptInt, iOptInt2, strOptString);
            }
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "soundOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void statistics(Object obj, String str) {
        C16489af.m112969c("JS-Video-Brigde", "statistics,params:" + str);
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.f126734a.getJSCommon().mo115516a(jSONObject.optInt("type"), jSONObject.optString("data"));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "statistics error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            C16489af.m112969c("JS-Video-Brigde", "toggleCloseBtn,result:" + iOptInt);
            int i3 = 2;
            if (iOptInt != 1) {
                i3 = iOptInt == 2 ? 1 : 0;
            }
            this.f126734a.getJSVideoModule().closeVideoOperate(0, i3);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void triggerCloseBtn(Object obj, String str) {
        C16489af.m112969c("JS-Video-Brigde", "triggerCloseBtn");
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str) || !new JSONObject(str).optString("state").equals("click")) {
                return;
            }
            this.f126734a.getJSVideoModule().closeVideoOperate(1, -1);
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "triggerCloseBtn error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void videoOperate(Object obj, String str) {
        try {
            if (this.f126734a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("pause_or_resume");
            C16489af.m112969c("JS-Video-Brigde", "videoOperate,pauseOrResume:" + iOptInt);
            this.f126734a.getJSVideoModule().videoOperate(iOptInt);
            C16633g.m113557a().m113560a(obj, m115602b(0));
        } catch (Throwable th) {
            C16489af.m112968b("JS-Video-Brigde", "videoOperate error", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewFireEvent(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114893L(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "setSubPlayTemplateInfo error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoBack(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114937v(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "webviewGoBack error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewGoForward(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114938w(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "webviewGoForward error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewLoad(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114935t(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "webviewLoad error " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.IVideoCommunication
    public void webviewReload(Object obj, String str) {
        m115601a(obj, str);
        try {
            C17200d.m114947c().m114936u(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112967b("JS-Video-Brigde", "webviewReload error " + th);
        }
    }
}
