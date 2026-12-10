package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C22162o4 {

    /* JADX INFO: renamed from: a */
    private final int f156159a;

    /* JADX INFO: renamed from: b */
    private final int f156160b;

    public C22162o4(int i3, int i4) {
        this.f156159a = i3;
        this.f156160b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m139349a() {
        return this.f156159a;
    }

    /* JADX INFO: renamed from: b */
    public final int m139350b() {
        return this.f156160b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22162o4)) {
            return false;
        }
        C22162o4 c22162o4 = (C22162o4) obj;
        return this.f156159a == c22162o4.f156159a && this.f156160b == c22162o4.f156160b;
    }

    public final int hashCode() {
        return this.f156160b + (this.f156159a * 31);
    }

    @NotNull
    public final String toString() {
        return "AdInfo(adGroupIndex=" + this.f156159a + ", adIndexInAdGroup=" + this.f156160b + ")";
    }
}
