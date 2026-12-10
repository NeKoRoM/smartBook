package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EnumMultiset<E extends Enum<E>> extends AbstractMultiset<E> implements Serializable {

    /* JADX INFO: renamed from: d */
    private transient Class f86584d;

    /* JADX INFO: renamed from: f */
    private transient Enum[] f86585f;

    /* JADX INFO: renamed from: g */
    private transient int[] f86586g;

    /* JADX INFO: renamed from: h */
    private transient int f86587h;

    /* JADX INFO: renamed from: i */
    private transient long f86588i;

    /* JADX INFO: loaded from: classes14.dex */
    abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        int f86593b = 0;

        /* JADX INFO: renamed from: c */
        int f86594c = -1;

        Itr() {
        }

        /* JADX INFO: renamed from: a */
        abstract Object mo80029a(int i3);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f86593b < EnumMultiset.this.f86585f.length) {
                int[] iArr = EnumMultiset.this.f86586g;
                int i3 = this.f86593b;
                if (iArr[i3] > 0) {
                    return true;
                }
                this.f86593b = i3 + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objMo80029a = mo80029a(this.f86593b);
            int i3 = this.f86593b;
            this.f86594c = i3;
            this.f86593b = i3 + 1;
            return objMo80029a;
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m79771e(this.f86594c >= 0);
            if (EnumMultiset.this.f86586g[this.f86594c] > 0) {
                EnumMultiset.m80023m(EnumMultiset.this);
                EnumMultiset enumMultiset = EnumMultiset.this;
                EnumMultiset.m80024n(enumMultiset, enumMultiset.f86586g[this.f86594c]);
                EnumMultiset.this.f86586g[this.f86594c] = 0;
            }
            this.f86594c = -1;
        }
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ int m80023m(EnumMultiset enumMultiset) {
        int i3 = enumMultiset.f86587h;
        enumMultiset.f86587h = i3 - 1;
        return i3;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ long m80024n(EnumMultiset enumMultiset, long j3) {
        long j4 = enumMultiset.f86588i - j3;
        enumMultiset.f86588i = j4;
        return j4;
    }

    /* JADX INFO: renamed from: p */
    private void m80025p(Object obj) {
        Preconditions.m79303q(obj);
        if (m80026s(obj)) {
            return;
        }
        String strValueOf = String.valueOf(this.f86584d);
        String strValueOf2 = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
        sb.append("Expected an ");
        sb.append(strValueOf);
        sb.append(" but got ");
        sb.append(strValueOf2);
        throw new ClassCastException(sb.toString());
    }

    /* JADX INFO: renamed from: s */
    private boolean m80026s(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f86585f;
        return iOrdinal < enumArr.length && enumArr[iOrdinal] == r5;
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        if (obj == null || !m80026s(obj)) {
            return 0;
        }
        return this.f86586g[((Enum) obj).ordinal()];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.f86586g, 0);
        this.f86588i = 0L;
        this.f86587h = 0;
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: e */
    int mo79681e() {
        return this.f86587h;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: f */
    Iterator mo79682f() {
        return new EnumMultiset<E>.Itr<E>() { // from class: com.google.common.collect.EnumMultiset.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Enum mo80029a(int i3) {
                return EnumMultiset.this.f86585f[i3];
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: g */
    Iterator mo79683g() {
        return new EnumMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.EnumMultiset.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry mo80029a(final int i3) {
                return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.EnumMultiset.2.1
                    @Override // com.google.common.collect.Multiset.Entry
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Enum mo80032a() {
                        return EnumMultiset.this.f86585f[i3];
                    }

                    @Override // com.google.common.collect.Multiset.Entry
                    public int getCount() {
                        return EnumMultiset.this.f86586g[i3];
                    }
                };
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ Set mo79697i() {
        return super.mo79697i();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator iterator() {
        return Multisets.m80830i(this);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public int mo79686q(Enum r9, int i3) {
        m80025p(r9);
        CollectPreconditions.m79768b(i3, "occurrences");
        if (i3 == 0) {
            return mo79679R1(r9);
        }
        int iOrdinal = r9.ordinal();
        int i4 = this.f86586g[iOrdinal];
        long j3 = i3;
        long j4 = ((long) i4) + j3;
        Preconditions.m79295i(j4 <= 2147483647L, "too many occurrences: %s", j4);
        this.f86586g[iOrdinal] = (int) j4;
        if (i4 == 0) {
            this.f86587h++;
        }
        this.f86588i += j3;
        return i4;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public /* bridge */ /* synthetic */ boolean mo79687r0(Object obj, int i3, int i4) {
        return super.mo79687r0(obj, i3, i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.m81719m(this.f86588i);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int mo79680X0(Enum r7, int i3) {
        m80025p(r7);
        CollectPreconditions.m79768b(i3, "count");
        int iOrdinal = r7.ordinal();
        int[] iArr = this.f86586g;
        int i4 = iArr[iOrdinal];
        iArr[iOrdinal] = i3;
        this.f86588i += (long) (i3 - i4);
        if (i4 == 0 && i3 > 0) {
            this.f86587h++;
        } else if (i4 > 0 && i3 == 0) {
            this.f86587h--;
        }
        return i4;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public int mo79688w1(Object obj, int i3) {
        if (obj == null || !m80026s(obj)) {
            return 0;
        }
        Enum r2 = (Enum) obj;
        CollectPreconditions.m79768b(i3, "occurrences");
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        int iOrdinal = r2.ordinal();
        int[] iArr = this.f86586g;
        int i4 = iArr[iOrdinal];
        if (i4 == 0) {
            return 0;
        }
        if (i4 <= i3) {
            iArr[iOrdinal] = 0;
            this.f86587h--;
            this.f86588i -= (long) i4;
        } else {
            iArr[iOrdinal] = i4 - i3;
            this.f86588i -= (long) i3;
        }
        return i4;
    }
}
