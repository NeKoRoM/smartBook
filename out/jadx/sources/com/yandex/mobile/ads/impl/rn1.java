package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class rn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f157846a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f157847b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c20 f157848c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22737xa f157849d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final dp1 f157850e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final gw1 f157851f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final pn1 f157852g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final i91 f157853h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final CoroutineScope f157854i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final CoroutineContext f157855j;

    public rn1(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull ExecutorService executor, @NotNull Context appContext, @NotNull C22874z4 adLoadingPhasesManager, @NotNull c20 environmentController, @NotNull C22737xa advertisingConfiguration, @NotNull dp1 sdkInitializerSuspendableWrapper, @NotNull gw1 strongReferenceKeepingManager, @NotNull pn1 bidderTokenGenerator, @NotNull i91 resultReporter, @NotNull CoroutineScope coroutineScope, @NotNull CoroutineContext mainThreadContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(environmentController, "environmentController");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(sdkInitializerSuspendableWrapper, "sdkInitializerSuspendableWrapper");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        Intrinsics.m151744j(bidderTokenGenerator, "bidderTokenGenerator");
        Intrinsics.m151744j(resultReporter, "resultReporter");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(mainThreadContext, "mainThreadContext");
        this.f157846a = appContext;
        this.f157847b = adLoadingPhasesManager;
        this.f157848c = environmentController;
        this.f157849d = advertisingConfiguration;
        this.f157850e = sdkInitializerSuspendableWrapper;
        this.f157851f = strongReferenceKeepingManager;
        this.f157852g = bidderTokenGenerator;
        this.f157853h = resultReporter;
        this.f157854i = coroutineScope;
        this.f157855j = mainThreadContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m140427a(@Nullable C21279aj c21279aj, @NotNull qd2 listener) {
        Intrinsics.m151744j(listener, "listener");
        BuildersKt__Builders_commonKt.m158294d(this.f157854i, null, null, new qn1(this, c21279aj, listener, null), 3, null);
    }
}
