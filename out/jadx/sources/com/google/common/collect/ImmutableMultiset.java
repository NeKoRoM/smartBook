package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {

    /* JADX INFO: renamed from: c */
    private transient ImmutableList f86729c;

    /* JADX INFO: renamed from: d */
    private transient ImmutableSet f86730d;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder<E> extends ImmutableCollection.Builder<E> {

        /* JADX INFO: renamed from: a */
        ObjectCountHashMap f86734a;

        /* JADX INFO: renamed from: b */
        boolean f86735b = false;

        /* JADX INFO: renamed from: c */
        boolean f86736c = false;

        Builder(int i3) {
            this.f86734a = ObjectCountHashMap.m80869c(i3);
        }

        /* JADX INFO: renamed from: i */
        static ObjectCountHashMap m80270i(Iterable iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).f87211f;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).f86413d;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder mo80186a(Object obj) {
            return mo80273g(obj, 1);
        }

        /* JADX INFO: renamed from: f */
        public Builder mo80272f(Iterable iterable) {
            Objects.requireNonNull(this.f86734a);
            if (iterable instanceof Multiset) {
                Multiset multisetM80825d = Multisets.m80825d(iterable);
                ObjectCountHashMap objectCountHashMapM80270i = m80270i(multisetM80825d);
                if (objectCountHashMapM80270i != null) {
                    ObjectCountHashMap objectCountHashMap = this.f86734a;
                    objectCountHashMap.m80880d(Math.max(objectCountHashMap.m80878C(), objectCountHashMapM80270i.m80878C()));
                    for (int iMo80881e = objectCountHashMapM80270i.mo80881e(); iMo80881e >= 0; iMo80881e = objectCountHashMapM80270i.mo80890s(iMo80881e)) {
                        mo80273g(objectCountHashMapM80270i.m80884i(iMo80881e), objectCountHashMapM80270i.m80885k(iMo80881e));
                    }
                } else {
                    Set setEntrySet = multisetM80825d.entrySet();
                    ObjectCountHashMap objectCountHashMap2 = this.f86734a;
                    objectCountHashMap2.m80880d(Math.max(objectCountHashMap2.m80878C(), setEntrySet.size()));
                    for (Multiset.Entry entry : multisetM80825d.entrySet()) {
                        mo80273g(entry.mo80032a(), entry.getCount());
                    }
                }
            } else {
                super.mo80187b(iterable);
            }
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder mo80273g(Object obj, int i3) {
            Objects.requireNonNull(this.f86734a);
            if (i3 == 0) {
                return this;
            }
            if (this.f86735b) {
                this.f86734a = new ObjectCountHashMap(this.f86734a);
                this.f86736c = false;
            }
            this.f86735b = false;
            Preconditions.m79303q(obj);
            ObjectCountHashMap objectCountHashMap = this.f86734a;
            objectCountHashMap.m80892u(obj, i3 + objectCountHashMap.m80882f(obj));
            return this;
        }

        /* JADX INFO: renamed from: h */
        public ImmutableMultiset mo80274h() {
            Objects.requireNonNull(this.f86734a);
            if (this.f86734a.m80878C() == 0) {
                return ImmutableMultiset.m80268u();
            }
            if (this.f86736c) {
                this.f86734a = new ObjectCountHashMap(this.f86734a);
                this.f86736c = false;
            }
            this.f86735b = true;
            return new RegularImmutableMultiset(this.f86734a);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
        private EntrySet() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Multiset.Entry get(int i3) {
            return ImmutableMultiset.this.mo79981s(i3);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return entry.getCount() > 0 && ImmutableMultiset.this.mo79679R1(entry.mo80032a()) == entry.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return ImmutableMultiset.this.mo79766j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.mo79697i().size();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    static class EntrySetSerializedForm<E> implements Serializable {
    }

    ImmutableMultiset() {
    }

    /* JADX INFO: renamed from: m */
    public static ImmutableMultiset m80266m(Iterable iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.mo79766j()) {
                return immutableMultiset;
            }
        }
        Builder builder = new Builder(Multisets.m80829h(iterable));
        builder.mo80272f(iterable);
        return builder.mo80274h();
    }

    /* JADX INFO: renamed from: n */
    private ImmutableSet m80267n() {
        return isEmpty() ? ImmutableSet.m80298A() : new EntrySet();
    }

    /* JADX INFO: renamed from: u */
    public static ImmutableMultiset m80268u() {
        return RegularImmutableMultiset.f87210i;
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: X0 */
    public final int mo79680X0(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: b */
    public ImmutableList mo80015b() {
        ImmutableList immutableList = this.f86729c;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListMo80015b = super.mo80015b();
        this.f86729c = immutableListMo80015b;
        return immutableListMo80015b;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return mo79679R1(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        UnmodifiableIterator it = entrySet().iterator();
        while (it.hasNext()) {
            Multiset.Entry entry = (Multiset.Entry) it.next();
            Arrays.fill(objArr, i3, entry.getCount() + i3, entry.mo80032a());
            i3 += entry.getCount();
        }
        return i3;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object obj) {
        return Multisets.m80827f(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return Sets.m80988f(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        final UnmodifiableIterator it = entrySet().iterator();
        return new UnmodifiableIterator<E>(this) { // from class: com.google.common.collect.ImmutableMultiset.1

            /* JADX INFO: renamed from: b */
            int f86731b;

            /* JADX INFO: renamed from: c */
            Object f86732c;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86731b > 0 || it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.f86731b <= 0) {
                    Multiset.Entry entry = (Multiset.Entry) it.next();
                    this.f86732c = entry.mo80032a();
                    this.f86731b = entry.getCount();
                }
                this.f86731b--;
                Object obj = this.f86732c;
                Objects.requireNonNull(obj);
                return obj;
            }
        };
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: o */
    public abstract ImmutableSet mo79697i();

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ImmutableSet entrySet() {
        ImmutableSet immutableSet = this.f86730d;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetM80267n = m80267n();
        this.f86730d = immutableSetM80267n;
        return immutableSetM80267n;
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: q */
    public final int mo79686q(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public final boolean mo79687r0(Object obj, int i3, int i4) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: s */
    abstract Multiset.Entry mo79981s(int i3);

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public final int mo79688w1(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }
}
