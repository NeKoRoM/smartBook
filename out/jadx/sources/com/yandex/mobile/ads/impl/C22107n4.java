package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n4 */
/* JADX INFO: loaded from: classes8.dex */
public final class C22107n4 {

    /* JADX INFO: renamed from: a */
    private final int f155790a;

    /* JADX INFO: renamed from: b */
    private final int f155791b;

    public C22107n4(int i3, int i4) {
        this.f155790a = i3;
        this.f155791b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m139023a() {
        return this.f155790a;
    }

    /* JADX INFO: renamed from: b */
    public final int m139024b() {
        return this.f155791b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22107n4)) {
            return false;
        }
        C22107n4 c22107n4 = (C22107n4) obj;
        return this.f155790a == c22107n4.f155790a && this.f155791b == c22107n4.f155791b;
    }

    public final int hashCode() {
        return this.f155791b + (this.f155790a * 31);
    }

    @NotNull
    public final String toString() {
        return "AdInfo(adGroupIndex=" + this.f155790a + ", adIndexInAdGroup=" + this.f155791b + ")";
    }
}
