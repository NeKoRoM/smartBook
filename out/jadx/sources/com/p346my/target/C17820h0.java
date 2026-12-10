package com.p346my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.h0 */
/* JADX INFO: loaded from: classes13.dex */
public class C17820h0 extends FrameLayout implements InterfaceC17797fb {

    /* JADX INFO: renamed from: c */
    public static String f128186c = "vkAdsWebInterface";

    /* JADX INFO: renamed from: a */
    public WebView f128187a;

    /* JADX INFO: renamed from: b */
    public List f128188b;

    public C17820h0(Context context) {
        super(context);
        try {
            WebView webView = new WebView(m116893a(context));
            this.f128187a = webView;
            webView.clearCache(true);
            this.f128187a.addJavascriptInterface(this, f128186c);
            addView(this.f128187a);
            this.f128188b = new ArrayList();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("BaseWebView: Webview cannot be initialized, ad will not work properly - " + th.getMessage());
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m116893a(Context context) {
        return Build.VERSION.SDK_INT < 23 ? context.createConfigurationContext(new Configuration()) : context;
    }

    /* JADX INFO: renamed from: a */
    public static void m116894a(Throwable th) {
        AbstractC17864ja.m117088b("BaseWebView: WebView fail - " + th.getMessage());
    }

    /* JADX INFO: renamed from: a */
    public void m116895a(int i3) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        if (i3 > 0) {
            AbstractC17733c0.m116547a(new Runnable() { // from class: com.my.target.dc
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128007b.m116901c();
                }
            }, i3);
            return;
        }
        try {
            webView.destroy();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116896a(InterfaceC18123y7 interfaceC18123y7) {
        this.f128188b.add(interfaceC18123y7);
    }

    /* JADX INFO: renamed from: a */
    public void m116897a(String str) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.loadUrl(str);
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116898a(String str, String str2, String str3, String str4, String str5) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m116899a() {
        try {
            WebView webView = this.f128187a;
            return webView != null && webView.canGoBack();
        } catch (Throwable th) {
            m116894a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116900b() {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.goBack();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m116901c() {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.destroy();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m116902d() {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.onPause();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m116903e() {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.onResume();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m116904f() {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.stopLoading();
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    @Nullable
    public WebSettings getSettings() {
        try {
            WebView webView = this.f128187a;
            if (webView == null) {
                return null;
            }
            return webView.getSettings();
        } catch (Throwable th) {
            m116894a(th);
            return null;
        }
    }

    @Nullable
    public String getUrl() {
        try {
            WebView webView = this.f128187a;
            if (webView == null) {
                return null;
            }
            return webView.getUrl();
        } catch (Throwable th) {
            m116894a(th);
            return null;
        }
    }

    @Nullable
    public WebView getWebView() {
        return this.f128187a;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.layout(0, 0, i5 - i3, i6 - i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        WebView webView = this.f128187a;
        if (webView == null) {
            setMeasuredDimension(0, 0);
        } else {
            webView.measure(i3, i4);
            setMeasuredDimension(this.f128187a.getMeasuredWidth(), this.f128187a.getMeasuredHeight());
        }
    }

    @Override // com.p346my.target.InterfaceC17797fb
    @JavascriptInterface
    public void sendMessage(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        AbstractC17864ja.m117087a("BaseWebView: sendMessage " + str + " " + str2 + " " + str3);
        C18107x7 c18107x7M118408a = new C18139z7().m118408a(str, str2, str3);
        if (c18107x7M118408a == null) {
            return;
        }
        Iterator it = this.f128188b.iterator();
        while (it.hasNext()) {
            ((InterfaceC18123y7) it.next()).mo117152a(c18107x7M118408a);
        }
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z2) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.setHorizontalScrollBarEnabled(z2);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(@Nullable View.OnTouchListener onTouchListener) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.setOnTouchListener(onTouchListener);
    }

    @Override // android.view.View
    public void setScrollContainer(boolean z2) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.setScrollContainer(z2);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z2) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.setVerticalScrollBarEnabled(z2);
    }

    public void setWebChromeClient(@Nullable WebChromeClient webChromeClient) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.setWebChromeClient(webChromeClient);
        } catch (Throwable th) {
            m116894a(th);
        }
    }

    public void setWebViewBackgroundColor(int i3) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        webView.setBackgroundColor(i3);
    }

    public void setWebViewClient(@NonNull WebViewClient webViewClient) {
        WebView webView = this.f128187a;
        if (webView == null) {
            return;
        }
        try {
            webView.setWebViewClient(webViewClient);
        } catch (Throwable th) {
            m116894a(th);
        }
    }
}
