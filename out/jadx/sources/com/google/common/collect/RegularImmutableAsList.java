package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class RegularImmutableAsList<E> extends ImmutableAsList<E> {

    /* JADX INFO: renamed from: d */
    private final ImmutableCollection f87185d;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f87186f;

    @Override // com.google.common.collect.ImmutableAsList
    /* JADX INFO: renamed from: L */
    ImmutableCollection mo80160L() {
        return this.f87185d;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        return this.f87186f.mo80181d(objArr, i3);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: e */
    Object[] mo80182e() {
        return this.f87186f.mo80182e();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: f */
    int mo80183f() {
        return this.f87186f.mo80183f();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: g */
    int mo80184g() {
        return this.f87186f.mo80184g();
    }

    @Override // java.util.List
    public Object get(int i3) {
        return this.f87186f.get(i3);
    }

    @Override // com.google.common.collect.ImmutableList, java.util.List
    /* JADX INFO: renamed from: y */
    public UnmodifiableListIterator listIterator(int i3) {
        return this.f87186f.listIterator(i3);
    }
}
