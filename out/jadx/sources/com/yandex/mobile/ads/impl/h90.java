package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h90 implements zc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f153112a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qc0 f153113b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22103n1 f153114c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC22512tp f153115d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private mz1 f153116e;

    public h90(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<String> adResponse, @NotNull C22296q7 adResultReceiver) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        this.f153112a = adResponse;
        this.f153113b = new qc0(context, adConfiguration);
        this.f153114c = new C22103n1(context, adResponse, adResultReceiver, sdkEnvironmentModule, adConfiguration);
    }

    /* JADX INFO: renamed from: a */
    public final void m136922a(@Nullable a90 a90Var) {
        this.f153116e = a90Var;
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136923a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
        Intrinsics.m151744j(webView, "webView");
        Intrinsics.m151744j(trackingParameters, "trackingParameters");
        mz1 mz1Var = this.f153116e;
        if (mz1Var != null) {
            mz1Var.mo133869a(trackingParameters);
        }
        InterfaceC22512tp interfaceC22512tp = this.f153115d;
        if (interfaceC22512tp != null) {
            interfaceC22512tp.mo140432a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136924a(@NotNull C22224p3 adFetchRequestError) {
        Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
        InterfaceC22512tp interfaceC22512tp = this.f153115d;
        if (interfaceC22512tp != null) {
            interfaceC22512tp.mo140433a(adFetchRequestError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136925a(@Nullable InterfaceC22512tp interfaceC22512tp) {
        this.f153115d = interfaceC22512tp;
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136926a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f153113b.m140030a(url, this.f153112a, this.f153114c);
    }

    @Override // com.yandex.mobile.ads.impl.zc0
    /* JADX INFO: renamed from: a */
    public final void mo136927a(boolean z2) {
    }
}
