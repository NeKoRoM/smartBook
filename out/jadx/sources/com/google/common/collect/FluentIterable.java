package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class FluentIterable<E> implements Iterable<E> {

    /* JADX INFO: renamed from: b */
    private final Optional f86617b;

    /* JADX INFO: renamed from: com.google.common.collect.FluentIterable$2 */
    /* JADX INFO: loaded from: classes12.dex */
    class C111022 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86619c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80428f(Iterators.m80421M(this.f86619c.iterator(), Iterables.m80405u()));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class FromIterableFunction<E> implements Function<Iterable<E>, FluentIterable<E>> {
        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FluentIterable apply(Iterable iterable) {
            return FluentIterable.m80059g(iterable);
        }
    }

    protected FluentIterable() {
        this.f86617b = Optional.m79274a();
    }

    FluentIterable(Iterable iterable) {
        this.f86617b = Optional.m79275d(iterable);
    }

    /* JADX INFO: renamed from: a */
    public static FluentIterable m80057a(Iterable iterable, Iterable iterable2) {
        return m80058b(iterable, iterable2);
    }

    /* JADX INFO: renamed from: b */
    private static FluentIterable m80058b(final Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            Preconditions.m79303q(iterable);
        }
        return new FluentIterable<Object>() { // from class: com.google.common.collect.FluentIterable.3
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.m80428f(new AbstractIndexedListIterator<Iterator<Object>>(iterableArr.length) { // from class: com.google.common.collect.FluentIterable.3.1
                    @Override // com.google.common.collect.AbstractIndexedListIterator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Iterator mo79609a(int i3) {
                        return iterableArr[i3].iterator();
                    }
                });
            }
        };
    }

    /* JADX INFO: renamed from: g */
    public static FluentIterable m80059g(final Iterable iterable) {
        return iterable instanceof FluentIterable ? (FluentIterable) iterable : new FluentIterable<Object>(iterable) { // from class: com.google.common.collect.FluentIterable.1
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return iterable.iterator();
            }
        };
    }

    /* JADX INFO: renamed from: h */
    private Iterable m80060h() {
        return (Iterable) this.f86617b.mo79159e(this);
    }

    /* JADX INFO: renamed from: d */
    public final FluentIterable m80061d(Predicate predicate) {
        return m80059g(Iterables.m80389e(m80060h(), predicate));
    }

    /* JADX INFO: renamed from: e */
    public final FluentIterable m80062e(Class cls) {
        return m80059g(Iterables.m80390f(m80060h(), cls));
    }

    /* JADX INFO: renamed from: f */
    public final Optional m80063f() {
        Iterator it = m80060h().iterator();
        return it.hasNext() ? Optional.m79275d(it.next()) : Optional.m79274a();
    }

    /* JADX INFO: renamed from: j */
    public final Object[] m80064j(Class cls) {
        return Iterables.m80403s(m80060h(), cls);
    }

    /* JADX INFO: renamed from: k */
    public final ImmutableSet m80065k() {
        return ImmutableSet.m80310u(m80060h());
    }

    public String toString() {
        return Iterables.m80406v(m80060h());
    }
}
