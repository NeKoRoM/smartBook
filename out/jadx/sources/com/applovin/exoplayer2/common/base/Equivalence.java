package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.ForOverride;
import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Equivalence<T> {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence<? super T> equivalence;

        @NullableDecl
        private final T reference;

        private Wrapper(Equivalence<? super T> equivalence, @NullableDecl T t2) {
            this.equivalence = (Equivalence) Preconditions.checkNotNull(equivalence);
            this.reference = t2;
        }

        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.equivalent(this.reference, wrapper.reference);
            }
            return false;
        }

        @NullableDecl
        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Equivalence$b */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C4069b extends Equivalence implements Serializable {

        /* JADX INFO: renamed from: a */
        static final C4069b f52536a = new C4069b();

        C4069b() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Equivalence$c */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class C4070c implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final Equivalence f52537a;

        /* JADX INFO: renamed from: b */
        private final Object f52538b;

        C4070c(Equivalence equivalence, Object obj) {
            this.f52537a = (Equivalence) Preconditions.checkNotNull(equivalence);
            this.f52538b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f52537a.equivalent(obj, this.f52538b);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4070c)) {
                return false;
            }
            C4070c c4070c = (C4070c) obj;
            return this.f52537a.equals(c4070c.f52537a) && Objects.equal(this.f52538b, c4070c.f52538b);
        }

        public int hashCode() {
            return Objects.hashCode(this.f52537a, this.f52538b);
        }

        public String toString() {
            return this.f52537a + ".equivalentTo(" + this.f52538b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Equivalence$d */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C4071d extends Equivalence implements Serializable {

        /* JADX INFO: renamed from: a */
        static final C4071d f52539a = new C4071d();

        C4071d() {
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected boolean doEquivalent(Object obj, Object obj2) {
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.Equivalence
        protected int doHash(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected Equivalence() {
    }

    public static Equivalence<Object> equals() {
        return C4069b.f52536a;
    }

    public static Equivalence<Object> identity() {
        return C4071d.f52539a;
    }

    @ForOverride
    protected abstract boolean doEquivalent(T t2, T t3);

    @ForOverride
    protected abstract int doHash(T t2);

    public final boolean equivalent(@NullableDecl T t2, @NullableDecl T t3) {
        if (t2 == t3) {
            return true;
        }
        if (t2 == null || t3 == null) {
            return false;
        }
        return doEquivalent(t2, t3);
    }

    public final Predicate<T> equivalentTo(@NullableDecl T t2) {
        return new C4070c(this, t2);
    }

    public final int hash(@NullableDecl T t2) {
        if (t2 == null) {
            return 0;
        }
        return doHash(t2);
    }

    public final <S extends T> Wrapper<S> wrap(@NullableDecl S s2) {
        return new Wrapper<>(s2);
    }
}
