package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import com.json.C14170v8;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: f */
    static final Map.Entry[] f86688f = new Map.Entry[0];

    /* JADX INFO: renamed from: b */
    private transient ImmutableSet f86689b;

    /* JADX INFO: renamed from: c */
    private transient ImmutableSet f86690c;

    /* JADX INFO: renamed from: d */
    private transient ImmutableCollection f86691d;

    @DoNotMock
    public static class Builder<K, V> {

        /* JADX INFO: renamed from: a */
        Comparator f86693a;

        /* JADX INFO: renamed from: b */
        Object[] f86694b;

        /* JADX INFO: renamed from: c */
        int f86695c;

        /* JADX INFO: renamed from: d */
        boolean f86696d;

        /* JADX INFO: renamed from: e */
        DuplicateKey f86697e;

        /* JADX INFO: loaded from: classes3.dex */
        static final class DuplicateKey {

            /* JADX INFO: renamed from: a */
            private final Object f86698a;

            /* JADX INFO: renamed from: b */
            private final Object f86699b;

            /* JADX INFO: renamed from: c */
            private final Object f86700c;

            DuplicateKey(Object obj, Object obj2, Object obj3) {
                this.f86698a = obj;
                this.f86699b = obj2;
                this.f86700c = obj3;
            }

            /* JADX INFO: renamed from: a */
            IllegalArgumentException m80246a() {
                String strValueOf = String.valueOf(this.f86698a);
                String strValueOf2 = String.valueOf(this.f86699b);
                String strValueOf3 = String.valueOf(this.f86698a);
                String strValueOf4 = String.valueOf(this.f86700c);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
                sb.append("Multiple entries with same key: ");
                sb.append(strValueOf);
                sb.append(C14170v8.i.f104242b);
                sb.append(strValueOf2);
                sb.append(" and ");
                sb.append(strValueOf3);
                sb.append(C14170v8.i.f104242b);
                sb.append(strValueOf4);
                return new IllegalArgumentException(sb.toString());
            }
        }

        public Builder() {
            this(4);
        }

        Builder(int i3) {
            this.f86694b = new Object[i3 * 2];
            this.f86695c = 0;
            this.f86696d = false;
        }

        /* JADX INFO: renamed from: b */
        private ImmutableMap m80242b(boolean z2) {
            Object[] objArrM80244f;
            DuplicateKey duplicateKey;
            DuplicateKey duplicateKey2;
            if (z2 && (duplicateKey2 = this.f86697e) != null) {
                throw duplicateKey2.m80246a();
            }
            int length = this.f86695c;
            if (this.f86693a == null) {
                objArrM80244f = this.f86694b;
            } else {
                if (this.f86696d) {
                    this.f86694b = Arrays.copyOf(this.f86694b, length * 2);
                }
                objArrM80244f = this.f86694b;
                if (!z2) {
                    objArrM80244f = m80244f(objArrM80244f, this.f86695c);
                    if (objArrM80244f.length < this.f86694b.length) {
                        length = objArrM80244f.length >>> 1;
                    }
                }
                m80245k(objArrM80244f, length, this.f86693a);
            }
            this.f86696d = true;
            RegularImmutableMap regularImmutableMapM80963x = RegularImmutableMap.m80963x(length, objArrM80244f, this);
            if (!z2 || (duplicateKey = this.f86697e) == null) {
                return regularImmutableMapM80963x;
            }
            throw duplicateKey.m80246a();
        }

        /* JADX INFO: renamed from: e */
        private void m80243e(int i3) {
            int i4 = i3 * 2;
            Object[] objArr = this.f86694b;
            if (i4 > objArr.length) {
                this.f86694b = Arrays.copyOf(objArr, ImmutableCollection.Builder.m80191d(objArr.length, i4));
                this.f86696d = false;
            }
        }

        /* JADX INFO: renamed from: f */
        private Object[] m80244f(Object[] objArr, int i3) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i4 = i3 - 1; i4 >= 0; i4--) {
                Object obj = objArr[i4 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i4);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i3 - bitSet.cardinality()) * 2];
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3 * 2) {
                if (bitSet.get(i5 >>> 1)) {
                    i5 += 2;
                } else {
                    int i7 = i6 + 1;
                    int i8 = i5 + 1;
                    Object obj2 = objArr[i5];
                    Objects.requireNonNull(obj2);
                    objArr2[i6] = obj2;
                    i6 += 2;
                    i5 += 2;
                    Object obj3 = objArr[i8];
                    Objects.requireNonNull(obj3);
                    objArr2[i7] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: k */
        static void m80245k(Object[] objArr, int i3, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = i4 * 2;
                Object obj = objArr[i5];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i5 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i4] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i3, Ordering.m80902b(comparator).m80908k(Maps.m80683Y()));
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = i6 * 2;
                objArr[i7] = entryArr[i6].getKey();
                objArr[i7 + 1] = entryArr[i6].getValue();
            }
        }

        /* JADX INFO: renamed from: a */
        public ImmutableMap mo80167a() {
            return mo80169d();
        }

        /* JADX INFO: renamed from: c */
        public ImmutableMap mo80168c() {
            return m80242b(false);
        }

        /* JADX INFO: renamed from: d */
        public ImmutableMap mo80169d() {
            return m80242b(true);
        }

        /* JADX INFO: renamed from: g */
        public Builder mo80170g(Object obj, Object obj2) {
            m80243e(this.f86695c + 1);
            CollectPreconditions.m79767a(obj, obj2);
            Object[] objArr = this.f86694b;
            int i3 = this.f86695c;
            objArr[i3 * 2] = obj;
            objArr[(i3 * 2) + 1] = obj2;
            this.f86695c = i3 + 1;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder mo80171h(Map.Entry entry) {
            return mo80170g(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: i */
        public Builder mo80172i(Iterable iterable) {
            if (iterable instanceof Collection) {
                m80243e(this.f86695c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo80171h((Map.Entry) it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder mo80173j(Map map) {
            return mo80172i(map.entrySet());
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        IteratorBasedImmutableMap() {
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: d */
        ImmutableSet mo80238d() {
            return new ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                /* JADX INFO: renamed from: H */
                ImmutableMap mo80247H() {
                    return IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
                /* JADX INFO: renamed from: k */
                public UnmodifiableIterator iterator() {
                    return IteratorBasedImmutableMap.this.mo79974w();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: f */
        ImmutableSet mo79973f() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: g */
        ImmutableCollection mo80162g() {
            return new ImmutableMapValues(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        /* JADX INFO: renamed from: w */
        abstract UnmodifiableIterator mo79974w();
    }

    /* JADX INFO: loaded from: classes11.dex */
    private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ ImmutableMap f86702g;

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f86702g.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: f */
        ImmutableSet mo79973f() {
            return this.f86702g.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return this.f86702g.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: j */
        boolean mo80240j() {
            return this.f86702g.mo80240j();
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: k */
        boolean mo79969k() {
            return this.f86702g.mo79969k();
        }

        @Override // java.util.Map
        public int size() {
            return this.f86702g.size();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        /* JADX INFO: renamed from: w */
        UnmodifiableIterator mo79974w() {
            final UnmodifiableIterator it = this.f86702g.entrySet().iterator();
            return new UnmodifiableIterator<Map.Entry<K, ImmutableSet<V>>>(this) { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    final Map.Entry entry = (Map.Entry) it.next();
                    return new AbstractMapEntry<K, ImmutableSet<V>>(this) { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1.1
                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public ImmutableSet getValue() {
                            return ImmutableSet.m80299B(entry.getValue());
                        }

                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        public Object getKey() {
                            return entry.getKey();
                        }
                    };
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public ImmutableSet get(Object obj) {
            Object obj2 = this.f86702g.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.m80299B(obj2);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class SerializedForm<K, V> implements Serializable {
    }

    ImmutableMap() {
    }

    /* JADX INFO: renamed from: a */
    public static Builder m80231a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public static ImmutableMap m80232b(Iterable iterable) {
        Builder builder = new Builder(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        builder.mo80172i(iterable);
        return builder.mo80167a();
    }

    /* JADX INFO: renamed from: c */
    public static ImmutableMap m80233c(Map map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap immutableMap = (ImmutableMap) map;
            if (!immutableMap.mo79969k()) {
                return immutableMap;
            }
        }
        return m80232b(map.entrySet());
    }

    /* JADX INFO: renamed from: p */
    public static ImmutableMap m80234p() {
        return RegularImmutableMap.f87196j;
    }

    /* JADX INFO: renamed from: q */
    public static ImmutableMap m80235q(Object obj, Object obj2) {
        CollectPreconditions.m79767a(obj, obj2);
        return RegularImmutableMap.m80962w(1, new Object[]{obj, obj2});
    }

    /* JADX INFO: renamed from: r */
    public static ImmutableMap m80236r(Object obj, Object obj2, Object obj3, Object obj4) {
        CollectPreconditions.m79767a(obj, obj2);
        CollectPreconditions.m79767a(obj3, obj4);
        return RegularImmutableMap.m80962w(2, new Object[]{obj, obj2, obj3, obj4});
    }

    /* JADX INFO: renamed from: t */
    public static ImmutableMap m80237t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        CollectPreconditions.m79767a(obj, obj2);
        CollectPreconditions.m79767a(obj3, obj4);
        CollectPreconditions.m79767a(obj5, obj6);
        CollectPreconditions.m79767a(obj7, obj8);
        CollectPreconditions.m79767a(obj9, obj10);
        return RegularImmutableMap.m80962w(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    abstract ImmutableSet mo80238d();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return Maps.m80702p(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract ImmutableSet mo79973f();

    /* JADX INFO: renamed from: g */
    abstract ImmutableCollection mo80162g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return Sets.m80988f(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ImmutableSet entrySet() {
        ImmutableSet immutableSet = this.f86689b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetMo80238d = mo80238d();
        this.f86689b = immutableSetMo80238d;
        return immutableSetMo80238d;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    boolean mo80240j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    abstract boolean mo79969k();

    /* JADX INFO: renamed from: m */
    UnmodifiableIterator mo80193m() {
        final UnmodifiableIterator it = entrySet().iterator();
        return new UnmodifiableIterator<K>(this) { // from class: com.google.common.collect.ImmutableMap.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return ((Map.Entry) it.next()).getKey();
            }
        };
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ImmutableSet keySet() {
        ImmutableSet immutableSet = this.f86690c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetMo79973f = mo79973f();
        this.f86690c = immutableSetMo79973f;
        return immutableSetMo79973f;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.m80671M(this);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection values() {
        ImmutableCollection immutableCollection = this.f86691d;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection immutableCollectionMo80162g = mo80162g();
        this.f86691d = immutableCollectionMo80162g;
        return immutableCollectionMo80162g;
    }
}
