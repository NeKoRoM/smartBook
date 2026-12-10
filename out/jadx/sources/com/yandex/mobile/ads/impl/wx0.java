package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class wx0 extends C21870ji {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lx0 f160674b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wx0$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22720a implements tx0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final WeakReference<zc0> f160675a;

        public /* synthetic */ C22720a(zc0 zc0Var) {
            this(zc0Var, new WeakReference(zc0Var));
        }

        @JvmOverloads
        public C22720a(@NotNull zc0 htmlWebViewListener, @NotNull WeakReference<zc0> htmlWebViewListenerRef) {
            Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
            Intrinsics.m151744j(htmlWebViewListenerRef, "htmlWebViewListenerRef");
            this.f160675a = htmlWebViewListenerRef;
        }

        @Override // com.yandex.mobile.ads.impl.tx0
        /* JADX INFO: renamed from: a */
        public final void mo141250a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
            Intrinsics.m151744j(webView, "webView");
            Intrinsics.m151744j(trackingParameters, "trackingParameters");
            zc0 zc0Var = this.f160675a.get();
            if (zc0Var != null) {
                zc0Var.mo136923a(webView, trackingParameters);
            }
        }

        @Override // com.yandex.mobile.ads.impl.tx0
        /* JADX INFO: renamed from: a */
        public final void mo141251a(@NotNull String url) {
            Intrinsics.m151744j(url, "url");
            zc0 zc0Var = this.f160675a.get();
            if (zc0Var != null) {
                zc0Var.mo136926a(url);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public wx0(@NotNull aa1 parentHtmlWebView, @NotNull zc0 htmlWebViewListener, @NotNull C22720a htmlWebViewMraidListener, @NotNull lx0 mraidController) {
        super(parentHtmlWebView);
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(htmlWebViewMraidListener, "htmlWebViewMraidListener");
        Intrinsics.m151744j(mraidController, "mraidController");
        this.f160674b = mraidController;
        mraidController.m138674a(htmlWebViewMraidListener);
    }

    @Override // com.yandex.mobile.ads.impl.C21870ji
    /* JADX INFO: renamed from: a */
    public final void mo137784a(@NotNull zc0 htmlWebViewListener) {
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        super.mo137784a(new qx0(this.f160674b, htmlWebViewListener));
    }

    @Override // com.yandex.mobile.ads.impl.C21870ji, com.yandex.mobile.ads.impl.tc0
    /* JADX INFO: renamed from: a */
    public final void mo137785a(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        this.f160674b.m138676a(htmlResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final lx0 m142575b() {
        return this.f160674b;
    }

    @Override // com.yandex.mobile.ads.impl.C21870ji, com.yandex.mobile.ads.impl.tc0
    public final void invalidate() {
        super.invalidate();
        this.f160674b.m138669a();
    }
}
