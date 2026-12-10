package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class xo1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f161022a;

    public xo1() {
        int i3 = xn0.f161007f;
        this.f161022a = xn0.C22772a.m142805a().m142804c();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final wo1 m142809a(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull yo1.InterfaceC22851a sdkInitializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(sdkInitializationListener, "sdkInitializationListener");
        return new wo1(context, sdkEnvironmentModule, this.f161022a, sdkInitializationListener);
    }
}
