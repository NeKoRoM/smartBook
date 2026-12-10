package com.mbridge.msdk.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.communication.C16618d;
import com.mbridge.msdk.mbsignalcommon.p285b.C16587a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class BaseRewardSignal extends BaseRewardSignalDiff {

    /* JADX INFO: renamed from: a */
    protected BaseIRewardCommunication f126732a;

    /* JADX INFO: renamed from: a */
    private String m115598a(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C16489af.m112967b("JS-Reward-Brigde", "code to string is error");
            return "";
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void cai(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
            return;
        }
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
                    C16489af.m112964a("JS-Reward-Brigde", e3.getMessage());
                }
            } catch (JSONException e4) {
                C16618d.m113515a(obj, "exception: " + e4.getLocalizedMessage());
                C16489af.m112968b("JS-Reward-Brigde", "cai", e4);
            }
        } catch (Throwable th) {
            C16618d.m113515a(obj, "exception: " + th.getLocalizedMessage());
            C16489af.m112968b("JS-Reward-Brigde", "cai", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        try {
            BaseIRewardCommunication baseIRewardCommunication = this.f126732a;
            if (baseIRewardCommunication != null) {
                baseIRewardCommunication.getEndScreenInfo(obj, str);
                C16489af.m112967b("JS-Reward-Brigde", "getEndScreenInfo factory is true");
            } else {
                C16489af.m112967b("JS-Reward-Brigde", "getEndScreenInfo factory is null");
                if (obj != null) {
                    WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                    if ((windVaneWebView instanceof WindVaneWebView) && windVaneWebView.getWebViewListener() != null) {
                        ((C16587a) windVaneWebView.getWebViewListener()).mo113446a(obj);
                    }
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "getEndScreenInfo", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.f126732a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126732a.handlerPlayableException(obj, str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "handlerPlayableException", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC16634h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        boolean zIsInstance;
        super.initialize(context, windVaneWebView);
        try {
            zIsInstance = IJSFactory.class.isInstance(context);
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
            zIsInstance = false;
        }
        try {
            if (zIsInstance) {
                this.f126732a = (BaseIRewardCommunication) BaseRewardSignalH5.class.newInstance();
                BaseRewardSignalH5.class.getMethod(MobileAdsBridgeBase.initializeMethodName, Context.class, WindVaneWebView.class).invoke(this.f126732a, context, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof BaseIRewardCommunication)) {
                this.f126732a = (BaseIRewardCommunication) windVaneWebView.getObject();
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC16634h
    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        boolean zIsInstance;
        super.initialize(obj, windVaneWebView);
        try {
            zIsInstance = IJSFactory.class.isInstance(obj);
        } catch (ClassNotFoundException e3) {
            e3.printStackTrace();
            zIsInstance = false;
        }
        try {
            if (zIsInstance) {
                this.f126732a = (BaseIRewardCommunication) BaseRewardSignalH5.class.newInstance();
                BaseRewardSignalH5.class.getMethod(MobileAdsBridgeBase.initializeMethodName, Object.class, WindVaneWebView.class).invoke(this.f126732a, obj, windVaneWebView);
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof BaseIRewardCommunication)) {
                this.f126732a = (BaseIRewardCommunication) windVaneWebView.getObject();
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void install(Object obj, String str) {
        try {
            BaseIRewardCommunication baseIRewardCommunication = this.f126732a;
            if (baseIRewardCommunication != null) {
                baseIRewardCommunication.install(obj, str);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (obj != null) {
                C16627a c16627a = (C16627a) obj;
                if (c16627a.f124143b.getObject() instanceof C17397k) {
                    ((C17397k) c16627a.f124143b.getObject()).click(1, str);
                    C16489af.m112967b("JS-Reward-Brigde", "JSCommon install jump success");
                }
            }
            C16489af.m112967b("JS-Reward-Brigde", "JSCommon install failed");
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "install", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.f126732a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126732a.notifyCloseBtn(obj, str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "notifyCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void openURL(Object obj, String str) {
        C16489af.m112967b("JS-Reward-Brigde", "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
            return;
        }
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
            C16489af.m112967b("JS-Reward-Brigde", e3.getMessage());
        } catch (Throwable th) {
            C16489af.m112967b("JS-Reward-Brigde", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void setOrientation(Object obj, String str) {
        try {
            if (this.f126732a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126732a.setOrientation(obj, str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "setOrientation", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.f126732a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126732a.toggleCloseBtn(obj, str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.f126732a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f126732a.triggerCloseBtn(obj, str);
        } catch (Throwable th) {
            C16489af.m112968b("JS-Reward-Brigde", "triggerCloseBtn", th);
            C16633g.m113557a().m113560a(obj, m115598a(-1));
        }
    }
}
