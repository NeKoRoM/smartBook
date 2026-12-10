package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class wc0 extends WebViewClient {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xc0 f160485a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vb2 f160486b;

    public /* synthetic */ wc0(xc0 xc0Var) {
        this(xc0Var, om1.m139495b());
    }

    @JvmOverloads
    public wc0(@NotNull xc0 webViewClientListener, @NotNull vb2 webViewSslErrorHandler) {
        Intrinsics.m151744j(webViewClientListener, "webViewClientListener");
        Intrinsics.m151744j(webViewSslErrorHandler, "webViewSslErrorHandler");
        this.f160485a = webViewClientListener;
        this.f160486b = webViewSslErrorHandler;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(@NotNull WebView view, @NotNull String url) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(url, "url");
        super.onPageFinished(view, url);
        this.f160485a.mo133880a();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(@NotNull WebView view, int i3, @NotNull String description, @NotNull String failingUrl) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(description, "description");
        Intrinsics.m151744j(failingUrl, "failingUrl");
        this.f160485a.mo133881a(i3);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @NotNull WebResourceError error) {
        Intrinsics.m151744j(error, "error");
        this.f160485a.mo133881a(error.getErrorCode());
    }

    @Override // android.webkit.WebViewClient
    @SuppressLint({"WebViewClientOnReceivedSslError"})
    public final void onReceivedSslError(@NotNull WebView view, @NotNull SslErrorHandler handler, @NotNull SslError error) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(error, "error");
        vb2 vb2Var = this.f160486b;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        if (vb2Var.mo141974a(context, error)) {
            handler.proceed();
        } else {
            this.f160485a.mo133881a(-11);
            super.onReceivedSslError(view, handler, error);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(url, "url");
        xc0 xc0Var = this.f160485a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        xc0Var.mo133883a(context, url);
        return true;
    }
}
