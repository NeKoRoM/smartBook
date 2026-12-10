package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class fq0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f152504a;

    /* JADX INFO: renamed from: b */
    private final float f152505b;

    public fq0(@Nullable String str, float f3) {
        this.f152504a = str;
        this.f152505b = f3;
    }

    /* JADX INFO: renamed from: a */
    public final float m136272a() {
        return this.f152505b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m136273b() {
        return this.f152504a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq0)) {
            return false;
        }
        fq0 fq0Var = (fq0) obj;
        return Intrinsics.m151739e(this.f152504a, fq0Var.f152504a) && Float.compare(this.f152505b, fq0Var.f152505b) == 0;
    }

    public final int hashCode() {
        String str = this.f152504a;
        return Float.floatToIntBits(this.f152505b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public final String toString() {
        return "Media(htmlContent=" + this.f152504a + ", aspectRatio=" + this.f152505b + ")";
    }
}
