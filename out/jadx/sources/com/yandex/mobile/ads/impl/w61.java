package com.yandex.mobile.ads.impl;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class w61 extends m91<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: b */
    static final w61 f160426b = new w61();
    private static final long serialVersionUID = 0;

    private w61() {
    }

    private Object readResolve() {
        return f160426b;
    }

    @Override // com.yandex.mobile.ads.impl.m91
    /* JADX INFO: renamed from: b */
    public final <S extends Comparable<?>> m91<S> mo134965b() {
        return cl1.f151062b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
