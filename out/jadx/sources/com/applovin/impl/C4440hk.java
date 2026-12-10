package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;

/* JADX INFO: renamed from: com.applovin.impl.hk */
/* JADX INFO: loaded from: classes12.dex */
final class C4440hk extends AbstractC4431hb {

    /* JADX INFO: renamed from: c */
    final transient Object f54970c;

    /* JADX INFO: renamed from: d */
    private transient int f54971d;

    C4440hk(Object obj) {
        this.f54970c = Preconditions.checkNotNull(obj);
    }

    C4440hk(Object obj, int i3) {
        this.f54970c = obj;
        this.f54971d = i3;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    int mo46524a(Object[] objArr, int i3) {
        objArr[i3] = this.f54970c;
        return i3 + 1;
    }

    @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f54970c.equals(obj);
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: e */
    boolean mo46529e() {
        return false;
    }

    @Override // com.applovin.impl.AbstractC4431hb
    /* JADX INFO: renamed from: f */
    AbstractC4283db mo48474f() {
        return AbstractC4283db.m47260a(this.f54970c);
    }

    @Override // com.applovin.impl.AbstractC4431hb
    /* JADX INFO: renamed from: g */
    boolean mo48475g() {
        return this.f54971d != 0;
    }

    @Override // com.applovin.impl.AbstractC4431hb, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i3 = this.f54971d;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = this.f54970c.hashCode();
        this.f54971d = iHashCode;
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public AbstractC4841pp iterator() {
        return AbstractC5237wb.m53437a(this.f54970c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f54970c.toString() + ']';
    }
}
