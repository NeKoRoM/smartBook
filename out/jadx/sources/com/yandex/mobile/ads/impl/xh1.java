package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class xh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22470sy f160957a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f160958b;

    public /* synthetic */ xh1(Context context) {
        this(context, new C22470sy());
    }

    public xh1(@NotNull Context context, @NotNull C22470sy deviceTypeProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(deviceTypeProvider, "deviceTypeProvider");
        this.f160957a = deviceTypeProvider;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160958b = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final nr0 m142783a() {
        return EnumC22413ry.f158130d == this.f160957a.m140891a(this.f160958b) ? new nr0(1920, 1080, 6800) : new nr0(854, 480, 1000);
    }
}
