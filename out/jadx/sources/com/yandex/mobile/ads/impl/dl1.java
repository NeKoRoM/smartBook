package com.yandex.mobile.ads.impl;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
final class dl1<T> extends m91<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b */
    final m91<? super T> f151602b;

    dl1(m91<? super T> m91Var) {
        this.f151602b = (m91) ud1.m141394a(m91Var);
    }

    @Override // com.yandex.mobile.ads.impl.m91
    /* JADX INFO: renamed from: b */
    public final <S extends T> m91<S> mo134965b() {
        return this.f151602b;
    }

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        return this.f151602b.compare(t3, t2);
    }

    @Override // java.util.Comparator
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dl1) {
            return this.f151602b.equals(((dl1) obj).f151602b);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f151602b.hashCode();
    }

    public final String toString() {
        return this.f151602b + ".reverse()";
    }
}
