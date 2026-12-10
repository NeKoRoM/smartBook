package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.primitives.Ints;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Iterators {

    /* JADX INFO: renamed from: com.google.common.collect.Iterators$10 */
    /* JADX INFO: loaded from: classes.dex */
    class C1113610 extends UnmodifiableIterator<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Enumeration f86815b;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86815b.hasMoreElements();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f86815b.nextElement();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Iterators$11 */
    /* JADX INFO: loaded from: classes5.dex */
    class C1113711 implements Enumeration<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterator f86816a;

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f86816a.hasNext();
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return this.f86816a.next();
        }
    }

    private static final class ArrayItr<T> extends AbstractIndexedListIterator<T> {

        /* JADX INFO: renamed from: g */
        static final UnmodifiableListIterator f86833g = new ArrayItr(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: d */
        private final Object[] f86834d;

        /* JADX INFO: renamed from: f */
        private final int f86835f;

        ArrayItr(Object[] objArr, int i3, int i4, int i5) {
            super(i4, i5);
            this.f86834d = objArr;
            this.f86835f = i3;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        /* JADX INFO: renamed from: a */
        protected Object mo79609a(int i3) {
            return this.f86834d[this.f86835f + i3];
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ConcatenatedIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private Iterator f86836b;

        /* JADX INFO: renamed from: c */
        private Iterator f86837c = Iterators.m80435m();

        /* JADX INFO: renamed from: d */
        private Iterator f86838d;

        /* JADX INFO: renamed from: f */
        private Deque f86839f;

        ConcatenatedIterator(Iterator it) {
            this.f86838d = (Iterator) Preconditions.m79303q(it);
        }

        /* JADX INFO: renamed from: a */
        private Iterator m80451a() {
            while (true) {
                Iterator it = this.f86838d;
                if (it != null && it.hasNext()) {
                    return this.f86838d;
                }
                Deque deque = this.f86839f;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f86838d = (Iterator) this.f86839f.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) Preconditions.m79303q(this.f86837c)).hasNext()) {
                Iterator itM80451a = m80451a();
                this.f86838d = itM80451a;
                if (itM80451a == null) {
                    return false;
                }
                Iterator it = (Iterator) itM80451a.next();
                this.f86837c = it;
                if (it instanceof ConcatenatedIterator) {
                    ConcatenatedIterator concatenatedIterator = (ConcatenatedIterator) it;
                    this.f86837c = concatenatedIterator.f86837c;
                    if (this.f86839f == null) {
                        this.f86839f = new ArrayDeque();
                    }
                    this.f86839f.addFirst(this.f86838d);
                    if (concatenatedIterator.f86839f != null) {
                        while (!concatenatedIterator.f86839f.isEmpty()) {
                            this.f86839f.addFirst((Iterator) concatenatedIterator.f86839f.removeLast());
                        }
                    }
                    this.f86838d = concatenatedIterator.f86838d;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.f86837c;
            this.f86836b = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it = this.f86836b;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f86836b = null;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m79771e(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    static class MergingIterator<T> extends UnmodifiableIterator<T> {

        /* JADX INFO: renamed from: b */
        final Queue f86842b;

        public MergingIterator(Iterable iterable, final Comparator comparator) {
            this.f86842b = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Iterators.MergingIterator.m80454b(comparator, (PeekingIterator) obj, (PeekingIterator) obj2);
                }
            });
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                Iterator it2 = (Iterator) it.next();
                if (it2.hasNext()) {
                    this.f86842b.add(Iterators.m80413E(it2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m80454b(Comparator comparator, PeekingIterator peekingIterator, PeekingIterator peekingIterator2) {
            return comparator.compare(peekingIterator.peek(), peekingIterator2.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f86842b.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            PeekingIterator peekingIterator = (PeekingIterator) this.f86842b.remove();
            Object next = peekingIterator.next();
            if (peekingIterator.hasNext()) {
                this.f86842b.add(peekingIterator);
            }
            return next;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class PeekingImpl<E> implements PeekingIterator<E> {

        /* JADX INFO: renamed from: b */
        private final Iterator f86843b;

        /* JADX INFO: renamed from: c */
        private boolean f86844c;

        /* JADX INFO: renamed from: d */
        private Object f86845d;

        public PeekingImpl(Iterator it) {
            this.f86843b = (Iterator) Preconditions.m79303q(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86844c || this.f86843b.hasNext();
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public Object next() {
            if (!this.f86844c) {
                return this.f86843b.next();
            }
            Object objM80854a = NullnessCasts.m80854a(this.f86845d);
            this.f86844c = false;
            this.f86845d = null;
            return objM80854a;
        }

        @Override // com.google.common.collect.PeekingIterator
        public Object peek() {
            if (!this.f86844c) {
                this.f86845d = this.f86843b.next();
                this.f86844c = true;
            }
            return NullnessCasts.m80854a(this.f86845d);
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.m79310x(!this.f86844c, "Can't remove after you've peeked at next");
            this.f86843b.remove();
        }
    }

    /* JADX INFO: renamed from: A */
    public static UnmodifiableIterator m80409A(Iterable iterable, Comparator comparator) {
        Preconditions.m79304r(iterable, "iterators");
        Preconditions.m79304r(comparator, "comparator");
        return new MergingIterator(iterable, comparator);
    }

    /* JADX INFO: renamed from: B */
    public static UnmodifiableIterator m80410B(Iterator it, int i3) {
        return m80412D(it, i3, true);
    }

    /* JADX INFO: renamed from: C */
    public static UnmodifiableIterator m80411C(Iterator it, int i3) {
        return m80412D(it, i3, false);
    }

    /* JADX INFO: renamed from: D */
    private static UnmodifiableIterator m80412D(final Iterator it, final int i3, final boolean z2) {
        Preconditions.m79303q(it);
        Preconditions.m79290d(i3 > 0);
        return new UnmodifiableIterator<List<Object>>() { // from class: com.google.common.collect.Iterators.4
            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = new Object[i3];
                int i4 = 0;
                while (i4 < i3 && it.hasNext()) {
                    objArr[i4] = it.next();
                    i4++;
                }
                for (int i5 = i4; i5 < i3; i5++) {
                    objArr[i5] = null;
                }
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
                return (z2 || i4 == i3) ? listUnmodifiableList : listUnmodifiableList.subList(0, i4);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }
        };
    }

    /* JADX INFO: renamed from: E */
    public static PeekingIterator m80413E(Iterator it) {
        return it instanceof PeekingImpl ? (PeekingImpl) it : new PeekingImpl(it);
    }

    /* JADX INFO: renamed from: F */
    static Object m80414F(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m80415G(Iterator it, Collection collection) {
        Preconditions.m79303q(collection);
        boolean z2 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m80416H(Iterator it, Predicate predicate) {
        Preconditions.m79303q(predicate);
        boolean z2 = false;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m80417I(Iterator it, Collection collection) {
        Preconditions.m79303q(collection);
        boolean z2 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: J */
    public static UnmodifiableIterator m80418J(final Object obj) {
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.9

            /* JADX INFO: renamed from: b */
            boolean f86831b;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f86831b;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (this.f86831b) {
                    throw new NoSuchElementException();
                }
                this.f86831b = true;
                return obj;
            }
        };
    }

    /* JADX INFO: renamed from: K */
    public static int m80419K(Iterator it) {
        long j3 = 0;
        while (it.hasNext()) {
            it.next();
            j3++;
        }
        return Ints.m81719m(j3);
    }

    /* JADX INFO: renamed from: L */
    public static String m80420L(Iterator it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z2 = true;
        while (it.hasNext()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append(it.next());
            z2 = false;
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: M */
    public static Iterator m80421M(Iterator it, final Function function) {
        Preconditions.m79303q(function);
        return new TransformedIterator<Object, Object>(it) { // from class: com.google.common.collect.Iterators.6
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: a */
            Object mo79727a(Object obj) {
                return function.apply(obj);
            }
        };
    }

    /* JADX INFO: renamed from: N */
    public static UnmodifiableIterator m80422N(final Iterator it) {
        Preconditions.m79303q(it);
        return it instanceof UnmodifiableIterator ? (UnmodifiableIterator) it : new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return it.next();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80423a(Collection collection, Iterator it) {
        Preconditions.m79303q(collection);
        Preconditions.m79303q(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public static int m80424b(Iterator it, int i3) {
        Preconditions.m79303q(it);
        int i4 = 0;
        Preconditions.m79291e(i3 >= 0, "numberToAdvance must be nonnegative");
        while (i4 < i3 && it.hasNext()) {
            it.next();
            i4++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m80425c(Iterator it, Predicate predicate) {
        return m80447y(it, predicate) != -1;
    }

    /* JADX INFO: renamed from: d */
    static ListIterator m80426d(Iterator it) {
        return (ListIterator) it;
    }

    /* JADX INFO: renamed from: e */
    static void m80427e(Iterator it) {
        Preconditions.m79303q(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: f */
    public static Iterator m80428f(Iterator it) {
        return new ConcatenatedIterator(it);
    }

    /* JADX INFO: renamed from: g */
    public static Iterator m80429g(Iterator it, Iterator it2) {
        Preconditions.m79303q(it);
        Preconditions.m79303q(it2);
        return m80428f(m80430h(it, it2));
    }

    /* JADX INFO: renamed from: h */
    private static Iterator m80430h(final Iterator... itArr) {
        return new UnmodifiableIterator<Iterator<?>>() { // from class: com.google.common.collect.Iterators.3

            /* JADX INFO: renamed from: b */
            int f86819b = 0;

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Iterator next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Iterator it = itArr[this.f86819b];
                Objects.requireNonNull(it);
                Iterator it2 = it;
                Iterator[] itArr2 = itArr;
                int i3 = this.f86819b;
                itArr2[i3] = null;
                this.f86819b = i3 + 1;
                return it2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86819b < itArr.length;
            }
        };
    }

    /* JADX INFO: renamed from: i */
    public static Iterator m80431i(final Iterator it) {
        Preconditions.m79303q(it);
        return new UnmodifiableIterator<Object>() { // from class: com.google.common.collect.Iterators.8
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object next = it.next();
                it.remove();
                return next;
            }

            public String toString() {
                return "Iterators.consumingIterator(...)";
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static boolean m80432j(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static Iterator m80433k(final Iterable iterable) {
        Preconditions.m79303q(iterable);
        return new Iterator<Object>() { // from class: com.google.common.collect.Iterators.2

            /* JADX INFO: renamed from: b */
            Iterator f86817b = Iterators.m80437o();

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86817b.hasNext() || iterable.iterator().hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!this.f86817b.hasNext()) {
                    Iterator it = iterable.iterator();
                    this.f86817b = it;
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                }
                return this.f86817b.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f86817b.remove();
            }
        };
    }

    /* JADX INFO: renamed from: l */
    public static boolean m80434l(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.Objects.m79272a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: m */
    static UnmodifiableIterator m80435m() {
        return m80436n();
    }

    /* JADX INFO: renamed from: n */
    static UnmodifiableListIterator m80436n() {
        return ArrayItr.f86833g;
    }

    /* JADX INFO: renamed from: o */
    static Iterator m80437o() {
        return EmptyModifiableIterator.INSTANCE;
    }

    /* JADX INFO: renamed from: p */
    public static UnmodifiableIterator m80438p(final Iterator it, final Predicate predicate) {
        Preconditions.m79303q(it);
        Preconditions.m79303q(predicate);
        return new AbstractIterator<Object>() { // from class: com.google.common.collect.Iterators.5
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: a */
            protected Object mo79611a() {
                while (it.hasNext()) {
                    Object next = it.next();
                    if (predicate.apply(next)) {
                        return next;
                    }
                }
                return m79612b();
            }
        };
    }

    /* JADX INFO: renamed from: q */
    public static Object m80439q(Iterator it, Predicate predicate) {
        Preconditions.m79303q(it);
        Preconditions.m79303q(predicate);
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: r */
    public static Object m80440r(Iterator it, Predicate predicate, Object obj) {
        Preconditions.m79303q(it);
        Preconditions.m79303q(predicate);
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: s */
    public static UnmodifiableIterator m80441s(Object... objArr) {
        return m80442t(objArr, 0, objArr.length, 0);
    }

    /* JADX INFO: renamed from: t */
    static UnmodifiableListIterator m80442t(Object[] objArr, int i3, int i4, int i5) {
        Preconditions.m79290d(i4 >= 0);
        Preconditions.m79308v(i3, i3 + i4, objArr.length);
        Preconditions.m79306t(i5, i4);
        return i4 == 0 ? m80436n() : new ArrayItr(objArr, i3, i4, i5);
    }

    /* JADX INFO: renamed from: u */
    public static Object m80443u(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: v */
    public static Object m80444v(Iterator it, Object obj) {
        return it.hasNext() ? m80443u(it) : obj;
    }

    /* JADX INFO: renamed from: w */
    public static Object m80445w(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    /* JADX INFO: renamed from: x */
    public static Object m80446x(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i3 = 0; i3 < 4 && it.hasNext(); i3++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: y */
    public static int m80447y(Iterator it, Predicate predicate) {
        Preconditions.m79304r(predicate, "predicate");
        int i3 = 0;
        while (it.hasNext()) {
            if (predicate.apply(it.next())) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static Iterator m80448z(final Iterator it, final int i3) {
        Preconditions.m79303q(it);
        Preconditions.m79291e(i3 >= 0, "limit is negative");
        return new Iterator<Object>() { // from class: com.google.common.collect.Iterators.7

            /* JADX INFO: renamed from: b */
            private int f86827b;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86827b < i3 && it.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f86827b++;
                return it.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                it.remove();
            }
        };
    }
}
