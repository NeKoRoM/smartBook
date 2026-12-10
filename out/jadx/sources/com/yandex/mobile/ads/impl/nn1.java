package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class nn1 implements so1<mn1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f155964a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f155965b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21409ch f155966c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private mn1 f155967d;

    public nn1(@NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21409ch adLoadController) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadController, "adLoadController");
        this.f155964a = sdkEnvironmentModule;
        this.f155965b = adConfiguration;
        this.f155966c = adLoadController;
    }

    @Override // com.yandex.mobile.ads.impl.so1
    /* JADX INFO: renamed from: a */
    public final void mo139199a() {
        mn1 mn1Var = this.f155967d;
        if (mn1Var != null) {
            mn1Var.m138912a();
        }
        this.f155967d = null;
    }

    @Override // com.yandex.mobile.ads.impl.so1
    /* JADX INFO: renamed from: a */
    public final void mo139200a(@NotNull C21976l7<String> adResponse, @NotNull ms1 sizeInfo, @NotNull String htmlResponse, @NotNull uo1<mn1> creationListener) throws rb2 {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Intrinsics.m151744j(creationListener, "creationListener");
        Context contextM134474j = this.f155966c.m134474j();
        zk0 zk0VarM134935z = this.f155966c.m134935z();
        s62 s62VarM134930A = this.f155966c.m134930A();
        lo1 lo1Var = this.f155964a;
        C21645g3 c21645g3 = this.f155965b;
        mn1 mn1Var = new mn1(contextM134474j, lo1Var, c21645g3, adResponse, zk0VarM134935z, this.f155966c, new C21546eh(), new kx0(), new vc0(), new C22500th(contextM134474j, c21645g3), new C21277ah());
        this.f155967d = mn1Var;
        mn1Var.m138914a(sizeInfo, htmlResponse, s62VarM134930A, creationListener);
    }
}
