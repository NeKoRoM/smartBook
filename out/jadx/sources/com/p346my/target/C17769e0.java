package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.my.target.e0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17769e0 extends C17820h0 {

    /* JADX INFO: renamed from: d */
    public a f128016d;

    /* JADX INFO: renamed from: e */
    public boolean f128017e;

    /* JADX INFO: renamed from: f */
    public boolean f128018f;

    /* JADX INFO: renamed from: g */
    public d f128019g;

    /* JADX INFO: renamed from: com.my.target.e0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116703a(WebView webView);

        /* JADX INFO: renamed from: a */
        void mo116704a(String str);

        /* JADX INFO: renamed from: b */
        void mo116705b();

        /* JADX INFO: renamed from: b */
        void mo116706b(String str);
    }

    /* JADX INFO: renamed from: com.my.target.e0$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            AbstractC17864ja.m117087a("BannerWebView$MyWebChromeClient: JS console message " + consoleMessage.message() + " at line " + consoleMessage.lineNumber());
            return false;
        }
    }

    /* JADX INFO: renamed from: com.my.target.e0$c */
    /* JADX INFO: loaded from: classes10.dex */
    public final class c extends AbstractC17792f6 {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C17769e0 c17769e0 = C17769e0.this;
            if (c17769e0.f128017e) {
                return;
            }
            c17769e0.f128017e = true;
            AbstractC17864ja.m117087a("BannerWebView$MyWebViewClient: Page loaded");
            super.onPageFinished(webView, str);
            a aVar = C17769e0.this.f128016d;
            if (aVar != null) {
                aVar.mo116703a(webView);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            AbstractC17864ja.m117087a("BannerWebView$MyWebViewClient: Load page started");
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            AbstractC17864ja.m117087a("BannerWebView$MyWebViewClient: Load failed. Error - " + i3 + ", description - " + str + ", url - " + str2);
            super.onReceivedError(webView, i3, str, str2);
            a aVar = C17769e0.this.f128016d;
            if (aVar == null) {
                return;
            }
            if (str == null) {
                str = "unknown JS error";
            }
            aVar.mo116704a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            CharSequence description = webResourceError.getDescription();
            String string = description != null ? description.toString() : null;
            AbstractC17864ja.m117087a("BannerWebView$MyWebViewClient: Load failed. Error - " + webResourceError.getErrorCode() + ", description - " + string + ", url - " + webResourceRequest.getUrl().toString());
            a aVar = C17769e0.this.f128016d;
            if (aVar == null) {
                return;
            }
            if (string == null) {
                string = "Unknown JS error";
            }
            aVar.mo116704a(string);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            AbstractC17864ja.m117088b("WebView crashed");
            a aVar = C17769e0.this.f128016d;
            if (aVar == null) {
                return true;
            }
            aVar.mo116705b();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f3, float f4) {
            super.onScaleChanged(webView, f3, f4);
            AbstractC17864ja.m117087a("BannerWebView$MyWebViewClient: Scale new - " + f4 + ", old - " + f3);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            if (!C17769e0.this.f128018f || (url = webResourceRequest.getUrl()) == null) {
                return true;
            }
            C17769e0.this.m116700c(url.toString());
            C17769e0.this.m116702h();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C17769e0 c17769e0 = C17769e0.this;
            if (c17769e0.f128018f && str != null) {
                c17769e0.m116700c(str);
                C17769e0.this.m116702h();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.my.target.e0$d */
    /* JADX INFO: loaded from: classes14.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo116707a();
    }

    /* JADX INFO: renamed from: com.my.target.e0$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class e extends GestureDetector {

        /* JADX INFO: renamed from: a */
        public final View f128021a;

        /* JADX INFO: renamed from: b */
        public a f128022b;

        /* JADX INFO: renamed from: com.my.target.e0$e$a */
        /* JADX INFO: loaded from: classes14.dex */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo116711a();
        }

        public e(Context context, View view) {
            this(context, view, new GestureDetector.SimpleOnGestureListener());
        }

        public e(Context context, View view, GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(context, simpleOnGestureListener);
            this.f128021a = view;
            setIsLongpressEnabled(false);
        }

        /* JADX INFO: renamed from: a */
        public void m116708a(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (this.f128022b == null) {
                        AbstractC17864ja.m117087a("BannerWebView$ViewGestureDetector: View's onUserClick() is not registered");
                        return;
                    } else {
                        AbstractC17864ja.m117087a("BannerWebView$ViewGestureDetector: Gestures - user clicked");
                        this.f128022b.mo116711a();
                        return;
                    }
                }
                if (action != 2 || !m116710a(motionEvent, this.f128021a)) {
                    return;
                }
            }
            onTouchEvent(motionEvent);
        }

        /* JADX INFO: renamed from: a */
        public void m116709a(a aVar) {
            this.f128022b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m116710a(MotionEvent motionEvent, View view) {
            if (motionEvent == null || view == null) {
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            return x2 >= 0.0f && x2 <= ((float) view.getWidth()) && y2 >= 0.0f && y2 <= ((float) view.getHeight());
        }
    }

    public C17769e0(Context context) {
        super(context);
        b bVar = new b();
        c cVar = new c();
        final e eVar = new e(getContext(), this);
        eVar.m116709a(new e.a() { // from class: com.my.target.ub
            @Override // com.p346my.target.C17769e0.e.a
            /* JADX INFO: renamed from: a */
            public final void mo116711a() {
                this.f129294a.m116701g();
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.vb
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C17769e0.m116698a(eVar, view, motionEvent);
            }
        });
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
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
    public static /* synthetic */ boolean m116698a(e eVar, View view, MotionEvent motionEvent) {
        eVar.m116708a(motionEvent);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m116699b(String str) {
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        webView.evaluateJavascript(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m116700c(String str) {
        a aVar = this.f128016d;
        if (aVar != null) {
            aVar.mo116706b(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m116701g() {
        this.f128018f = true;
    }

    /* JADX INFO: renamed from: h */
    public void m116702h() {
        this.f128018f = false;
    }

    @Override // com.p346my.target.C17820h0, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        d dVar = this.f128019g;
        if (dVar != null) {
            dVar.mo116707a();
        }
    }

    public void setBannerWebViewListener(@Nullable a aVar) {
        this.f128016d = aVar;
    }

    public void setData(@NonNull String str) {
        this.f128017e = false;
        this.f128018f = false;
        m116898a("https://ad.mail.ru/", str, "text/html", C16907C.UTF8_NAME, null);
    }

    public void setForceMediaPlayback(boolean z2) {
        WebView webView = getWebView();
        if (webView == null) {
            return;
        }
        webView.getSettings().setMediaPlaybackRequiresUserGesture(!z2);
    }

    public void setOnLayoutListener(@Nullable d dVar) {
        this.f128019g = dVar;
    }
}
