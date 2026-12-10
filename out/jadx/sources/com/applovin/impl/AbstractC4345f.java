package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.applovin.impl.f */
/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractC4345f extends AbstractC4419h implements Serializable {

    /* JADX INFO: renamed from: d */
    private transient Map f54316d;

    /* JADX INFO: renamed from: f */
    private transient int f54317f;

    /* JADX INFO: renamed from: com.applovin.impl.f$a */
    /* JADX INFO: loaded from: classes.dex */
    class a extends c {
        a() {
            super();
        }

        @Override // com.applovin.impl.AbstractC4345f.c
        /* JADX INFO: renamed from: a */
        Object mo47726a(Object obj, Object obj2) {
            return obj2;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$b */
    private class b extends AbstractC5164uc.f {

        /* JADX INFO: renamed from: c */
        final transient Map f54319c;

        /* JADX INFO: renamed from: com.applovin.impl.f$b$a */
        /* JADX INFO: loaded from: classes6.dex */
        class a extends AbstractC5164uc.c {
            a() {
            }

            @Override // com.applovin.impl.AbstractC5164uc.c
            /* JADX INFO: renamed from: a */
            Map mo47729a() {
                return b.this;
            }

            @Override // com.applovin.impl.AbstractC5164uc.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return AbstractC4862q3.m50808a(b.this.f54319c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return b.this.new C28232b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractC4345f.this.m47718c(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes13.dex */
        class C28232b implements Iterator {

            /* JADX INFO: renamed from: a */
            final Iterator f54322a;

            /* JADX INFO: renamed from: b */
            Collection f54323b;

            C28232b() {
                this.f54322a = b.this.f54319c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f54322a.next();
                this.f54323b = (Collection) entry.getValue();
                return b.this.m47727a(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f54322a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC4819p3.m50634a(this.f54323b != null);
                this.f54322a.remove();
                AbstractC4345f.m47715b(AbstractC4345f.this, this.f54323b.size());
                this.f54323b.clear();
                this.f54323b = null;
            }
        }

        b(Map map) {
            this.f54319c = map;
        }

        /* JADX INFO: renamed from: a */
        Map.Entry m47727a(Map.Entry entry) {
            Object key = entry.getKey();
            return AbstractC5164uc.m52913a(key, AbstractC4345f.this.mo47402a(key, (Collection) entry.getValue()));
        }

        @Override // com.applovin.impl.AbstractC5164uc.f
        /* JADX INFO: renamed from: a */
        protected Set mo47728a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f54319c == AbstractC4345f.this.f54316d) {
                AbstractC4345f.this.clear();
            } else {
                AbstractC5237wb.m53439a((Iterator) new C28232b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return AbstractC5164uc.m52916b(this.f54319c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f54319c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection get(Object obj) {
            Collection collection = (Collection) AbstractC5164uc.m52918c(this.f54319c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC4345f.this.mo47402a(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f54319c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return AbstractC4345f.this.m48362e();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f54319c.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionMo47723g = AbstractC4345f.this.mo47723g();
            collectionMo47723g.addAll(collection);
            AbstractC4345f.m47715b(AbstractC4345f.this, collection.size());
            collection.clear();
            return collectionMo47723g;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f54319c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f54319c.toString();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$c */
    private abstract class c implements Iterator {

        /* JADX INFO: renamed from: a */
        final Iterator f54325a;

        /* JADX INFO: renamed from: b */
        Object f54326b = null;

        /* JADX INFO: renamed from: c */
        Collection f54327c = null;

        /* JADX INFO: renamed from: d */
        Iterator f54328d = AbstractC5237wb.m53446c();

        c() {
            this.f54325a = AbstractC4345f.this.f54316d.entrySet().iterator();
        }

        /* JADX INFO: renamed from: a */
        abstract Object mo47726a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f54325a.hasNext() || this.f54328d.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f54328d.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f54325a.next();
                this.f54326b = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f54327c = collection;
                this.f54328d = collection.iterator();
            }
            return mo47726a(this.f54326b, this.f54328d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f54328d.remove();
            if (this.f54327c.isEmpty()) {
                this.f54325a.remove();
            }
            AbstractC4345f.m47717c(AbstractC4345f.this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$d */
    /* JADX INFO: loaded from: classes4.dex */
    private class d extends AbstractC5164uc.d {

        /* JADX INFO: renamed from: com.applovin.impl.f$d$a */
        class a implements Iterator {

            /* JADX INFO: renamed from: a */
            Map.Entry f54331a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Iterator f54332b;

            a(Iterator it) {
                this.f54332b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f54332b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f54332b.next();
                this.f54331a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC4819p3.m50634a(this.f54331a != null);
                Collection collection = (Collection) this.f54331a.getValue();
                this.f54332b.remove();
                AbstractC4345f.m47715b(AbstractC4345f.this, collection.size());
                collection.clear();
                this.f54331a = null;
            }
        }

        d(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC5237wb.m53439a(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return m52923a().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m52923a().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m52923a().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(m52923a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Collection collection = (Collection) m52923a().remove(obj);
            if (collection != null) {
                int size = collection.size();
                collection.clear();
                AbstractC4345f.m47715b(AbstractC4345f.this, size);
                if (size > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$e */
    /* JADX INFO: loaded from: classes6.dex */
    class e extends h implements NavigableMap {
        e(NavigableMap navigableMap) {
            super(navigableMap);
        }

        /* JADX INFO: renamed from: a */
        Map.Entry m47731a(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo47723g = AbstractC4345f.this.mo47723g();
            collectionMo47723g.addAll((Collection) entry.getValue());
            it.remove();
            return AbstractC5164uc.m52913a(entry.getKey(), AbstractC4345f.this.mo47404c(collectionMo47723g));
        }

        @Override // com.applovin.impl.AbstractC4345f.h, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.applovin.impl.AbstractC4345f.h, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.applovin.impl.AbstractC4345f.h, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = mo47736d().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m47727a(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo47736d().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC4345f.this.new e(mo47736d().descendingMap());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.impl.AbstractC4345f.h
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo47735c() {
            return AbstractC4345f.this.new f(mo47736d());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.impl.AbstractC4345f.h
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo47736d() {
            return (NavigableMap) super.mo47736d();
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = mo47736d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m47727a(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = mo47736d().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m47727a(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo47736d().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return AbstractC4345f.this.new e(mo47736d().headMap(obj, z2));
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = mo47736d().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m47727a(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo47736d().higherKey(obj);
        }

        @Override // com.applovin.impl.AbstractC4345f.h, com.applovin.impl.AbstractC4345f.b, java.util.AbstractMap, java.util.Map
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = mo47736d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m47727a(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = mo47736d().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m47727a(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo47736d().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m47731a(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m47731a(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return AbstractC4345f.this.new e(mo47736d().subMap(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return AbstractC4345f.this.new e(mo47736d().tailMap(obj, z2));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$f */
    /* JADX INFO: loaded from: classes13.dex */
    class f extends i implements NavigableSet {
        f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // com.applovin.impl.AbstractC4345f.i, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.applovin.impl.AbstractC4345f.i, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.applovin.impl.AbstractC4345f.i, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.impl.AbstractC4345f.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo47742b() {
            return (NavigableMap) super.mo47742b();
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo47742b().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC4345f.this.new f(mo47742b().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo47742b().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return AbstractC4345f.this.new f(mo47742b().headMap(obj, z2));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo47742b().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo47742b().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return AbstractC5237wb.m53445c(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return AbstractC5237wb.m53445c(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return AbstractC4345f.this.new f(mo47742b().subMap(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return AbstractC4345f.this.new f(mo47742b().tailMap(obj, z2));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$g */
    /* JADX INFO: loaded from: classes8.dex */
    private class g extends k implements RandomAccess {
        g(Object obj, List list, j jVar) {
            super(obj, list, jVar);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$h */
    /* JADX INFO: loaded from: classes.dex */
    private class h extends b implements SortedMap {

        /* JADX INFO: renamed from: f */
        SortedSet f54337f;

        h(SortedMap sortedMap) {
            super(sortedMap);
        }

        /* JADX INFO: renamed from: c */
        SortedSet mo47735c() {
            return AbstractC4345f.this.new i(mo47736d());
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo47736d().comparator();
        }

        /* JADX INFO: renamed from: d */
        SortedMap mo47736d() {
            return (SortedMap) this.f54319c;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo47736d().firstKey();
        }

        public SortedMap headMap(Object obj) {
            return AbstractC4345f.this.new h(mo47736d().headMap(obj));
        }

        @Override // com.applovin.impl.AbstractC4345f.b, java.util.AbstractMap, java.util.Map
        public SortedSet keySet() {
            SortedSet sortedSet = this.f54337f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo47735c = mo47735c();
            this.f54337f = sortedSetMo47735c;
            return sortedSetMo47735c;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo47736d().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC4345f.this.new h(mo47736d().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return AbstractC4345f.this.new h(mo47736d().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$i */
    /* JADX INFO: loaded from: classes11.dex */
    private class i extends d implements SortedSet {
        i(SortedMap sortedMap) {
            super(sortedMap);
        }

        /* JADX INFO: renamed from: b */
        SortedMap mo47742b() {
            return (SortedMap) super.m52923a();
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo47742b().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo47742b().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return AbstractC4345f.this.new i(mo47742b().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo47742b().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC4345f.this.new i(mo47742b().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return AbstractC4345f.this.new i(mo47742b().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$j */
    /* JADX INFO: loaded from: classes5.dex */
    class j extends AbstractCollection {

        /* JADX INFO: renamed from: a */
        final Object f54340a;

        /* JADX INFO: renamed from: b */
        Collection f54341b;

        /* JADX INFO: renamed from: c */
        final j f54342c;

        /* JADX INFO: renamed from: d */
        final Collection f54343d;

        /* JADX INFO: renamed from: com.applovin.impl.f$j$a */
        /* JADX INFO: loaded from: classes3.dex */
        class a implements Iterator {

            /* JADX INFO: renamed from: a */
            final Iterator f54345a;

            /* JADX INFO: renamed from: b */
            final Collection f54346b;

            a() {
                Collection collection = j.this.f54341b;
                this.f54346b = collection;
                this.f54345a = AbstractC4345f.m47716b(collection);
            }

            a(Iterator it) {
                this.f54346b = j.this.f54341b;
                this.f54345a = it;
            }

            /* JADX INFO: renamed from: a */
            Iterator m47750a() {
                m47751b();
                return this.f54345a;
            }

            /* JADX INFO: renamed from: b */
            void m47751b() {
                j.this.m47748e();
                if (j.this.f54341b != this.f54346b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m47751b();
                return this.f54345a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m47751b();
                return this.f54345a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f54345a.remove();
                AbstractC4345f.m47717c(AbstractC4345f.this);
                j.this.m47749f();
            }
        }

        j(Object obj, Collection collection, j jVar) {
            this.f54340a = obj;
            this.f54341b = collection;
            this.f54342c = jVar;
            this.f54343d = jVar == null ? null : jVar.m47746c();
        }

        /* JADX INFO: renamed from: a */
        void m47744a() {
            j jVar = this.f54342c;
            if (jVar != null) {
                jVar.m47744a();
            } else {
                AbstractC4345f.this.f54316d.put(this.f54340a, this.f54341b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m47748e();
            boolean zIsEmpty = this.f54341b.isEmpty();
            boolean zAdd = this.f54341b.add(obj);
            if (zAdd) {
                AbstractC4345f.m47714b(AbstractC4345f.this);
                if (zIsEmpty) {
                    m47744a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f54341b.addAll(collection);
            if (zAddAll) {
                AbstractC4345f.m47710a(AbstractC4345f.this, this.f54341b.size() - size);
                if (size == 0) {
                    m47744a();
                }
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: b */
        j m47745b() {
            return this.f54342c;
        }

        /* JADX INFO: renamed from: c */
        Collection m47746c() {
            return this.f54341b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f54341b.clear();
            AbstractC4345f.m47715b(AbstractC4345f.this, size);
            m47749f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m47748e();
            return this.f54341b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m47748e();
            return this.f54341b.containsAll(collection);
        }

        /* JADX INFO: renamed from: d */
        Object m47747d() {
            return this.f54340a;
        }

        /* JADX INFO: renamed from: e */
        void m47748e() {
            Collection collection;
            j jVar = this.f54342c;
            if (jVar != null) {
                jVar.m47748e();
                if (this.f54342c.m47746c() != this.f54343d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f54341b.isEmpty() || (collection = (Collection) AbstractC4345f.this.f54316d.get(this.f54340a)) == null) {
                    return;
                }
                this.f54341b = collection;
            }
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m47748e();
            return this.f54341b.equals(obj);
        }

        /* JADX INFO: renamed from: f */
        void m47749f() {
            j jVar = this.f54342c;
            if (jVar != null) {
                jVar.m47749f();
            } else if (this.f54341b.isEmpty()) {
                AbstractC4345f.this.f54316d.remove(this.f54340a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            m47748e();
            return this.f54341b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m47748e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m47748e();
            boolean zRemove = this.f54341b.remove(obj);
            if (zRemove) {
                AbstractC4345f.m47717c(AbstractC4345f.this);
                m47749f();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f54341b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC4345f.m47710a(AbstractC4345f.this, this.f54341b.size() - size);
                m47749f();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Preconditions.checkNotNull(collection);
            int size = size();
            boolean zRetainAll = this.f54341b.retainAll(collection);
            if (zRetainAll) {
                AbstractC4345f.m47710a(AbstractC4345f.this, this.f54341b.size() - size);
                m47749f();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m47748e();
            return this.f54341b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m47748e();
            return this.f54341b.toString();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.f$k */
    /* JADX INFO: loaded from: classes2.dex */
    class k extends j implements List {

        /* JADX INFO: renamed from: com.applovin.impl.f$k$a */
        /* JADX INFO: loaded from: classes8.dex */
        private class a extends j.a implements ListIterator {
            a() {
                super();
            }

            public a(int i3) {
                super(k.this.m47752g().listIterator(i3));
            }

            /* JADX INFO: renamed from: c */
            private ListIterator m47753c() {
                return (ListIterator) m47750a();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = k.this.isEmpty();
                m47753c().add(obj);
                AbstractC4345f.m47714b(AbstractC4345f.this);
                if (zIsEmpty) {
                    k.this.m47744a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m47753c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m47753c().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m47753c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m47753c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m47753c().set(obj);
            }
        }

        k(Object obj, List list, j jVar) {
            super(obj, list, jVar);
        }

        @Override // java.util.List
        public void add(int i3, Object obj) {
            m47748e();
            boolean zIsEmpty = m47746c().isEmpty();
            m47752g().add(i3, obj);
            AbstractC4345f.m47714b(AbstractC4345f.this);
            if (zIsEmpty) {
                m47744a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i3, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m47752g().addAll(i3, collection);
            if (zAddAll) {
                AbstractC4345f.m47710a(AbstractC4345f.this, m47746c().size() - size);
                if (size == 0) {
                    m47744a();
                }
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: g */
        List m47752g() {
            return (List) m47746c();
        }

        @Override // java.util.List
        public Object get(int i3) {
            m47748e();
            return m47752g().get(i3);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m47748e();
            return m47752g().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m47748e();
            return m47752g().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m47748e();
            return new a();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i3) {
            m47748e();
            return new a(i3);
        }

        @Override // java.util.List
        public Object remove(int i3) {
            m47748e();
            Object objRemove = m47752g().remove(i3);
            AbstractC4345f.m47717c(AbstractC4345f.this);
            m47749f();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i3, Object obj) {
            m47748e();
            return m47752g().set(i3, obj);
        }

        @Override // java.util.List
        public List subList(int i3, int i4) {
            m47748e();
            return AbstractC4345f.this.m47719a(m47747d(), m47752g().subList(i3, i4), m47745b() == null ? this : m47745b());
        }
    }

    protected AbstractC4345f(Map map) {
        Preconditions.checkArgument(map.isEmpty());
        this.f54316d = map;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ int m47710a(AbstractC4345f abstractC4345f, int i3) {
        int i4 = abstractC4345f.f54317f + i3;
        abstractC4345f.f54317f = i4;
        return i4;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ int m47714b(AbstractC4345f abstractC4345f) {
        int i3 = abstractC4345f.f54317f;
        abstractC4345f.f54317f = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ int m47715b(AbstractC4345f abstractC4345f, int i3) {
        int i4 = abstractC4345f.f54317f - i3;
        abstractC4345f.f54317f = i4;
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Iterator m47716b(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m47717c(AbstractC4345f abstractC4345f) {
        int i3 = abstractC4345f.f54317f;
        abstractC4345f.f54317f = i3 - 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m47718c(Object obj) {
        Collection collection = (Collection) AbstractC5164uc.m52919d(this.f54316d, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f54317f -= size;
        }
    }

    /* JADX INFO: renamed from: a */
    abstract Collection mo47402a(Object obj, Collection collection);

    /* JADX INFO: renamed from: a */
    final List m47719a(Object obj, List list, j jVar) {
        return list instanceof RandomAccess ? new g(obj, list, jVar) : new k(obj, list, jVar);
    }

    /* JADX INFO: renamed from: b */
    Collection m47720b(Object obj) {
        return mo47723g();
    }

    /* JADX INFO: renamed from: c */
    abstract Collection mo47404c(Collection collection);

    @Override // com.applovin.impl.InterfaceC5130tf
    public void clear() {
        Iterator it = this.f54316d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f54316d.clear();
        this.f54317f = 0;
    }

    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: d */
    Collection mo47721d() {
        return new AbstractC4419h.a();
    }

    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: f */
    Iterator mo47722f() {
        return new a();
    }

    /* JADX INFO: renamed from: g */
    abstract Collection mo47723g();

    /* JADX INFO: renamed from: h */
    final Map m47724h() {
        Map map = this.f54316d;
        if (map instanceof NavigableMap) {
            return new e((NavigableMap) this.f54316d);
        }
        return map instanceof SortedMap ? new h((SortedMap) this.f54316d) : new b(this.f54316d);
    }

    /* JADX INFO: renamed from: i */
    final Set m47725i() {
        Map map = this.f54316d;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f54316d);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f54316d) : new d(this.f54316d);
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f54316d.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f54317f++;
            return true;
        }
        Collection collectionM47720b = m47720b(obj);
        if (!collectionM47720b.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f54317f++;
        this.f54316d.put(obj, collectionM47720b);
        return true;
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public int size() {
        return this.f54317f;
    }

    @Override // com.applovin.impl.AbstractC4419h, com.applovin.impl.InterfaceC5130tf
    public Collection values() {
        return super.values();
    }
}
