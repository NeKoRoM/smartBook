package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qf */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnAttachStateChangeListenerC22316qf implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener f157281a;

    public ViewOnAttachStateChangeListenerC22316qf(@NotNull ViewTreeObserver.OnGlobalLayoutListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f157281a = listener;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        v2.getViewTreeObserver().addOnGlobalLayoutListener(this.f157281a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        v2.getViewTreeObserver().removeOnGlobalLayoutListener(this.f157281a);
    }
}
