package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zx0 implements zc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vx0 f162067a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final mx0 f162068b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final s62 f162069c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tb2 f162070d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final kx0 f162071e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final vc0 f162072f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC22325qm f162073g;

    public /* synthetic */ zx0(vx0 vx0Var, mx0 mx0Var) {
        this(vx0Var, mx0Var, new s62(), new tb2(vx0Var), new kx0(), new vc0());
    }

    public zx0(@NotNull vx0 mraidWebView, @NotNull mx0 mraidEventsObservable, @NotNull s62 videoEventController, @NotNull tb2 webViewLoadingNotifier, @NotNull kx0 mraidCompatibilityDetector, @NotNull vc0 htmlWebViewAdapterFactoryProvider) {
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        Intrinsics.m151744j(mraidEventsObservable, "mraidEventsObservable");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(webViewLoadingNotifier, "webViewLoadingNotifier");
        Intrinsics.m151744j(mraidCompatibilityDetector, "mraidCompatibilityDetector");
        Intrinsics.m151744j(htmlWebViewAdapterFactoryProvider, "htmlWebViewAdapterFactoryProvider");
        this.f162067a = mraidWebView;
        this.f162068b = mraidEventsObservable;
        this.f162069c = videoEventController;
        this.f162070d = webViewLoadingNotifier;
        this.f162071e = mraidCompatibilityDetector;
        this.f162072f = htmlWebViewAdapterFactoryProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m143643a() {
        this.f162070d.m141043a(MapsKt.m151206k());
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136923a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
        Intrinsics.m151744j(webView, "webView");
        Intrinsics.m151744j(trackingParameters, "trackingParameters");
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136924a(@NotNull C22224p3 adFetchRequestError) {
        Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
    }

    /* JADX INFO: renamed from: a */
    public final void m143644a(@Nullable InterfaceC22325qm interfaceC22325qm) {
        this.f162073g = interfaceC22325qm;
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136926a(@NotNull String customUrl) {
        Intrinsics.m151744j(customUrl, "customUrl");
        InterfaceC22325qm interfaceC22325qm = this.f162073g;
        if (interfaceC22325qm != null) {
            interfaceC22325qm.mo136857a(this.f162067a, customUrl);
        }
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136927a(boolean z2) {
    }

    /* JADX INFO: renamed from: b */
    public final void m143645b(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        this.f162071e.getClass();
        boolean zM138334a = kx0.m138334a(htmlResponse);
        this.f162072f.getClass();
        uc0 px0Var = zM138334a ? new px0() : new C21933ki();
        vx0 vx0Var = this.f162067a;
        s62 s62Var = this.f162069c;
        mx0 mx0Var = this.f162068b;
        px0Var.mo138222a(vx0Var, this, s62Var, mx0Var, mx0Var, mx0Var).mo137785a(htmlResponse);
    }
}
