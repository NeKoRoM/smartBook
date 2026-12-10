package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.primitives.Booleans;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ComparisonChain {

    /* JADX INFO: renamed from: a */
    private static final ComparisonChain f86530a = new ComparisonChain() { // from class: com.google.common.collect.ComparisonChain.1
        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: d */
        public ComparisonChain mo79905d(int i3, int i4) {
            return m79912l(Ints.m81711e(i3, i4));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: e */
        public ComparisonChain mo79906e(long j3, long j4) {
            return m79912l(Longs.m81730c(j3, j4));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: f */
        public ComparisonChain mo79907f(Comparable comparable, Comparable comparable2) {
            return m79912l(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: g */
        public ComparisonChain mo79908g(Object obj, Object obj2, Comparator comparator) {
            return m79912l(comparator.compare(obj, obj2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: h */
        public ComparisonChain mo79909h(boolean z2, boolean z3) {
            return m79912l(Booleans.m81620c(z2, z3));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: i */
        public ComparisonChain mo79910i(boolean z2, boolean z3) {
            return m79912l(Booleans.m81620c(z3, z2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: j */
        public int mo79911j() {
            return 0;
        }

        /* JADX INFO: renamed from: l */
        ComparisonChain m79912l(int i3) {
            if (i3 < 0) {
                return ComparisonChain.f86531b;
            }
            return i3 > 0 ? ComparisonChain.f86532c : ComparisonChain.f86530a;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final ComparisonChain f86531b = new InactiveComparisonChain(-1);

    /* JADX INFO: renamed from: c */
    private static final ComparisonChain f86532c = new InactiveComparisonChain(1);

    /* JADX INFO: loaded from: classes3.dex */
    private static final class InactiveComparisonChain extends ComparisonChain {

        /* JADX INFO: renamed from: d */
        final int f86533d;

        InactiveComparisonChain(int i3) {
            super();
            this.f86533d = i3;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: d */
        public ComparisonChain mo79905d(int i3, int i4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: e */
        public ComparisonChain mo79906e(long j3, long j4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: f */
        public ComparisonChain mo79907f(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: g */
        public ComparisonChain mo79908g(Object obj, Object obj2, Comparator comparator) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: h */
        public ComparisonChain mo79909h(boolean z2, boolean z3) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: i */
        public ComparisonChain mo79910i(boolean z2, boolean z3) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* JADX INFO: renamed from: j */
        public int mo79911j() {
            return this.f86533d;
        }
    }

    private ComparisonChain() {
    }

    /* JADX INFO: renamed from: k */
    public static ComparisonChain m79904k() {
        return f86530a;
    }

    /* JADX INFO: renamed from: d */
    public abstract ComparisonChain mo79905d(int i3, int i4);

    /* JADX INFO: renamed from: e */
    public abstract ComparisonChain mo79906e(long j3, long j4);

    /* JADX INFO: renamed from: f */
    public abstract ComparisonChain mo79907f(Comparable comparable, Comparable comparable2);

    /* JADX INFO: renamed from: g */
    public abstract ComparisonChain mo79908g(Object obj, Object obj2, Comparator comparator);

    /* JADX INFO: renamed from: h */
    public abstract ComparisonChain mo79909h(boolean z2, boolean z3);

    /* JADX INFO: renamed from: i */
    public abstract ComparisonChain mo79910i(boolean z2, boolean z3);

    /* JADX INFO: renamed from: j */
    public abstract int mo79911j();
}
