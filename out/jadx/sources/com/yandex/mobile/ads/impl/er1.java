package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class er1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f152110a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Long f152111b;

    /* JADX INFO: renamed from: c */
    private final boolean f152112c;

    /* JADX INFO: renamed from: d */
    private final boolean f152113d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final ls1 f152114e;

    public er1(@Nullable String str, @Nullable Long l2, boolean z2, boolean z3, @Nullable ls1 ls1Var) {
        this.f152110a = str;
        this.f152111b = l2;
        this.f152112c = z2;
        this.f152113d = z3;
        this.f152114e = ls1Var;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ls1 m135950a() {
        return this.f152114e;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Long m135951b() {
        return this.f152111b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135952c() {
        return this.f152113d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er1)) {
            return false;
        }
        er1 er1Var = (er1) obj;
        return Intrinsics.m151739e(this.f152110a, er1Var.f152110a) && Intrinsics.m151739e(this.f152111b, er1Var.f152111b) && this.f152112c == er1Var.f152112c && this.f152113d == er1Var.f152113d && Intrinsics.m151739e(this.f152114e, er1Var.f152114e);
    }

    public final int hashCode() {
        String str = this.f152110a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.f152111b;
        int iM140254a = C22357r6.m140254a(this.f152113d, C22357r6.m140254a(this.f152112c, (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31), 31);
        ls1 ls1Var = this.f152114e;
        return iM140254a + (ls1Var != null ? ls1Var.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "Settings(templateType=" + this.f152110a + ", multiBannerAutoScrollInterval=" + this.f152111b + ", isHighlightingEnabled=" + this.f152112c + ", isLoopingVideo=" + this.f152113d + ", mediaAssetImageFallbackSize=" + this.f152114e + ")";
    }
}
