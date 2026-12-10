package com.applovin.exoplayer2.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Converter<A, B> implements Function<A, B> {
    private final boolean handleNullAutomatically;

    @LazyInit
    @MonotonicNonNullDecl
    private transient Converter<B, A> reverse;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$a */
    /* JADX INFO: loaded from: classes11.dex */
    class C4063a implements Iterable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterable f52526a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$a$a */
        /* JADX INFO: loaded from: classes6.dex */
        class a implements Iterator {

            /* JADX INFO: renamed from: a */
            private final Iterator f52528a;

            a() {
                this.f52528a = C4063a.this.f52526a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f52528a.hasNext();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Iterator
            public Object next() {
                return Converter.this.convert(this.f52528a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f52528a.remove();
            }
        }

        C4063a(Iterable iterable) {
            this.f52526a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$b */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C4064b extends Converter implements Serializable {

        /* JADX INFO: renamed from: a */
        final Converter f52530a;

        /* JADX INFO: renamed from: b */
        final Converter f52531b;

        C4064b(Converter converter, Converter converter2) {
            this.f52530a = converter;
            this.f52531b = converter2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoBackward(Object obj) {
            return this.f52530a.correctedDoBackward(this.f52531b.correctedDoBackward(obj));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoForward(Object obj) {
            return this.f52531b.correctedDoForward(this.f52530a.correctedDoForward(obj));
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object obj) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object obj) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof C4064b)) {
                return false;
            }
            C4064b c4064b = (C4064b) obj;
            return this.f52530a.equals(c4064b.f52530a) && this.f52531b.equals(c4064b.f52531b);
        }

        public int hashCode() {
            return (this.f52530a.hashCode() * 31) + this.f52531b.hashCode();
        }

        public String toString() {
            return this.f52530a + ".andThen(" + this.f52531b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$c */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C4065c extends Converter implements Serializable {

        /* JADX INFO: renamed from: a */
        private final Function f52532a;

        /* JADX INFO: renamed from: b */
        private final Function f52533b;

        private C4065c(Function function, Function function2) {
            this.f52532a = (Function) Preconditions.checkNotNull(function);
            this.f52533b = (Function) Preconditions.checkNotNull(function2);
        }

        /* synthetic */ C4065c(Function function, Function function2, C4063a c4063a) {
            this(function, function2);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object obj) {
            return this.f52533b.apply(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object obj) {
            return this.f52532a.apply(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof C4065c)) {
                return false;
            }
            C4065c c4065c = (C4065c) obj;
            return this.f52532a.equals(c4065c.f52532a) && this.f52533b.equals(c4065c.f52533b);
        }

        public int hashCode() {
            return (this.f52532a.hashCode() * 31) + this.f52533b.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.f52532a + ", " + this.f52533b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$d */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class C4066d extends Converter implements Serializable {

        /* JADX INFO: renamed from: a */
        static final C4066d f52534a = new C4066d();

        private C4066d() {
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Converter doAndThen(Converter converter) {
            return (Converter) Preconditions.checkNotNull(converter, "otherConverter");
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object obj) {
            return obj;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object obj) {
            return obj;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public C4066d reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Converter$e */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C4067e extends Converter implements Serializable {

        /* JADX INFO: renamed from: a */
        final Converter f52535a;

        C4067e(Converter converter) {
            this.f52535a = converter;
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoBackward(Object obj) {
            return this.f52535a.correctedDoForward(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        Object correctedDoForward(Object obj) {
            return this.f52535a.correctedDoBackward(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doBackward(Object obj) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        protected Object doForward(Object obj) {
            throw new AssertionError();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter, com.applovin.exoplayer2.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof C4067e) {
                return this.f52535a.equals(((C4067e) obj).f52535a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f52535a.hashCode();
        }

        @Override // com.applovin.exoplayer2.common.base.Converter
        public Converter reverse() {
            return this.f52535a;
        }

        public String toString() {
            return this.f52535a + ".reverse()";
        }
    }

    protected Converter() {
        this(true);
    }

    Converter(boolean z2) {
        this.handleNullAutomatically = z2;
    }

    public static <A, B> Converter<A, B> from(Function<? super A, ? extends B> function, Function<? super B, ? extends A> function2) {
        return new C4065c(function, function2, null);
    }

    public static <T> Converter<T, T> identity() {
        return C4066d.f52534a;
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> converter) {
        return doAndThen(converter);
    }

    @Override // com.applovin.exoplayer2.common.base.Function
    @CanIgnoreReturnValue
    @NullableDecl
    @Deprecated
    public final B apply(@NullableDecl A a3) {
        return convert(a3);
    }

    @CanIgnoreReturnValue
    @NullableDecl
    public final B convert(@NullableDecl A a3) {
        return correctedDoForward(a3);
    }

    @CanIgnoreReturnValue
    public Iterable<B> convertAll(Iterable<? extends A> iterable) {
        Preconditions.checkNotNull(iterable, "fromIterable");
        return new C4063a(iterable);
    }

    @NullableDecl
    A correctedDoBackward(@NullableDecl B b3) {
        if (!this.handleNullAutomatically) {
            return doBackward(b3);
        }
        if (b3 == null) {
            return null;
        }
        return (A) Preconditions.checkNotNull(doBackward(b3));
    }

    @NullableDecl
    B correctedDoForward(@NullableDecl A a3) {
        if (!this.handleNullAutomatically) {
            return doForward(a3);
        }
        if (a3 == null) {
            return null;
        }
        return (B) Preconditions.checkNotNull(doForward(a3));
    }

    <C> Converter<A, C> doAndThen(Converter<B, C> converter) {
        return new C4064b(this, (Converter) Preconditions.checkNotNull(converter));
    }

    @ForOverride
    protected abstract A doBackward(B b3);

    @ForOverride
    protected abstract B doForward(A a3);

    @Override // com.applovin.exoplayer2.common.base.Function
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @CanIgnoreReturnValue
    public Converter<B, A> reverse() {
        Converter<B, A> converter = this.reverse;
        if (converter != null) {
            return converter;
        }
        C4067e c4067e = new C4067e(this);
        this.reverse = c4067e;
        return c4067e;
    }
}
