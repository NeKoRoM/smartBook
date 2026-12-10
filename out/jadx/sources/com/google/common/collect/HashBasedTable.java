package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class HashBasedTable<R, C, V> extends StandardTable<R, C, V> {

    private static class Factory<C, V> implements Supplier<Map<C, V>>, Serializable {

        /* JADX INFO: renamed from: b */
        final int f86636b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map get() {
            return Maps.m80663E(this.f86636b);
        }
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: B */
    public /* bridge */ /* synthetic */ Map mo80111B(Object obj) {
        return super.mo80111B(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo79720b(Object obj, Object obj2) {
        return super.mo79720b(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Map mo79740d() {
        return super.mo79740d();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Object mo79723f(Object obj, Object obj2) {
        return super.mo79723f(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Map mo79741g() {
        return super.mo79741g();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ Map mo80112o(Object obj) {
        return super.mo80112o(obj);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ Set mo80113p() {
        return super.mo80113p();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo80114q(Object obj) {
        return super.mo80114q(obj);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo80115s(Object obj) {
        return super.mo80115s(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: w */
    public /* bridge */ /* synthetic */ Set mo79726w() {
        return super.mo79726w();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: x */
    public /* bridge */ /* synthetic */ Object mo80116x(Object obj, Object obj2, Object obj3) {
        return super.mo80116x(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ Object mo80117y(Object obj, Object obj2) {
        return super.mo80117y(obj, obj2);
    }
}
