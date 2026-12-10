package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.oi */
/* JADX INFO: loaded from: classes11.dex */
final class C4797oi extends AbstractC4431hb {

    /* JADX INFO: renamed from: i */
    static final C4797oi f57248i = new C4797oi(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: c */
    final transient Object[] f57249c;

    /* JADX INFO: renamed from: d */
    final transient Object[] f57250d;

    /* JADX INFO: renamed from: f */
    private final transient int f57251f;

    /* JADX INFO: renamed from: g */
    private final transient int f57252g;

    /* JADX INFO: renamed from: h */
    private final transient int f57253h;

    C4797oi(Object[] objArr, int i3, Object[] objArr2, int i4, int i5) {
        this.f57249c = objArr;
        this.f57250d = objArr2;
        this.f57251f = i4;
        this.f57252g = i3;
        this.f57253h = i5;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    int mo46524a(Object[] objArr, int i3) {
        System.arraycopy(this.f57249c, 0, objArr, i3, this.f57253h);
        return i3 + this.f57253h;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: b */
    Object[] mo46526b() {
        return this.f57249c;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: c */
    int mo46527c() {
        return this.f57253h;
    }

    @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f57250d;
        if (obj == null || objArr == null) {
            return false;
        }
        int iM48964a = AbstractC4503ja.m48964a(obj);
        while (true) {
            int i3 = iM48964a & this.f57251f;
            Object obj2 = objArr[i3];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM48964a = i3 + 1;
        }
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

    @Override // com.applovin.impl.AbstractC4431hb
    /* JADX INFO: renamed from: f */
    AbstractC4283db mo48474f() {
        return AbstractC4283db.m47268b(this.f57249c, this.f57253h);
    }

    @Override // com.applovin.impl.AbstractC4431hb
    /* JADX INFO: renamed from: g */
    boolean mo48475g() {
        return true;
    }

    @Override // com.applovin.impl.AbstractC4431hb, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f57252g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public AbstractC4841pp iterator() {
        return mo46525a().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f57253h;
    }
}
