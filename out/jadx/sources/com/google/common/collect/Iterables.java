package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Iterables {

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class C111251 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86795c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80433k(this.f86795c);
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return String.valueOf(this.f86795c.toString()).concat(" (cycled)");
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class C111272 extends FluentIterable<List<Object>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86796c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f86797d;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80411C(this.f86796c.iterator(), this.f86797d);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$3 */
    /* JADX INFO: loaded from: classes11.dex */
    class C111283 extends FluentIterable<List<Object>> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86798c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f86799d;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80410B(this.f86798c.iterator(), this.f86799d);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$7 */
    /* JADX INFO: loaded from: classes13.dex */
    class C111327 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86808c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f86809d;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80448z(this.f86808c.iterator(), this.f86809d);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$8 */
    /* JADX INFO: loaded from: classes7.dex */
    class C111338 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86810c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Iterable iterable = this.f86810c;
            return iterable instanceof Queue ? new ConsumingQueueIterator((Queue) iterable) : Iterators.m80431i(iterable.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterables$9 */
    /* JADX INFO: loaded from: classes8.dex */
    class C111349 extends FluentIterable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Iterable f86811c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Comparator f86812d;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80409A(Iterables.m80407w(this.f86811c, Iterables.m80405u()), this.f86812d);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class UnmodifiableIterable<T> extends FluentIterable<T> {

        /* JADX INFO: renamed from: c */
        private final Iterable f86813c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80422N(this.f86813c.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.f86813c.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80385a(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.m80423a(collection, ((Iterable) Preconditions.m79303q(iterable)).iterator());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80386b(Iterable iterable, Predicate predicate) {
        return Iterators.m80425c(iterable.iterator(), predicate);
    }

    /* JADX INFO: renamed from: c */
    private static Collection m80387c(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.m80514k(iterable.iterator());
    }

    /* JADX INFO: renamed from: d */
    public static Iterable m80388d(Iterable iterable, Iterable iterable2) {
        return FluentIterable.m80057a(iterable, iterable2);
    }

    /* JADX INFO: renamed from: e */
    public static Iterable m80389e(final Iterable iterable, final Predicate predicate) {
        Preconditions.m79303q(iterable);
        Preconditions.m79303q(predicate);
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.4
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.m80438p(iterable.iterator(), predicate);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public static Iterable m80390f(Iterable iterable, Class cls) {
        Preconditions.m79303q(iterable);
        Preconditions.m79303q(cls);
        return m80389e(iterable, Predicates.m79320h(cls));
    }

    /* JADX INFO: renamed from: g */
    public static Object m80391g(Iterable iterable, Predicate predicate, Object obj) {
        return Iterators.m80440r(iterable.iterator(), predicate, obj);
    }

    /* JADX INFO: renamed from: h */
    public static Object m80392h(Iterable iterable, Object obj) {
        return Iterators.m80445w(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: i */
    public static Object m80393i(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return Iterators.m80443u(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m80395k(list);
    }

    /* JADX INFO: renamed from: j */
    public static Object m80394j(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return obj;
            }
            if (iterable instanceof List) {
                return m80395k(Lists.m80504a(iterable));
            }
        }
        return Iterators.m80444v(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: k */
    private static Object m80395k(List list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l */
    public static Object m80396l(Iterable iterable) {
        return Iterators.m80446x(iterable.iterator());
    }

    /* JADX INFO: renamed from: m */
    static Object m80397m(Iterable iterable, Predicate predicate) {
        Preconditions.m79303q(predicate);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m80398n(Iterable iterable, Predicate predicate) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m80399o((List) iterable, (Predicate) Preconditions.m79303q(predicate)) : Iterators.m80416H(iterable.iterator(), predicate);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m80399o(List list, Predicate predicate) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < list.size()) {
            Object obj = list.get(i3);
            if (!predicate.apply(obj)) {
                if (i3 > i4) {
                    try {
                        list.set(i4, obj);
                    } catch (IllegalArgumentException unused) {
                        m80401q(list, predicate, i4, i3);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m80401q(list, predicate, i4, i3);
                        return true;
                    }
                }
                i4++;
            }
            i3++;
        }
        list.subList(i4, list.size()).clear();
        return i3 != i4;
    }

    /* JADX INFO: renamed from: p */
    public static Iterable m80400p(final Iterable iterable, final int i3) {
        Preconditions.m79303q(iterable);
        Preconditions.m79291e(i3 >= 0, "number to skip cannot be negative");
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.6
            @Override // java.lang.Iterable
            public Iterator iterator() {
                Iterable iterable2 = iterable;
                if (iterable2 instanceof List) {
                    List list = (List) iterable2;
                    return list.subList(Math.min(list.size(), i3), list.size()).iterator();
                }
                final Iterator it = iterable2.iterator();
                Iterators.m80424b(it, i3);
                return new Iterator<Object>(this) { // from class: com.google.common.collect.Iterables.6.1

                    /* JADX INFO: renamed from: b */
                    boolean f86806b = true;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        Object next = it.next();
                        this.f86806b = false;
                        return next;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        CollectPreconditions.m79771e(!this.f86806b);
                        it.remove();
                    }
                };
            }
        };
    }

    /* JADX INFO: renamed from: q */
    private static void m80401q(List list, Predicate predicate, int i3, int i4) {
        for (int size = list.size() - 1; size > i4; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            list.remove(i5);
        }
    }

    /* JADX INFO: renamed from: r */
    static Object[] m80402r(Iterable iterable) {
        return m80387c(iterable).toArray();
    }

    /* JADX INFO: renamed from: s */
    public static Object[] m80403s(Iterable iterable, Class cls) {
        return m80404t(iterable, ObjectArrays.m80861f(cls, 0));
    }

    /* JADX INFO: renamed from: t */
    static Object[] m80404t(Iterable iterable, Object[] objArr) {
        return m80387c(iterable).toArray(objArr);
    }

    /* JADX INFO: renamed from: u */
    static Function m80405u() {
        return new Function<Iterable<Object>, Iterator<Object>>() { // from class: com.google.common.collect.Iterables.10
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Iterator apply(Iterable iterable) {
                return iterable.iterator();
            }
        };
    }

    /* JADX INFO: renamed from: v */
    public static String m80406v(Iterable iterable) {
        return Iterators.m80420L(iterable.iterator());
    }

    /* JADX INFO: renamed from: w */
    public static Iterable m80407w(final Iterable iterable, final Function function) {
        Preconditions.m79303q(iterable);
        Preconditions.m79303q(function);
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.5
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.m80421M(iterable.iterator(), function);
            }
        };
    }
}
