package com.mbridge.msdk.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.communication.C16618d;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class BaseRewardSignalH5 extends AbstractC17498a {

    /* JADX INFO: renamed from: a */
    protected IJSFactory f126733a;

    /* JADX INFO: renamed from: a */
    private String m115599a(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C16489af.m112967b("JS-Reward-Communication", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void cai(Object obj, String str) {
        C16489af.m112964a("JS-Reward-Communication", "cai:" + str);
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
                    C16489af.m112964a("JS-Reward-Communication", e3.getMessage());
                }
            } catch (Throwable th) {
                C16618d.m113515a(obj, "exception: " + th.getLocalizedMessage());
                C16489af.m112968b("JS-Reward-Communication", "cai", th);
            }
        } catch (JSONException e4) {
            C16618d.m113515a(obj, "exception: " + e4.getLocalizedMessage());
            C16489af.m112968b("JS-Reward-Communication", "cai", e4);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        String strEncodeToString;
        try {
            IJSFactory iJSFactory = this.f126733a;
            if (iJSFactory != null) {
                String strMo115564a = iJSFactory.getIJSRewardVideoV1().mo115564a();
                if (TextUtils.isEmpty(strMo115564a)) {
                    strEncodeToString = "";
                    C16489af.m112964a("JS-Reward-Communication", "getEndScreenInfo failed");
                } else {
                    strEncodeToString = Base64.encodeToString(strMo115564a.getBytes(), 2);
                    C16489af.m112964a("JS-Reward-Communication", "getEndScreenInfo success");
                }
                C16633g.m113557a().m113560a(obj, strEncodeToString);
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "getEndScreenInfo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.f126733a == null || TextUtils.isEmpty(str)) {
                return;
            }
            String strOptString = new JSONObject(str).optString(NotificationCompat.CATEGORY_MESSAGE);
            C16489af.m112964a("JS-Reward-Communication", "handlerPlayableException,msg:" + str);
            this.f126733a.getIJSRewardVideoV1().mo115567c(strOptString);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        if (context instanceof IJSFactory) {
            this.f126733a = (IJSFactory) context;
        }
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        if (obj instanceof IJSFactory) {
            this.f126733a = (IJSFactory) obj;
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void install(Object obj, String str) {
        try {
            if (this.f126733a != null) {
                C16489af.m112964a("JS-Reward-Communication", "install:" + str);
                if (this.f126733a.getJSContainerModule().endCardShowing()) {
                    this.f126733a.getJSCommon().click(3, str);
                } else {
                    this.f126733a.getJSCommon().click(1, str);
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "install", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f126733a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            C16489af.m112964a("JS-Reward-Communication", "notifyCloseBtn,state:" + str);
            this.f126733a.getIJSRewardVideoV1().notifyCloseBtn(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C16489af.m112967b("JS-Reward-Communication", "openURL:" + str);
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (contextM111984c == null) {
            try {
                if ((obj instanceof C16627a) && (windVaneWebView = ((C16627a) obj).f124143b) != null) {
                    contextM111984c = windVaneWebView.getContext();
                }
            } catch (Exception e3) {
                C16489af.m112967b("JS-Reward-Communication", e3.getMessage());
            }
        }
        if (contextM111984c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                C16191c.m111609d(contextM111984c, strOptString);
            } else if (iOptInt == 2) {
                C16191c.m111611f(contextM111984c, strOptString);
            }
        } catch (JSONException e4) {
            C16489af.m112967b("JS-Reward-Communication", e4.getMessage());
        } catch (Throwable th) {
            C16489af.m112967b("JS-Reward-Communication", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void setOrientation(Object obj, String str) {
        try {
            if (this.f126733a == null || TextUtils.isEmpty(str)) {
                return;
            }
            String strOptString = new JSONObject(str).optString("state");
            C16489af.m112964a("JS-Reward-Communication", "setOrientation,state:" + str);
            this.f126733a.getIJSRewardVideoV1().mo115566b(strOptString);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f126733a == null || TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            C16489af.m112964a("JS-Reward-Communication", "toggleCloseBtn,state:" + str);
            this.f126733a.getIJSRewardVideoV1().toggleCloseBtn(iOptInt);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.f126733a == null || TextUtils.isEmpty(str)) {
                return;
            }
            C16633g.m113557a().m113560a(obj, m115599a(0));
            this.f126733a.getIJSRewardVideoV1().mo115565a(new JSONObject(str).optString("state"));
            C16489af.m112964a("JS-Reward-Communication", "triggerCloseBtn,state:" + str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Communication", "triggerCloseBtn", th);
            C16633g.m113557a().m113560a(obj, m115599a(-1));
        }
    }
}
