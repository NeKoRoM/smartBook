package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class pi1 {

    /* JADX INFO: renamed from: b */
    public static final pi1 f156759b = new pi1(false);

    /* JADX INFO: renamed from: a */
    public final boolean f156760a;

    public pi1(boolean z2) {
        this.f156760a = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pi1.class == obj.getClass() && this.f156760a == ((pi1) obj).f156760a;
    }

    public final int hashCode() {
        return !this.f156760a ? 1 : 0;
    }
}
