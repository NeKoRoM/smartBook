package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class oi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156339a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final si0 f156340b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qh0 f156341c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final u02 f156342d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private t02 f156343e;

    public /* synthetic */ oi0(Context context, lo1 lo1Var, si0 si0Var, zc1 zc1Var, zh0 zh0Var) {
        this(context, lo1Var, si0Var, zc1Var, zh0Var, new qh0());
    }

    @JvmOverloads
    public oi0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull si0 instreamAdViewsHolderManager, @NotNull zc1 playerVolumeProvider, @NotNull zh0 playerController, @NotNull qh0 instreamAdCustomUiElementsHolder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(playerVolumeProvider, "playerVolumeProvider");
        Intrinsics.m151744j(playerController, "playerController");
        Intrinsics.m151744j(instreamAdCustomUiElementsHolder, "instreamAdCustomUiElementsHolder");
        this.f156339a = context;
        this.f156340b = instreamAdViewsHolderManager;
        this.f156341c = instreamAdCustomUiElementsHolder;
        this.f156342d = new u02(sdkEnvironmentModule, playerVolumeProvider, playerController, instreamAdCustomUiElementsHolder);
    }

    /* JADX INFO: renamed from: a */
    public final void m139470a() {
        t02 t02Var = this.f156343e;
        if (t02Var != null) {
            t02Var.m140927b();
        }
        this.f156343e = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m139471a(@NotNull i42<tj0> nextVideo) {
        Intrinsics.m151744j(nextVideo, "nextVideo");
        t02 t02Var = this.f156343e;
        if (t02Var != null) {
            t02Var.m140926a(nextVideo);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139472a(@NotNull C22577uq coreInstreamAdBreak, @NotNull i42 videoAdInfo, @NotNull n82 videoTracker, @NotNull w32 playbackListener, @NotNull we1 imageProvider) {
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        m139470a();
        ri0 ri0VarM140749a = this.f156340b.m140749a();
        if (ri0VarM140749a != null) {
            u02 u02Var = this.f156342d;
            Context applicationContext = this.f156339a.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            t02 t02VarM141269a = u02Var.m141269a(applicationContext, ri0VarM140749a, coreInstreamAdBreak, videoAdInfo, videoTracker, imageProvider, playbackListener);
            t02VarM141269a.m140925a();
            this.f156343e = t02VarM141269a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m139473b() {
        this.f156341c.m140070b();
    }
}
