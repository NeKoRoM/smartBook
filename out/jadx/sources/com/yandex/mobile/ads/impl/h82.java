package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private g82 f153109a = g82.f152717b;

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized g82 m136917a() {
        return this.f153109a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m136918a(@NotNull g82 g82Var) {
        Intrinsics.m151744j(g82Var, "<set-?>");
        this.f153109a = g82Var;
    }
}
