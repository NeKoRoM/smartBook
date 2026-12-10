package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class DiscreteDomain<C extends Comparable> {

    /* JADX INFO: renamed from: b */
    final boolean f86576b;

    /* JADX INFO: loaded from: classes9.dex */
    private static final class BigIntegerDomain extends DiscreteDomain<BigInteger> implements Serializable {

        /* JADX INFO: renamed from: c */
        private static final BigIntegerDomain f86577c = new BigIntegerDomain();

        /* JADX INFO: renamed from: d */
        private static final BigInteger f86578d = BigInteger.valueOf(Long.MIN_VALUE);

        /* JADX INFO: renamed from: f */
        private static final BigInteger f86579f = BigInteger.valueOf(Long.MAX_VALUE);

        BigIntegerDomain() {
            super(true);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public long mo79991a(BigInteger bigInteger, BigInteger bigInteger2) {
            return bigInteger2.subtract(bigInteger).max(f86578d).min(f86579f).longValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BigInteger mo79994d(BigInteger bigInteger) {
            return bigInteger.add(BigInteger.ONE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BigInteger mo79995e(BigInteger bigInteger, long j3) {
            CollectPreconditions.m79769c(j3, "distance");
            return bigInteger.add(BigInteger.valueOf(j3));
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public BigInteger mo79996f(BigInteger bigInteger) {
            return bigInteger.subtract(BigInteger.ONE);
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class IntegerDomain extends DiscreteDomain<Integer> implements Serializable {

        /* JADX INFO: renamed from: c */
        private static final IntegerDomain f86580c = new IntegerDomain();

        IntegerDomain() {
            super(true);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public long mo79991a(Integer num, Integer num2) {
            return ((long) num2.intValue()) - ((long) num.intValue());
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer mo79992b() {
            return Integer.MAX_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer mo79993c() {
            return Integer.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer mo79994d(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer mo79995e(Integer num, long j3) {
            CollectPreconditions.m79769c(j3, "distance");
            return Integer.valueOf(Ints.m81710d(num.longValue() + j3));
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer mo79996f(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }
    }

    private static final class LongDomain extends DiscreteDomain<Long> implements Serializable {

        /* JADX INFO: renamed from: c */
        private static final LongDomain f86581c = new LongDomain();

        LongDomain() {
            super(true);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public long mo79991a(Long l2, Long l3) {
            long jLongValue = l3.longValue() - l2.longValue();
            if (l3.longValue() > l2.longValue() && jLongValue < 0) {
                return Long.MAX_VALUE;
            }
            if (l3.longValue() >= l2.longValue() || jLongValue <= 0) {
                return jLongValue;
            }
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Long mo79992b() {
            return Long.MAX_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Long mo79993c() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Long mo79994d(Long l2) {
            long jLongValue = l2.longValue();
            if (jLongValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Long mo79995e(Long l2, long j3) {
            CollectPreconditions.m79769c(j3, "distance");
            long jLongValue = l2.longValue() + j3;
            if (jLongValue < 0) {
                Preconditions.m79291e(l2.longValue() < 0, "overflow");
            }
            return Long.valueOf(jLongValue);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Long mo79996f(Long l2) {
            long jLongValue = l2.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }
    }

    protected DiscreteDomain() {
        this(false);
    }

    private DiscreteDomain(boolean z2) {
        this.f86576b = z2;
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo79991a(Comparable comparable, Comparable comparable2);

    /* JADX INFO: renamed from: b */
    public Comparable mo79992b() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: c */
    public Comparable mo79993c() {
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: d */
    public abstract Comparable mo79994d(Comparable comparable);

    /* JADX INFO: renamed from: e */
    Comparable mo79995e(Comparable comparable, long j3) {
        CollectPreconditions.m79769c(j3, "distance");
        Comparable comparableMo79994d = comparable;
        for (long j4 = 0; j4 < j3; j4++) {
            comparableMo79994d = mo79994d(comparableMo79994d);
            if (comparableMo79994d == null) {
                String strValueOf = String.valueOf(comparable);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 51);
                sb.append("overflowed computing offset(");
                sb.append(strValueOf);
                sb.append(", ");
                sb.append(j3);
                sb.append(")");
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return comparableMo79994d;
    }

    /* JADX INFO: renamed from: f */
    public abstract Comparable mo79996f(Comparable comparable);
}
