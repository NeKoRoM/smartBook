package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class vp1 implements hl1 {

    /* JADX INFO: renamed from: a */
    private final int f160145a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f160146b;

    public vp1(int i3, @NotNull String type) {
        Intrinsics.m151744j(type, "type");
        this.f160145a = i3;
        this.f160146b = type;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vp1)) {
            return false;
        }
        vp1 vp1Var = (vp1) obj;
        return this.f160145a == vp1Var.f160145a && Intrinsics.m151739e(this.f160146b, vp1Var.f160146b);
    }

    @Override // com.yandex.mobile.ads.impl.hl1
    public final int getAmount() {
        return this.f160145a;
    }

    @Override // com.yandex.mobile.ads.impl.hl1
    @NotNull
    public final String getType() {
        return this.f160146b;
    }

    public final int hashCode() {
        return this.f160146b.hashCode() + (this.f160145a * 31);
    }

    @NotNull
    public final String toString() {
        return "SdkReward(amount=" + this.f160145a + ", type=" + this.f160146b + ")";
    }
}
