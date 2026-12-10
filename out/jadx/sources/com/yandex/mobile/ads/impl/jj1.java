package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class jj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rq1 f154223a;

    public jj1(@NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        this.f154223a = sensitiveModeChecker;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137790a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f154223a.getClass();
        Intrinsics.m151744j(context, "context");
        return !rq1.m140443b(context);
    }
}
