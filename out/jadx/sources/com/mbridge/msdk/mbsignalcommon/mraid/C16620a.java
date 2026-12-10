package com.mbridge.msdk.mbsignalcommon.mraid;

import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C16620a {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a$a */
    /* JADX INFO: loaded from: classes13.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        private static final C16620a f124107a = new C16620a();
    }

    /* JADX INFO: renamed from: a */
    public static C16620a m113518a() {
        return a.f124107a;
    }

    /* JADX INFO: renamed from: c */
    private void m113519c(WebView webView, String str) {
        if (webView != null) {
            try {
                webView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113520a(WebView webView) {
        m113519c(webView, "javascript:window.mraidbridge.fireReadyEvent();");
    }

    /* JADX INFO: renamed from: a */
    public final void m113521a(WebView webView, double d3) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.audioVolumeChange(%s);", Double.valueOf(d3)));
    }

    /* JADX INFO: renamed from: a */
    public final void m113522a(WebView webView, float f3, float f4) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.notifySizeChangeEvent(%.1f, %.1f);", Float.valueOf(f3), Float.valueOf(f4)));
    }

    /* JADX INFO: renamed from: a */
    public final void m113523a(WebView webView, float f3, float f4, float f5, float f6) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6)));
    }

    /* JADX INFO: renamed from: a */
    public final void m113524a(WebView webView, String str) {
        try {
            str = URLEncoder.encode(str, C16907C.UTF8_NAME);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        m113519c(webView, String.format("javascript:window.mraidbridge.nativeCallComplete('%s');", str));
    }

    /* JADX INFO: renamed from: a */
    public final void m113525a(WebView webView, String str, String str2) {
        try {
            str2 = URLEncoder.encode(str2, C16907C.UTF8_NAME);
            str = URLEncoder.encode(str, C16907C.UTF8_NAME);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        m113519c(webView, String.format("javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", str2, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m113526a(WebView webView, Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        String string = jSONObject.toString();
        try {
            string = URLEncoder.encode(string, C16907C.UTF8_NAME);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        m113519c(webView, String.format("javascript:window.mraidbridge.fireChangeEvent(%s);", string));
    }

    /* JADX INFO: renamed from: b */
    public final void m113527b(WebView webView, float f3, float f4) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", Float.valueOf(f3), Float.valueOf(f4)));
    }

    /* JADX INFO: renamed from: b */
    public final void m113528b(WebView webView, float f3, float f4, float f5, float f6) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), Float.valueOf(f6)));
    }

    /* JADX INFO: renamed from: b */
    public final void m113529b(WebView webView, String str) {
        try {
            str = URLEncoder.encode(str, C16907C.UTF8_NAME);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        m113519c(webView, String.format("javascript:window.mraidbridge.setIsViewable(%s);", str));
    }

    /* JADX INFO: renamed from: c */
    public final void m113530c(WebView webView, float f3, float f4) {
        m113519c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", Float.valueOf(f3), Float.valueOf(f4)));
    }
}
