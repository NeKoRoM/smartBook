package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class q60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j60 f157132a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<s50> f157133b;

    public q60(@NotNull j60 state, @NotNull List<s50> items) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(items, "items");
        this.f157132a = state;
        this.f157133b = items;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final j60 m139971a() {
        return this.f157132a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<s50> m139972b() {
        return this.f157133b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final j60 m139973c() {
        return this.f157132a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q60)) {
            return false;
        }
        q60 q60Var = (q60) obj;
        return Intrinsics.m151739e(this.f157132a, q60Var.f157132a) && Intrinsics.m151739e(this.f157133b, q60Var.f157133b);
    }

    public final int hashCode() {
        return this.f157133b.hashCode() + (this.f157132a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "FeedState(state=" + this.f157132a + ", items=" + this.f157133b + ")";
    }
}
