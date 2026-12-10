package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ll1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hy1 f155178a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final nx1 f155179b;

    public /* synthetic */ ll1(iy1 iy1Var) {
        this(iy1Var, new nx1());
    }

    @JvmOverloads
    public ll1(@NotNull iy1 timerViewProvider, @NotNull nx1 textDelayViewController) {
        Intrinsics.m151744j(timerViewProvider, "timerViewProvider");
        Intrinsics.m151744j(textDelayViewController, "textDelayViewController");
        this.f155178a = timerViewProvider;
        this.f155179b = textDelayViewController;
    }

    /* JADX INFO: renamed from: a */
    public final void m138620a(@NotNull View timerView, long j3, long j4) {
        Intrinsics.m151744j(timerView, "timerView");
        timerView.setVisibility(0);
        TextView textViewMo137126a = this.f155178a.mo137126a(timerView);
        if (textViewMo137126a != null) {
            this.f155179b.getClass();
            nx1.m139263a(textViewMo137126a, j3, j4);
        }
    }
}
