package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.Immutable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {

    /* JADX INFO: renamed from: i */
    static final ImmutableTable f87290i = new SparseImmutableTable(ImmutableList.m80208z(), ImmutableSet.m80298A(), ImmutableSet.m80298A());

    /* JADX INFO: renamed from: d */
    private final ImmutableMap f87291d;

    /* JADX INFO: renamed from: f */
    private final ImmutableMap f87292f;

    /* JADX INFO: renamed from: g */
    private final int[] f87293g;

    /* JADX INFO: renamed from: h */
    private final int[] f87294h;

    /* JADX WARN: Multi-variable type inference failed */
    SparseImmutableTable(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        ImmutableMap immutableMapM80708v = Maps.m80708v(immutableSet);
        LinkedHashMap linkedHashMapM80662D = Maps.m80662D();
        UnmodifiableIterator it = immutableSet.iterator();
        while (it.hasNext()) {
            linkedHashMapM80662D.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMapM80662D2 = Maps.m80662D();
        UnmodifiableIterator it2 = immutableSet2.iterator();
        while (it2.hasNext()) {
            linkedHashMapM80662D2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i3 = 0; i3 < immutableList.size(); i3++) {
            Table.Cell cell = (Table.Cell) immutableList.get(i3);
            Object objMo79746b = cell.mo79746b();
            Object objMo79745a = cell.mo79745a();
            Object value = cell.getValue();
            Integer num = (Integer) immutableMapM80708v.get(objMo79746b);
            Objects.requireNonNull(num);
            iArr[i3] = num.intValue();
            Map map = (Map) linkedHashMapM80662D.get(objMo79746b);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i3] = map2.size();
            m80977v(objMo79746b, objMo79745a, map2.put(objMo79745a, value), value);
            Map map3 = (Map) linkedHashMapM80662D2.get(objMo79745a);
            Objects.requireNonNull(map3);
            map3.put(objMo79746b, value);
        }
        this.f87293g = iArr;
        this.f87294h = iArr2;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(linkedHashMapM80662D.size());
        for (Map.Entry entry : linkedHashMapM80662D.entrySet()) {
            builder.mo80170g(entry.getKey(), ImmutableMap.m80233c((Map) entry.getValue()));
        }
        this.f87291d = builder.mo80169d();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(linkedHashMapM80662D2.size());
        for (Map.Entry entry2 : linkedHashMapM80662D2.entrySet()) {
            builder2.mo80170g(entry2.getKey(), ImmutableMap.m80233c((Map) entry2.getValue()));
        }
        this.f87292f = builder2.mo80169d();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: p */
    public ImmutableMap mo79741g() {
        return ImmutableMap.m80233c(this.f87292f);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f87293g.length;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: t */
    public ImmutableMap mo79740d() {
        return ImmutableMap.m80233c(this.f87291d);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* JADX INFO: renamed from: x */
    Table.Cell mo79966x(int i3) {
        Map.Entry entry = (Map.Entry) this.f87291d.entrySet().mo80015b().get(this.f87293g[i3]);
        ImmutableMap immutableMap = (ImmutableMap) entry.getValue();
        Map.Entry entry2 = (Map.Entry) immutableMap.entrySet().mo80015b().get(this.f87294h[i3]);
        return ImmutableTable.m80376m(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.RegularImmutableTable
    /* JADX INFO: renamed from: y */
    Object mo79967y(int i3) {
        ImmutableMap immutableMap = (ImmutableMap) this.f87291d.values().mo80015b().get(this.f87293g[i3]);
        return immutableMap.values().mo80015b().get(this.f87294h[i3]);
    }
}
