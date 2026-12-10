package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Button;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public final class wi1 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Button f160545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi1(@NotNull Context context, @NotNull Button replayButton) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(replayButton, "replayButton");
        this.f160545a = replayButton;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Button m142440a() {
        return this.f160545a;
    }
}
