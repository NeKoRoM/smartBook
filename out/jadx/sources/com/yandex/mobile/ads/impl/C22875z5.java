package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z5 */
/* JADX INFO: loaded from: classes.dex */
public final class C22875z5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21586f6> f161800a;

    /* JADX INFO: renamed from: b */
    private final int f161801b;

    /* JADX INFO: renamed from: c */
    private final int f161802c;

    public C22875z5(int i3, int i4, @NotNull List items) {
        Intrinsics.m151744j(items, "items");
        this.f161800a = items;
        this.f161801b = i3;
        this.f161802c = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m143502a() {
        return this.f161801b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C21586f6> m143503b() {
        return this.f161800a;
    }

    /* JADX INFO: renamed from: c */
    public final int m143504c() {
        return this.f161802c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22875z5)) {
            return false;
        }
        C22875z5 c22875z5 = (C22875z5) obj;
        return Intrinsics.m151739e(this.f161800a, c22875z5.f161800a) && this.f161801b == c22875z5.f161801b && this.f161802c == c22875z5.f161802c;
    }

    public final int hashCode() {
        return this.f161802c + jr1.m137827a(this.f161801b, this.f161800a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "AdPod(items=" + this.f161800a + ", closableAdPosition=" + this.f161801b + ", rewardAdPosition=" + this.f161802c + ")";
    }
}
