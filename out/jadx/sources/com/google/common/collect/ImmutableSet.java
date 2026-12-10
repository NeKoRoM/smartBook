package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    /* JADX INFO: renamed from: c */
    private transient ImmutableList f86765c;

    public static class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {

        /* JADX INFO: renamed from: d */
        Object[] f86766d;

        /* JADX INFO: renamed from: e */
        private int f86767e;

        public Builder() {
            super(4);
        }

        /* JADX INFO: renamed from: m */
        private void m80314m(Object obj) {
            Objects.requireNonNull(this.f86766d);
            int length = this.f86766d.length - 1;
            int iHashCode = obj.hashCode();
            int iM80158c = Hashing.m80158c(iHashCode);
            while (true) {
                int i3 = iM80158c & length;
                Object[] objArr = this.f86766d;
                Object obj2 = objArr[i3];
                if (obj2 == null) {
                    objArr[i3] = obj;
                    this.f86767e += iHashCode;
                    super.mo80186a(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM80158c = i3 + 1;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Builder mo80186a(Object obj) {
            Preconditions.m79303q(obj);
            if (this.f86766d != null && ImmutableSet.m80308p(this.f86675b) <= this.f86766d.length) {
                m80314m(obj);
                return this;
            }
            this.f86766d = null;
            super.mo80186a(obj);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public Builder mo80316j(Object... objArr) {
            if (this.f86766d != null) {
                for (Object obj : objArr) {
                    mo80186a(obj);
                }
            } else {
                super.m80189f(objArr);
            }
            return this;
        }

        /* JADX INFO: renamed from: k */
        public Builder mo80317k(Iterable iterable) {
            Preconditions.m79303q(iterable);
            if (this.f86766d != null) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    mo80186a(it.next());
                }
            } else {
                super.mo80187b(iterable);
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder mo80318l(Iterator it) {
            Preconditions.m79303q(it);
            while (it.hasNext()) {
                mo80186a(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: n */
        public ImmutableSet mo80319n() {
            ImmutableSet immutableSetM80309s;
            int i3 = this.f86675b;
            if (i3 == 0) {
                return ImmutableSet.m80298A();
            }
            if (i3 == 1) {
                Object obj = this.f86674a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.m80299B(obj);
            }
            if (this.f86766d == null || ImmutableSet.m80308p(i3) != this.f86766d.length) {
                immutableSetM80309s = ImmutableSet.m80309s(this.f86675b, this.f86674a);
                this.f86675b = immutableSetM80309s.size();
            } else {
                Object[] objArrCopyOf = ImmutableSet.m80304G(this.f86675b, this.f86674a.length) ? Arrays.copyOf(this.f86674a, this.f86675b) : this.f86674a;
                int i4 = this.f86767e;
                Object[] objArr = this.f86766d;
                immutableSetM80309s = new RegularImmutableSet(objArrCopyOf, i4, objArr, objArr.length - 1, this.f86675b);
            }
            this.f86676c = true;
            this.f86766d = null;
            return immutableSetM80309s;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class SerializedForm implements Serializable {
    }

    ImmutableSet() {
    }

    /* JADX INFO: renamed from: A */
    public static ImmutableSet m80298A() {
        return RegularImmutableSet.f87216k;
    }

    /* JADX INFO: renamed from: B */
    public static ImmutableSet m80299B(Object obj) {
        return new SingletonImmutableSet(obj);
    }

    /* JADX INFO: renamed from: C */
    public static ImmutableSet m80300C(Object obj, Object obj2) {
        return m80309s(2, obj, obj2);
    }

    /* JADX INFO: renamed from: D */
    public static ImmutableSet m80301D(Object obj, Object obj2, Object obj3) {
        return m80309s(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: E */
    public static ImmutableSet m80302E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m80309s(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: F */
    public static ImmutableSet m80303F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        Preconditions.m79291e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m80309s(length, objArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static boolean m80304G(int i3, int i4) {
        return i3 < (i4 >> 1) + (i4 >> 2);
    }

    /* JADX INFO: renamed from: o */
    public static Builder m80307o() {
        return new Builder();
    }

    /* JADX INFO: renamed from: p */
    static int m80308p(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            Preconditions.m79291e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static ImmutableSet m80309s(int i3, Object... objArr) {
        if (i3 == 0) {
            return m80298A();
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m80299B(obj);
        }
        int iM80308p = m80308p(i3);
        Object[] objArr2 = new Object[iM80308p];
        int i4 = iM80308p - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object objM80856a = ObjectArrays.m80856a(objArr[i7], i7);
            int iHashCode = objM80856a.hashCode();
            int iM80158c = Hashing.m80158c(iHashCode);
            while (true) {
                int i8 = iM80158c & i4;
                Object obj2 = objArr2[i8];
                if (obj2 == null) {
                    objArr[i6] = objM80856a;
                    objArr2[i8] = objM80856a;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (obj2.equals(objM80856a)) {
                    break;
                }
                iM80158c++;
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (m80308p(i6) < iM80308p / 2) {
            return m80309s(i6, objArr);
        }
        if (m80304G(i6, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new RegularImmutableSet(objArr, i5, objArr2, i4, i6);
    }

    /* JADX INFO: renamed from: u */
    public static ImmutableSet m80310u(Iterable iterable) {
        return iterable instanceof Collection ? m80311v((Collection) iterable) : m80312w(iterable.iterator());
    }

    /* JADX INFO: renamed from: v */
    public static ImmutableSet m80311v(Collection collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet immutableSet = (ImmutableSet) collection;
            if (!immutableSet.mo79766j()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return m80309s(array.length, array);
    }

    /* JADX INFO: renamed from: w */
    public static ImmutableSet m80312w(Iterator it) {
        if (!it.hasNext()) {
            return m80298A();
        }
        Object next = it.next();
        return !it.hasNext() ? m80299B(next) : new Builder().mo80186a(next).mo80318l(it).mo80319n();
    }

    /* JADX INFO: renamed from: x */
    public static ImmutableSet m80313x(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m80309s(objArr.length, (Object[]) objArr.clone()) : m80299B(objArr[0]);
        }
        return m80298A();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: b */
    public ImmutableList mo80015b() {
        ImmutableList immutableList = this.f86765c;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListMo80251y = mo80251y();
        this.f86765c = immutableListMo80251y;
        return immutableListMo80251y;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && mo80016z() && ((ImmutableSet) obj).mo80016z() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Sets.m80984b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.m80988f(this);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public abstract UnmodifiableIterator iterator();

    /* JADX INFO: renamed from: y */
    ImmutableList mo80251y() {
        return ImmutableList.m80200m(toArray());
    }

    /* JADX INFO: renamed from: z */
    boolean mo80016z() {
        return false;
    }
}
