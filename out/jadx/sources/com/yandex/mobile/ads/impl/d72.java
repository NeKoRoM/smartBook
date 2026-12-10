package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class d72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jf1 f151321a;

    public /* synthetic */ d72() {
        this(new jf1());
    }

    public d72(@NotNull jf1 progressBarCreator) {
        Intrinsics.m151744j(progressBarCreator, "progressBarCreator");
        this.f151321a = progressBarCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final c72 m135249a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        ProgressBar progressBarM137760a = this.f151321a.m137760a(context);
        progressBarM137760a.setVisibility(8);
        c72 c72Var = new c72(context, progressBarM137760a);
        c72Var.addView(progressBarM137760a);
        c72Var.setBackgroundColor(-16777216);
        return c72Var;
    }
}
