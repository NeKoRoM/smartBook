package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class fo1 implements AbstractC22190oi.a<un1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao1 f152478a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yn1.InterfaceC22849a f152479b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f152480c;

    public fo1(@NotNull Context context, @NotNull ao1 sdkConfigurationProvider, @NotNull zn1.C22901a.b sdkConfigurationLoadListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkConfigurationProvider, "sdkConfigurationProvider");
        Intrinsics.m151744j(sdkConfigurationLoadListener, "sdkConfigurationLoadListener");
        this.f152478a = sdkConfigurationProvider;
        this.f152479b = sdkConfigurationLoadListener;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f152480c = applicationContext;
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(@NotNull sa2 error) {
        Intrinsics.m151744j(error, "error");
        this.f152479b.mo143280a(error);
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(Object obj) {
        un1 sdkConfiguration = (un1) obj;
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        this.f152478a.m134062a(this.f152480c, sdkConfiguration);
        this.f152479b.mo143281a(sdkConfiguration);
    }
}
