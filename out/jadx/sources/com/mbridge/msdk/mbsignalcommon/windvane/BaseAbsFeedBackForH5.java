package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BaseAbsFeedBackForH5 extends AbstractC16634h {

    /* JADX INFO: renamed from: e */
    private static int f124122e = 0;

    /* JADX INFO: renamed from: f */
    private static int f124123f = 1;

    /* JADX INFO: renamed from: a */
    private String f124124a = "AbsFeedBackForH5";

    public void callbackExcep(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f124123f);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112964a(this.f124124a, e3.getMessage());
        }
    }

    public void callbackSuccess(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f124122e);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, "");
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            callbackExcep(obj, e3.getMessage());
            C16489af.m112964a(this.f124124a, e3.getMessage());
        }
    }

    public void callbackSuccessWithData(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", f124122e);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            jSONObject2.put("data", jSONObject);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e3) {
            callbackExcep(obj, e3.getMessage());
            C16489af.m112964a(this.f124124a, e3.getMessage());
        }
    }

    public void feedbackLayoutOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("width", -1);
                int iOptInt2 = jSONObject.optInt("height", -1);
                int iOptInt3 = jSONObject.optInt(TtmlNode.LEFT, -1);
                int iOptInt4 = jSONObject.optInt("top", -1);
                double dOptDouble = jSONObject.optDouble("opacity", 1.0d);
                int iOptInt5 = jSONObject.optInt("radius", 20);
                String strOptString = jSONObject.optString("fontColor", "");
                String strOptString2 = jSONObject.optString("bgColor", "");
                C16320b.m112084a().m112090a(jSONObject.optString(C14170v8.h.f104159W, ""), iOptInt, iOptInt2, iOptInt5, iOptInt3, iOptInt4, (float) dOptDouble, strOptString, strOptString2, (float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, -1.0d), jSONObject.optJSONArray("padding"));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                C16627a c16627a = (C16627a) obj;
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                C16320b.m112084a().m112092a(jSONObject.optString(C14170v8.h.f104159W, ""), iOptInt == 1 ? 8 : 0, c16627a.f124143b);
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    public void feedbackPopupOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("view_visible", 1);
                String strOptString = jSONObject.optString(C14170v8.h.f104159W, "");
                final WindVaneWebView windVaneWebView = ((C16627a) obj).f124143b;
                C16320b.m112084a().m112093a(strOptString, iOptInt, new InterfaceC16318a() { // from class: com.mbridge.msdk.mbsignalcommon.windvane.BaseAbsFeedBackForH5.1
                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void close() {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject2.put("status", 2);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(BaseAbsFeedBackForH5.this.f124124a, th.getMessage(), th);
                            string = "";
                        }
                        C16633g.m113557a().m113559a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void showed() {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject2.put("status", 1);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(BaseAbsFeedBackForH5.this.f124124a, th.getMessage(), th);
                            string = "";
                        }
                        C16633g.m113557a().m113559a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void summit(String str2) {
                        String string;
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject2.put("status", 2);
                            }
                            string = jSONObject2.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(BaseAbsFeedBackForH5.this.f124124a, th.getMessage(), th);
                            string = "";
                        }
                        C16633g.m113557a().m113559a((WebView) windVaneWebView, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                    }
                });
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }
}
