package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ml0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kg1 f155567a;

    /* JADX INFO: renamed from: b */
    private final Context f155568b;

    public ml0(@NotNull Context context, @NotNull kg1 proxyInterstitialAdShowListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(proxyInterstitialAdShowListener, "proxyInterstitialAdShowListener");
        this.f155567a = proxyInterstitialAdShowListener;
        this.f155568b = context.getApplicationContext();
    }

    public /* synthetic */ ml0(Context context, l90 l90Var) {
        this(context, new kg1(l90Var));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ll0 m138907a(@NotNull fl0 contentController) {
        Intrinsics.m151744j(contentController, "contentController");
        Context appContext = this.f155568b;
        Intrinsics.m151743i(appContext, "appContext");
        return new ll0(appContext, contentController, this.f155567a, new vo0(appContext), new ro0());
    }
}
