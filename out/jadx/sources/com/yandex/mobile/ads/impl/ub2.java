package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class ub2 implements Runnable {

    /* JADX INFO: renamed from: b */
    private final int f159172b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f159173c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ad0 f159174d;

    public ub2(int i3, @Nullable String str, @NotNull ad0 htmlWebViewRenderer) {
        Intrinsics.m151744j(htmlWebViewRenderer, "htmlWebViewRenderer");
        this.f159172b = i3;
        this.f159173c = str;
        this.f159174d = htmlWebViewRenderer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f159174d.mo133920a(this.f159172b, this.f159173c);
    }
}
