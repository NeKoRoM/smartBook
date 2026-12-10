package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ArrayTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* JADX INFO: renamed from: d */
    private final ImmutableList f86442d;

    /* JADX INFO: renamed from: f */
    private final ImmutableList f86443f;

    /* JADX INFO: renamed from: g */
    private final ImmutableMap f86444g;

    /* JADX INFO: renamed from: h */
    private final ImmutableMap f86445h;

    /* JADX INFO: renamed from: i */
    private final Object[][] f86446i;

    /* JADX INFO: renamed from: j */
    private transient ColumnMap f86447j;

    /* JADX INFO: renamed from: k */
    private transient RowMap f86448k;

    /* JADX INFO: loaded from: classes11.dex */
    private static abstract class ArrayMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final ImmutableMap f86455b;

        private ArrayMap(ImmutableMap immutableMap) {
            this.f86455b = immutableMap;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            return new AbstractIndexedListIterator<Map.Entry<K, V>>(size()) { // from class: com.google.common.collect.ArrayTable.ArrayMap.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIndexedListIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79609a(int i3) {
                    return ArrayMap.this.m79748b(i3);
                }
            };
        }

        /* JADX INFO: renamed from: b */
        Map.Entry m79748b(final int i3) {
            Preconditions.m79301o(i3, size());
            return new AbstractMapEntry<K, V>() { // from class: com.google.common.collect.ArrayTable.ArrayMap.1
                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public Object getKey() {
                    return ArrayMap.this.m79749c(i3);
                }

                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public Object getValue() {
                    return ArrayMap.this.mo79751f(i3);
                }

                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public Object setValue(Object obj) {
                    return ArrayMap.this.mo79752g(i3, obj);
                }
            };
        }

        /* JADX INFO: renamed from: c */
        Object m79749c(int i3) {
            return this.f86455b.keySet().mo80015b().get(i3);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f86455b.containsKey(obj);
        }

        /* JADX INFO: renamed from: d */
        abstract String mo79750d();

        /* JADX INFO: renamed from: f */
        abstract Object mo79751f(int i3);

        /* JADX INFO: renamed from: g */
        abstract Object mo79752g(int i3, Object obj);

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) this.f86455b.get(obj);
            if (num == null) {
                return null;
            }
            return mo79751f(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f86455b.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f86455b.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Integer num = (Integer) this.f86455b.get(obj);
            if (num != null) {
                return mo79752g(num.intValue(), obj2);
            }
            String strMo79750d = mo79750d();
            String strValueOf = String.valueOf(obj);
            String strValueOf2 = String.valueOf(this.f86455b.keySet());
            StringBuilder sb = new StringBuilder(String.valueOf(strMo79750d).length() + 9 + strValueOf.length() + strValueOf2.length());
            sb.append(strMo79750d);
            sb.append(" ");
            sb.append(strValueOf);
            sb.append(" not in ");
            sb.append(strValueOf2);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f86455b.size();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class Column extends ArrayMap<R, V> {

        /* JADX INFO: renamed from: c */
        final int f86459c;

        Column(int i3) {
            super(ArrayTable.this.f86444g);
            this.f86459c = i3;
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: d */
        String mo79750d() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: f */
        Object mo79751f(int i3) {
            return ArrayTable.this.m79742r(i3, this.f86459c);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: g */
        Object mo79752g(int i3, Object obj) {
            return ArrayTable.this.m79743u(i3, this.f86459c, obj);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ColumnMap extends ArrayMap<C, Map<R, V>> {
        private ColumnMap() {
            super(ArrayTable.this.f86445h);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: d */
        String mo79750d() {
            return "Column";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map mo79751f(int i3) {
            return new Column(i3);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Map mo79752g(int i3, Map map) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class Row extends ArrayMap<C, V> {

        /* JADX INFO: renamed from: c */
        final int f86462c;

        Row(int i3) {
            super(ArrayTable.this.f86445h);
            this.f86462c = i3;
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: d */
        String mo79750d() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: f */
        Object mo79751f(int i3) {
            return ArrayTable.this.m79742r(this.f86462c, i3);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: g */
        Object mo79752g(int i3, Object obj) {
            return ArrayTable.this.m79743u(this.f86462c, i3, obj);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class RowMap extends ArrayMap<R, Map<C, V>> {
        private RowMap() {
            super(ArrayTable.this.f86444g);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: d */
        String mo79750d() {
            return "Row";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map mo79751f(int i3) {
            return new Row(i3);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Map mo79752g(int i3, Map map) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public Table.Cell m79738s(int i3) {
        return new Tables.AbstractCell<R, C, V>(i3) { // from class: com.google.common.collect.ArrayTable.2

            /* JADX INFO: renamed from: b */
            final int f86450b;

            /* JADX INFO: renamed from: c */
            final int f86451c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ int f86452d;

            {
                this.f86452d = i3;
                this.f86450b = i3 / ArrayTable.this.f86443f.size();
                this.f86451c = i3 % ArrayTable.this.f86443f.size();
            }

            @Override // com.google.common.collect.Table.Cell
            /* JADX INFO: renamed from: a */
            public Object mo79745a() {
                return ArrayTable.this.f86443f.get(this.f86451c);
            }

            @Override // com.google.common.collect.Table.Cell
            /* JADX INFO: renamed from: b */
            public Object mo79746b() {
                return ArrayTable.this.f86442d.get(this.f86450b);
            }

            @Override // com.google.common.collect.Table.Cell
            public Object getValue() {
                return ArrayTable.this.m79742r(this.f86450b, this.f86451c);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public Object m79739t(int i3) {
        return m79742r(i3 / this.f86443f.size(), i3 % this.f86443f.size());
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: a */
    Iterator mo79719a() {
        return new AbstractIndexedListIterator<Table.Cell<R, C, V>>(size()) { // from class: com.google.common.collect.ArrayTable.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIndexedListIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Table.Cell mo79609a(int i3) {
                return ArrayTable.this.m79738s(i3);
            }
        };
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        for (Object[] objArr : this.f86446i) {
            for (Object obj2 : objArr) {
                if (Objects.m79272a(obj, obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    public Map mo79740d() {
        RowMap rowMap = this.f86448k;
        if (rowMap != null) {
            return rowMap;
        }
        RowMap rowMap2 = new RowMap();
        this.f86448k = rowMap2;
        return rowMap2;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: g */
    public Map mo79741g() {
        ColumnMap columnMap = this.f86447j;
        if (columnMap != null) {
            return columnMap;
        }
        ColumnMap columnMap2 = new ColumnMap();
        this.f86447j = columnMap2;
        return columnMap2;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: j */
    Iterator mo79725j() {
        return new AbstractIndexedListIterator<V>(size()) { // from class: com.google.common.collect.ArrayTable.3
            @Override // com.google.common.collect.AbstractIndexedListIterator
            /* JADX INFO: renamed from: a */
            protected Object mo79609a(int i3) {
                return ArrayTable.this.m79739t(i3);
            }
        };
    }

    /* JADX INFO: renamed from: r */
    public Object m79742r(int i3, int i4) {
        Preconditions.m79301o(i3, this.f86442d.size());
        Preconditions.m79301o(i4, this.f86443f.size());
        return this.f86446i[i3][i4];
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f86442d.size() * this.f86443f.size();
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: renamed from: u */
    public Object m79743u(int i3, int i4, Object obj) {
        Preconditions.m79301o(i3, this.f86442d.size());
        Preconditions.m79301o(i4, this.f86443f.size());
        Object[] objArr = this.f86446i[i3];
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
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
}
