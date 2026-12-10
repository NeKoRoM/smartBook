package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e70 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final mf0 f151848a;

    public e70(@Nullable mf0 mf0Var) {
        this.f151848a = mf0Var;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final mf0 m135713a() {
        return this.f151848a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e70) && Intrinsics.m151739e(this.f151848a, ((e70) obj).f151848a);
    }

    public final int hashCode() {
        mf0 mf0Var = this.f151848a;
        if (mf0Var == null) {
            return 0;
        }
        return mf0Var.hashCode();
    }

    @NotNull
    public final String toString() {
        return "FeedbackValue(imageValue=" + this.f151848a + ")";
    }
}
