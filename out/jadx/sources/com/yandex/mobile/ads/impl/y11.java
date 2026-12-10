package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y11 implements View.OnTouchListener, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewOnTouchListenerC22011lm f161180a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final t01 f161181b;

    public y11(@NotNull Context context, @NotNull View.OnClickListener onClickListener, @NotNull ViewOnTouchListenerC22011lm clickAreaVerificationListener, @NotNull t01 nativeAdHighlightingController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(onClickListener, "onClickListener");
        Intrinsics.m151744j(clickAreaVerificationListener, "clickAreaVerificationListener");
        Intrinsics.m151744j(nativeAdHighlightingController, "nativeAdHighlightingController");
        this.f161180a = clickAreaVerificationListener;
        this.f161181b = nativeAdHighlightingController;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@Nullable View view) {
        this.f161180a.onClick(view);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(@NotNull View view, @NotNull MotionEvent event) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(event, "event");
        this.f161181b.m140923b(view, event);
        return this.f161180a.onTouch(view, event);
    }
}
