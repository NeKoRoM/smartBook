package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultimap<K, V> extends BaseImmutableMultimap<K, V> implements Serializable {

    /* JADX INFO: renamed from: g */
    final transient ImmutableMap f86712g;

    /* JADX INFO: renamed from: h */
    final transient int f86713h;

    /* JADX INFO: loaded from: classes7.dex */
    @DoNotMock
    public static class Builder<K, V> {

        /* JADX INFO: renamed from: a */
        final Map f86721a = Platform.m80918h();

        /* JADX INFO: renamed from: b */
        Comparator f86722b;

        /* JADX INFO: renamed from: c */
        Comparator f86723c;

        /* JADX INFO: renamed from: a */
        public ImmutableMultimap m80263a() {
            Collection collectionEntrySet = this.f86721a.entrySet();
            Comparator comparator = this.f86722b;
            if (comparator != null) {
                collectionEntrySet = Ordering.m80902b(comparator).m80907j().mo79729c(collectionEntrySet);
            }
            return ImmutableListMultimap.m80222B(collectionEntrySet, this.f86723c);
        }

        /* JADX INFO: renamed from: b */
        Collection mo80264b() {
            return new ArrayList();
        }

        /* JADX INFO: renamed from: c */
        public Builder m80265c(Object obj, Object obj2) {
            CollectPreconditions.m79767a(obj, obj2);
            Collection collection = (Collection) this.f86721a.get(obj);
            if (collection == null) {
                Map map = this.f86721a;
                Collection collectionMo80264b = mo80264b();
                map.put(obj, collectionMo80264b);
                collection = collectionMo80264b;
            }
            collection.add(obj2);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c */
        final ImmutableMultimap f86724c;

        EntryCollection(ImmutableMultimap immutableMultimap) {
            this.f86724c = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f86724c.mo79693y(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return this.f86724c.m80258t();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return this.f86724c.mo79637g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f86724c.size();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    static class FieldSettersHolder {

        /* JADX INFO: renamed from: a */
        static final Serialization.FieldSetter f86725a = Serialization.m80982a(ImmutableMultimap.class, "map");

        /* JADX INFO: renamed from: b */
        static final Serialization.FieldSetter f86726b = Serialization.m80982a(ImmutableMultimap.class, "size");
    }

    /* JADX INFO: loaded from: classes7.dex */
    class Keys extends ImmutableMultiset<K> {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ImmutableMultimap f86727f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            Collection collection = (Collection) this.f86727f.f86712g.get(obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f86727f.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public ImmutableSet mo79697i() {
            return this.f86727f.keySet();
        }

        @Override // com.google.common.collect.ImmutableMultiset
        /* JADX INFO: renamed from: s */
        Multiset.Entry mo79981s(int i3) {
            Map.Entry entry = (Map.Entry) this.f86727f.f86712g.entrySet().mo80015b().get(i3);
            return Multisets.m80828g(entry.getKey(), ((Collection) entry.getValue()).size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.f86727f.size();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    private static final class KeysSerializedForm implements Serializable {
    }

    private static final class Values<K, V> extends ImmutableCollection<V> {

        /* JADX INFO: renamed from: c */
        private final transient ImmutableMultimap f86728c;

        Values(ImmutableMultimap immutableMultimap) {
            this.f86728c = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f86728c.containsValue(obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: d */
        int mo80181d(Object[] objArr, int i3) {
            UnmodifiableIterator it = this.f86728c.f86712g.values().iterator();
            while (it.hasNext()) {
                i3 = ((ImmutableCollection) it.next()).mo80181d(objArr, i3);
            }
            return i3;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return this.f86728c.mo79638m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f86728c.size();
        }
    }

    ImmutableMultimap(ImmutableMap immutableMap, int i3) {
        this.f86712g = immutableMap;
        this.f86713h = i3;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: c */
    Map mo79633c() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f86712g.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: e */
    Set mo79635e() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ImmutableMap mo79621x() {
        return this.f86712g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection mo79634d() {
        return new EntryCollection(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection mo79636f() {
        return new Values(this);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection mo79632b() {
        return (ImmutableCollection) super.mo79632b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public UnmodifiableIterator mo79637g() {
        return new UnmodifiableIterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableMultimap.1

            /* JADX INFO: renamed from: b */
            final Iterator f86714b;

            /* JADX INFO: renamed from: c */
            Object f86715c = null;

            /* JADX INFO: renamed from: d */
            Iterator f86716d = Iterators.m80435m();

            {
                this.f86714b = ImmutableMultimap.this.f86712g.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                if (!this.f86716d.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f86714b.next();
                    this.f86715c = entry.getKey();
                    this.f86716d = ((ImmutableCollection) entry.getValue()).iterator();
                }
                Object obj = this.f86715c;
                Objects.requireNonNull(obj);
                return Maps.m80707u(obj, this.f86716d.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86716d.hasNext() || this.f86714b.hasNext();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: s */
    public abstract ImmutableCollection mo80227s(Object obj);

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f86713h;
    }

    /* JADX INFO: renamed from: t */
    boolean m80258t() {
        return this.f86712g.mo79969k();
    }

    @Override // com.google.common.collect.AbstractMultimap
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ImmutableSet keySet() {
        return this.f86712g.keySet();
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: v */
    public ImmutableCollection mo80228v(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public UnmodifiableIterator mo79638m() {
        return new UnmodifiableIterator<V>() { // from class: com.google.common.collect.ImmutableMultimap.2

            /* JADX INFO: renamed from: b */
            Iterator f86718b;

            /* JADX INFO: renamed from: c */
            Iterator f86719c = Iterators.m80435m();

            {
                this.f86718b = ImmutableMultimap.this.f86712g.values().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86719c.hasNext() || this.f86718b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!this.f86719c.hasNext()) {
                    this.f86719c = ((ImmutableCollection) this.f86718b.next()).iterator();
                }
                return this.f86719c.next();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo79693y(Object obj, Object obj2) {
        return super.mo79693y(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection values() {
        return (ImmutableCollection) super.values();
    }
}
