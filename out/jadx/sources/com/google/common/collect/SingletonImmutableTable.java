package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    /* JADX INFO: renamed from: d */
    final Object f87276d;

    /* JADX INFO: renamed from: f */
    final Object f87277f;

    /* JADX INFO: renamed from: g */
    final Object f87278g;

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: p */
    public ImmutableMap mo79741g() {
        return ImmutableMap.m80235q(this.f87277f, ImmutableMap.m80235q(this.f87276d, this.f87278g));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: q */
    public ImmutableSet mo79721c() {
        return ImmutableSet.m80299B(ImmutableTable.m80376m(this.f87276d, this.f87277f, this.f87278g));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: r */
    public ImmutableCollection mo79722e() {
        return ImmutableSet.m80299B(this.f87278g);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: t */
    public ImmutableMap mo79740d() {
        return ImmutableMap.m80235q(this.f87276d, ImmutableMap.m80235q(this.f87277f, this.f87278g));
    }
}
