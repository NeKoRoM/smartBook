package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class az0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj0 f150154a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22812y5 f150155b;

    public /* synthetic */ az0(qj0 qj0Var) {
        this(qj0Var, new C22812y5(qj0Var));
    }

    public az0(@NotNull qj0 instreamVastAdPlayer, @NotNull C22812y5 adPlayerVolumeConfigurator) {
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(adPlayerVolumeConfigurator, "adPlayerVolumeConfigurator");
        this.f150154a = instreamVastAdPlayer;
        this.f150155b = adPlayerVolumeConfigurator;
    }

    /* JADX INFO: renamed from: a */
    public final void m134127a(@NotNull x32 uiElements, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(uiElements, "uiElements");
        Intrinsics.m151744j(controlsState, "controlsState");
        float fM134498a = controlsState.m134498a();
        boolean zM134501d = controlsState.m134501d();
        yy0 yy0VarM142617i = uiElements.m142617i();
        zy0 zy0Var = new zy0(this.f150154a, this.f150155b, controlsState, yy0VarM142617i);
        if (yy0VarM142617i != null) {
            yy0VarM142617i.setOnClickListener(zy0Var);
        }
        if (yy0VarM142617i != null) {
            yy0VarM142617i.setMuted(zM134501d);
        }
        this.f150155b.m143080a(fM134498a, zM134501d);
    }
}
