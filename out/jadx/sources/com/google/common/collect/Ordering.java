package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Ordering<T> implements Comparator<T> {

    @VisibleForTesting
    static class ArbitraryOrdering extends Ordering<Object> {

        /* JADX INFO: renamed from: b */
        private final AtomicInteger f87168b = new AtomicInteger(0);

        /* JADX INFO: renamed from: c */
        private final ConcurrentMap f87169c = Platform.m80919i(new MapMaker()).m80538f();

        ArbitraryOrdering() {
        }

        /* JADX INFO: renamed from: n */
        private Integer m80909n(Object obj) {
            Integer num = (Integer) this.f87169c.get(obj);
            if (num != null) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.f87168b.getAndIncrement());
            Integer num2 = (Integer) this.f87169c.putIfAbsent(obj, numValueOf);
            return num2 != null ? num2 : numValueOf;
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == obj2) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            int iM80910o = m80910o(obj);
            int iM80910o2 = m80910o(obj2);
            if (iM80910o != iM80910o2) {
                return iM80910o < iM80910o2 ? -1 : 1;
            }
            int iCompareTo = m80909n(obj).compareTo(m80909n(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: o */
        int m80910o(Object obj) {
            return System.identityHashCode(obj);
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class ArbitraryOrderingHolder {

        /* JADX INFO: renamed from: a */
        static final Ordering f87170a = new ArbitraryOrdering();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    static class IncomparableValueException extends ClassCastException {

        /* JADX INFO: renamed from: b */
        final Object f87171b;

        IncomparableValueException(Object obj) {
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Cannot compare value: ");
            sb.append(strValueOf);
            super(sb.toString());
            this.f87171b = obj;
        }
    }

    protected Ordering() {
    }

    /* JADX INFO: renamed from: b */
    public static Ordering m80902b(Comparator comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    /* JADX INFO: renamed from: f */
    public static Ordering m80903f() {
        return NaturalOrdering.f87149d;
    }

    /* JADX INFO: renamed from: a */
    public Ordering m80904a(Comparator comparator) {
        return new CompoundOrdering(this, (Comparator) Preconditions.m79303q(comparator));
    }

    /* JADX INFO: renamed from: c */
    public ImmutableList mo79729c(Iterable iterable) {
        return ImmutableList.m80199G(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public Object mo80905d(Object obj, Object obj2) {
        return compare(obj, obj2) >= 0 ? obj : obj2;
    }

    /* JADX INFO: renamed from: e */
    public Object mo80906e(Object obj, Object obj2) {
        return compare(obj, obj2) <= 0 ? obj : obj2;
    }

    /* JADX INFO: renamed from: g */
    public Ordering mo80851g() {
        return new NullsFirstOrdering(this);
    }

    /* JADX INFO: renamed from: i */
    public Ordering mo80852i() {
        return new NullsLastOrdering(this);
    }

    /* JADX INFO: renamed from: j */
    Ordering m80907j() {
        return m80908k(Maps.m80709w());
    }

    /* JADX INFO: renamed from: k */
    public Ordering m80908k(Function function) {
        return new ByFunctionOrdering(function, this);
    }

    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return new ReverseOrdering(this);
    }
}
