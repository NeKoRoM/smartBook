package com.yandex.mobile.ads.impl;

import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class of1 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final si0 f156298a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qi0 f156299b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final if1 f156300c;

    public /* synthetic */ of1(si0 si0Var) {
        this(si0Var, new qi0(), new if1());
    }

    public of1(@NotNull si0 instreamAdViewsHolderManager, @NotNull qi0 instreamAdViewUiElementsManager, @NotNull if1 progressBarConfigurator) {
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(instreamAdViewUiElementsManager, "instreamAdViewUiElementsManager");
        Intrinsics.m151744j(progressBarConfigurator, "progressBarConfigurator");
        this.f156298a = instreamAdViewsHolderManager;
        this.f156299b = instreamAdViewUiElementsManager;
        this.f156300c = progressBarConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        ri0 ri0VarM140749a = this.f156298a.m140749a();
        ProgressBar progressBarM142618j = null;
        a40 instreamAdView = ri0VarM140749a != null ? ri0VarM140749a.m140343b() : null;
        if (instreamAdView != null) {
            this.f156299b.getClass();
            Intrinsics.m151744j(instreamAdView, "instreamAdView");
            x32 adUiElements = instreamAdView.getAdUiElements();
            if (adUiElements != null) {
                progressBarM142618j = adUiElements.m142618j();
            }
        }
        ProgressBar progressBar = progressBarM142618j;
        if (progressBar != null) {
            this.f156300c.m137440a(progressBar, j4, j3);
        }
    }
}
