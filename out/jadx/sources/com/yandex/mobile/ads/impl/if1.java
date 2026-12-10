package com.yandex.mobile.ads.impl;

import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class if1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21536ec f153760a;

    public /* synthetic */ if1() {
        this(new C21536ec());
    }

    public if1(@NotNull C21536ec animatedProgressBarController) {
        Intrinsics.m151744j(animatedProgressBarController, "animatedProgressBarController");
        this.f153760a = animatedProgressBarController;
    }

    /* JADX INFO: renamed from: a */
    public final void m137440a(@NotNull ProgressBar progressBar, long j3, long j4) {
        Intrinsics.m151744j(progressBar, "progressBar");
        this.f153760a.getClass();
        C21536ec.m135753a(progressBar, j4, j3);
    }
}
