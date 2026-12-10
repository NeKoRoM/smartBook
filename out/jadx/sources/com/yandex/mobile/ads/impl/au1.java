package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class au1 implements InterfaceC22723x {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150083a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<du1> f150084b;

    public au1(@NotNull String actionType, @NotNull ArrayList items) {
        Intrinsics.m151744j(actionType, "actionType");
        Intrinsics.m151744j(items, "items");
        this.f150083a = actionType;
        this.f150084b = items;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f150083a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<du1> m134099c() {
        return this.f150084b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au1)) {
            return false;
        }
        au1 au1Var = (au1) obj;
        return Intrinsics.m151739e(this.f150083a, au1Var.f150083a) && Intrinsics.m151739e(this.f150084b, au1Var.f150084b);
    }

    public final int hashCode() {
        return this.f150084b.hashCode() + (this.f150083a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "SocialAction(actionType=" + this.f150083a + ", items=" + this.f150084b + ")";
    }
}
