package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class xi1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zi1 f160963a;

    public xi1(@NotNull s82 videoViewAdapter, @NotNull bj1 replayController) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(replayController, "replayController");
        this.f160963a = new zi1(videoViewAdapter, replayController, this);
    }

    /* JADX INFO: renamed from: b */
    public static void m142790b(@NotNull wi1 replayActionView) {
        Intrinsics.m151744j(replayActionView, "replayActionView");
        replayActionView.setBackground(null);
        replayActionView.setVisibility(8);
        replayActionView.m142440a().setOnClickListener(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m142791a(@NotNull wi1 replayActionView) {
        Intrinsics.m151744j(replayActionView, "replayActionView");
        replayActionView.setVisibility(4);
        replayActionView.m142440a().setOnClickListener(this.f160963a);
    }
}
