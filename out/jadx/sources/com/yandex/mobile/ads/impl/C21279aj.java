package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.aj */
/* JADX INFO: loaded from: classes11.dex */
public final class C21279aj {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final EnumC21747hq f149965a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ms1 f149966b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Map<String, String> f149967c;

    public C21279aj(@Nullable EnumC21747hq enumC21747hq, @Nullable ms1 ms1Var, @NotNull Map<String, String> parameters) {
        Intrinsics.m151744j(parameters, "parameters");
        this.f149965a = enumC21747hq;
        this.f149966b = ms1Var;
        this.f149967c = parameters;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final EnumC21747hq m134000a() {
        return this.f149965a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m134001b() {
        return this.f149967c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final ms1 m134002c() {
        return this.f149966b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21279aj)) {
            return false;
        }
        C21279aj c21279aj = (C21279aj) obj;
        return this.f149965a == c21279aj.f149965a && Intrinsics.m151739e(this.f149966b, c21279aj.f149966b) && Intrinsics.m151739e(this.f149967c, c21279aj.f149967c);
    }

    public final int hashCode() {
        EnumC21747hq enumC21747hq = this.f149965a;
        int iHashCode = (enumC21747hq == null ? 0 : enumC21747hq.hashCode()) * 31;
        ms1 ms1Var = this.f149966b;
        return this.f149967c.hashCode() + ((iHashCode + (ms1Var != null ? ms1Var.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "BidderTokenRequestData(adType=" + this.f149965a + ", sizeInfo=" + this.f149966b + ", parameters=" + this.f149967c + ")";
    }
}
