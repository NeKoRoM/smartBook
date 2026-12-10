package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractTable<R, C, V> implements Table<R, C, V> {

    /* JADX INFO: renamed from: b */
    private transient Set f86436b;

    /* JADX INFO: renamed from: c */
    private transient Collection f86437c;

    /* JADX INFO: loaded from: classes3.dex */
    class CellSet extends AbstractSet<Table.Cell<R, C, V>> {
        CellSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            Map map = (Map) Maps.m80669K(AbstractTable.this.mo79740d(), cell.mo79746b());
            return map != null && Collections2.m79778g(map.entrySet(), Maps.m80707u(cell.mo79745a(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractTable.this.mo79719a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            Map map = (Map) Maps.m80669K(AbstractTable.this.mo79740d(), cell.mo79746b());
            return map != null && Collections2.m79779h(map.entrySet(), Maps.m80707u(cell.mo79745a(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractTable.this.size();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractTable.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractTable.this.mo79725j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractTable.this.size();
        }
    }

    AbstractTable() {
    }

    /* JADX INFO: renamed from: a */
    abstract Iterator mo79719a();

    /* JADX INFO: renamed from: b */
    public boolean mo79720b(Object obj, Object obj2) {
        Map map = (Map) Maps.m80669K(mo79740d(), obj);
        return map != null && Maps.m80668J(map, obj2);
    }

    /* JADX INFO: renamed from: c */
    Set mo79721c() {
        return new CellSet();
    }

    @Override // com.google.common.collect.Table
    public void clear() {
        Iterators.m80427e(mo79726w().iterator());
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        Iterator<V> it = mo79740d().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    Collection mo79722e() {
        return new Values();
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return Tables.m81091b(this, obj);
    }

    /* JADX INFO: renamed from: f */
    public Object mo79723f(Object obj, Object obj2) {
        Map map = (Map) Maps.m80669K(mo79740d(), obj);
        if (map == null) {
            return null;
        }
        return Maps.m80669K(map, obj2);
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return mo79726w().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean mo79724i() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    Iterator mo79725j() {
        return new TransformedIterator<Table.Cell<R, C, V>, V>(this, mo79726w().iterator()) { // from class: com.google.common.collect.AbstractTable.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object mo79727a(Table.Cell cell) {
                return cell.getValue();
            }
        };
    }

    public String toString() {
        return mo79740d().toString();
    }

    @Override // com.google.common.collect.Table
    public Collection values() {
        Collection collection = this.f86437c;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo79722e = mo79722e();
        this.f86437c = collectionMo79722e;
        return collectionMo79722e;
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: w */
    public Set mo79726w() {
        Set set = this.f86436b;
        if (set != null) {
            return set;
        }
        Set setMo79721c = mo79721c();
        this.f86436b = setMo79721c;
        return setMo79721c;
    }
}
