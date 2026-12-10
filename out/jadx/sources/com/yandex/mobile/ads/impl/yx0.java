package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class yx0 extends wc0 {

    /* JADX INFO: renamed from: c */
    @Nullable
    private String f161704c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx0(@NotNull xc0 webViewClientListener) {
        super(webViewClientListener);
        Intrinsics.m151744j(webViewClientListener, "webViewClientListener");
    }

    /* JADX INFO: renamed from: a */
    public final void m143445a(@Nullable String str) {
        this.f161704c = str;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull WebResourceRequest request) {
        Uri url;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(request, "request");
        String str = this.f161704c;
        if (str == null || str.length() <= 0 || (url = request.getUrl()) == null || !Intrinsics.m151739e("mraid.js", url.getLastPathSegment())) {
            return super.shouldInterceptRequest(view, request);
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        return new WebResourceResponse("text/javascript", C16907C.UTF8_NAME, new ByteArrayInputStream(bytes));
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@NotNull WebView view, @NotNull String url) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(url, "url");
        return super.shouldInterceptRequest(view, url);
    }
}
