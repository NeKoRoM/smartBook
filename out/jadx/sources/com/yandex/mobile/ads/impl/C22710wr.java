package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wr */
/* JADX INFO: loaded from: classes4.dex */
@MainThread
public final class C22710wr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rl1 f160623a;

    public C22710wr(@NotNull Context context, @NotNull rl1 adLoadController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadController, "adLoadController");
        this.f160623a = adLoadController;
        C22219p0.m139723a(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22710wr(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule) {
        this(context, sl1.m140785a(context, sdkEnvironmentModule));
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
    }

    /* JADX INFO: renamed from: a */
    public final void m142545a() {
        this.f160623a.mo137053a();
    }

    /* JADX INFO: renamed from: a */
    public final void m142546a(@NotNull C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f160623a.mo137054a(adRequestData);
    }

    /* JADX INFO: renamed from: a */
    public final void m142547a(@Nullable ye2 ye2Var) {
        this.f160623a.mo137055a(ye2Var);
    }
}
