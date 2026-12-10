package org.apache.commons.p422io.file;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class Counters {

    /* JADX INFO: loaded from: classes11.dex */
    private static class AbstractPathCounters implements PathCounters {

        /* JADX INFO: renamed from: a */
        private final Counter f184721a;

        /* JADX INFO: renamed from: b */
        private final Counter f184722b;

        /* JADX INFO: renamed from: c */
        private final Counter f184723c;

        protected AbstractPathCounters(Counter counter, Counter counter2, Counter counter3) {
            this.f184721a = counter;
            this.f184722b = counter2;
            this.f184723c = counter3;
        }

        @Override // org.apache.commons.io.file.Counters.PathCounters
        /* JADX INFO: renamed from: a */
        public Counter mo162355a() {
            return this.f184723c;
        }

        @Override // org.apache.commons.io.file.Counters.PathCounters
        /* JADX INFO: renamed from: b */
        public Counter mo162356b() {
            return this.f184721a;
        }

        @Override // org.apache.commons.io.file.Counters.PathCounters
        /* JADX INFO: renamed from: c */
        public Counter mo162357c() {
            return this.f184722b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AbstractPathCounters)) {
                return false;
            }
            AbstractPathCounters abstractPathCounters = (AbstractPathCounters) obj;
            return Objects.equals(this.f184721a, abstractPathCounters.f184721a) && Objects.equals(this.f184722b, abstractPathCounters.f184722b) && Objects.equals(this.f184723c, abstractPathCounters.f184723c);
        }

        public int hashCode() {
            return Objects.hash(this.f184721a, this.f184722b, this.f184723c);
        }

        public String toString() {
            return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.f184723c.get()), Long.valueOf(this.f184722b.get()), Long.valueOf(this.f184721a.get()));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class BigIntegerCounter implements Counter {

        /* JADX INFO: renamed from: a */
        private BigInteger f184724a;

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: a */
        public void mo162358a(long j3) {
            this.f184724a = this.f184724a.add(BigInteger.valueOf(j3));
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: b */
        public void mo162359b() {
            this.f184724a = this.f184724a.add(BigInteger.ONE);
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: c */
        public Long mo162360c() {
            return Long.valueOf(this.f184724a.longValueExact());
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: d */
        public BigInteger mo162361d() {
            return this.f184724a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Counter) {
                return Objects.equals(this.f184724a, ((Counter) obj).mo162361d());
            }
            return false;
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        public long get() {
            return this.f184724a.longValueExact();
        }

        public int hashCode() {
            return Objects.hash(this.f184724a);
        }

        public String toString() {
            return this.f184724a.toString();
        }
    }

    private static final class BigIntegerPathCounters extends AbstractPathCounters {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface Counter {
        /* JADX INFO: renamed from: a */
        void mo162358a(long j3);

        /* JADX INFO: renamed from: b */
        void mo162359b();

        /* JADX INFO: renamed from: c */
        Long mo162360c();

        /* JADX INFO: renamed from: d */
        BigInteger mo162361d();

        long get();
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class LongCounter implements Counter {

        /* JADX INFO: renamed from: a */
        private long f184725a;

        private LongCounter() {
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: a */
        public void mo162358a(long j3) {
            this.f184725a += j3;
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: b */
        public void mo162359b() {
            this.f184725a++;
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: c */
        public Long mo162360c() {
            return Long.valueOf(this.f184725a);
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: d */
        public BigInteger mo162361d() {
            return BigInteger.valueOf(this.f184725a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Counter) && this.f184725a == ((Counter) obj).get();
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        public long get() {
            return this.f184725a;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f184725a));
        }

        public String toString() {
            return Long.toString(this.f184725a);
        }
    }

    private static final class LongPathCounters extends AbstractPathCounters {
        protected LongPathCounters() {
            super(Counters.m162352a(), Counters.m162352a(), Counters.m162352a());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class NoopCounter implements Counter {

        /* JADX INFO: renamed from: a */
        static final NoopCounter f184726a = new NoopCounter();

        private NoopCounter() {
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: a */
        public void mo162358a(long j3) {
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: b */
        public void mo162359b() {
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: c */
        public Long mo162360c() {
            return 0L;
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        /* JADX INFO: renamed from: d */
        public BigInteger mo162361d() {
            return BigInteger.ZERO;
        }

        @Override // org.apache.commons.io.file.Counters.Counter
        public long get() {
            return 0L;
        }

        public String toString() {
            return "0";
        }
    }

    private static final class NoopPathCounters extends AbstractPathCounters {

        /* JADX INFO: renamed from: d */
        static final NoopPathCounters f184727d = new NoopPathCounters();

        private NoopPathCounters() {
            super(Counters.m162354c(), Counters.m162354c(), Counters.m162354c());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface PathCounters {
        /* JADX INFO: renamed from: a */
        Counter mo162355a();

        /* JADX INFO: renamed from: b */
        Counter mo162356b();

        /* JADX INFO: renamed from: c */
        Counter mo162357c();
    }

    /* JADX INFO: renamed from: a */
    public static Counter m162352a() {
        return new LongCounter();
    }

    /* JADX INFO: renamed from: b */
    public static PathCounters m162353b() {
        return new LongPathCounters();
    }

    /* JADX INFO: renamed from: c */
    public static Counter m162354c() {
        return NoopCounter.f184726a;
    }
}
