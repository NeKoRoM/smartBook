package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSortedMultiset<E> extends ImmutableSortedMultisetFauxverideShim<E> implements SortedMultiset<E> {

    /* JADX INFO: renamed from: f */
    transient ImmutableSortedMultiset f86783f;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder<E> extends ImmutableMultiset.Builder<E> {

        /* JADX INFO: renamed from: d */
        private final Comparator f86784d;

        /* JADX INFO: renamed from: e */
        Object[] f86785e;

        /* JADX INFO: renamed from: f */
        private int[] f86786f;

        /* JADX INFO: renamed from: g */
        private int f86787g;

        /* JADX INFO: renamed from: h */
        private boolean f86788h;

        /* JADX INFO: renamed from: n */
        private void m80357n(boolean z2) {
            int i3 = this.f86787g;
            if (i3 == 0) {
                return;
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f86785e, i3);
            Arrays.sort(objArrCopyOf, this.f86784d);
            int i4 = 1;
            for (int i5 = 1; i5 < objArrCopyOf.length; i5++) {
                if (this.f86784d.compare(objArrCopyOf[i4 - 1], objArrCopyOf[i5]) < 0) {
                    objArrCopyOf[i4] = objArrCopyOf[i5];
                    i4++;
                }
            }
            Arrays.fill(objArrCopyOf, i4, this.f86787g, (Object) null);
            if (z2) {
                int i6 = i4 * 4;
                int i7 = this.f86787g;
                if (i6 > i7 * 3) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, IntMath.m81583j(i7, (i7 / 2) + 1));
                }
            }
            int[] iArr = new int[objArrCopyOf.length];
            for (int i8 = 0; i8 < this.f86787g; i8++) {
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i4, this.f86785e[i8], this.f86784d);
                int i9 = this.f86786f[i8];
                if (i9 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i9;
                } else {
                    iArr[iBinarySearch] = ~i9;
                }
            }
            this.f86785e = objArrCopyOf;
            this.f86786f = iArr;
            this.f86787g = i4;
        }

        /* JADX INFO: renamed from: o */
        private void m80358o() {
            m80357n(false);
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int i5 = this.f86787g;
                if (i3 >= i5) {
                    Arrays.fill(this.f86785e, i4, i5, (Object) null);
                    Arrays.fill(this.f86786f, i4, this.f86787g, 0);
                    this.f86787g = i4;
                    return;
                }
                int[] iArr = this.f86786f;
                int i6 = iArr[i3];
                if (i6 > 0) {
                    Object[] objArr = this.f86785e;
                    objArr[i4] = objArr[i3];
                    iArr[i4] = i6;
                    i4++;
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: p */
        private void m80359p() {
            int i3 = this.f86787g;
            Object[] objArr = this.f86785e;
            if (i3 == objArr.length) {
                m80357n(true);
            } else if (this.f86788h) {
                this.f86785e = Arrays.copyOf(objArr, objArr.length);
            }
            this.f86788h = false;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Builder mo80186a(Object obj) {
            return mo80273g(obj, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Builder mo80272f(Iterable iterable) {
            if (iterable instanceof Multiset) {
                for (Multiset.Entry entry : ((Multiset) iterable).entrySet()) {
                    mo80273g(entry.mo80032a(), entry.getCount());
                }
            } else {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    mo80186a(it.next());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Builder mo80273g(Object obj, int i3) {
            Preconditions.m79303q(obj);
            CollectPreconditions.m79768b(i3, "occurrences");
            if (i3 == 0) {
                return this;
            }
            m80359p();
            Object[] objArr = this.f86785e;
            int i4 = this.f86787g;
            objArr[i4] = obj;
            this.f86786f[i4] = i3;
            this.f86787g = i4 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedMultiset mo80274h() {
            m80358o();
            int i3 = this.f86787g;
            if (i3 == 0) {
                return ImmutableSortedMultiset.m80355x(this.f86784d);
            }
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.m80364H(this.f86784d, i3, this.f86785e);
            long[] jArr = new long[this.f86787g + 1];
            int i4 = 0;
            while (i4 < this.f86787g) {
                int i5 = i4 + 1;
                jArr[i5] = jArr[i4] + ((long) this.f86786f[i4]);
                i4 = i5;
            }
            this.f86788h = true;
            return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f86787g);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class SerializedForm<E> implements Serializable {
    }

    ImmutableSortedMultiset() {
    }

    /* JADX INFO: renamed from: x */
    static ImmutableSortedMultiset m80355x(Comparator comparator) {
        return Ordering.m80903f().equals(comparator) ? RegularImmutableSortedMultiset.f87223l : new RegularImmutableSortedMultiset(comparator);
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: A */
    public abstract ImmutableSortedMultiset mo79979T1(Object obj, BoundType boundType);

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final Comparator comparator() {
        return mo79697i().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    public final Multiset.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: v */
    public ImmutableSortedMultiset mo79712r() {
        ImmutableSortedMultiset immutableSortedMultisetM80355x = this.f86783f;
        if (immutableSortedMultisetM80355x == null) {
            immutableSortedMultisetM80355x = isEmpty() ? m80355x(Ordering.m80902b(comparator()).mo79730m()) : new DescendingImmutableSortedMultiset(this);
            this.f86783f = immutableSortedMultisetM80355x;
        }
        return immutableSortedMultisetM80355x;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: w */
    public abstract ImmutableSortedSet mo79697i();

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y */
    public abstract ImmutableSortedMultiset mo79985y0(Object obj, BoundType boundType);

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        Preconditions.m79298l(comparator().compare(obj, obj2) <= 0, "Expected lowerBound <= upperBound but %s > %s", obj, obj2);
        return mo79979T1(obj, boundType).mo79985y0(obj2, boundType2);
    }
}
