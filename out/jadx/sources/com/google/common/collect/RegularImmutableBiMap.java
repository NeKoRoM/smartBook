package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* JADX INFO: renamed from: l */
    static final RegularImmutableBiMap f87187l = new RegularImmutableBiMap();

    /* JADX INFO: renamed from: g */
    private final transient Object f87188g;

    /* JADX INFO: renamed from: h */
    final transient Object[] f87189h;

    /* JADX INFO: renamed from: i */
    private final transient int f87190i;

    /* JADX INFO: renamed from: j */
    private final transient int f87191j;

    /* JADX INFO: renamed from: k */
    private final transient RegularImmutableBiMap f87192k;

    private RegularImmutableBiMap() {
        this.f87188g = null;
        this.f87189h = new Object[0];
        this.f87190i = 0;
        this.f87191j = 0;
        this.f87192k = this;
    }

    private RegularImmutableBiMap(Object obj, Object[] objArr, int i3, RegularImmutableBiMap regularImmutableBiMap) {
        this.f87188g = obj;
        this.f87189h = objArr;
        this.f87190i = 1;
        this.f87191j = i3;
        this.f87192k = regularImmutableBiMap;
    }

    RegularImmutableBiMap(Object[] objArr, int i3) {
        this.f87189h = objArr;
        this.f87191j = i3;
        this.f87190i = 0;
        int iM80308p = i3 >= 2 ? ImmutableSet.m80308p(i3) : 0;
        this.f87188g = RegularImmutableMap.m80965z(objArr, i3, iM80308p, 0);
        this.f87192k = new RegularImmutableBiMap(RegularImmutableMap.m80965z(objArr, i3, iM80308p, 1), objArr, i3, this);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: d */
    ImmutableSet mo80238d() {
        return new RegularImmutableMap.EntrySet(this, this.f87189h, this.f87190i, this.f87191j);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: f */
    ImmutableSet mo79973f() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.f87189h, this.f87190i, this.f87191j));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objM80961A = RegularImmutableMap.m80961A(this.f87188g, this.f87189h, this.f87191j, this.f87190i, obj);
        if (objM80961A == null) {
            return null;
        }
        return objM80961A;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: k */
    boolean mo79969k() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f87191j;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.BiMap
    /* JADX INFO: renamed from: x */
    public ImmutableBiMap mo79604n() {
        return this.f87192k;
    }
}
