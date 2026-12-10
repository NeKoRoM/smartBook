package com.yandex.mobile.ads.impl;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class ci1<E> extends ag0<E> {

    /* JADX INFO: renamed from: i */
    private static final Object[] f151033i = null;

    /* JADX INFO: renamed from: j */
    static final ci1<Object> f151034j;

    /* JADX INFO: renamed from: d */
    final transient Object[] f151035d;

    /* JADX INFO: renamed from: e */
    private final transient int f151036e;

    /* JADX INFO: renamed from: f */
    final transient Object[] f151037f;

    /* JADX INFO: renamed from: g */
    private final transient int f151038g;

    /* JADX INFO: renamed from: h */
    private final transient int f151039h;

    static {
        Object[] objArr = new Object[0];
        f151034j = new ci1<>(objArr, 0, objArr, 0, 0);
    }

    ci1(Object[] objArr, int i3, Object[] objArr2, int i4, int i5) {
        this.f151035d = objArr;
        this.f151036e = i3;
        this.f151037f = objArr2;
        this.f151038g = i4;
        this.f151039h = i5;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: a */
    final int mo133994a(int i3, Object[] objArr) {
        System.arraycopy(this.f151035d, 0, objArr, i3, this.f151039h);
        return i3 + this.f151039h;
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: c */
    final Object[] mo133995c() {
        return this.f151035d;
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        Object[] objArr = this.f151037f;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM136632a = gb0.m136632a(obj.hashCode());
        while (true) {
            int i3 = iM136632a & this.f151038g;
            Object obj2 = objArr[i3];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM136632a = i3 + 1;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: d */
    final int mo133996d() {
        return this.f151039h;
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

    @Override // com.yandex.mobile.ads.impl.ag0
    /* JADX INFO: renamed from: g */
    final yf0<E> mo133949g() {
        return yf0.m143221b(this.f151039h, this.f151035d);
    }

    @Override // com.yandex.mobile.ads.impl.ag0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f151036e;
    }

    @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final z02<E> iterator() {
        return mo133948b().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f151039h;
    }
}
