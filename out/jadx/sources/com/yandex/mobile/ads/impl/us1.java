package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class us1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj0 f159567a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final t52 f159568b;

    public /* synthetic */ us1(qj0 qj0Var, tj0 tj0Var) {
        this(qj0Var, tj0Var, tj0Var.m141115g());
    }

    public us1(@NotNull qj0 instreamVastAdPlayer, @NotNull tj0 instreamVideoAd, @Nullable t52 t52Var) {
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        this.f159567a = instreamVastAdPlayer;
        this.f159568b = t52Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m141761a(@NotNull View skipControl, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(skipControl, "skipControl");
        Intrinsics.m151744j(controlsState, "controlsState");
        if (this.f159568b == null) {
            skipControl.setVisibility(8);
            return;
        }
        skipControl.setOnClickListener(new ts1(this.f159567a));
        if (controlsState.m134500c()) {
            skipControl.setVisibility(0);
        }
        skipControl.setEnabled(controlsState.m134500c());
    }
}
