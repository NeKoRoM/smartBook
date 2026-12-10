package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes12.dex */
final class ks1<E> extends ag0<E> {

    /* JADX INFO: renamed from: d */
    final transient E f154774d;

    ks1(E e3) {
        this.f154774d = (E) ud1.m141394a(e3);
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: a */
    final int mo133994a(int i3, Object[] objArr) {
        objArr[i3] = this.f154774d;
        return i3 + 1;
    }

    @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: b */
    public final yf0<E> mo133948b() {
        return yf0.m143217a(this.f154774d);
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.f154774d.equals(obj);
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: f */
    final boolean mo133998f() {
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ag0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f154774d.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.ag0, com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final z02<E> iterator() {
        return new wl0(this.f154774d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C14170v8.i.f104246d + this.f154774d.toString() + ']';
    }
}
