package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: b */
    private transient Object f86512b;

    /* JADX INFO: renamed from: c */
    private transient int[] f86513c;

    /* JADX INFO: renamed from: d */
    transient Object[] f86514d;

    /* JADX INFO: renamed from: f */
    private transient int f86515f;

    /* JADX INFO: renamed from: g */
    private transient int f86516g;

    CompactHashSet() {
        mo79870w(3);
    }

    CompactHashSet(int i3) {
        mo79870w(i3);
    }

    /* JADX INFO: renamed from: A */
    private Object[] m79846A() {
        Object[] objArr = this.f86514d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: B */
    private int[] m79847B() {
        int[] iArr = this.f86513c;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: C */
    private Object m79848C() {
        Object obj = this.f86512b;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: E */
    private void m79849E(int i3) {
        int iMin;
        int length = m79847B().length;
        if (i3 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        mo79862D(iMin);
    }

    /* JADX INFO: renamed from: F */
    private int m79850F(int i3, int i4, int i5, int i6) {
        Object objM79876a = CompactHashing.m79876a(i4);
        int i7 = i4 - 1;
        if (i6 != 0) {
            CompactHashing.m79884i(objM79876a, i5 & i7, i6 + 1);
        }
        Object objM79848C = m79848C();
        int[] iArrM79847B = m79847B();
        for (int i8 = 0; i8 <= i3; i8++) {
            int iM79883h = CompactHashing.m79883h(objM79848C, i8);
            while (iM79883h != 0) {
                int i9 = iM79883h - 1;
                int i10 = iArrM79847B[i9];
                int iM79877b = CompactHashing.m79877b(i10, i3) | i8;
                int i11 = iM79877b & i7;
                int iM79883h2 = CompactHashing.m79883h(objM79876a, i11);
                CompactHashing.m79884i(objM79876a, i11, iM79883h);
                iArrM79847B[i9] = CompactHashing.m79879d(iM79877b, iM79883h2, i7);
                iM79883h = CompactHashing.m79878c(i10, i3);
            }
        }
        this.f86512b = objM79876a;
        m79853I(i7);
        return i7;
    }

    /* JADX INFO: renamed from: G */
    private void m79851G(int i3, Object obj) {
        m79846A()[i3] = obj;
    }

    /* JADX INFO: renamed from: H */
    private void m79852H(int i3, int i4) {
        m79847B()[i3] = i4;
    }

    /* JADX INFO: renamed from: I */
    private void m79853I(int i3) {
        this.f86515f = CompactHashing.m79879d(this.f86515f, 32 - Integer.numberOfLeadingZeros(i3), 31);
    }

    /* JADX INFO: renamed from: g */
    public static CompactHashSet m79856g() {
        return new CompactHashSet();
    }

    /* JADX INFO: renamed from: j */
    private Set m79857j(int i3) {
        return new LinkedHashSet(i3, 1.0f);
    }

    /* JADX INFO: renamed from: k */
    public static CompactHashSet m79858k(int i3) {
        return new CompactHashSet(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public Object m79859n(int i3) {
        return m79846A()[i3];
    }

    /* JADX INFO: renamed from: o */
    private int m79860o(int i3) {
        return m79847B()[i3];
    }

    /* JADX INFO: renamed from: u */
    private int m79861u() {
        return (1 << (this.f86515f & 31)) - 1;
    }

    /* JADX INFO: renamed from: D */
    void mo79862D(int i3) {
        this.f86513c = Arrays.copyOf(m79847B(), i3);
        this.f86514d = Arrays.copyOf(m79846A(), i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (m79873z()) {
            mo79864e();
        }
        Set setM79866m = m79866m();
        if (setM79866m != null) {
            return setM79866m.add(obj);
        }
        int[] iArrM79847B = m79847B();
        Object[] objArrM79846A = m79846A();
        int i3 = this.f86516g;
        int i4 = i3 + 1;
        int iM80159d = Hashing.m80159d(obj);
        int iM79861u = m79861u();
        int i5 = iM80159d & iM79861u;
        int iM79883h = CompactHashing.m79883h(m79848C(), i5);
        if (iM79883h != 0) {
            int iM79877b = CompactHashing.m79877b(iM80159d, iM79861u);
            int i6 = 0;
            while (true) {
                int i7 = iM79883h - 1;
                int i8 = iArrM79847B[i7];
                if (CompactHashing.m79877b(i8, iM79861u) == iM79877b && com.google.common.base.Objects.m79272a(obj, objArrM79846A[i7])) {
                    return false;
                }
                int iM79878c = CompactHashing.m79878c(i8, iM79861u);
                i6++;
                if (iM79878c != 0) {
                    iM79883h = iM79878c;
                } else {
                    if (i6 >= 9) {
                        return mo79865f().add(obj);
                    }
                    if (i4 > iM79861u) {
                        iM79861u = m79850F(iM79861u, CompactHashing.m79880e(iM79861u), iM80159d, i3);
                    } else {
                        iArrM79847B[i7] = CompactHashing.m79879d(i8, i4, iM79861u);
                    }
                }
            }
        } else if (i4 > iM79861u) {
            iM79861u = m79850F(iM79861u, CompactHashing.m79880e(iM79861u), iM80159d, i3);
        } else {
            CompactHashing.m79884i(m79848C(), i5, i4);
        }
        m79849E(i4);
        mo79871x(i3, obj, iM80159d, iM79861u);
        this.f86516g = i4;
        m79869v();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (m79873z()) {
            return;
        }
        m79869v();
        Set setM79866m = m79866m();
        if (setM79866m != null) {
            this.f86515f = Ints.m81712f(size(), 3, 1073741823);
            setM79866m.clear();
            this.f86512b = null;
            this.f86516g = 0;
            return;
        }
        Arrays.fill(m79846A(), 0, this.f86516g, (Object) null);
        CompactHashing.m79882g(m79848C());
        Arrays.fill(m79847B(), 0, this.f86516g, 0);
        this.f86516g = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (m79873z()) {
            return false;
        }
        Set setM79866m = m79866m();
        if (setM79866m != null) {
            return setM79866m.contains(obj);
        }
        int iM80159d = Hashing.m80159d(obj);
        int iM79861u = m79861u();
        int iM79883h = CompactHashing.m79883h(m79848C(), iM80159d & iM79861u);
        if (iM79883h == 0) {
            return false;
        }
        int iM79877b = CompactHashing.m79877b(iM80159d, iM79861u);
        do {
            int i3 = iM79883h - 1;
            int iM79860o = m79860o(i3);
            if (CompactHashing.m79877b(iM79860o, iM79861u) == iM79877b && com.google.common.base.Objects.m79272a(obj, m79859n(i3))) {
                return true;
            }
            iM79883h = CompactHashing.m79878c(iM79860o, iM79861u);
        } while (iM79883h != 0);
        return false;
    }

    /* JADX INFO: renamed from: d */
    int mo79863d(int i3, int i4) {
        return i3 - 1;
    }

    /* JADX INFO: renamed from: e */
    int mo79864e() {
        Preconditions.m79310x(m79873z(), "Arrays already allocated");
        int i3 = this.f86515f;
        int iM79885j = CompactHashing.m79885j(i3);
        this.f86512b = CompactHashing.m79876a(iM79885j);
        m79853I(iM79885j - 1);
        this.f86513c = new int[i3];
        this.f86514d = new Object[i3];
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    Set mo79865f() {
        Set setM79857j = m79857j(m79861u() + 1);
        int iMo79867p = mo79867p();
        while (iMo79867p >= 0) {
            setM79857j.add(m79859n(iMo79867p));
            iMo79867p = mo79868s(iMo79867p);
        }
        this.f86512b = setM79857j;
        this.f86513c = null;
        this.f86514d = null;
        m79869v();
        return setM79857j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Set setM79866m = m79866m();
        return setM79866m != null ? setM79866m.iterator() : new Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1

            /* JADX INFO: renamed from: b */
            int f86517b;

            /* JADX INFO: renamed from: c */
            int f86518c;

            /* JADX INFO: renamed from: d */
            int f86519d = -1;

            {
                this.f86517b = CompactHashSet.this.f86515f;
                this.f86518c = CompactHashSet.this.mo79867p();
            }

            /* JADX INFO: renamed from: a */
            private void m79874a() {
                if (CompactHashSet.this.f86515f != this.f86517b) {
                    throw new ConcurrentModificationException();
                }
            }

            /* JADX INFO: renamed from: b */
            void m79875b() {
                this.f86517b += 32;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86518c >= 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                m79874a();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i3 = this.f86518c;
                this.f86519d = i3;
                Object objM79859n = CompactHashSet.this.m79859n(i3);
                this.f86518c = CompactHashSet.this.mo79868s(this.f86518c);
                return objM79859n;
            }

            @Override // java.util.Iterator
            public void remove() {
                m79874a();
                CollectPreconditions.m79771e(this.f86519d >= 0);
                m79875b();
                CompactHashSet compactHashSet = CompactHashSet.this;
                compactHashSet.remove(compactHashSet.m79859n(this.f86519d));
                this.f86518c = CompactHashSet.this.mo79863d(this.f86518c, this.f86519d);
                this.f86519d = -1;
            }
        };
    }

    /* JADX INFO: renamed from: m */
    Set m79866m() {
        Object obj = this.f86512b;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    int mo79867p() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (m79873z()) {
            return false;
        }
        Set setM79866m = m79866m();
        if (setM79866m != null) {
            return setM79866m.remove(obj);
        }
        int iM79861u = m79861u();
        int iM79881f = CompactHashing.m79881f(obj, null, iM79861u, m79848C(), m79847B(), m79846A(), null);
        if (iM79881f == -1) {
            return false;
        }
        mo79872y(iM79881f, iM79861u);
        this.f86516g--;
        m79869v();
        return true;
    }

    /* JADX INFO: renamed from: s */
    int mo79868s(int i3) {
        int i4 = i3 + 1;
        if (i4 < this.f86516g) {
            return i4;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set setM79866m = m79866m();
        return setM79866m != null ? setM79866m.size() : this.f86516g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (m79873z()) {
            return new Object[0];
        }
        Set setM79866m = m79866m();
        return setM79866m != null ? setM79866m.toArray() : Arrays.copyOf(m79846A(), this.f86516g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (!m79873z()) {
            Set setM79866m = m79866m();
            return setM79866m != null ? setM79866m.toArray(objArr) : ObjectArrays.m80865j(m79846A(), 0, this.f86516g, objArr);
        }
        if (objArr.length > 0) {
            objArr[0] = null;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: v */
    void m79869v() {
        this.f86515f += 32;
    }

    /* JADX INFO: renamed from: w */
    void mo79870w(int i3) {
        Preconditions.m79291e(i3 >= 0, "Expected size must be >= 0");
        this.f86515f = Ints.m81712f(i3, 1, 1073741823);
    }

    /* JADX INFO: renamed from: x */
    void mo79871x(int i3, Object obj, int i4, int i5) {
        m79852H(i3, CompactHashing.m79879d(i4, 0, i5));
        m79851G(i3, obj);
    }

    /* JADX INFO: renamed from: y */
    void mo79872y(int i3, int i4) {
        Object objM79848C = m79848C();
        int[] iArrM79847B = m79847B();
        Object[] objArrM79846A = m79846A();
        int size = size();
        int i5 = size - 1;
        if (i3 >= i5) {
            objArrM79846A[i3] = null;
            iArrM79847B[i3] = 0;
            return;
        }
        Object obj = objArrM79846A[i5];
        objArrM79846A[i3] = obj;
        objArrM79846A[i5] = null;
        iArrM79847B[i3] = iArrM79847B[i5];
        iArrM79847B[i5] = 0;
        int iM80159d = Hashing.m80159d(obj) & i4;
        int iM79883h = CompactHashing.m79883h(objM79848C, iM80159d);
        if (iM79883h == size) {
            CompactHashing.m79884i(objM79848C, iM80159d, i3 + 1);
            return;
        }
        while (true) {
            int i6 = iM79883h - 1;
            int i7 = iArrM79847B[i6];
            int iM79878c = CompactHashing.m79878c(i7, i4);
            if (iM79878c == size) {
                iArrM79847B[i6] = CompactHashing.m79879d(i7, i3 + 1, i4);
                return;
            }
            iM79883h = iM79878c;
        }
    }

    /* JADX INFO: renamed from: z */
    boolean m79873z() {
        return this.f86512b == null;
    }
}
