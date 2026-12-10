package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Tables {

    /* JADX INFO: renamed from: a */
    private static final Function f87359a = new Function<Map<Object, Object>, Map<Object, Object>>() { // from class: com.google.common.collect.Tables.1
        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map apply(Map map) {
            return Collections.unmodifiableMap(map);
        }
    };

    /* JADX INFO: loaded from: classes6.dex */
    static abstract class AbstractCell<R, C, V> implements Table.Cell<R, C, V> {
        AbstractCell() {
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            return Objects.m79272a(mo79746b(), cell.mo79746b()) && Objects.m79272a(mo79745a(), cell.mo79745a()) && Objects.m79272a(getValue(), cell.getValue());
        }

        public int hashCode() {
            return Objects.m79273b(mo79746b(), mo79745a(), getValue());
        }

        public String toString() {
            String strValueOf = String.valueOf(mo79746b());
            String strValueOf2 = String.valueOf(mo79745a());
            String strValueOf3 = String.valueOf(getValue());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length() + strValueOf3.length());
            sb.append("(");
            sb.append(strValueOf);
            sb.append(StringUtils.COMMA);
            sb.append(strValueOf2);
            sb.append(")=");
            sb.append(strValueOf3);
            return sb.toString();
        }
    }

    static final class ImmutableCell<R, C, V> extends AbstractCell<R, C, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Object f87360b;

        /* JADX INFO: renamed from: c */
        private final Object f87361c;

        /* JADX INFO: renamed from: d */
        private final Object f87362d;

        ImmutableCell(Object obj, Object obj2, Object obj3) {
            this.f87360b = obj;
            this.f87361c = obj2;
            this.f87362d = obj3;
        }

        @Override // com.google.common.collect.Table.Cell
        /* JADX INFO: renamed from: a */
        public Object mo79745a() {
            return this.f87361c;
        }

        @Override // com.google.common.collect.Table.Cell
        /* JADX INFO: renamed from: b */
        public Object mo79746b() {
            return this.f87360b;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object getValue() {
            return this.f87362d;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class TransformedTable<R, C, V1, V2> extends AbstractTable<R, C, V2> {

        /* JADX INFO: renamed from: d */
        final Table f87363d;

        /* JADX INFO: renamed from: f */
        final Function f87364f;

        @Override // com.google.common.collect.AbstractTable
        /* JADX INFO: renamed from: a */
        Iterator mo79719a() {
            return Iterators.m80421M(this.f87363d.mo79726w().iterator(), m81095k());
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f87363d.clear();
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: d */
        public Map mo79740d() {
            return Maps.m80676R(this.f87363d.mo79740d(), new Function<Map<C, V1>, Map<C, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.2
                @Override // com.google.common.base.Function
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map apply(Map map) {
                    return Maps.m80676R(map, TransformedTable.this.f87364f);
                }
            });
        }

        @Override // com.google.common.collect.AbstractTable
        /* JADX INFO: renamed from: e */
        Collection mo79722e() {
            return Collections2.m79781j(this.f87363d.values(), this.f87364f);
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: g */
        public Map mo79741g() {
            return Maps.m80676R(this.f87363d.mo79741g(), new Function<Map<R, V1>, Map<R, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.3
                @Override // com.google.common.base.Function
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map apply(Map map) {
                    return Maps.m80676R(map, TransformedTable.this.f87364f);
                }
            });
        }

        /* JADX INFO: renamed from: k */
        Function m81095k() {
            return new Function<Table.Cell<R, C, V1>, Table.Cell<R, C, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.1
                @Override // com.google.common.base.Function
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Table.Cell apply(Table.Cell cell) {
                    return Tables.m81092c(cell.mo79746b(), cell.mo79745a(), TransformedTable.this.f87364f.apply(cell.getValue()));
                }
            };
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f87363d.size();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class TransposeTable<C, R, V> extends AbstractTable<C, R, V> {

        /* JADX INFO: renamed from: f */
        private static final Function f87368f = new Function<Table.Cell<?, ?, ?>, Table.Cell<?, ?, ?>>() { // from class: com.google.common.collect.Tables.TransposeTable.1
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Table.Cell apply(Table.Cell cell) {
                return Tables.m81092c(cell.mo79745a(), cell.mo79746b(), cell.getValue());
            }
        };

        /* JADX INFO: renamed from: d */
        final Table f87369d;

        @Override // com.google.common.collect.AbstractTable
        /* JADX INFO: renamed from: a */
        Iterator mo79719a() {
            return Iterators.m80421M(this.f87369d.mo79726w().iterator(), f87368f);
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f87369d.clear();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public boolean containsValue(Object obj) {
            return this.f87369d.containsValue(obj);
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: d */
        public Map mo79740d() {
            return this.f87369d.mo79741g();
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: g */
        public Map mo79741g() {
            return this.f87369d.mo79740d();
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f87369d.size();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public Collection values() {
            return this.f87369d.values();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements RowSortedTable<R, C, V> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RowSortedTable mo79608I() {
            return (RowSortedTable) super.mo79608I();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* JADX INFO: renamed from: d */
        public SortedMap mo79740d() {
            return Collections.unmodifiableSortedMap(Maps.m80677S(mo80088M().mo79740d(), Tables.m81093d()));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class UnmodifiableTable<R, C, V> extends ForwardingTable<R, C, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        final Table f87370b;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Table mo80088M() {
            return this.f87370b;
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* JADX INFO: renamed from: d */
        public Map mo79740d() {
            return Collections.unmodifiableMap(Maps.m80676R(super.mo79740d(), Tables.m81093d()));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* JADX INFO: renamed from: g */
        public Map mo79741g() {
            return Collections.unmodifiableMap(Maps.m80676R(super.mo79741g(), Tables.m81093d()));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Collection values() {
            return Collections.unmodifiableCollection(super.values());
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* JADX INFO: renamed from: w */
        public Set mo79726w() {
            return Collections.unmodifiableSet(super.mo79726w());
        }
    }

    /* JADX INFO: renamed from: b */
    static boolean m81091b(Table table, Object obj) {
        if (obj == table) {
            return true;
        }
        if (obj instanceof Table) {
            return table.mo79726w().equals(((Table) obj).mo79726w());
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static Table.Cell m81092c(Object obj, Object obj2, Object obj3) {
        return new ImmutableCell(obj, obj2, obj3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static Function m81093d() {
        return f87359a;
    }
}
