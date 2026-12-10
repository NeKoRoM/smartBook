package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class c72 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ProgressBar f150834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c72(@NotNull Context context, @NotNull ProgressBar progressBar) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(progressBar, "progressBar");
        this.f150834a = progressBar;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ProgressBar m134736a() {
        return this.f150834a;
    }
}
