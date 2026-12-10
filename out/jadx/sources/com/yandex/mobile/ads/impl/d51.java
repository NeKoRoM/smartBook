package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"ViewConstructor"})
public final class d51 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wi1 f151298a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final jr0 f151299b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d51(@NotNull Context context, @NotNull wi1 replayActionView, @Nullable jr0 jr0Var) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(replayActionView, "replayActionView");
        this.f151298a = replayActionView;
        this.f151299b = jr0Var;
        addView(replayActionView);
        if (jr0Var == 0 || !(jr0Var instanceof View)) {
            return;
        }
        addView((View) jr0Var);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final jr0 m135232a() {
        return this.f151299b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final wi1 m135233b() {
        return this.f151298a;
    }
}
