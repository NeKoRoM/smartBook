package com.yandex.mobile.ads.impl;

import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
final class ai1<E> extends yf0<E> {

    /* JADX INFO: renamed from: g */
    static final yf0<Object> f149962g = new ai1(0, new Object[0]);

    /* JADX INFO: renamed from: e */
    final transient Object[] f149963e;

    /* JADX INFO: renamed from: f */
    private final transient int f149964f;

    ai1(int i3, Object[] objArr) {
        this.f149963e = objArr;
        this.f149964f = i3;
    }

    @Override // com.yandex.mobile.ads.impl.yf0, com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: a */
    final int mo133994a(int i3, Object[] objArr) {
        System.arraycopy(this.f149963e, 0, objArr, i3, this.f149964f);
        return i3 + this.f149964f;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: c */
    final Object[] mo133995c() {
        return this.f149963e;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: d */
    final int mo133996d() {
        return this.f149964f;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: e */
    final int mo133997e() {
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: f */
    final boolean mo133998f() {
        return false;
    }

    @Override // java.util.List
    public final E get(int i3) {
        ud1.m141396a(i3, this.f149964f);
        E e3 = (E) this.f149963e[i3];
        Objects.requireNonNull(e3);
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f149964f;
    }
}
