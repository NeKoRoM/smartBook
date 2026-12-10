package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class u02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zc1 f159055a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zh0 f159056b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final s02 f159057c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final xj0 f159058d;

    public /* synthetic */ u02(lo1 lo1Var, zc1 zc1Var, zh0 zh0Var, qh0 qh0Var) {
        this(lo1Var, zc1Var, zh0Var, qh0Var, new s02(lo1Var, qh0Var), new xj0());
    }

    @JvmOverloads
    public u02(@NotNull lo1 sdkEnvironmentModule, @NotNull zc1 playerVolumeProvider, @NotNull zh0 instreamAdPlayerController, @NotNull qh0 customUiElementsHolder, @NotNull s02 uiElementBinderProvider, @NotNull xj0 videoAdOptionsStorage) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(playerVolumeProvider, "playerVolumeProvider");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(customUiElementsHolder, "customUiElementsHolder");
        Intrinsics.m151744j(uiElementBinderProvider, "uiElementBinderProvider");
        Intrinsics.m151744j(videoAdOptionsStorage, "videoAdOptionsStorage");
        this.f159055a = playerVolumeProvider;
        this.f159056b = instreamAdPlayerController;
        this.f159057c = uiElementBinderProvider;
        this.f159058d = videoAdOptionsStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final t02 m141269a(@NotNull Context context, @NotNull ri0 viewHolder, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42 videoAdInfo, @NotNull n82 videoTracker, @NotNull we1 imageProvider, @NotNull w32 playbackListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(viewHolder, "viewHolder");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        qj0 qj0Var = new qj0((tj0) videoAdInfo.m137222d(), this.f159056b);
        r02 r02VarM140594a = this.f159057c.m140594a(context, coreInstreamAdBreak, videoAdInfo, qj0Var, videoTracker, imageProvider, playbackListener);
        xj0 xj0Var = this.f159058d;
        zc1 zc1Var = this.f159055a;
        return new t02(viewHolder, r02VarM140594a, videoAdInfo, xj0Var, zc1Var, qj0Var, new wj0(xj0Var, zc1Var), new vj0(xj0Var, qj0Var));
    }
}
