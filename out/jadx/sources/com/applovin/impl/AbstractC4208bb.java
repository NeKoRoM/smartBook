package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: com.applovin.impl.bb */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4208bb extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final Object[] f53324a = new Object[0];

    /* JADX INFO: renamed from: com.applovin.impl.bb$a */
    /* JADX INFO: loaded from: classes4.dex */
    static abstract class a extends b {

        /* JADX INFO: renamed from: a */
        Object[] f53325a;

        /* JADX INFO: renamed from: b */
        int f53326b;

        /* JADX INFO: renamed from: c */
        boolean f53327c;

        a(int i3) {
            AbstractC4819p3.m50632a(i3, "initialCapacity");
            this.f53325a = new Object[i3];
            this.f53326b = 0;
        }

        /* JADX INFO: renamed from: a */
        private void m46530a(int i3) {
            Object[] objArr = this.f53325a;
            if (objArr.length < i3) {
                this.f53325a = Arrays.copyOf(objArr, b.m46532a(objArr.length, i3));
                this.f53327c = false;
            } else if (this.f53327c) {
                this.f53325a = (Object[]) objArr.clone();
                this.f53327c = false;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m46531a(Object obj) {
            Preconditions.checkNotNull(obj);
            m46530a(this.f53326b + 1);
            Object[] objArr = this.f53325a;
            int i3 = this.f53326b;
            this.f53326b = i3 + 1;
            objArr[i3] = obj;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bb$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        static int m46532a(int i3, int i4) {
            if (i4 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i3 + (i3 >> 1) + 1;
            if (iHighestOneBit < i4) {
                iHighestOneBit = Integer.highestOneBit(i4 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }
    }

    AbstractC4208bb() {
    }

    /* JADX INFO: renamed from: a */
    abstract int mo46524a(Object[] objArr, int i3);

    /* JADX INFO: renamed from: a */
    public AbstractC4283db mo46525a() {
        return isEmpty() ? AbstractC4283db.m47271h() : AbstractC4283db.m47266a(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    Object[] mo46526b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    int mo46527c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: d */
    int mo46528d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    abstract boolean mo46529e();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract AbstractC4841pp iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f53324a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Preconditions.checkNotNull(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo46526b = mo46526b();
            if (objArrMo46526b != null) {
                return AbstractC4722mh.m50139a(objArrMo46526b, mo46528d(), mo46527c(), objArr);
            }
            objArr = AbstractC4362fg.m48019b(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo46524a(objArr, 0);
        return objArr;
    }
}
