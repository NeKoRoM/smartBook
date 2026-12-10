package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ts1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj0 f158923a;

    public ts1(@NotNull qj0 instreamVastAdPlayer) {
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        this.f158923a = instreamVastAdPlayer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f158923a.m140083e();
    }
}
