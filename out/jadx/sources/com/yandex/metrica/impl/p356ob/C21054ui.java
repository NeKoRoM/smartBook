package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ui */
/* JADX INFO: loaded from: classes4.dex */
public final class C21054ui {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f148887a;

    /* JADX INFO: renamed from: b */
    private final int f148888b;

    /* JADX INFO: renamed from: c */
    private final int f148889c;

    /* JADX INFO: renamed from: d */
    private final boolean f148890d;

    /* JADX INFO: renamed from: e */
    private final boolean f148891e;

    public C21054ui(@NotNull String str, int i3, int i4, boolean z2, boolean z3) {
        this.f148887a = str;
        this.f148888b = i3;
        this.f148889c = i4;
        this.f148890d = z2;
        this.f148891e = z3;
    }

    /* JADX INFO: renamed from: a */
    public final int m133120a() {
        return this.f148889c;
    }

    /* JADX INFO: renamed from: b */
    public final int m133121b() {
        return this.f148888b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m133122c() {
        return this.f148887a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m133123d() {
        return this.f148890d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m133124e() {
        return this.f148891e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21054ui)) {
            return false;
        }
        C21054ui c21054ui = (C21054ui) obj;
        return Intrinsics.m151739e(this.f148887a, c21054ui.f148887a) && this.f148888b == c21054ui.f148888b && this.f148889c == c21054ui.f148889c && this.f148890d == c21054ui.f148890d && this.f148891e == c21054ui.f148891e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        String str = this.f148887a;
        int iHashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.f148888b) * 31) + this.f148889c) * 31;
        boolean z2 = this.f148890d;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iHashCode + r2) * 31;
        boolean z3 = this.f148891e;
        return i3 + (z3 ? 1 : z3);
    }

    @NotNull
    public String toString() {
        return "EgressConfig(url=" + this.f148887a + ", repeatedDelay=" + this.f148888b + ", randomDelayWindow=" + this.f148889c + ", isBackgroundAllowed=" + this.f148890d + ", isDiagnosticsEnabled=" + this.f148891e + ")";
    }
}
