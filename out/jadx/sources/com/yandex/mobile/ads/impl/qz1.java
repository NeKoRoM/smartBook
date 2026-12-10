package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class qz1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22428s8 f157521a;

    public qz1(@NotNull C22428s8 adTracker) {
        Intrinsics.m151744j(adTracker, "adTracker");
        this.f157521a = adTracker;
    }

    /* JADX INFO: renamed from: a */
    public final void m140208a(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f157521a.m140665a(str);
    }
}
