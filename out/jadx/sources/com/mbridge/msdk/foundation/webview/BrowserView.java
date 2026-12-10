package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p260g.C16417a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class BrowserView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private CampaignEx f123660a;

    /* JADX INFO: renamed from: b */
    private String f123661b;

    /* JADX INFO: renamed from: c */
    private InterfaceC16533a f123662c;

    /* JADX INFO: renamed from: d */
    private WebView f123663d;

    /* JADX INFO: renamed from: e */
    private ProgressBar f123664e;

    /* JADX INFO: renamed from: f */
    private ToolBar f123665f;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.webview.BrowserView$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC16533a {
        /* JADX INFO: renamed from: a */
        void mo111231a();

        /* JADX INFO: renamed from: a */
        void mo111232a(WebView webView, int i3, String str, String str2);

        /* JADX INFO: renamed from: a */
        void mo111233a(WebView webView, String str);

        /* JADX INFO: renamed from: a */
        void mo111234a(WebView webView, String str, Bitmap bitmap);

        /* JADX INFO: renamed from: b */
        boolean mo111235b(WebView webView, String str);

        /* JADX INFO: renamed from: c */
        void mo111236c(WebView webView, String str);
    }

    public BrowserView(Context context) {
        super(context);
        init();
    }

    public BrowserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public BrowserView(Context context, CampaignEx campaignEx) {
        super(context);
        this.f123660a = campaignEx;
        init();
    }

    /* JADX INFO: renamed from: a */
    private WebView m113186a() {
        WebView webView = new WebView(getContext());
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCacheMaxSize(ServiceProvider.HTTP_CACHE_DISK_SIZE);
            settings.setAllowFileAccess(true);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    settings.setSafeBrowsingEnabled(false);
                } catch (Throwable th) {
                    C16489af.m112967b("BrowserView", th.getMessage());
                }
                settings.setMediaPlaybackRequiresUserGesture(false);
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                try {
                    settings.setMixedContentMode(0);
                } catch (Exception e3) {
                    C16489af.m112967b("BrowserView", e3.getMessage());
                }
                settings.setDatabaseEnabled(true);
                String path = getContext().getDir("database", 0).getPath();
                settings.setDatabasePath(path);
                settings.setGeolocationEnabled(true);
                settings.setGeolocationDatabasePath(path);
                try {
                    Method declaredMethod = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(settings, Boolean.FALSE);
                } catch (Exception e4) {
                    C16489af.m112967b("BrowserView", e4.getMessage());
                }
            } else {
                settings.setMediaPlaybackRequiresUserGesture(false);
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
                settings.setMixedContentMode(0);
                settings.setDatabaseEnabled(true);
                String path2 = getContext().getDir("database", 0).getPath();
                settings.setDatabasePath(path2);
                settings.setGeolocationEnabled(true);
                settings.setGeolocationDatabasePath(path2);
                Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(settings, Boolean.FALSE);
            }
        } catch (Throwable th2) {
            C16489af.m112967b("BrowserView", th2.getMessage());
        }
        webView.setDownloadListener(new C16417a(this.f123660a));
        webView.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.2
            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView2, String str) {
                super.onLoadResource(webView2, str);
                C16489af.m112969c("BrowserView", "onLoadResource 开始! = " + str);
                if (BrowserView.this.f123662c != null) {
                    BrowserView.this.f123662c.mo111233a(webView2, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
                if (BrowserView.this.f123662c != null) {
                    BrowserView.this.f123662c.mo111236c(webView2, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                C16489af.m112969c("BrowserView", "开始! = " + str);
                BrowserView.this.f123661b = str;
                if (BrowserView.this.f123662c != null) {
                    BrowserView.this.f123662c.mo111234a(webView2, str, bitmap);
                }
                BrowserView.this.f123664e.setVisible(true);
                BrowserView.this.f123664e.setProgressState(5);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i3, String str, String str2) {
                if (BrowserView.this.f123662c != null) {
                    BrowserView.this.f123662c.mo111232a(webView2, i3, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (webView2 != null) {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView2.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView2);
                        }
                        webView2.destroy();
                    } catch (Throwable th3) {
                        C16489af.m112967b("BrowserView", th3.getMessage());
                        return true;
                    }
                }
                if (BrowserView.this.f123662c != null) {
                    BrowserView.this.f123662c.mo111231a();
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                C16489af.m112969c("BrowserView", "js大跳! = " + str);
                BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
                BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
                if (BrowserView.this.f123662c != null) {
                    return BrowserView.this.f123662c.mo111235b(webView2, str);
                }
                return false;
            }
        });
        webView.setWebChromeClient(C16485ab.m112926s() <= 10 ? new WebChromeClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.3
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView2, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i3) {
                if (i3 == 100) {
                    BrowserView.this.f123664e.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            BrowserView.this.f123664e.setVisible(false);
                        }
                    }, 200L);
                }
            }
        } : new WebChromeClient() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.4
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i3) {
                if (i3 == 100) {
                    BrowserView.this.f123664e.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            BrowserView.this.f123664e.setVisible(false);
                        }
                    }, 200L);
                }
            }
        });
        return webView;
    }

    public void destroy() {
        WebView webView = this.f123663d;
        if (webView != null) {
            webView.stopLoading();
            this.f123663d.setWebViewClient(null);
            this.f123663d.destroy();
            this.f123663d = null;
            removeAllViews();
        }
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f123664e = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.f123663d == null) {
                this.f123663d = m113186a();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.f123663d.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C16489af.m112968b("BrowserView", "webview is error", th);
        }
        this.f123665f = new ToolBar(getContext());
        this.f123665f.setLayoutParams(new LinearLayout.LayoutParams(-1, C16494ak.m113019a(getContext(), 40.0f)));
        this.f123665f.setBackgroundColor(-1);
        addView(this.f123664e);
        WebView webView = this.f123663d;
        if (webView != null) {
            addView(webView);
        }
        addView(this.f123665f);
        this.f123664e.initResource(true);
        this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(false);
        this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(false);
        this.f123665f.setOnItemClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.webview.BrowserView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (BrowserView.this.f123663d != null) {
                    BrowserView.this.f123663d.stopLoading();
                }
                String str = (String) view.getTag();
                boolean z2 = false;
                if (TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD)) {
                    BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD).setEnabled(true);
                    if (BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoBack()) {
                        BrowserView.this.f123663d.goBack();
                    }
                    View item = BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD);
                    if (BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoBack()) {
                        z2 = true;
                    }
                    item.setEnabled(z2);
                    return;
                }
                if (TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD)) {
                    BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(true);
                    if (BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoForward()) {
                        BrowserView.this.f123663d.goForward();
                    }
                    View item2 = BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
                    if (BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoForward()) {
                        z2 = true;
                    }
                    item2.setEnabled(z2);
                    return;
                }
                if (!TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.REFRESH)) {
                    if (!TextUtils.equals(str, com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.EXITS) || BrowserView.this.f123662c == null) {
                        return;
                    }
                    BrowserView.this.f123662c.mo111231a();
                    return;
                }
                BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.BACKWARD).setEnabled(BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoBack());
                View item3 = BrowserView.this.f123665f.getItem(com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar.FORWARD);
                if (BrowserView.this.f123663d != null && BrowserView.this.f123663d.canGoForward()) {
                    z2 = true;
                }
                item3.setEnabled(z2);
                if (BrowserView.this.f123663d != null) {
                    BrowserView.this.f123663d.loadUrl(BrowserView.this.f123661b);
                }
            }
        });
    }

    public void loadUrl(String str) {
        WebView webView = this.f123663d;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void setListener(InterfaceC16533a interfaceC16533a) {
        this.f123662c = interfaceC16533a;
    }

    public void setWebView(WebView webView) {
        this.f123663d = webView;
    }
}
