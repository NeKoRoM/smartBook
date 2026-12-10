package com.yandex.mobile.ads.impl;

import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
final class cl1 extends m91<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: b */
    static final cl1 f151062b = new cl1();
    private static final long serialVersionUID = 0;

    private cl1() {
    }

    private Object readResolve() {
        return f151062b;
    }

    @Override // com.yandex.mobile.ads.impl.m91
    /* JADX INFO: renamed from: b */
    public final <S extends Comparable<?>> m91<S> mo134965b() {
        return w61.f160426b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
