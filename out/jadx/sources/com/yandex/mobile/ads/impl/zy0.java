package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zy0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj0 f162075a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22812y5 f162076b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final bj0 f162077c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final yy0 f162078d;

    public zy0(@NotNull qj0 instreamVastAdPlayer, @NotNull C22812y5 adPlayerVolumeConfigurator, @NotNull bj0 instreamControlsState, @Nullable yy0 yy0Var) {
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(adPlayerVolumeConfigurator, "adPlayerVolumeConfigurator");
        Intrinsics.m151744j(instreamControlsState, "instreamControlsState");
        this.f162075a = instreamVastAdPlayer;
        this.f162076b = adPlayerVolumeConfigurator;
        this.f162077c = instreamControlsState;
        this.f162078d = yy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View volumeControl) {
        Intrinsics.m151744j(volumeControl, "volumeControl");
        boolean z2 = !(this.f162075a.getVolume() == 0.0f);
        this.f162076b.m143080a(this.f162077c.m134498a(), z2);
        yy0 yy0Var = this.f162078d;
        if (yy0Var != null) {
            yy0Var.setMuted(z2);
        }
    }
}
