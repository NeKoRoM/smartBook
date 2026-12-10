package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Optional$a */
    /* JADX INFO: loaded from: classes5.dex */
    class C4074a implements Iterable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterable f52543a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Optional$a$a */
        /* JADX INFO: loaded from: classes12.dex */
        class a extends AbstractC4092b {

            /* JADX INFO: renamed from: c */
            private final Iterator f52544c;

            a() {
                this.f52544c = (Iterator) Preconditions.checkNotNull(C4074a.this.f52543a.iterator());
            }

            @Override // com.applovin.exoplayer2.common.base.AbstractC4092b
            /* JADX INFO: renamed from: a */
            protected Object mo45495a() {
                while (this.f52544c.hasNext()) {
                    Optional optional = (Optional) this.f52544c.next();
                    if (optional.isPresent()) {
                        return optional.get();
                    }
                }
                return m45514b();
            }
        }

        C4074a(Iterable iterable) {
            this.f52543a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a();
        }
    }

    Optional() {
    }

    public static <T> Optional<T> absent() {
        return C4091a.m45512a();
    }

    public static <T> Optional<T> fromNullable(@NullableDecl T t2) {
        return t2 == null ? absent() : new C4094d(t2);
    }

    /* JADX INFO: renamed from: of */
    public static <T> Optional<T> m45491of(T t2) {
        return new C4094d(Preconditions.checkNotNull(t2));
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        Preconditions.checkNotNull(iterable);
        return new C4074a(iterable);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(@NullableDecl Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    /* JADX INFO: renamed from: or */
    public abstract Optional<T> mo45492or(Optional<? extends T> optional);

    /* JADX INFO: renamed from: or */
    public abstract T mo45493or(Supplier<? extends T> supplier);

    /* JADX INFO: renamed from: or */
    public abstract T mo45494or(T t2);

    @NullableDecl
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(Function<? super T, V> function);
}
