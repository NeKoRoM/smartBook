package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gq */
/* JADX INFO: loaded from: classes3.dex */
public final class C21684gq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152888a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C21528e8 f152889b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f152890c;

    public C21684gq(@NotNull String adUnitId, @Nullable C21528e8 c21528e8, @Nullable String str) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.f152888a = adUnitId;
        this.f152889b = c21528e8;
        this.f152890c = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21528e8 m136785a() {
        return this.f152889b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m136786b() {
        return this.f152888a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136787c() {
        return this.f152890c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21684gq)) {
            return false;
        }
        C21684gq c21684gq = (C21684gq) obj;
        return Intrinsics.m151739e(this.f152888a, c21684gq.f152888a) && Intrinsics.m151739e(this.f152889b, c21684gq.f152889b) && Intrinsics.m151739e(this.f152890c, c21684gq.f152890c);
    }

    public final int hashCode() {
        int iHashCode = this.f152888a.hashCode() * 31;
        C21528e8 c21528e8 = this.f152889b;
        int iHashCode2 = (iHashCode + (c21528e8 == null ? 0 : c21528e8.hashCode())) * 31;
        String str = this.f152890c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CoreAdInfo(adUnitId=" + this.f152888a + ", adSize=" + this.f152889b + ", data=" + this.f152890c + ")";
    }
}
