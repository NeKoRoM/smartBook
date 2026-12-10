package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final m92 f155843a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xm0 f155844b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final cq0 f155845c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Map<String, String> f155846d;

    public n92(@NotNull m92 view, @NotNull xm0 layoutParams, @NotNull cq0 measured, @NotNull Map<String, String> additionalInfo) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(layoutParams, "layoutParams");
        Intrinsics.m151744j(measured, "measured");
        Intrinsics.m151744j(additionalInfo, "additionalInfo");
        this.f155843a = view;
        this.f155844b = layoutParams;
        this.f155845c = measured;
        this.f155846d = additionalInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m139083a() {
        return this.f155846d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final xm0 m139084b() {
        return this.f155844b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final cq0 m139085c() {
        return this.f155845c;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final m92 m139086d() {
        return this.f155843a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n92)) {
            return false;
        }
        n92 n92Var = (n92) obj;
        return Intrinsics.m151739e(this.f155843a, n92Var.f155843a) && Intrinsics.m151739e(this.f155844b, n92Var.f155844b) && Intrinsics.m151739e(this.f155845c, n92Var.f155845c) && Intrinsics.m151739e(this.f155846d, n92Var.f155846d);
    }

    public final int hashCode() {
        return this.f155846d.hashCode() + ((this.f155845c.hashCode() + ((this.f155844b.hashCode() + (this.f155843a.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ViewSizeInfo(view=" + this.f155843a + ", layoutParams=" + this.f155844b + ", measured=" + this.f155845c + ", additionalInfo=" + this.f155846d + ")";
    }
}
