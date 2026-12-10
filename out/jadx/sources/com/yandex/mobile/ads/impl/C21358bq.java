package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bq */
/* JADX INFO: loaded from: classes3.dex */
public final class C21358bq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n82 f150578a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yj0 f150579b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final az0 f150580c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final us1 f150581d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final if1 f150582e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final zi0 f150583f;

    public /* synthetic */ C21358bq(Context context, qj0 qj0Var, C22577uq c22577uq, i42 i42Var, n82 n82Var, w32 w32Var) {
        this(context, qj0Var, c22577uq, i42Var, n82Var, w32Var, new az0(qj0Var), new us1(qj0Var, (tj0) i42Var.m137222d()), new if1(), new zi0(c22577uq, i42Var));
    }

    @JvmOverloads
    public C21358bq(@NotNull Context context, @NotNull qj0 instreamVastAdPlayer, @NotNull C22577uq adBreak, @NotNull i42 videoAdInfo, @NotNull n82 videoTracker, @NotNull w32 playbackListener, @NotNull az0 muteControlConfigurator, @NotNull us1 skipControlConfigurator, @NotNull if1 progressBarConfigurator, @NotNull zi0 instreamContainerTagConfigurator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(muteControlConfigurator, "muteControlConfigurator");
        Intrinsics.m151744j(skipControlConfigurator, "skipControlConfigurator");
        Intrinsics.m151744j(progressBarConfigurator, "progressBarConfigurator");
        Intrinsics.m151744j(instreamContainerTagConfigurator, "instreamContainerTagConfigurator");
        this.f150578a = videoTracker;
        this.f150580c = muteControlConfigurator;
        this.f150581d = skipControlConfigurator;
        this.f150582e = progressBarConfigurator;
        this.f150583f = instreamContainerTagConfigurator;
    }

    /* JADX INFO: renamed from: a */
    public final void m134551a(@NotNull x32 uiElements, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(uiElements, "uiElements");
        Intrinsics.m151744j(controlsState, "controlsState");
        this.f150583f.m143578a(uiElements);
        this.f150580c.m134127a(uiElements, controlsState);
        View viewM142620l = uiElements.m142620l();
        if (viewM142620l != null) {
            this.f150581d.m141761a(viewM142620l, controlsState);
        }
        ProgressBar progressBar = uiElements.m142618j();
        if (progressBar != null) {
            this.f150582e.getClass();
            Intrinsics.m151744j(progressBar, "progressBar");
            Intrinsics.m151744j(controlsState, "controlsState");
            progressBar.setProgress((int) (progressBar.getMax() * controlsState.m134499b()));
        }
    }
}
