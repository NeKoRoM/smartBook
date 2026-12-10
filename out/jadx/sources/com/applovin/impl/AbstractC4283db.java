package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.applovin.impl.db */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4283db extends AbstractC4208bb implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    private static final AbstractC4884qp f53942b = new b(C4723mi.f56784f, 0);

    /* JADX INFO: renamed from: com.applovin.impl.db$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a extends AbstractC4208bb.a {
        public a() {
            this(4);
        }

        a(int i3) {
            super(i3);
        }

        /* JADX INFO: renamed from: a */
        public AbstractC4283db m47276a() {
            this.f53327c = true;
            return AbstractC4283db.m47268b(this.f53325a, this.f53326b);
        }

        /* JADX INFO: renamed from: b */
        public a m47277b(Object obj) {
            super.m46531a(obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.db$b */
    static class b extends AbstractC4232c {

        /* JADX INFO: renamed from: c */
        private final AbstractC4283db f53943c;

        b(AbstractC4283db abstractC4283db, int i3) {
            super(abstractC4283db.size(), i3);
            this.f53943c = abstractC4283db;
        }

        @Override // com.applovin.impl.AbstractC4232c
        /* JADX INFO: renamed from: a */
        protected Object mo46740a(int i3) {
            return this.f53943c.get(i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.db$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c extends AbstractC4283db {

        /* JADX INFO: renamed from: c */
        final transient int f53944c;

        /* JADX INFO: renamed from: d */
        final transient int f53945d;

        c(int i3, int i4) {
            this.f53944c = i3;
            this.f53945d = i4;
        }

        @Override // com.applovin.impl.AbstractC4283db, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC4283db subList(int i3, int i4) {
            Preconditions.checkPositionIndexes(i3, i4, this.f53945d);
            AbstractC4283db abstractC4283db = AbstractC4283db.this;
            int i5 = this.f53944c;
            return abstractC4283db.subList(i3 + i5, i4 + i5);
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: b */
        Object[] mo46526b() {
            return AbstractC4283db.this.mo46526b();
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: c */
        int mo46527c() {
            return AbstractC4283db.this.mo46528d() + this.f53944c + this.f53945d;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: d */
        int mo46528d() {
            return AbstractC4283db.this.mo46528d() + this.f53944c;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: e */
        boolean mo46529e() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i3) {
            Preconditions.checkElementIndex(i3, this.f53945d);
            return AbstractC4283db.this.get(i3 + this.f53944c);
        }

        @Override // com.applovin.impl.AbstractC4283db, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.applovin.impl.AbstractC4283db, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.applovin.impl.AbstractC4283db, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i3) {
            return super.listIterator(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f53945d;
        }
    }

    AbstractC4283db() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47260a(Object obj) {
        return m47267b(obj);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47261a(Object obj, Object obj2) {
        return m47267b(obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47262a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m47267b(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47263a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return m47267b(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47264a(Collection collection) {
        if (!(collection instanceof AbstractC4208bb)) {
            return m47267b(collection.toArray());
        }
        AbstractC4283db abstractC4283dbMo46525a = ((AbstractC4208bb) collection).mo46525a();
        return abstractC4283dbMo46525a.mo46529e() ? m47266a(abstractC4283dbMo46525a.toArray()) : abstractC4283dbMo46525a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4283db m47265a(Comparator comparator, Iterable iterable) {
        Preconditions.checkNotNull(comparator);
        Object[] objArrM53147c = AbstractC5200vb.m53147c(iterable);
        AbstractC4362fg.m48017a(objArrM53147c);
        Arrays.sort(objArrM53147c, comparator);
        return m47266a(objArrM53147c);
    }

    /* JADX INFO: renamed from: a */
    static AbstractC4283db m47266a(Object[] objArr) {
        return m47268b(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC4283db m47267b(Object... objArr) {
        return m47266a(AbstractC4362fg.m48017a(objArr));
    }

    /* JADX INFO: renamed from: b */
    static AbstractC4283db m47268b(Object[] objArr, int i3) {
        return i3 == 0 ? m47271h() : new C4723mi(objArr, i3);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC4283db m47269c(Object[] objArr) {
        return objArr.length == 0 ? m47271h() : m47267b((Object[]) objArr.clone());
    }

    /* JADX INFO: renamed from: f */
    public static a m47270f() {
        return new a();
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC4283db m47271h() {
        return C4723mi.f56784f;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    int mo46524a(Object[] objArr, int i3) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i3 + i4] = get(i4);
        }
        return i3 + size;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    public final AbstractC4283db mo46525a() {
        return this;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a */
    public AbstractC4283db subList(int i3, int i4) {
        Preconditions.checkPositionIndexes(i3, i4, size());
        int i5 = i4 - i3;
        if (i5 == size()) {
            return this;
        }
        return i5 == 0 ? m47271h() : m47274b(i3, i4);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC4884qp listIterator(int i3) {
        Preconditions.checkPositionIndex(i3, size());
        return isEmpty() ? f53942b : new b(this, i3);
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    AbstractC4283db m47274b(int i3, int i4) {
        return new c(i3, i4 - i3);
    }

    @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return AbstractC4432hc.m48478a(this, obj);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC4884qp listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i3 = 1;
        for (int i4 = 0; i4 < size; i4++) {
            i3 = ~(~((i3 * 31) + get(i4).hashCode()));
        }
        return i3;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC4432hc.m48479b(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public AbstractC4841pp iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC4432hc.m48481d(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }
}
