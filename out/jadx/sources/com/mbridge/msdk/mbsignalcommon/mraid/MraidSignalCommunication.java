package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.p233b.C16190a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MraidSignalCommunication extends BaseMraidSignalCommunication {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f124105g = 0;

    /* JADX INFO: renamed from: a */
    private InterfaceC16621b f124106a;

    public void close(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16620a.a.f124107a.m113524a(((C16627a) obj).f124143b, CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        }
        try {
            C16489af.m112967b("MraidSignalCommunication", "MRAID close");
            InterfaceC16621b interfaceC16621b = this.f124106a;
            if (interfaceC16621b != null) {
                interfaceC16621b.close();
            }
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID close", th);
        }
    }

    public void expand(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16620a.a.f124107a.m113524a(((C16627a) obj).f124143b, "expand");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            C16489af.m112967b("MraidSignalCommunication", "MRAID expand " + strOptString + " " + strOptString2);
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.f124106a == null) {
                return;
            }
            this.f124106a.expand(strOptString, strOptString2.toLowerCase().equals(C13781a.f101796g));
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID expand", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC16634h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof InterfaceC16621b) {
                this.f124106a = (InterfaceC16621b) context;
                return;
            }
            if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof InterfaceC16621b)) {
                this.f124106a = (InterfaceC16621b) windVaneWebView.getObject();
            }
            if (windVaneWebView.getMraidObject() == null || !(windVaneWebView.getMraidObject() instanceof InterfaceC16621b)) {
                return;
            }
            this.f124106a = (InterfaceC16621b) windVaneWebView.getMraidObject();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    public void open(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        if (obj instanceof C16627a) {
            C16627a c16627a = (C16627a) obj;
            windVaneWebView = c16627a.f124143b;
            C16620a.a.f124107a.m113524a(c16627a.f124143b, "open");
        } else {
            windVaneWebView = null;
        }
        try {
            String strOptString = new JSONObject(str).optString("url");
            C16489af.m112967b("MraidSignalCommunication", "MRAID Open " + strOptString);
            if (this.f124106a == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (windVaneWebView == null || System.currentTimeMillis() - windVaneWebView.lastTouchTime <= C16190a.f121974c || !C16190a.m111600a(this.f124106a.getMraidCampaign(), windVaneWebView.getUrl(), C16190a.f121972a)) {
                this.f124106a.open(strOptString);
            }
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID Open", th);
        }
    }

    public void setOrientationProperties(Object obj, String str) {
        String str2;
        if (obj instanceof C16627a) {
            C16620a.a.f124107a.m113524a(((C16627a) obj).f124143b, "setOrientationProperties");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("allowOrientationChange");
            String strOptString2 = jSONObject.optString("forceOrientation");
            C16489af.m112967b("MraidSignalCommunication", "MRAID setOrientationProperties");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.f124106a == null) {
                return;
            }
            strOptString.toLowerCase().equals(C13781a.f101796g);
            String lowerCase = strOptString2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == 729267099) {
                str2 = C14170v8.h.f104131D;
            } else if (iHashCode != 1430647483) {
                return;
            } else {
                str2 = C14170v8.h.f104129C;
            }
            lowerCase.equals(str2);
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID setOrientationProperties", th);
        }
    }

    public void unload(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16620a.a.f124107a.m113524a(((C16627a) obj).f124143b, "unload");
        }
        try {
            C16489af.m112967b("MraidSignalCommunication", "MRAID unload");
            InterfaceC16621b interfaceC16621b = this.f124106a;
            if (interfaceC16621b != null) {
                interfaceC16621b.unload();
            }
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID unload", th);
        }
    }

    public void useCustomClose(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16620a.a.f124107a.m113524a(((C16627a) obj).f124143b, "useCustomClose");
        }
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            C16489af.m112967b("MraidSignalCommunication", "MRAID useCustomClose " + strOptString);
            if (TextUtils.isEmpty(strOptString) || this.f124106a == null) {
                return;
            }
            this.f124106a.useCustomClose(strOptString.toLowerCase().equals(C13781a.f101796g));
        } catch (Throwable th) {
            C16489af.m112968b("MraidSignalCommunication", "MRAID useCustomClose", th);
        }
    }
}
