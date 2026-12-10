package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class StandardTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* JADX INFO: renamed from: d */
    final Map f87296d;

    /* JADX INFO: renamed from: f */
    final Supplier f87297f;

    /* JADX INFO: renamed from: g */
    private transient Set f87298g;

    /* JADX INFO: renamed from: h */
    private transient Map f87299h;

    /* JADX INFO: renamed from: i */
    private transient ColumnMap f87300i;

    /* JADX INFO: loaded from: classes13.dex */
    private class CellIterator implements Iterator<Table.Cell<R, C, V>> {

        /* JADX INFO: renamed from: b */
        final Iterator f87301b;

        /* JADX INFO: renamed from: c */
        Map.Entry f87302c;

        /* JADX INFO: renamed from: d */
        Iterator f87303d;

        private CellIterator() {
            this.f87301b = StandardTable.this.f87296d.entrySet().iterator();
            this.f87303d = Iterators.m80437o();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Table.Cell next() {
            if (!this.f87303d.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f87301b.next();
                this.f87302c = entry;
                this.f87303d = ((Map) entry.getValue()).entrySet().iterator();
            }
            Objects.requireNonNull(this.f87302c);
            Map.Entry entry2 = (Map.Entry) this.f87303d.next();
            return Tables.m81092c(this.f87302c.getKey(), entry2.getKey(), entry2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f87301b.hasNext() || this.f87303d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f87303d.remove();
            Map.Entry entry = this.f87302c;
            Objects.requireNonNull(entry);
            if (((Map) entry.getValue()).isEmpty()) {
                this.f87301b.remove();
                this.f87302c = null;
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class Column extends Maps.ViewCachingAbstractMap<R, V> {

        /* JADX INFO: renamed from: f */
        final Object f87305f;

        /* JADX INFO: loaded from: classes7.dex */
        private class EntrySet extends Sets.ImprovedAbstractSet<Map.Entry<R, V>> {
            private EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                Column.this.m81036d(Predicates.m79314b());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.m81031r(entry.getKey(), Column.this.f87305f, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                Column column = Column.this;
                return !StandardTable.this.mo80114q(column.f87305f);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new EntrySetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.m81027A(entry.getKey(), Column.this.f87305f, entry.getValue());
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return Column.this.m81036d(Predicates.m79322j(Predicates.m79319g(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<V> it = StandardTable.this.f87296d.values().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (((Map) it.next()).containsKey(Column.this.f87305f)) {
                        i3++;
                    }
                }
                return i3;
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        private class EntrySetIterator extends AbstractIterator<Map.Entry<R, V>> {

            /* JADX INFO: renamed from: d */
            final Iterator f87308d;

            private EntrySetIterator() {
                this.f87308d = StandardTable.this.f87296d.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo79611a() {
                while (this.f87308d.hasNext()) {
                    final Map.Entry entry = (Map.Entry) this.f87308d.next();
                    if (((Map) entry.getValue()).containsKey(Column.this.f87305f)) {
                        return new AbstractMapEntry<R, V>() { // from class: com.google.common.collect.StandardTable.Column.EntrySetIterator.1EntryImpl
                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public Object getKey() {
                                return entry.getKey();
                            }

                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public Object getValue() {
                                return ((Map) entry.getValue()).get(Column.this.f87305f);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public Object setValue(Object obj) {
                                return NullnessCasts.m80854a(((Map) entry.getValue()).put(Column.this.f87305f, Preconditions.m79303q(obj)));
                            }
                        };
                    }
                }
                return (Map.Entry) m79612b();
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        private class KeySet extends Maps.KeySet<R, V> {
            KeySet() {
                super(Column.this);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                Column column = Column.this;
                return StandardTable.this.mo79720b(obj, column.f87305f);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                Column column = Column.this;
                return StandardTable.this.mo80117y(obj, column.f87305f) != null;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return Column.this.m81036d(Maps.m80712z(Predicates.m79322j(Predicates.m79319g(collection))));
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        private class Values extends Maps.Values<R, V> {
            Values() {
                super(Column.this);
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && Column.this.m81036d(Maps.m80688b0(Predicates.m79318f(obj)));
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                return Column.this.m81036d(Maps.m80688b0(Predicates.m79319g(collection)));
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                return Column.this.m81036d(Maps.m80688b0(Predicates.m79322j(Predicates.m79319g(collection))));
            }
        }

        Column(Object obj) {
            this.f87305f = Preconditions.m79303q(obj);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        Set mo79644a() {
            return new EntrySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: b */
        Set mo79651h() {
            return new KeySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return new Values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo79720b(obj, this.f87305f);
        }

        /* JADX INFO: renamed from: d */
        boolean m81036d(Predicate predicate) {
            Iterator it = StandardTable.this.f87296d.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Map map = (Map) entry.getValue();
                Object obj = map.get(this.f87305f);
                if (obj != null && predicate.apply(Maps.m80707u(entry.getKey(), obj))) {
                    map.remove(this.f87305f);
                    if (map.isEmpty()) {
                        it.remove();
                    }
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return StandardTable.this.mo79723f(obj, this.f87305f);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return StandardTable.this.mo80116x(obj, this.f87305f, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return StandardTable.this.mo80117y(obj, this.f87305f);
        }
    }

    private class ColumnKeyIterator extends AbstractIterator<C> {

        /* JADX INFO: renamed from: d */
        final Map f87314d;

        /* JADX INFO: renamed from: f */
        final Iterator f87315f;

        /* JADX INFO: renamed from: g */
        Iterator f87316g;

        private ColumnKeyIterator() {
            this.f87314d = (Map) StandardTable.this.f87297f.get();
            this.f87315f = StandardTable.this.f87296d.values().iterator();
            this.f87316g = Iterators.m80435m();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: a */
        protected Object mo79611a() {
            while (true) {
                if (this.f87316g.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f87316g.next();
                    if (!this.f87314d.containsKey(entry.getKey())) {
                        this.f87314d.put(entry.getKey(), entry.getValue());
                        return entry.getKey();
                    }
                } else {
                    if (!this.f87315f.hasNext()) {
                        return m79612b();
                    }
                    this.f87316g = ((Map) this.f87315f.next()).entrySet().iterator();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class ColumnKeySet extends StandardTable<R, C, V>.TableSet<C> {
        private ColumnKeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return StandardTable.this.mo80114q(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return StandardTable.this.mo81034t();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z2 = false;
            if (obj == null) {
                return false;
            }
            Iterator<V> it = StandardTable.this.f87296d.values().iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (map.keySet().remove(obj)) {
                    if (map.isEmpty()) {
                        it.remove();
                    }
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            Preconditions.m79303q(collection);
            Iterator<V> it = StandardTable.this.f87296d.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (Iterators.m80415G(map.keySet().iterator(), collection)) {
                    if (map.isEmpty()) {
                        it.remove();
                    }
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            Preconditions.m79303q(collection);
            Iterator<V> it = StandardTable.this.f87296d.values().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (map.keySet().retainAll(collection)) {
                    if (map.isEmpty()) {
                        it.remove();
                    }
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.m80419K(iterator());
        }
    }

    private class ColumnMap extends Maps.ViewCachingAbstractMap<C, Map<R, V>> {

        /* JADX INFO: loaded from: classes13.dex */
        class ColumnMapEntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<C, Map<R, V>>> {
            ColumnMapEntrySet() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!StandardTable.this.mo80114q(entry.getKey())) {
                    return false;
                }
                Map map = ColumnMap.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m80697k(StandardTable.this.mo80113p(), new Function<C, Map<R, V>>() { // from class: com.google.common.collect.StandardTable.ColumnMap.ColumnMapEntrySet.1
                    @Override // com.google.common.base.Function
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Object obj) {
                        return StandardTable.this.mo80112o(obj);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.this.m81033z(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                Preconditions.m79303q(collection);
                return Sets.m80996n(this, collection.iterator());
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                Preconditions.m79303q(collection);
                boolean z2 = false;
                for (Object obj : Lists.m80514k(StandardTable.this.mo80113p().iterator())) {
                    if (!collection.contains(Maps.m80707u(obj, StandardTable.this.mo80112o(obj)))) {
                        StandardTable.this.m81033z(obj);
                        z2 = true;
                    }
                }
                return z2;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.mo80113p().size();
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        private class ColumnMapValues extends Maps.Values<C, Map<R, V>> {
            ColumnMapValues() {
                super(ColumnMap.this);
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry entry : ColumnMap.this.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        StandardTable.this.m81033z(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                Preconditions.m79303q(collection);
                boolean z2 = false;
                for (Object obj : Lists.m80514k(StandardTable.this.mo80113p().iterator())) {
                    if (collection.contains(StandardTable.this.mo80112o(obj))) {
                        StandardTable.this.m81033z(obj);
                        z2 = true;
                    }
                }
                return z2;
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                Preconditions.m79303q(collection);
                boolean z2 = false;
                for (Object obj : Lists.m80514k(StandardTable.this.mo80113p().iterator())) {
                    if (!collection.contains(StandardTable.this.mo80112o(obj))) {
                        StandardTable.this.m81033z(obj);
                        z2 = true;
                    }
                }
                return z2;
            }
        }

        private ColumnMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        public Set mo79644a() {
            return new ColumnMapEntrySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return new ColumnMapValues();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo80114q(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!StandardTable.this.mo80114q(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.mo80112o(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (StandardTable.this.mo80114q(obj)) {
                return StandardTable.this.m81033z(obj);
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return StandardTable.this.mo80113p();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class Row extends Maps.IteratorBasedAbstractMap<C, V> {

        /* JADX INFO: renamed from: b */
        final Object f87323b;

        /* JADX INFO: renamed from: c */
        Map f87324c;

        Row(Object obj) {
            this.f87323b = Preconditions.m79303q(obj);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            m81043d();
            Map map = this.f87324c;
            if (map == null) {
                return Iterators.m80437o();
            }
            final Iterator it = map.entrySet().iterator();
            return new Iterator<Map.Entry<C, V>>() { // from class: com.google.common.collect.StandardTable.Row.1
                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry next() {
                    return Row.this.m81044f((Map.Entry) it.next());
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    it.remove();
                    Row.this.mo81042c();
                }
            };
        }

        /* JADX INFO: renamed from: b */
        Map mo81041b() {
            return (Map) StandardTable.this.f87296d.get(this.f87323b);
        }

        /* JADX INFO: renamed from: c */
        void mo81042c() {
            m81043d();
            Map map = this.f87324c;
            if (map == null || !map.isEmpty()) {
                return;
            }
            StandardTable.this.f87296d.remove(this.f87323b);
            this.f87324c = null;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            m81043d();
            Map map = this.f87324c;
            if (map != null) {
                map.clear();
            }
            mo81042c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map map;
            m81043d();
            return (obj == null || (map = this.f87324c) == null || !Maps.m80668J(map, obj)) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        final void m81043d() {
            Map map = this.f87324c;
            if (map == null || (map.isEmpty() && StandardTable.this.f87296d.containsKey(this.f87323b))) {
                this.f87324c = mo81041b();
            }
        }

        /* JADX INFO: renamed from: f */
        Map.Entry m81044f(final Map.Entry entry) {
            return new ForwardingMapEntry<C, V>(this) { // from class: com.google.common.collect.StandardTable.Row.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79608I() {
                    return entry;
                }

                @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                public boolean equals(Object obj) {
                    return m80084C(obj);
                }

                @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                public Object setValue(Object obj) {
                    return super.setValue(Preconditions.m79303q(obj));
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Map map;
            m81043d();
            if (obj == null || (map = this.f87324c) == null) {
                return null;
            }
            return Maps.m80669K(map, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Preconditions.m79303q(obj);
            Preconditions.m79303q(obj2);
            Map map = this.f87324c;
            return (map == null || map.isEmpty()) ? StandardTable.this.mo80116x(this.f87323b, obj, obj2) : this.f87324c.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            m81043d();
            Map map = this.f87324c;
            if (map == null) {
                return null;
            }
            Object objM80670L = Maps.m80670L(map, obj);
            mo81042c();
            return objM80670L;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            m81043d();
            Map map = this.f87324c;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    class RowMap extends Maps.ViewCachingAbstractMap<R, Map<C, V>> {

        /* JADX INFO: loaded from: classes12.dex */
        class EntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<R, Map<C, V>>> {
            EntrySet() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && Collections2.m79778g(StandardTable.this.f87296d.entrySet(), entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m80697k(StandardTable.this.f87296d.keySet(), new Function<R, Map<C, V>>() { // from class: com.google.common.collect.StandardTable.RowMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Object obj) {
                        return StandardTable.this.mo80111B(obj);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && StandardTable.this.f87296d.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.f87296d.size();
            }
        }

        RowMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo80115s(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!StandardTable.this.mo80115s(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.mo80111B(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return (Map) StandardTable.this.f87296d.remove(obj);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private abstract class TableSet<T> extends Sets.ImprovedAbstractSet<T> {
        private TableSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            StandardTable.this.f87296d.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return StandardTable.this.f87296d.isEmpty();
        }
    }

    StandardTable(Map map, Supplier supplier) {
        this.f87296d = map;
        this.f87297f = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public boolean m81027A(Object obj, Object obj2, Object obj3) {
        if (!m81031r(obj, obj2, obj3)) {
            return false;
        }
        mo80117y(obj, obj2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public boolean m81031r(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(mo79723f(obj, obj2));
    }

    /* JADX INFO: renamed from: v */
    private Map m81032v(Object obj) {
        Map map = (Map) this.f87296d.get(obj);
        if (map != null) {
            return map;
        }
        Map map2 = (Map) this.f87297f.get();
        this.f87296d.put(obj, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public Map m81033z(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = this.f87296d.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object objRemove = ((Map) entry.getValue()).remove(obj);
            if (objRemove != null) {
                linkedHashMap.put(entry.getKey(), objRemove);
                if (((Map) entry.getValue()).isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: B */
    public Map mo80111B(Object obj) {
        return new Row(obj);
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: a */
    Iterator mo79719a() {
        return new CellIterator();
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: b */
    public boolean mo79720b(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.mo79720b(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public void clear() {
        this.f87296d.clear();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    public Map mo79740d() {
        Map map = this.f87299h;
        if (map != null) {
            return map;
        }
        Map mapMo81024u = mo81024u();
        this.f87299h = mapMo81024u;
        return mapMo81024u;
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: f */
    public Object mo79723f(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return super.mo79723f(obj, obj2);
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: g */
    public Map mo79741g() {
        ColumnMap columnMap = this.f87300i;
        if (columnMap != null) {
            return columnMap;
        }
        ColumnMap columnMap2 = new ColumnMap();
        this.f87300i = columnMap2;
        return columnMap2;
    }

    /* JADX INFO: renamed from: o */
    public Map mo80112o(Object obj) {
        return new Column(obj);
    }

    /* JADX INFO: renamed from: p */
    public Set mo80113p() {
        Set set = this.f87298g;
        if (set != null) {
            return set;
        }
        ColumnKeySet columnKeySet = new ColumnKeySet();
        this.f87298g = columnKeySet;
        return columnKeySet;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo80114q(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<V> it = this.f87296d.values().iterator();
        while (it.hasNext()) {
            if (Maps.m80668J((Map) it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo80115s(Object obj) {
        return obj != null && Maps.m80668J(this.f87296d, obj);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        Iterator<V> it = this.f87296d.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Map) it.next()).size();
        }
        return size;
    }

    /* JADX INFO: renamed from: t */
    Iterator mo81034t() {
        return new ColumnKeyIterator();
    }

    /* JADX INFO: renamed from: u */
    Map mo81024u() {
        return new RowMap();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: w */
    public Set mo79726w() {
        return super.mo79726w();
    }

    /* JADX INFO: renamed from: x */
    public Object mo80116x(Object obj, Object obj2, Object obj3) {
        Preconditions.m79303q(obj);
        Preconditions.m79303q(obj2);
        Preconditions.m79303q(obj3);
        return m81032v(obj).put(obj2, obj3);
    }

    /* JADX INFO: renamed from: y */
    public Object mo80117y(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) Maps.m80669K(this.f87296d, obj)) == null) {
            return null;
        }
        Object objRemove = map.remove(obj2);
        if (map.isEmpty()) {
            this.f87296d.remove(obj);
        }
        return objRemove;
    }
}
