package com.yandex.mobile.ads.impl;

import androidx.annotation.Dimension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e8 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21528e8 {

    /* JADX INFO: renamed from: a */
    private final int f151855a;

    /* JADX INFO: renamed from: b */
    private final int f151856b;

    public C21528e8(int i3, int i4) {
        this.f151855a = i3;
        this.f151856b = i4;
    }

    @Dimension
    /* JADX INFO: renamed from: a */
    public final int m135722a() {
        return this.f151856b;
    }

    @Dimension
    /* JADX INFO: renamed from: b */
    public final int m135723b() {
        return this.f151855a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21528e8)) {
            return false;
        }
        C21528e8 c21528e8 = (C21528e8) obj;
        return this.f151855a == c21528e8.f151855a && this.f151856b == c21528e8.f151856b;
    }

    public final int hashCode() {
        return this.f151856b + (this.f151855a * 31);
    }

    @NotNull
    public final String toString() {
        return "AdSize(width=" + this.f151855a + ", height=" + this.f151856b + ")";
    }
}
