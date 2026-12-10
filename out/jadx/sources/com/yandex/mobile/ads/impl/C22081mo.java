package com.yandex.mobile.ads.impl;

import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mo */
/* JADX INFO: loaded from: classes11.dex */
final class C22081mo<T> extends m91<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b */
    final Comparator<T> f155604b;

    C22081mo(Comparator<T> comparator) {
        this.f155604b = (Comparator) ud1.m141394a(comparator);
    }

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return this.f155604b.compare(t2, t3);
    }

    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C22081mo) {
            return this.f155604b.equals(((C22081mo) obj).f155604b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f155604b.hashCode();
    }

    public final String toString() {
        return this.f155604b.toString();
    }
}
