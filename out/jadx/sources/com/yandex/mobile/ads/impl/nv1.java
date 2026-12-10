package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class nv1<T extends View> implements Runnable {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final T f156035b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21596fc<T> f156036c;

    public nv1(@NotNull T view, @NotNull InterfaceC21596fc<T> animator) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(animator, "animator");
        this.f156035b = view;
        this.f156036c = animator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f156036c.mo136133a(this.f156035b);
    }
}
