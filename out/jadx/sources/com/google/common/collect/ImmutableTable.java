package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* JADX INFO: loaded from: classes11.dex */
    @DoNotMock
    public static final class Builder<R, C, V> {
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SerializedForm implements Serializable {
    }

    ImmutableTable() {
    }

    /* JADX INFO: renamed from: m */
    static Table.Cell m80376m(Object obj, Object obj2, Object obj3) {
        return Tables.m81092c(Preconditions.m79304r(obj, "rowKey"), Preconditions.m79304r(obj2, "columnKey"), Preconditions.m79304r(obj3, "value"));
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Object mo79723f(Object obj, Object obj2) {
        return super.mo79723f(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo79724i() {
        return super.mo79724i();
    }

    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: j */
    final Iterator mo79725j() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final UnmodifiableIterator mo79719a() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ImmutableSet mo79726w() {
        return (ImmutableSet) super.mo79726w();
    }

    /* JADX INFO: renamed from: o */
    public ImmutableSet m80379o() {
        return mo79741g().keySet();
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableMap mo79741g();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableSet mo79721c();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableCollection mo79722e();

    /* JADX INFO: renamed from: s */
    public ImmutableSet m80382s() {
        return mo79740d().keySet();
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableMap mo79740d();

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection values() {
        return (ImmutableCollection) super.values();
    }
}
