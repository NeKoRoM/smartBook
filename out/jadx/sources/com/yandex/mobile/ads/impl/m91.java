package com.yandex.mobile.ads.impl;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m91<T> implements Comparator<T> {
    protected m91() {
    }

    /* JADX INFO: renamed from: a */
    public static <C extends Comparable> m91<C> m138817a() {
        return w61.f160426b;
    }

    /* JADX INFO: renamed from: a */
    public static <T> m91<T> m138818a(Comparator<T> comparator) {
        return comparator instanceof m91 ? (m91) comparator : new C22081mo(comparator);
    }

    /* JADX INFO: renamed from: b */
    public <S extends T> m91<S> mo134965b() {
        return new dl1(this);
    }
}
