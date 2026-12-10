package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {

    /* JADX INFO: renamed from: i */
    static final RegularImmutableMultiset f87210i = new RegularImmutableMultiset(ObjectCountHashMap.m80868b());

    /* JADX INFO: renamed from: f */
    final transient ObjectCountHashMap f87211f;

    /* JADX INFO: renamed from: g */
    private final transient int f87212g;

    /* JADX INFO: renamed from: h */
    private transient ImmutableSet f87213h;

    /* JADX INFO: loaded from: classes.dex */
    private final class ElementSet extends IndexedImmutableSet<E> {
        private ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        Object get(int i3) {
            return RegularImmutableMultiset.this.f87211f.m80884i(i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.f87211f.m80878C();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @GwtIncompatible
    private static class SerializedForm implements Serializable {
    }

    RegularImmutableMultiset(ObjectCountHashMap objectCountHashMap) {
        this.f87211f = objectCountHashMap;
        long jM80885k = 0;
        for (int i3 = 0; i3 < objectCountHashMap.m80878C(); i3++) {
            jM80885k += (long) objectCountHashMap.m80885k(i3);
        }
        this.f87212g = Ints.m81719m(jM80885k);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        return this.f87211f.m80882f(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: o */
    public ImmutableSet mo79697i() {
        ImmutableSet immutableSet = this.f87213h;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.f87213h = elementSet;
        return elementSet;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: s */
    Multiset.Entry mo79981s(int i3) {
        return this.f87211f.m80883g(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return this.f87212g;
    }
}
