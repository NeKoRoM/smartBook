package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.aq */
/* JADX INFO: loaded from: classes.dex */
public final class C21291aq implements r02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21358bq f150040a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21867jf f150041b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qi0 f150042c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ni0 f150043d;

    @JvmOverloads
    public C21291aq(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull qh0 customUiElementsHolder, @NotNull qj0 instreamVastAdPlayer, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42 videoAdInfo, @NotNull n82 videoTracker, @NotNull we1 imageProvider, @NotNull w32 playbackListener, @NotNull C21358bq controlsViewConfigurator, @NotNull yi0 assetsWrapperProvider, @NotNull xi0 assetsWrapper, @NotNull C21404cf assetViewConfiguratorsCreator, @NotNull List assetViewConfigurators, @NotNull C21867jf assetsViewConfigurator, @NotNull qi0 instreamAdViewUiElementsManager, @NotNull gj0 instreamDesignProvider, @NotNull fj0 instreamDesign, @NotNull ni0 instreamAdUiElementsController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(customUiElementsHolder, "customUiElementsHolder");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(controlsViewConfigurator, "controlsViewConfigurator");
        Intrinsics.m151744j(assetsWrapperProvider, "assetsWrapperProvider");
        Intrinsics.m151744j(assetsWrapper, "assetsWrapper");
        Intrinsics.m151744j(assetViewConfiguratorsCreator, "assetViewConfiguratorsCreator");
        Intrinsics.m151744j(assetViewConfigurators, "assetViewConfigurators");
        Intrinsics.m151744j(assetsViewConfigurator, "assetsViewConfigurator");
        Intrinsics.m151744j(instreamAdViewUiElementsManager, "instreamAdViewUiElementsManager");
        Intrinsics.m151744j(instreamDesignProvider, "instreamDesignProvider");
        Intrinsics.m151744j(instreamDesign, "instreamDesign");
        Intrinsics.m151744j(instreamAdUiElementsController, "instreamAdUiElementsController");
        this.f150040a = controlsViewConfigurator;
        this.f150041b = assetsViewConfigurator;
        this.f150042c = instreamAdViewUiElementsManager;
        this.f150043d = instreamAdUiElementsController;
    }

    @Override // com.yandex.mobile.ads.impl.r02
    /* JADX INFO: renamed from: a */
    public final void mo134076a(@NotNull a40 instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        this.f150042c.getClass();
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        x32 adUiElements = instreamAdView.getAdUiElements();
        if (adUiElements != null) {
            instreamAdView.removeView(adUiElements.m142609a());
        }
        this.f150042c.getClass();
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        instreamAdView.setAdUiElements(null);
    }

    @Override // com.yandex.mobile.ads.impl.r02
    /* JADX INFO: renamed from: a */
    public final void mo134077a(@NotNull a40 instreamAdView, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(controlsState, "controlsState");
        x32 x32VarM139140a = this.f150043d.m139140a(instreamAdView);
        if (x32VarM139140a != null) {
            this.f150040a.m134551a(x32VarM139140a, controlsState);
            this.f150041b.m137758a(x32VarM139140a);
            instreamAdView.addView(x32VarM139140a.m142609a(), new ViewGroup.LayoutParams(-1, -1));
        }
        this.f150042c.getClass();
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        instreamAdView.setAdUiElements(x32VarM139140a);
    }
}
