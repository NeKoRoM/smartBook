package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class jh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f154211a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o42 f154212b;

    public jh0(@NotNull lo1 sdkEnvironmentModule, @NotNull o42 videoAdLoader) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdLoader, "videoAdLoader");
        this.f154211a = sdkEnvironmentModule;
        this.f154212b = videoAdLoader;
    }

    /* JADX INFO: renamed from: a */
    public final void m137781a(@NotNull Context context, @NotNull C21764i2 adBreak, @NotNull sj1 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(requestListener, "requestListener");
        lo1 lo1Var = this.f154211a;
        r22 r22Var = new r22(context, lo1Var, adBreak, requestListener, new uj0(context, lo1Var));
        this.f154212b.m139354a(new u22(new u22.C22539a(adBreak).m141342c(), 0), r22Var);
    }
}
