package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ul1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mg1 f159288a;

    /* JADX INFO: renamed from: b */
    private final Context f159289b;

    public /* synthetic */ ul1(Context context, l90 l90Var) {
        this(context, new mg1(l90Var));
    }

    public ul1(@NotNull Context context, @NotNull mg1 proxyRewardedAdShowListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(proxyRewardedAdShowListener, "proxyRewardedAdShowListener");
        this.f159288a = proxyRewardedAdShowListener;
        this.f159289b = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final tl1 m141476a(@NotNull nl1 contentController) {
        Intrinsics.m151744j(contentController, "contentController");
        Context appContext = this.f159289b;
        Intrinsics.m151743i(appContext, "appContext");
        return new tl1(appContext, contentController, this.f159288a, new vo0(appContext), new ro0());
    }
}
