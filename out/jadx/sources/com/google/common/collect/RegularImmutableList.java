package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: g */
    static final ImmutableList f87193g = new RegularImmutableList(new Object[0], 0);

    /* JADX INFO: renamed from: d */
    final transient Object[] f87194d;

    /* JADX INFO: renamed from: f */
    private final transient int f87195f;

    RegularImmutableList(Object[] objArr, int i3) {
        this.f87194d = objArr;
        this.f87195f = i3;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        System.arraycopy(this.f87194d, 0, objArr, i3, this.f87195f);
        return i3 + this.f87195f;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: e */
    Object[] mo80182e() {
        return this.f87194d;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: f */
    int mo80183f() {
        return this.f87195f;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: g */
    int mo80184g() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i3) {
        Preconditions.m79301o(i3, this.f87195f);
        Object obj = this.f87194d[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f87195f;
    }
}
