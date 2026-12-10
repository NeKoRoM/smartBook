package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pa */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class C22233pa extends aa1 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C22306qa f156637j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22233pa(@NotNull Context context) {
        this(context, new kp0());
        Intrinsics.m151744j(context, "context");
    }

    public /* synthetic */ C22233pa(Context context, kp0 kp0Var) {
        this(context, kp0Var, new C22306qa());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22233pa(@NotNull Context context, @NotNull kp0 manufacturerChecker, @NotNull C22306qa adtuneWebViewController) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(manufacturerChecker, "manufacturerChecker");
        Intrinsics.m151744j(adtuneWebViewController, "adtuneWebViewController");
        this.f156637j = adtuneWebViewController;
        if (manufacturerChecker.m138299a()) {
            setLayerType(2, null);
        }
        setVisibility(0);
        setHtmlWebViewErrorListener(adtuneWebViewController);
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public final void mo133883a(@NotNull Context context, @NotNull String url) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        this.f156637j.m140014a(url);
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    /* JADX INFO: renamed from: h */
    protected final void mo133888h() {
    }

    public final void setAdtuneWebViewListener(@NotNull InterfaceC22430sa adtuneWebViewListener) {
        Intrinsics.m151744j(adtuneWebViewListener, "adtuneWebViewListener");
        this.f156637j.m140013a(adtuneWebViewListener);
    }
}
