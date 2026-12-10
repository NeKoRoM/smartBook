package com.bytedance.sdk.openadsdk.core.widget.YFl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.YoT;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.YFl.tN */
/* JADX INFO: loaded from: classes8.dex */
public class C6833tN {
    private final WeakReference<Context> YFl;

    /* JADX INFO: renamed from: Sg */
    private boolean f67095Sg = true;

    /* JADX INFO: renamed from: tN */
    private final boolean f67096tN = true;
    private final boolean AlY = true;

    /* JADX INFO: renamed from: wN */
    private final boolean f67098wN = false;

    /* JADX INFO: renamed from: vc */
    private final boolean f67097vc = true;
    private boolean DSW = true;

    private C6833tN(Context context) {
        this.YFl = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59760Sg(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            YoT.m57490Sg(th.toString());
        }
    }

    public static C6833tN YFl(Context context) {
        return new C6833tN(context);
    }

    private void YFl(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            YoT.m57490Sg(th.toString());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public C6833tN m59761Sg(boolean z2) {
        this.f67095Sg = z2;
        return this;
    }

    public C6833tN YFl(boolean z2) {
        this.DSW = z2;
        return this;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void YFl(WebView webView) {
        if (webView == null || this.YFl.get() == null) {
            return;
        }
        m59760Sg(webView);
        WebSettings settings = webView.getSettings();
        YFl(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e3) {
            YoT.YFl("SSWebSettings", e3.getMessage());
        }
        try {
            if (this.f67095Sg) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            YoT.YFl("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.DSW) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            YoT.YFl("SSWebSettings", th2.getMessage());
        }
    }
}
