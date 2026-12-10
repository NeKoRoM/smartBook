package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class mj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f155553a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f155554b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i42<tj0> f155555c;

    /* JADX INFO: renamed from: d */
    private final Context f155556d;

    public mj0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f155553a = sdkEnvironmentModule;
        this.f155554b = coreInstreamAdBreak;
        this.f155555c = videoAdInfo;
        this.f155556d = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final j91 m138899a() {
        this.f155554b.m141650c();
        C21625fs c21625fsM137220b = this.f155555c.m137220b();
        Context context = this.f155556d;
        Intrinsics.m151743i(context, "context");
        lo1 lo1Var = this.f155553a;
        jj0 jj0Var = new jj0(context, lo1Var, c21625fsM137220b, new C21645g3(EnumC21747hq.f153296i, lo1Var));
        Context context2 = this.f155556d;
        Intrinsics.m151743i(context2, "context");
        return new ej0(context2, jj0Var, new n12(new m12()));
    }
}
