package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class vk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a51 f159894a;

    /* JADX INFO: renamed from: b */
    private final int f159895b;

    public vk0(@NotNull a51 nativeValidator, int i3) {
        Intrinsics.m151744j(nativeValidator, "nativeValidator");
        this.f159894a = nativeValidator;
        this.f159895b = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final c22 m142014a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f159894a.mo133834a(context, this.f159895b);
    }
}
