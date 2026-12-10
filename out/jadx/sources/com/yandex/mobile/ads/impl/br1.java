package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes12.dex */
final class br1 extends cr1.AbstractC21426d<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Set f150610b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Set f150611c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    br1(ag0 ag0Var, ag0 ag0Var2) {
        super();
        this.f150610b = ag0Var;
        this.f150611c = ag0Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.f150610b.contains(obj) && this.f150611c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        return this.f150610b.containsAll(collection) && this.f150611c.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f150611c, this.f150610b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ar1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f150610b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (this.f150611c.contains(it.next())) {
                i3++;
            }
        }
        return i3;
    }
}
