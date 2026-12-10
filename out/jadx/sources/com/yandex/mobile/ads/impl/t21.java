package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class t21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c22.EnumC21385a f158571a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158572b;

    public t21(@NotNull c22.EnumC21385a validationStatus, @Nullable String str) {
        Intrinsics.m151744j(validationStatus, "validationStatus");
        this.f158571a = validationStatus;
        this.f158572b = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m140940a() {
        return this.f158572b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final c22.EnumC21385a m140941b() {
        return this.f158571a;
    }
}
