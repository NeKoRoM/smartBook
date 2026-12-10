package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.n9 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17931n9 extends C17820h0 {

    /* JADX INFO: renamed from: d */
    public a f128642d;

    /* JADX INFO: renamed from: e */
    public boolean f128643e;

    /* JADX INFO: renamed from: f */
    public boolean f128644f;

    /* JADX INFO: renamed from: g */
    public long f128645g;

    /* JADX INFO: renamed from: com.my.target.n9$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116859a(int i3, String str, String str2);

        /* JADX INFO: renamed from: a */
        void mo116861a(String str);
    }

    /* JADX INFO: renamed from: com.my.target.n9$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strMessage = consoleMessage.message();
            AbstractC17864ja.m117087a("JS Console Message at line " + consoleMessage.lineNumber() + ": " + strMessage);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.my.target.n9$c */
    /* JADX INFO: loaded from: classes6.dex */
    public final class c extends AbstractC17792f6 {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C17931n9 c17931n9 = C17931n9.this;
            if (c17931n9.f128643e) {
                return;
            }
            c17931n9.f128643e = true;
            AbstractC17864ja.m117087a("ShoppableWebView$MyWebViewClient: page loaded");
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            AbstractC17864ja.m117087a("ShoppableWebView$MyWebViewClient: page started");
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            AbstractC17864ja.m117087a("ShoppableWebView$MyWebViewClient: load failed, error - " + i3 + ", description - " + str + ", url - " + str2);
            super.onReceivedError(webView, i3, str, str2);
            a aVar = C17931n9.this.f128642d;
            if (aVar != null) {
                aVar.mo116859a(i3, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            CharSequence description = webResourceError.getDescription();
            String string = description != null ? description.toString() : null;
            int errorCode = webResourceError.getErrorCode();
            String string2 = webResourceRequest.getUrl().toString();
            AbstractC17864ja.m117087a("ShoppableWebView$MyWebViewClient: load failed, error - " + errorCode + ", description - " + string + ", url - " + string2);
            a aVar = C17931n9.this.f128642d;
            if (aVar != null) {
                aVar.mo116859a(errorCode, string, string2);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f3, float f4) {
            super.onScaleChanged(webView, f3, f4);
            AbstractC17864ja.m117087a("ShoppableWebView$MyWebViewClient: new scale - " + f4 + ", old scale - " + f3);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            if (!C17931n9.this.f128644f || (url = webResourceRequest.getUrl()) == null) {
                return true;
            }
            C17931n9.this.m117424b(url.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C17931n9 c17931n9 = C17931n9.this;
            if (c17931n9.f128644f && str != null) {
                c17931n9.m117424b(str);
            }
            return true;
        }
    }

    public C17931n9(Context context) {
        super(context);
        this.f128645g = 0L;
        b bVar = new b();
        c cVar = new c();
        new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener()).setIsLongpressEnabled(false);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.ed
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f128078b.m117423a(view, motionEvent);
            }
        });
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setWebViewBackgroundColor(-16777216);
        WebSettings settings = getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        setWebChromeClient(bVar);
        setWebViewClient(cVar);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean m117423a(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f128645g = Long.MAX_VALUE;
            AbstractC17864ja.m117087a("ShoppableWebView: action down");
        } else {
            if (action == 1) {
                this.f128645g = System.currentTimeMillis();
                AbstractC17864ja.m117087a("ShoppableWebView: action up");
                this.f128644f = true;
                return false;
            }
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
                this.f128645g = System.currentTimeMillis();
                AbstractC17864ja.m117087a("ShoppableWebView: action cancel");
                return false;
            }
            AbstractC17864ja.m117087a("ShoppableWebView: action move");
            this.f128645g = Long.MAX_VALUE;
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (x2 < 0.0f || x2 > view.getWidth() || y2 < 0.0f || y2 > view.getHeight()) {
                return false;
            }
        }
        onTouchEvent(motionEvent);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m117424b(String str) {
        this.f128644f = false;
        a aVar = this.f128642d;
        if (aVar != null) {
            aVar.mo116861a(str);
        }
    }

    public long getAndResetInteractionEnd() {
        long j3 = this.f128645g;
        this.f128645g = 0L;
        return j3;
    }

    @Override // com.p346my.target.C17820h0, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
    }

    public void setListener(@Nullable a aVar) {
        this.f128642d = aVar;
    }
}
