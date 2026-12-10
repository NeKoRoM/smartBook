package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C22488t8 {

    /* JADX INFO: renamed from: a */
    private final boolean f158695a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158696b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f158697c;

    public C22488t8(@NotNull String token, @NotNull String advertiserInfo, boolean z2) {
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(advertiserInfo, "advertiserInfo");
        this.f158695a = z2;
        this.f158696b = token;
        this.f158697c = advertiserInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141027a() {
        return this.f158697c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m141028b() {
        return this.f158695a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m141029c() {
        return this.f158696b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22488t8)) {
            return false;
        }
        C22488t8 c22488t8 = (C22488t8) obj;
        return this.f158695a == c22488t8.f158695a && Intrinsics.m151739e(this.f158696b, c22488t8.f158696b) && Intrinsics.m151739e(this.f158697c, c22488t8.f158697c);
    }

    public final int hashCode() {
        return this.f158697c.hashCode() + C22159o3.m139341a(this.f158696b, AbstractC0536a.m3176a(this.f158695a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "AdTuneInfo(shouldShow=" + this.f158695a + ", token=" + this.f158696b + ", advertiserInfo=" + this.f158697c + ")";
    }
}
