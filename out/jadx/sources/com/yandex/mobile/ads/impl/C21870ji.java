package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ji */
/* JADX INFO: loaded from: classes10.dex */
public class C21870ji implements tc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aa1 f154215a;

    public C21870ji(@NotNull aa1 parentHtmlWebView) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        this.f154215a = parentHtmlWebView;
        parentHtmlWebView.setId(2);
    }

    /* JADX INFO: renamed from: a */
    public void mo137784a(@NotNull zc0 htmlWebViewListener) {
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        this.f154215a.setHtmlWebViewListener(htmlWebViewListener);
    }

    @Override // com.yandex.mobile.ads.impl.tc0
    /* JADX INFO: renamed from: a */
    public void mo137785a(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        this.f154215a.m141083b(htmlResponse);
    }

    @Override // com.yandex.mobile.ads.impl.tc0
    public void invalidate() {
        this.f154215a.mo133887d();
    }
}
