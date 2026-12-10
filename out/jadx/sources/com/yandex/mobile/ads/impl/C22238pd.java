package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pd */
/* JADX INFO: loaded from: classes7.dex */
public final class C22238pd {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f156678a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f156679b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f156680c;

    public C22238pd(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f156678a = str;
        this.f156679b = str2;
        this.f156680c = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m139774a() {
        return this.f156679b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m139775b() {
        return this.f156680c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m139776c() {
        return this.f156678a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22238pd)) {
            return false;
        }
        C22238pd c22238pd = (C22238pd) obj;
        return Intrinsics.m151739e(this.f156678a, c22238pd.f156678a) && Intrinsics.m151739e(this.f156679b, c22238pd.f156679b) && Intrinsics.m151739e(this.f156680c, c22238pd.f156680c);
    }

    public final int hashCode() {
        String str = this.f156678a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f156679b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f156680c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "AppMetricaStartupParams(uuid=" + this.f156678a + ", deviceId=" + this.f156679b + ", getAdUrl=" + this.f156680c + ")";
    }
}
