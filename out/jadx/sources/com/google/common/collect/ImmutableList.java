package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: c */
    private static final UnmodifiableListIterator f86682c = new Itr(RegularImmutableList.f87193g, 0);

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        public Builder() {
            this(4);
        }

        Builder(int i3) {
            super(i3);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Builder mo80186a(Object obj) {
            super.mo80186a(obj);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder m80215j(Object... objArr) {
            super.m80189f(objArr);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder m80216k(Iterable iterable) {
            super.mo80187b(iterable);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m80217l(Iterator it) {
            super.m80192c(it);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public ImmutableList m80218m() {
            this.f86676c = true;
            return ImmutableList.m80201n(this.f86674a, this.f86675b);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class Itr<E> extends AbstractIndexedListIterator<E> {

        /* JADX INFO: renamed from: d */
        private final ImmutableList f86683d;

        Itr(ImmutableList immutableList, int i3) {
            super(immutableList.size(), i3);
            this.f86683d = immutableList;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        /* JADX INFO: renamed from: a */
        protected Object mo79609a(int i3) {
            return this.f86683d.get(i3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class ReverseImmutableList<E> extends ImmutableList<E> {

        /* JADX INFO: renamed from: d */
        private final transient ImmutableList f86684d;

        ReverseImmutableList(ImmutableList immutableList) {
            this.f86684d = immutableList;
        }

        /* JADX INFO: renamed from: L */
        private int m80219L(int i3) {
            return (size() - 1) - i3;
        }

        /* JADX INFO: renamed from: M */
        private int m80220M(int i3) {
            return size() - i3;
        }

        @Override // com.google.common.collect.ImmutableList
        /* JADX INFO: renamed from: F */
        public ImmutableList mo80209F() {
            return this.f86684d;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public ImmutableList subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            return this.f86684d.subList(m80220M(i4), m80220M(i3)).mo80209F();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f86684d.contains(obj);
        }

        @Override // java.util.List
        public Object get(int i3) {
            Preconditions.m79301o(i3, size());
            return this.f86684d.get(m80219L(i3));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f86684d.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m80219L(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return this.f86684d.mo79766j();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f86684d.indexOf(obj);
            if (iIndexOf >= 0) {
                return m80219L(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i3) {
            return super.listIterator(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86684d.size();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class SerializedForm implements Serializable {
    }

    /* JADX INFO: loaded from: classes8.dex */
    class SubList extends ImmutableList<E> {

        /* JADX INFO: renamed from: d */
        final transient int f86685d;

        /* JADX INFO: renamed from: f */
        final transient int f86686f;

        SubList(int i3, int i4) {
            this.f86685d = i3;
            this.f86686f = i4;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* JADX INFO: renamed from: H */
        public ImmutableList subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, this.f86686f);
            ImmutableList immutableList = ImmutableList.this;
            int i5 = this.f86685d;
            return immutableList.subList(i3 + i5, i4 + i5);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: e */
        Object[] mo80182e() {
            return ImmutableList.this.mo80182e();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: f */
        int mo80183f() {
            return ImmutableList.this.mo80184g() + this.f86685d + this.f86686f;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: g */
        int mo80184g() {
            return ImmutableList.this.mo80184g() + this.f86685d;
        }

        @Override // java.util.List
        public Object get(int i3) {
            Preconditions.m79301o(i3, this.f86686f);
            return ImmutableList.this.get(i3 + this.f86685d);
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i3) {
            return super.listIterator(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86686f;
        }
    }

    ImmutableList() {
    }

    /* JADX INFO: renamed from: A */
    public static ImmutableList m80194A(Object obj) {
        return m80203p(obj);
    }

    /* JADX INFO: renamed from: B */
    public static ImmutableList m80195B(Object obj, Object obj2) {
        return m80203p(obj, obj2);
    }

    /* JADX INFO: renamed from: C */
    public static ImmutableList m80196C(Object obj, Object obj2, Object obj3) {
        return m80203p(obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: D */
    public static ImmutableList m80197D(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m80203p(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: E */
    public static ImmutableList m80198E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return m80203p(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    /* JADX INFO: renamed from: G */
    public static ImmutableList m80199G(Comparator comparator, Iterable iterable) {
        Preconditions.m79303q(comparator);
        Object[] objArrM80402r = Iterables.m80402r(iterable);
        ObjectArrays.m80857b(objArrM80402r);
        Arrays.sort(objArrM80402r, comparator);
        return m80200m(objArrM80402r);
    }

    /* JADX INFO: renamed from: m */
    static ImmutableList m80200m(Object[] objArr) {
        return m80201n(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: n */
    static ImmutableList m80201n(Object[] objArr, int i3) {
        return i3 == 0 ? m80208z() : new RegularImmutableList(objArr, i3);
    }

    /* JADX INFO: renamed from: o */
    public static Builder m80202o() {
        return new Builder();
    }

    /* JADX INFO: renamed from: p */
    private static ImmutableList m80203p(Object... objArr) {
        return m80200m(ObjectArrays.m80857b(objArr));
    }

    /* JADX INFO: renamed from: s */
    public static ImmutableList m80204s(Iterable iterable) {
        Preconditions.m79303q(iterable);
        return iterable instanceof Collection ? m80205u((Collection) iterable) : m80206v(iterable.iterator());
    }

    /* JADX INFO: renamed from: u */
    public static ImmutableList m80205u(Collection collection) {
        if (!(collection instanceof ImmutableCollection)) {
            return m80203p(collection.toArray());
        }
        ImmutableList immutableListMo80015b = ((ImmutableCollection) collection).mo80015b();
        return immutableListMo80015b.mo79766j() ? m80200m(immutableListMo80015b.toArray()) : immutableListMo80015b;
    }

    /* JADX INFO: renamed from: v */
    public static ImmutableList m80206v(Iterator it) {
        if (!it.hasNext()) {
            return m80208z();
        }
        Object next = it.next();
        return !it.hasNext() ? m80194A(next) : new Builder().mo80186a(next).m80217l(it).m80218m();
    }

    /* JADX INFO: renamed from: w */
    public static ImmutableList m80207w(Object[] objArr) {
        return objArr.length == 0 ? m80208z() : m80203p((Object[]) objArr.clone());
    }

    /* JADX INFO: renamed from: z */
    public static ImmutableList m80208z() {
        return RegularImmutableList.f87193g;
    }

    /* JADX INFO: renamed from: F */
    public ImmutableList mo80209F() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: H */
    public ImmutableList subList(int i3, int i4) {
        Preconditions.m79308v(i3, i4, size());
        int i5 = i4 - i3;
        if (i5 == size()) {
            return this;
        }
        return i5 == 0 ? m80208z() : m80211I(i3, i4);
    }

    /* JADX INFO: renamed from: I */
    ImmutableList m80211I(int i3, int i4) {
        return new SubList(i3, i4 - i3);
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: b */
    public final ImmutableList mo80015b() {
        return this;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i3 + i4] = get(i4);
        }
        return i3 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return Lists.m80507d(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i3 = 1;
        for (int i4 = 0; i4 < size; i4++) {
            i3 = ~(~((i3 * 31) + get(i4).hashCode()));
        }
        return i3;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.m80508e(this, obj);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.m80510g(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public UnmodifiableListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public UnmodifiableListIterator listIterator(int i3) {
        Preconditions.m79306t(i3, size());
        return isEmpty() ? f86682c : new Itr(this, i3);
    }
}
