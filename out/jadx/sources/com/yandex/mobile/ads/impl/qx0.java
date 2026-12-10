package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class qx0 implements zc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lx0 f157484a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zc0 f157485b;

    public qx0(@NotNull lx0 mraidController, @NotNull zc0 htmlWebViewListener) {
        Intrinsics.m151744j(mraidController, "mraidController");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        this.f157484a = mraidController;
        this.f157485b = htmlWebViewListener;
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136923a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
        Intrinsics.m151744j(webView, "webView");
        Intrinsics.m151744j(trackingParameters, "trackingParameters");
        this.f157484a.m138670a(webView, trackingParameters);
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136924a(@NotNull C22224p3 adFetchRequestError) {
        Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
        this.f157485b.mo136924a(adFetchRequestError);
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136926a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f157484a.m138679b(url);
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136927a(boolean z2) {
        this.f157484a.m138677a(z2);
    }
}
