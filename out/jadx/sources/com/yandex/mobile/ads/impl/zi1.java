package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class zi1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f161926a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bj1 f161927b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final xi1 f161928c;

    public zi1(@NotNull s82 videoViewAdapter, @NotNull bj1 replayController, @NotNull xi1 replayViewConfigurator) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(replayController, "replayController");
        Intrinsics.m151744j(replayViewConfigurator, "replayViewConfigurator");
        this.f161926a = videoViewAdapter;
        this.f161927b = replayController;
        this.f161928c = replayViewConfigurator;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        j61 j61VarM142356b = this.f161926a.m142356b();
        if (j61VarM142356b != null) {
            wi1 wi1VarM135233b = j61VarM142356b.m137686a().m135233b();
            this.f161928c.getClass();
            xi1.m142790b(wi1VarM135233b);
            this.f161927b.mo134511a(j61VarM142356b);
        }
    }
}
