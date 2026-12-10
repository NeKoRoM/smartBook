package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;

/* JADX INFO: renamed from: com.applovin.impl.mi */
/* JADX INFO: loaded from: classes12.dex */
class C4723mi extends AbstractC4283db {

    /* JADX INFO: renamed from: f */
    static final AbstractC4283db f56784f = new C4723mi(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    final transient Object[] f56785c;

    /* JADX INFO: renamed from: d */
    private final transient int f56786d;

    C4723mi(Object[] objArr, int i3) {
        this.f56785c = objArr;
        this.f56786d = i3;
    }

    @Override // com.applovin.impl.AbstractC4283db, com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    int mo46524a(Object[] objArr, int i3) {
        System.arraycopy(this.f56785c, 0, objArr, i3, this.f56786d);
        return i3 + this.f56786d;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: b */
    Object[] mo46526b() {
        return this.f56785c;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: c */
    int mo46527c() {
        return this.f56786d;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: d */
    int mo46528d() {
        return 0;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: e */
    boolean mo46529e() {
        return false;
    }

    @Override // java.util.List
    public Object get(int i3) {
        Preconditions.checkElementIndex(i3, this.f56786d);
        return this.f56785c[i3];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f56786d;
    }
}
