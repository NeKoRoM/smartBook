package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableSortedMap<K, V> extends ImmutableSortedMapFauxverideShim<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: renamed from: j */
    private static final Comparator f86772j = Ordering.m80903f();

    /* JADX INFO: renamed from: k */
    private static final ImmutableSortedMap f86773k = new ImmutableSortedMap(ImmutableSortedSet.m80367P(Ordering.m80903f()), ImmutableList.m80208z());

    /* JADX INFO: renamed from: g */
    private final transient RegularImmutableSortedSet f86774g;

    /* JADX INFO: renamed from: h */
    private final transient ImmutableList f86775h;

    /* JADX INFO: renamed from: i */
    private transient ImmutableSortedMap f86776i;

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableSortedMap$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C111211 implements Comparator<Map.Entry<Object, Object>> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Comparator f86777b;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry entry, Map.Entry entry2) {
            Objects.requireNonNull(entry);
            Objects.requireNonNull(entry2);
            return this.f86777b.compare(entry.getKey(), entry2.getKey());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder<K, V> extends ImmutableMap.Builder<K, V> {

        /* JADX INFO: renamed from: f */
        private transient Object[] f86780f;

        /* JADX INFO: renamed from: g */
        private transient Object[] f86781g;

        /* JADX INFO: renamed from: h */
        private final Comparator f86782h;

        /* JADX INFO: renamed from: e */
        private void m80347e(int i3) {
            Object[] objArr = this.f86780f;
            if (i3 > objArr.length) {
                int iM80191d = ImmutableCollection.Builder.m80191d(objArr.length, i3);
                this.f86780f = Arrays.copyOf(this.f86780f, iM80191d);
                this.f86781g = Arrays.copyOf(this.f86781g, iM80191d);
            }
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMap mo80167a() {
            return mo80169d();
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final ImmutableSortedMap mo80168c() {
            throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMap mo80169d() {
            int i3 = this.f86695c;
            if (i3 == 0) {
                return ImmutableSortedMap.m80328B(this.f86782h);
            }
            if (i3 == 1) {
                Comparator comparator = this.f86782h;
                Object obj = this.f86780f[0];
                Objects.requireNonNull(obj);
                Object obj2 = this.f86781g[0];
                Objects.requireNonNull(obj2);
                return ImmutableSortedMap.m80331I(comparator, obj, obj2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f86780f, i3);
            Arrays.sort(objArrCopyOf, this.f86782h);
            Object[] objArr = new Object[this.f86695c];
            for (int i4 = 0; i4 < this.f86695c; i4++) {
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    if (this.f86782h.compare(objArrCopyOf[i5], objArrCopyOf[i4]) == 0) {
                        String strValueOf = String.valueOf(objArrCopyOf[i5]);
                        String strValueOf2 = String.valueOf(objArrCopyOf[i4]);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
                        sb.append("keys required to be distinct but compared as equal: ");
                        sb.append(strValueOf);
                        sb.append(" and ");
                        sb.append(strValueOf2);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
                Object obj3 = this.f86780f[i4];
                Objects.requireNonNull(obj3);
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.f86782h);
                Object obj4 = this.f86781g[i4];
                Objects.requireNonNull(obj4);
                objArr[iBinarySearch] = obj4;
            }
            return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.m80200m(objArrCopyOf), this.f86782h), ImmutableList.m80200m(objArr));
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder mo80170g(Object obj, Object obj2) {
            m80347e(this.f86695c + 1);
            CollectPreconditions.m79767a(obj, obj2);
            Object[] objArr = this.f86780f;
            int i3 = this.f86695c;
            objArr[i3] = obj;
            this.f86781g[i3] = obj2;
            this.f86695c = i3 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder mo80171h(Map.Entry entry) {
            super.mo80171h(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder mo80172i(Iterable iterable) {
            super.mo80172i(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder mo80173j(Map map) {
            super.mo80173j(map);
            return this;
        }
    }

    private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
    }

    ImmutableSortedMap(RegularImmutableSortedSet regularImmutableSortedSet, ImmutableList immutableList) {
        this(regularImmutableSortedSet, immutableList, null);
    }

    ImmutableSortedMap(RegularImmutableSortedSet regularImmutableSortedSet, ImmutableList immutableList, ImmutableSortedMap immutableSortedMap) {
        this.f86774g = regularImmutableSortedSet;
        this.f86775h = immutableList;
        this.f86776i = immutableSortedMap;
    }

    /* JADX INFO: renamed from: B */
    static ImmutableSortedMap m80328B(Comparator comparator) {
        return Ordering.m80903f().equals(comparator) ? m80330H() : new ImmutableSortedMap(ImmutableSortedSet.m80367P(comparator), ImmutableList.m80208z());
    }

    /* JADX INFO: renamed from: C */
    private ImmutableSortedMap m80329C(int i3, int i4) {
        if (i3 == 0 && i4 == size()) {
            return this;
        }
        return i3 == i4 ? m80328B(comparator()) : new ImmutableSortedMap(this.f86774g.m80973g0(i3, i4), this.f86775h.subList(i3, i4));
    }

    /* JADX INFO: renamed from: H */
    public static ImmutableSortedMap m80330H() {
        return f86773k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static ImmutableSortedMap m80331I(Comparator comparator, Object obj, Object obj2) {
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.m80194A(obj), (Comparator) Preconditions.m79303q(comparator)), ImmutableList.m80194A(obj2));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap descendingMap() {
        ImmutableSortedMap immutableSortedMap = this.f86776i;
        if (immutableSortedMap == null) {
            return isEmpty() ? m80328B(Ordering.m80902b(comparator()).mo79730m()) : new ImmutableSortedMap((RegularImmutableSortedSet) this.f86774g.descendingSet(), this.f86775h.mo80209F(), this);
        }
        return immutableSortedMap;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap headMap(Object obj, boolean z2) {
        return m80329C(0, this.f86774g.m80974m0(Preconditions.m79303q(obj), z2));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet keySet() {
        return this.f86774g;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet navigableKeySet() {
        return this.f86774g;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        Preconditions.m79298l(comparator().compare(obj, obj2) <= 0, "expected fromKey <= toKey but %s > %s", obj, obj2);
        return headMap(obj2, z3).tailMap(obj, z2);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMap tailMap(Object obj, boolean z2) {
        return m80329C(this.f86774g.m80975n0(Preconditions.m79303q(obj), z2), size());
    }

    @Override // java.util.NavigableMap
    public Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return Maps.m80711y(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: d */
    ImmutableSet mo80238d() {
        return isEmpty() ? ImmutableSet.m80298A() : new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet
            @Override // com.google.common.collect.ImmutableMapEntrySet
            /* JADX INFO: renamed from: H */
            ImmutableMap mo80247H() {
                return ImmutableSortedMap.this;
            }

            @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
            /* JADX INFO: renamed from: k */
            public UnmodifiableIterator iterator() {
                return mo80015b().iterator();
            }

            @Override // com.google.common.collect.ImmutableSet
            /* JADX INFO: renamed from: y */
            ImmutableList mo80251y() {
                return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet.1
                    @Override // java.util.List
                    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                    public Map.Entry get(int i3) {
                        return new AbstractMap.SimpleImmutableEntry(ImmutableSortedMap.this.f86774g.mo80015b().get(i3), ImmutableSortedMap.this.f86775h.get(i3));
                    }

                    @Override // com.google.common.collect.ImmutableCollection
                    /* JADX INFO: renamed from: j */
                    boolean mo79766j() {
                        return true;
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                    public int size() {
                        return ImmutableSortedMap.this.size();
                    }
                };
            }
        };
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: f */
    ImmutableSet mo79973f() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo80015b().get(0);
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    public Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return Maps.m80711y(floorEntry(obj));
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: g */
    ImmutableCollection mo80162g() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        int iIndexOf = this.f86774g.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.f86775h.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    public Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return Maps.m80711y(higherEntry(obj));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    /* JADX INFO: renamed from: i */
    public ImmutableSet entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: k */
    boolean mo79969k() {
        return this.f86774g.mo79766j() || this.f86775h.mo79766j();
    }

    @Override // java.util.NavigableMap
    public Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().mo80015b().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    public Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return Maps.m80711y(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.f86775h.size();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    /* JADX INFO: renamed from: u */
    public ImmutableCollection values() {
        return this.f86775h;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet descendingKeySet() {
        return this.f86774g.descendingSet();
    }
}
