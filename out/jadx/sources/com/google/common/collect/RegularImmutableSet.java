package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableSet<E> extends ImmutableSet<E> {

    /* JADX INFO: renamed from: j */
    private static final Object[] f87215j;

    /* JADX INFO: renamed from: k */
    static final RegularImmutableSet f87216k;

    /* JADX INFO: renamed from: d */
    final transient Object[] f87217d;

    /* JADX INFO: renamed from: f */
    private final transient int f87218f;

    /* JADX INFO: renamed from: g */
    final transient Object[] f87219g;

    /* JADX INFO: renamed from: h */
    private final transient int f87220h;

    /* JADX INFO: renamed from: i */
    private final transient int f87221i;

    static {
        Object[] objArr = new Object[0];
        f87215j = objArr;
        f87216k = new RegularImmutableSet(objArr, 0, objArr, 0, 0);
    }

    RegularImmutableSet(Object[] objArr, int i3, Object[] objArr2, int i4, int i5) {
        this.f87217d = objArr;
        this.f87218f = i3;
        this.f87219g = objArr2;
        this.f87220h = i4;
        this.f87221i = i5;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f87219g;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM80159d = Hashing.m80159d(obj);
        while (true) {
            int i3 = iM80159d & this.f87220h;
            Object obj2 = objArr[i3];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM80159d = i3 + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        System.arraycopy(this.f87217d, 0, objArr, i3, this.f87221i);
        return i3 + this.f87221i;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: e */
    Object[] mo80182e() {
        return this.f87217d;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: f */
    int mo80183f() {
        return this.f87221i;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: g */
    int mo80184g() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f87218f;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return mo80015b().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f87221i;
    }

    @Override // com.google.common.collect.ImmutableSet
    /* JADX INFO: renamed from: y */
    ImmutableList mo80251y() {
        return ImmutableList.m80201n(this.f87217d, this.f87221i);
    }

    @Override // com.google.common.collect.ImmutableSet
    /* JADX INFO: renamed from: z */
    boolean mo80016z() {
        return true;
    }
}
