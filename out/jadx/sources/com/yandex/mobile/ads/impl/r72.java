package com.yandex.mobile.ads.impl;

import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r72 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f157588a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21536ec f157589b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21566es f157590c;

    public /* synthetic */ r72(s82 s82Var) {
        this(s82Var, new C21536ec(), new C21566es());
    }

    public r72(@NotNull s82 videoViewAdapter, @NotNull C21536ec animatedProgressBarController, @NotNull C21566es countDownProgressController) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(animatedProgressBarController, "animatedProgressBarController");
        Intrinsics.m151744j(countDownProgressController, "countDownProgressController");
        this.f157588a = videoViewAdapter;
        this.f157589b = animatedProgressBarController;
        this.f157590c = countDownProgressController;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        j61 j61VarM142356b = this.f157588a.m142356b();
        if (j61VarM142356b != null) {
            jr0 jr0VarM135232a = j61VarM142356b.m137686a().m135232a();
            ProgressBar videoProgress = jr0VarM135232a != null ? jr0VarM135232a.getVideoProgress() : null;
            if (videoProgress != null) {
                this.f157589b.getClass();
                C21536ec.m135753a(videoProgress, j3, j4);
            }
            jr0 jr0VarM135232a2 = j61VarM142356b.m137686a().m135232a();
            TextView countDownProgress = jr0VarM135232a2 != null ? jr0VarM135232a2.getCountDownProgress() : null;
            if (countDownProgress != null) {
                this.f157590c.m135953a(countDownProgress, j3, j4);
            }
        }
    }
}
