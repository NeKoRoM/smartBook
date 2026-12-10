package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class pp1 implements InterfaceC21734hh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f156821a;

    public pp1(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f156821a = sdkEnvironmentModule;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21734hh
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21674gh mo137011a(@NotNull C21409ch adViewController) {
        Intrinsics.m151744j(adViewController, "adViewController");
        lo1 lo1Var = this.f156821a;
        m41 m41Var = new m41(adViewController.m134474j(), lo1Var, adViewController.m134469e(), adViewController.m134472h());
        C22247ph c22247ph = new C22247ph(adViewController.m134469e());
        n21 n21Var = new n21(adViewController.m134469e());
        in1 in1Var = new in1(adViewController.m134469e());
        v21 v21Var = new v21(adViewController);
        Handler handler = new Handler(Looper.getMainLooper());
        int i3 = wp1.f160607l;
        return new op1(adViewController, lo1Var, m41Var, c22247ph, n21Var, in1Var, v21Var, handler, wp1.C22708a.m142505a(), new C21546eh(), new x01());
    }
}
