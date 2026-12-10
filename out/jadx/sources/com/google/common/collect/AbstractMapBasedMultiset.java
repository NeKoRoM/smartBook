package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultiset<E> extends AbstractMultiset<E> implements Serializable {

    /* JADX INFO: renamed from: d */
    transient ObjectCountHashMap f86413d;

    /* JADX INFO: renamed from: f */
    transient long f86414f;

    /* JADX INFO: loaded from: classes10.dex */
    abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        int f86417b;

        /* JADX INFO: renamed from: c */
        int f86418c = -1;

        /* JADX INFO: renamed from: d */
        int f86419d;

        Itr() {
            this.f86417b = AbstractMapBasedMultiset.this.f86413d.mo80881e();
            this.f86419d = AbstractMapBasedMultiset.this.f86413d.f87157d;
        }

        /* JADX INFO: renamed from: a */
        private void m79691a() {
            if (AbstractMapBasedMultiset.this.f86413d.f87157d != this.f86419d) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b */
        abstract Object mo79689b(int i3);

        @Override // java.util.Iterator
        public boolean hasNext() {
            m79691a();
            return this.f86417b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objMo79689b = mo79689b(this.f86417b);
            int i3 = this.f86417b;
            this.f86418c = i3;
            this.f86417b = AbstractMapBasedMultiset.this.f86413d.mo80890s(i3);
            return objMo79689b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m79691a();
            CollectPreconditions.m79771e(this.f86418c != -1);
            AbstractMapBasedMultiset abstractMapBasedMultiset = AbstractMapBasedMultiset.this;
            abstractMapBasedMultiset.f86414f -= (long) abstractMapBasedMultiset.f86413d.m80894x(this.f86418c);
            this.f86417b = AbstractMapBasedMultiset.this.f86413d.mo80891t(this.f86417b, this.f86418c);
            this.f86418c = -1;
            this.f86419d = AbstractMapBasedMultiset.this.f86413d.f87157d;
        }
    }

    AbstractMapBasedMultiset(int i3) {
        this.f86413d = mo79685k(i3);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public final int mo79679R1(Object obj) {
        return this.f86413d.m80882f(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: X0 */
    public final int mo79680X0(Object obj, int i3) {
        CollectPreconditions.m79768b(i3, "count");
        ObjectCountHashMap objectCountHashMap = this.f86413d;
        int iM80893v = i3 == 0 ? objectCountHashMap.m80893v(obj) : objectCountHashMap.m80892u(obj, i3);
        this.f86414f += (long) (i3 - iM80893v);
        return iM80893v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f86413d.mo80879a();
        this.f86414f = 0L;
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: e */
    final int mo79681e() {
        return this.f86413d.m80878C();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: f */
    final Iterator mo79682f() {
        return new AbstractMapBasedMultiset<E>.Itr<E>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.1
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            /* JADX INFO: renamed from: b */
            Object mo79689b(int i3) {
                return AbstractMapBasedMultiset.this.f86413d.m80884i(i3);
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: g */
    final Iterator mo79683g() {
        return new AbstractMapBasedMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry mo79689b(int i3) {
                return AbstractMapBasedMultiset.this.f86413d.m80883g(i3);
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public final Iterator iterator() {
        return Multisets.m80830i(this);
    }

    /* JADX INFO: renamed from: j */
    void m79684j(Multiset multiset) {
        Preconditions.m79303q(multiset);
        int iMo80881e = this.f86413d.mo80881e();
        while (iMo80881e >= 0) {
            multiset.mo79686q(this.f86413d.m80884i(iMo80881e), this.f86413d.m80885k(iMo80881e));
            iMo80881e = this.f86413d.mo80890s(iMo80881e);
        }
    }

    /* JADX INFO: renamed from: k */
    abstract ObjectCountHashMap mo79685k(int i3);

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: q */
    public final int mo79686q(Object obj, int i3) {
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        Preconditions.m79293g(i3 > 0, "occurrences cannot be negative: %s", i3);
        int iM80886m = this.f86413d.m80886m(obj);
        if (iM80886m == -1) {
            this.f86413d.m80892u(obj, i3);
            this.f86414f += (long) i3;
            return 0;
        }
        int iM80885k = this.f86413d.m80885k(iM80886m);
        long j3 = i3;
        long j4 = ((long) iM80885k) + j3;
        Preconditions.m79295i(j4 <= 2147483647L, "too many occurrences: %s", j4);
        this.f86413d.m80877B(iM80886m, (int) j4);
        this.f86414f += j3;
        return iM80885k;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public final boolean mo79687r0(Object obj, int i3, int i4) {
        CollectPreconditions.m79768b(i3, "oldCount");
        CollectPreconditions.m79768b(i4, "newCount");
        int iM80886m = this.f86413d.m80886m(obj);
        if (iM80886m == -1) {
            if (i3 != 0) {
                return false;
            }
            if (i4 > 0) {
                this.f86413d.m80892u(obj, i4);
                this.f86414f += (long) i4;
            }
            return true;
        }
        if (this.f86413d.m80885k(iM80886m) != i3) {
            return false;
        }
        if (i4 == 0) {
            this.f86413d.m80894x(iM80886m);
            this.f86414f -= (long) i3;
        } else {
            this.f86413d.m80877B(iM80886m, i4);
            this.f86414f += (long) (i4 - i3);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final int size() {
        return Ints.m81719m(this.f86414f);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public final int mo79688w1(Object obj, int i3) {
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        Preconditions.m79293g(i3 > 0, "occurrences cannot be negative: %s", i3);
        int iM80886m = this.f86413d.m80886m(obj);
        if (iM80886m == -1) {
            return 0;
        }
        int iM80885k = this.f86413d.m80885k(iM80886m);
        if (iM80885k > i3) {
            this.f86413d.m80877B(iM80886m, iM80885k - i3);
        } else {
            this.f86413d.m80894x(iM80886m);
            i3 = iM80885k;
        }
        this.f86414f -= (long) i3;
        return iM80885k;
    }
}
