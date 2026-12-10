package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    /* JADX INFO: renamed from: h */
    private transient int[] f86525h;

    /* JADX INFO: renamed from: i */
    private transient int[] f86526i;

    /* JADX INFO: renamed from: j */
    private transient int f86527j;

    /* JADX INFO: renamed from: k */
    private transient int f86528k;

    CompactLinkedHashSet(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: L */
    public static CompactLinkedHashSet m79894L(int i3) {
        return new CompactLinkedHashSet(i3);
    }

    /* JADX INFO: renamed from: M */
    private int m79895M(int i3) {
        return m79896N()[i3] - 1;
    }

    /* JADX INFO: renamed from: N */
    private int[] m79896N() {
        int[] iArr = this.f86525h;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: O */
    private int[] m79897O() {
        int[] iArr = this.f86526i;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: P */
    private void m79898P(int i3, int i4) {
        m79896N()[i3] = i4 + 1;
    }

    /* JADX INFO: renamed from: R */
    private void m79899R(int i3, int i4) {
        if (i3 == -2) {
            this.f86527j = i4;
        } else {
            m79900S(i3, i4);
        }
        if (i4 == -2) {
            this.f86528k = i3;
        } else {
            m79898P(i4, i3);
        }
    }

    /* JADX INFO: renamed from: S */
    private void m79900S(int i3, int i4) {
        m79897O()[i3] = i4 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: D */
    void mo79862D(int i3) {
        super.mo79862D(i3);
        this.f86525h = Arrays.copyOf(m79896N(), i3);
        this.f86526i = Arrays.copyOf(m79897O(), i3);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (m79873z()) {
            return;
        }
        this.f86527j = -2;
        this.f86528k = -2;
        int[] iArr = this.f86525h;
        if (iArr != null && this.f86526i != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f86526i, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: d */
    int mo79863d(int i3, int i4) {
        return i3 >= size() ? i4 : i3;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: e */
    int mo79864e() {
        int iMo79864e = super.mo79864e();
        this.f86525h = new int[iMo79864e];
        this.f86526i = new int[iMo79864e];
        return iMo79864e;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: f */
    Set mo79865f() {
        Set setMo79865f = super.mo79865f();
        this.f86525h = null;
        this.f86526i = null;
        return setMo79865f;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: p */
    int mo79867p() {
        return this.f86527j;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: s */
    int mo79868s(int i3) {
        return m79897O()[i3] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.m80863h(this);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return ObjectArrays.m80864i(this, objArr);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: w */
    void mo79870w(int i3) {
        super.mo79870w(i3);
        this.f86527j = -2;
        this.f86528k = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: x */
    void mo79871x(int i3, Object obj, int i4, int i5) {
        super.mo79871x(i3, obj, i4, i5);
        m79899R(this.f86528k, i3);
        m79899R(i3, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    /* JADX INFO: renamed from: y */
    void mo79872y(int i3, int i4) {
        int size = size() - 1;
        super.mo79872y(i3, i4);
        m79899R(m79895M(i3), mo79868s(i3));
        if (i3 < size) {
            m79899R(m79895M(size), i3);
            m79899R(i3, mo79868s(size));
        }
        m79896N()[size] = 0;
        m79897O()[size] = 0;
    }
}
