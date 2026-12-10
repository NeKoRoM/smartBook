package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h22 f155366a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f155367b;

    public m22(@NotNull h22 vast, @Nullable String str) {
        Intrinsics.m151744j(vast, "vast");
        this.f155366a = vast;
        this.f155367b = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m138789a() {
        return this.f155367b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final h22 m138790b() {
        return this.f155366a;
    }
}
