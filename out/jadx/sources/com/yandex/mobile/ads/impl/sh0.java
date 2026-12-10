package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sh0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f158353a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158354b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f158355c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f158356d;

    public sh0(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f158353a = str;
        this.f158354b = str2;
        this.f158355c = str3;
        this.f158356d = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m140727a() {
        return this.f158353a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m140728b() {
        return this.f158355c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m140729c() {
        return this.f158354b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m140730d() {
        return this.f158356d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh0)) {
            return false;
        }
        sh0 sh0Var = (sh0) obj;
        return Intrinsics.m151739e(this.f158353a, sh0Var.f158353a) && Intrinsics.m151739e(this.f158354b, sh0Var.f158354b) && Intrinsics.m151739e(this.f158355c, sh0Var.f158355c) && Intrinsics.m151739e(this.f158356d, sh0Var.f158356d);
    }

    public final int hashCode() {
        String str = this.f158353a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f158354b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f158355c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f158356d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "InstreamAdInfo(adId=" + this.f158353a + ", creativeId=" + this.f158354b + ", bannerId=" + this.f158355c + ", data=" + this.f158356d + ")";
    }
}
