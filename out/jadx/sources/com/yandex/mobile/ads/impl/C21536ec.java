package com.yandex.mobile.ads.impl;

import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ec */
/* JADX INFO: loaded from: classes4.dex */
public final class C21536ec {
    /* JADX INFO: renamed from: a */
    public static void m135753a(@NotNull ProgressBar progressBar, long j3, long j4) {
        Intrinsics.m151744j(progressBar, "progressBar");
        progressBar.clearAnimation();
        if (j3 > 0) {
            progressBar.setMax((int) j3);
            gf1 gf1Var = new gf1(progressBar, progressBar.getProgress(), (int) j4);
            gf1Var.setDuration(200L);
            progressBar.startAnimation(gf1Var);
        }
    }
}
