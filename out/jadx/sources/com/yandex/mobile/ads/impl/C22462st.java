package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.st */
/* JADX INFO: loaded from: classes5.dex */
public final class C22462st {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f158486a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158487b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f158488c;

    public C22462st(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f158486a = str;
        this.f158487b = str2;
        this.f158488c = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m140867a() {
        return this.f158488c;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m140868b() {
        return this.f158487b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m140869c() {
        return this.f158486a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22462st)) {
            return false;
        }
        C22462st c22462st = (C22462st) obj;
        return Intrinsics.m151739e(this.f158486a, c22462st.f158486a) && Intrinsics.m151739e(this.f158487b, c22462st.f158487b) && Intrinsics.m151739e(this.f158488c, c22462st.f158488c);
    }

    public final int hashCode() {
        String str = this.f158486a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f158487b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f158488c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdNetworkSettingsData(pageId=" + this.f158486a + ", appReviewStatus=" + this.f158487b + ", appAdsTxt=" + this.f158488c + ")";
    }
}
