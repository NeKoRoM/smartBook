package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22871z2 extends AbstractC22501ti {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z2$a */
    /* JADX INFO: loaded from: classes4.dex */
    private final class a extends WebChromeClient {

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ KProperty<Object>[] f161755b = {C22170o9.m139387a(a.class, "context", "getContext()Landroid/content/Context;", 0)};

        /* JADX INFO: renamed from: a */
        @NotNull
        private final vh1 f161756a;

        public a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            this.f161756a = wh1.m142438a(context);
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(@NotNull WebView view, int i3) {
            Intrinsics.m151744j(view, "view");
            Object obj = (Context) this.f161756a.getValue(this, f161755b[0]);
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                cVar.mo141267a(view, i3);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z2$b */
    /* JADX INFO: loaded from: classes8.dex */
    private final class b extends WebViewClient {

        /* JADX INFO: renamed from: d */
        static final /* synthetic */ KProperty<Object>[] f161757d = {C22170o9.m139387a(b.class, "context", "getContext()Landroid/content/Context;", 0)};

        /* JADX INFO: renamed from: a */
        @NotNull
        private final vh1 f161758a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final wb2 f161759b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final n12 f161760c;

        public b(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            this.f161758a = wh1.m142438a(context);
            this.f161759b = om1.m139495b();
            this.f161760c = new n12();
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(@NotNull WebView view, @Nullable String str) {
            Intrinsics.m151744j(view, "view");
            super.onPageFinished(view, str);
            Object obj = (Context) this.f161758a.getValue(this, f161757d[0]);
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                cVar.mo141268b(view);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(@NotNull WebView view, @Nullable String str, @Nullable Bitmap bitmap) {
            Intrinsics.m151744j(view, "view");
            super.onPageStarted(view, str, bitmap);
            Object obj = (Context) this.f161758a.getValue(this, f161757d[0]);
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                cVar.mo141266a(view);
            }
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"WebViewClientOnReceivedSslError"})
        public final void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(handler, "handler");
            Intrinsics.m151744j(error, "error");
            wb2 wb2Var = this.f161759b;
            Context context = view.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            if (wb2Var.mo141974a(context, error)) {
                handler.proceed();
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(@NotNull WebView view, @Nullable String str) {
            Intrinsics.m151744j(view, "view");
            if (str != null && str.length() > 0) {
                int i3 = l12.f154853a;
                if (l12.C21965a.m138365b(str) || !URLUtil.isNetworkUrl(str)) {
                    n12 n12Var = this.f161760c;
                    Context context = view.getContext();
                    Intrinsics.m151743i(context, "getContext(...)");
                    return n12Var.m139011a(context, str);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z2$c */
    /* JADX INFO: loaded from: classes8.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo141266a(@NotNull WebView webView);

        /* JADX INFO: renamed from: a */
        void mo141267a(@NotNull WebView webView, int i3);

        /* JADX INFO: renamed from: b */
        void mo141268b(@NotNull WebView webView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22871z2(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        m143484a(context);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: a */
    protected final void m143484a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        setBackgroundColor(-1);
        setInitialScale(1);
        WebSettings settings = getSettings();
        Intrinsics.m151743i(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        setDisplayZoomControls(false);
        setScrollbarFadingEnabled(true);
        setDrawingCacheEnabled(true);
        setWebChromeClient(new a(context));
        setWebViewClient(new b(context));
    }
}
