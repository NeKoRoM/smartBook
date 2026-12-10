package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: b */
    private static final Object[] f86673b = new Object[0];

    static abstract class ArrayBasedBuilder<E> extends Builder<E> {

        /* JADX INFO: renamed from: a */
        Object[] f86674a;

        /* JADX INFO: renamed from: b */
        int f86675b;

        /* JADX INFO: renamed from: c */
        boolean f86676c;

        ArrayBasedBuilder(int i3) {
            CollectPreconditions.m79768b(i3, "initialCapacity");
            this.f86674a = new Object[i3];
            this.f86675b = 0;
        }

        /* JADX INFO: renamed from: h */
        private void m80185h(int i3) {
            Object[] objArr = this.f86674a;
            if (objArr.length < i3) {
                this.f86674a = Arrays.copyOf(objArr, Builder.m80191d(objArr.length, i3));
                this.f86676c = false;
            } else if (this.f86676c) {
                this.f86674a = (Object[]) objArr.clone();
                this.f86676c = false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* JADX INFO: renamed from: b */
        public Builder mo80187b(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m80185h(this.f86675b + collection.size());
                if (collection instanceof ImmutableCollection) {
                    this.f86675b = ((ImmutableCollection) collection).mo80181d(this.f86674a, this.f86675b);
                    return this;
                }
            }
            super.mo80187b(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ArrayBasedBuilder mo80186a(Object obj) {
            Preconditions.m79303q(obj);
            m80185h(this.f86675b + 1);
            Object[] objArr = this.f86674a;
            int i3 = this.f86675b;
            this.f86675b = i3 + 1;
            objArr[i3] = obj;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m80189f(Object... objArr) {
            m80190g(objArr, objArr.length);
            return this;
        }

        /* JADX INFO: renamed from: g */
        final void m80190g(Object[] objArr, int i3) {
            ObjectArrays.m80858c(objArr, i3);
            m80185h(this.f86675b + i3);
            System.arraycopy(objArr, 0, this.f86674a, this.f86675b, i3);
            this.f86675b += i3;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @DoNotMock
    public static abstract class Builder<E> {
        Builder() {
        }

        /* JADX INFO: renamed from: d */
        static int m80191d(int i3, int i4) {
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

        /* JADX INFO: renamed from: a */
        public abstract Builder mo80186a(Object obj);

        /* JADX INFO: renamed from: b */
        public Builder mo80187b(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo80186a(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m80192c(Iterator it) {
            while (it.hasNext()) {
                mo80186a(it.next());
            }
            return this;
        }
    }

    ImmutableCollection() {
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
    public ImmutableList mo80015b() {
        return isEmpty() ? ImmutableList.m80208z() : ImmutableList.m80200m(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: d */
    int mo80181d(Object[] objArr, int i3) {
        UnmodifiableIterator it = iterator();
        while (it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: e */
    Object[] mo80182e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    int mo80183f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: g */
    int mo80184g() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: j */
    abstract boolean mo79766j();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract UnmodifiableIterator iterator();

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
        return toArray(f86673b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Preconditions.m79303q(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo80182e = mo80182e();
            if (objArrMo80182e != null) {
                return Platform.m80911a(objArrMo80182e, mo80184g(), mo80183f(), objArr);
            }
            objArr = ObjectArrays.m80862g(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo80181d(objArr, 0);
        return objArr;
    }
}
