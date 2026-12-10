package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f159825a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f159826b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f159827c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f159828d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final List<String> f159829e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Map<String, String> f159830f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final bk1 f159831g;

    public v90(@NotNull String adUnitId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable bk1 bk1Var) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.f159825a = adUnitId;
        this.f159826b = str;
        this.f159827c = str2;
        this.f159828d = str3;
        this.f159829e = list;
        this.f159830f = map;
        this.f159831g = bk1Var;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) obj;
        return Intrinsics.m151739e(this.f159825a, v90Var.f159825a) && Intrinsics.m151739e(this.f159826b, v90Var.f159826b) && Intrinsics.m151739e(this.f159827c, v90Var.f159827c) && Intrinsics.m151739e(this.f159828d, v90Var.f159828d) && Intrinsics.m151739e(this.f159829e, v90Var.f159829e) && Intrinsics.m151739e(this.f159830f, v90Var.f159830f) && this.f159831g == v90Var.f159831g;
    }

    public final int hashCode() {
        int iHashCode = this.f159825a.hashCode() * 31;
        String str = this.f159826b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f159827c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f159828d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.f159829e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.f159830f;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        bk1 bk1Var = this.f159831g;
        return iHashCode6 + (bk1Var != null ? bk1Var.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "FullscreenCacheParams(adUnitId=" + this.f159825a + ", age=" + this.f159826b + ", gender=" + this.f159827c + ", contextQuery=" + this.f159828d + ", contextTags=" + this.f159829e + ", parameters=" + this.f159830f + ", preferredTheme=" + this.f159831g + ")";
    }
}
