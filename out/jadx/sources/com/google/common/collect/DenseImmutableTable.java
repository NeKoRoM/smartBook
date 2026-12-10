package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.Immutable;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class DenseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {

    /* JADX INFO: renamed from: d */
    private final ImmutableMap f86551d;

    /* JADX INFO: renamed from: f */
    private final ImmutableMap f86552f;

    /* JADX INFO: renamed from: g */
    private final ImmutableMap f86553g;

    /* JADX INFO: renamed from: h */
    private final ImmutableMap f86554h;

    /* JADX INFO: renamed from: i */
    private final int[] f86555i;

    /* JADX INFO: renamed from: j */
    private final int[] f86556j;

    /* JADX INFO: renamed from: k */
    private final Object[][] f86557k;

    /* JADX INFO: renamed from: l */
    private final int[] f86558l;

    /* JADX INFO: renamed from: m */
    private final int[] f86559m;

    /* JADX INFO: loaded from: classes13.dex */
    private final class Column extends ImmutableArrayMap<R, V> {

        /* JADX INFO: renamed from: h */
        private final int f86560h;

        Column(int i3) {
            super(DenseImmutableTable.this.f86556j[i3]);
            this.f86560h = i3;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: A */
        ImmutableMap mo79968A() {
            return DenseImmutableTable.this.f86551d;
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: k */
        boolean mo79969k() {
            return true;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: y */
        Object mo79970y(int i3) {
            return DenseImmutableTable.this.f86557k[i3][this.f86560h];
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class ColumnMap extends ImmutableArrayMap<C, ImmutableMap<R, V>> {

        /* JADX INFO: renamed from: h */
        final /* synthetic */ DenseImmutableTable f86562h;

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: A */
        ImmutableMap mo79968A() {
            return this.f86562h.f86552f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public ImmutableMap mo79970y(int i3) {
            return new Column(i3);
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: k */
        boolean mo79969k() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static abstract class ImmutableArrayMap<K, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {

        /* JADX INFO: renamed from: g */
        private final int f86563g;

        ImmutableArrayMap(int i3) {
            this.f86563g = i3;
        }

        /* JADX INFO: renamed from: z */
        private boolean m79972z() {
            return this.f86563g == mo79968A().size();
        }

        /* JADX INFO: renamed from: A */
        abstract ImmutableMap mo79968A();

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: f */
        ImmutableSet mo79973f() {
            return m79972z() ? mo79968A().keySet() : super.mo79973f();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) mo79968A().get(obj);
            if (num == null) {
                return null;
            }
            return mo79970y(num.intValue());
        }

        @Override // java.util.Map
        public int size() {
            return this.f86563g;
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        /* JADX INFO: renamed from: w */
        UnmodifiableIterator mo79974w() {
            return new AbstractIterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.DenseImmutableTable.ImmutableArrayMap.1

                /* JADX INFO: renamed from: d */
                private int f86564d = -1;

                /* JADX INFO: renamed from: f */
                private final int f86565f;

                {
                    this.f86565f = ImmutableArrayMap.this.mo79968A().size();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    int i3 = this.f86564d;
                    while (true) {
                        this.f86564d = i3 + 1;
                        int i4 = this.f86564d;
                        if (i4 >= this.f86565f) {
                            return (Map.Entry) m79612b();
                        }
                        Object objMo79970y = ImmutableArrayMap.this.mo79970y(i4);
                        if (objMo79970y != null) {
                            return Maps.m80707u(ImmutableArrayMap.this.m79975x(this.f86564d), objMo79970y);
                        }
                        i3 = this.f86564d;
                    }
                }
            };
        }

        /* JADX INFO: renamed from: x */
        Object m79975x(int i3) {
            return mo79968A().keySet().mo80015b().get(i3);
        }

        /* JADX INFO: renamed from: y */
        abstract Object mo79970y(int i3);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private final class Row extends ImmutableArrayMap<C, V> {

        /* JADX INFO: renamed from: h */
        private final int f86567h;

        Row(int i3) {
            super(DenseImmutableTable.this.f86555i[i3]);
            this.f86567h = i3;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: A */
        ImmutableMap mo79968A() {
            return DenseImmutableTable.this.f86552f;
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: k */
        boolean mo79969k() {
            return true;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: y */
        Object mo79970y(int i3) {
            return DenseImmutableTable.this.f86557k[this.f86567h][i3];
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class RowMap extends ImmutableArrayMap<R, ImmutableMap<C, V>> {

        /* JADX INFO: renamed from: h */
        final /* synthetic */ DenseImmutableTable f86569h;

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: A */
        ImmutableMap mo79968A() {
            return this.f86569h.f86551d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public ImmutableMap mo79970y(int i3) {
            return new Row(i3);
        }

        @Override // com.google.common.collect.ImmutableMap
        /* JADX INFO: renamed from: k */
        boolean mo79969k() {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: f */
    public Object mo79723f(Object obj, Object obj2) {
        Integer num = (Integer) this.f86551d.get(obj);
        Integer num2 = (Integer) this.f86552f.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return this.f86557k[num.intValue()][num2.intValue()];
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: p */
    public ImmutableMap mo79741g() {
        return ImmutableMap.m80233c(this.f86554h);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f86558l.length;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: t */
    public ImmutableMap mo79740d() {
        return ImmutableMap.m80233c(this.f86553g);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* JADX INFO: renamed from: x */
    Table.Cell mo79966x(int i3) {
        int i4 = this.f86558l[i3];
        int i5 = this.f86559m[i3];
        E e3 = m80382s().mo80015b().get(i4);
        E e4 = m80379o().mo80015b().get(i5);
        Object obj = this.f86557k[i4][i5];
        Objects.requireNonNull(obj);
        return ImmutableTable.m80376m(e3, e4, obj);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* JADX INFO: renamed from: y */
    Object mo79967y(int i3) {
        Object obj = this.f86557k[this.f86558l[i3]][this.f86559m[i3]];
        Objects.requireNonNull(obj);
        return obj;
    }
}
