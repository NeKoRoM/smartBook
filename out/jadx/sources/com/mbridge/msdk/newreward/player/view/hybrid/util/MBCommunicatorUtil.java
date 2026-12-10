package com.mbridge.msdk.newreward.player.view.hybrid.util;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.player.view.hybrid.MBWebView;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class MBCommunicatorUtil {
    public static final String TAG = "MBCommunicatorUtil";

    public static void callException(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str2);
            jSONObject.put("data", new JSONObject());
            callSuccess(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void callFailure(WebView webView, String str, String str2) {
        String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.onFailure(%s,'');", str) : String.format("javascript:window.WindVane.onFailure(%s,'%s');", str, MBHybridUtil.convert2Unicode(str2));
        if (webView != null) {
            evaluateJavascript(webView, str3);
        }
    }

    public static void callSuccess(WebView webView, String str, String str2) {
        String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.onSuccess(%s,'');", str) : String.format("javascript:window.WindVane.onSuccess(%s,'%s');", str, MBHybridUtil.convert2Unicode(str2));
        if (webView != null) {
            evaluateJavascript(webView, str3);
        }
    }

    public static void evaluateJavascript(WebView webView, String str) {
        if (webView == null) {
            return;
        }
        try {
            if ((webView instanceof MBWebView) && ((MBWebView) webView).isDestroyed()) {
                return;
            }
            webView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.mbridge.msdk.newreward.player.view.hybrid.util.MBCommunicatorUtil.1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void fireEvent(WebView webView, String str, String str2) {
        String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, MBHybridUtil.convert2Unicode(str2));
        if (webView != null) {
            evaluateJavascript(webView, str3);
        }
    }

    public static void notifyClick(WebView webView, int i3, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i3);
            jSONObject.put("pt", str);
            fireEvent(webView, "onJSClick", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void notifyNotchData(WebView webView, String str) {
        try {
            if (TextUtils.isEmpty(str) || webView == null) {
                return;
            }
            fireEvent(webView, "oncutoutfetched", Base64.encodeToString(str.getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void notifyShowDataInfo(WebView webView, int i3, int i4) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str = C14170v8.h.f104129C;
            if (i3 == 2) {
                if (i4 == 1) {
                    str = C14170v8.h.f104131D;
                }
                jSONObject2.put("orientation", str);
            } else {
                if (i4 != 2) {
                    str = C14170v8.h.f104131D;
                }
                jSONObject2.put("orientation", str);
            }
            jSONObject2.put(CommonUrlParts.SCREEN_WIDTH, C16494ak.m113078j(webView.getContext()));
            jSONObject2.put(CommonUrlParts.SCREEN_HEIGHT, C16494ak.m113075i(webView.getContext()));
            jSONObject.put("data", jSONObject2);
            fireEvent(webView, "showDataInfo", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void notifyVideoProgress(WebView webView, int i3, int i4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, (int) (i3 / i4));
            jSONObject.put("time", String.valueOf(i3));
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(i4));
            fireEvent(webView, "onVideoProgressNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void notifyVideoStatus(WebView webView, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i3);
            fireEvent(webView, "onVideoStatusNotify", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public static void notifyWebViewShowed(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", str);
            fireEvent(webView, "orientation", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112967b(TAG, e3.getMessage());
        }
        try {
            int[] iArr = new int[2];
            webView.getLocationOnScreen(iArr);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("startX", C16494ak.m113043b(webView.getContext(), iArr[0]));
            jSONObject2.put("startY", C16494ak.m113043b(webView.getContext(), iArr[1]));
            jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(webView.getContext()));
            if (TextUtils.isEmpty(str2)) {
                JSONObject jSONObject3 = new JSONObject(str2);
                if (jSONObject3.length() > 0) {
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject3.get(next));
                    }
                }
            }
            fireEvent(webView, "webviewshow", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
        MRAIDCommunicatorUtil.notifyMRAIDEnvironmentChange(webView, str);
    }
}
