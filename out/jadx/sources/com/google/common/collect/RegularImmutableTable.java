package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    /* JADX INFO: loaded from: classes13.dex */
    private final class CellSet extends IndexedImmutableSet<Table.Cell<R, C, V>> {
        private CellSet() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Table.Cell get(int i3) {
            return RegularImmutableTable.this.mo79966x(i3);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            Object objMo79723f = RegularImmutableTable.this.mo79723f(cell.mo79746b(), cell.mo79745a());
            return objMo79723f != null && objMo79723f.equals(cell.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableTable.this.size();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class Values extends ImmutableList<V> {
        private Values() {
        }

        @Override // java.util.List
        public Object get(int i3) {
            return RegularImmutableTable.this.mo79967y(i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return RegularImmutableTable.this.size();
        }
    }

    RegularImmutableTable() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: q */
    public final ImmutableSet mo79721c() {
        return mo79724i() ? ImmutableSet.m80298A() : new CellSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: r */
    public final ImmutableCollection mo79722e() {
        return mo79724i() ? ImmutableList.m80208z() : new Values();
    }

    /* JADX INFO: renamed from: v */
    final void m80977v(Object obj, Object obj2, Object obj3, Object obj4) {
        Preconditions.m79300n(obj3 == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", obj, obj2, obj4, obj3);
    }

    /* JADX INFO: renamed from: x */
    abstract Table.Cell mo79966x(int i3);

    /* JADX INFO: renamed from: y */
    abstract Object mo79967y(int i3);
}
