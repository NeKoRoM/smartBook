package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Multisets {

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C111931 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Multiset f87111d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Multiset f87112f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            return Math.max(this.f87111d.mo79679R1(obj), this.f87112f.mo79679R1(obj));
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: b */
        Set mo79695b() {
            return Sets.m80997o(this.f87111d.mo79697i(), this.f87112f.mo79697i());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f87111d.contains(obj) || this.f87112f.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            final Iterator it = this.f87111d.entrySet().iterator();
            final Iterator it2 = this.f87112f.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.1.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry mo79611a() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objMo80032a = entry.mo80032a();
                        return Multisets.m80828g(objMo80032a, Math.max(entry.getCount(), C111931.this.f87112f.mo79679R1(objMo80032a)));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object objMo80032a2 = entry2.mo80032a();
                        if (!C111931.this.f87111d.contains(objMo80032a2)) {
                            return Multisets.m80828g(objMo80032a2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) m79612b();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f87111d.isEmpty() && this.f87112f.isEmpty();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$2 */
    /* JADX INFO: loaded from: classes9.dex */
    class C111942 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Multiset f87116d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Multiset f87117f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            int iMo79679R1 = this.f87116d.mo79679R1(obj);
            if (iMo79679R1 == 0) {
                return 0;
            }
            return Math.min(iMo79679R1, this.f87117f.mo79679R1(obj));
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: b */
        Set mo79695b() {
            return Sets.m80989g(this.f87116d.mo79697i(), this.f87117f.mo79697i());
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            final Iterator it = this.f87116d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.2.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry mo79611a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objMo80032a = entry.mo80032a();
                        int iMin = Math.min(entry.getCount(), C111942.this.f87117f.mo79679R1(objMo80032a));
                        if (iMin > 0) {
                            return Multisets.m80828g(objMo80032a, iMin);
                        }
                    }
                    return (Multiset.Entry) m79612b();
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$3 */
    class C111953 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Multiset f87120d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Multiset f87121f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            return this.f87120d.mo79679R1(obj) + this.f87121f.mo79679R1(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: b */
        Set mo79695b() {
            return Sets.m80997o(this.f87120d.mo79697i(), this.f87121f.mo79697i());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f87120d.contains(obj) || this.f87121f.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            final Iterator it = this.f87120d.entrySet().iterator();
            final Iterator it2 = this.f87121f.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.3.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry mo79611a() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objMo80032a = entry.mo80032a();
                        return Multisets.m80828g(objMo80032a, entry.getCount() + C111953.this.f87121f.mo79679R1(objMo80032a));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object objMo80032a2 = entry2.mo80032a();
                        if (!C111953.this.f87120d.contains(objMo80032a2)) {
                            return Multisets.m80828g(objMo80032a2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) m79612b();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f87120d.isEmpty() && this.f87121f.isEmpty();
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return IntMath.m81583j(this.f87120d.size(), this.f87121f.size());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$4 */
    /* JADX INFO: loaded from: classes13.dex */
    class C111964 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Multiset f87125d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Multiset f87126f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            int iMo79679R1 = this.f87125d.mo79679R1(obj);
            if (iMo79679R1 == 0) {
                return 0;
            }
            return Math.max(0, iMo79679R1 - this.f87126f.mo79679R1(obj));
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: e */
        int mo79681e() {
            return Iterators.m80419K(mo79683g());
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            final Iterator it = this.f87125d.entrySet().iterator();
            return new AbstractIterator<Object>() { // from class: com.google.common.collect.Multisets.4.1
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: a */
                protected Object mo79611a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objMo80032a = entry.mo80032a();
                        if (entry.getCount() > C111964.this.f87126f.mo79679R1(objMo80032a)) {
                            return objMo80032a;
                        }
                    }
                    return m79612b();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            final Iterator it = this.f87125d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.4.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry mo79611a() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objMo80032a = entry.mo80032a();
                        int count = entry.getCount() - C111964.this.f87126f.mo79679R1(objMo80032a);
                        if (count > 0) {
                            return Multisets.m80828g(objMo80032a, count);
                        }
                    }
                    return (Multiset.Entry) m79612b();
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class AbstractEntry<E> implements Multiset.Entry<E> {
        AbstractEntry() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return getCount() == entry.getCount() && Objects.m79272a(mo80032a(), entry.mo80032a());
        }

        public int hashCode() {
            Object objMo80032a = mo80032a();
            return (objMo80032a == null ? 0 : objMo80032a.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.Multiset.Entry
        public String toString() {
            String strValueOf = String.valueOf(mo80032a());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
            sb.append(strValueOf);
            sb.append(" x ");
            sb.append(count);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class DecreasingCount implements Comparator<Multiset.Entry<?>> {

        /* JADX INFO: renamed from: b */
        static final DecreasingCount f87131b = new DecreasingCount();

        private DecreasingCount() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Multiset.Entry entry, Multiset.Entry entry2) {
            return entry2.getCount() - entry.getCount();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static abstract class ElementSet<E> extends Sets.ImprovedAbstractSet<E> {
        ElementSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo79698g().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo79698g().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return mo79698g().containsAll(collection);
        }

        /* JADX INFO: renamed from: g */
        abstract Multiset mo79698g();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo79698g().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return mo79698g().mo79688w1(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo79698g().entrySet().size();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static abstract class EntrySet<E> extends Sets.ImprovedAbstractSet<Multiset.Entry<E>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo79699g().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            return entry.getCount() > 0 && mo79699g().mo79679R1(entry.mo80032a()) == entry.getCount();
        }

        /* JADX INFO: renamed from: g */
        abstract Multiset mo79699g();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof Multiset.Entry) {
                Multiset.Entry entry = (Multiset.Entry) obj;
                Object objMo80032a = entry.mo80032a();
                int count = entry.getCount();
                if (count != 0) {
                    return mo79699g().mo79687r0(objMo80032a, count, 0);
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class FilteredMultiset<E> extends ViewMultiset<E> {

        /* JADX INFO: renamed from: d */
        final Multiset f87132d;

        /* JADX INFO: renamed from: f */
        final Predicate f87133f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            int iMo79679R1 = this.f87132d.mo79679R1(obj);
            if (iMo79679R1 <= 0 || !this.f87133f.apply(obj)) {
                return 0;
            }
            return iMo79679R1;
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: b */
        Set mo79695b() {
            return Sets.m80986d(this.f87132d.mo79697i(), this.f87133f);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: d */
        Set mo79696d() {
            return Sets.m80986d(this.f87132d.entrySet(), new Predicate<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.FilteredMultiset.1
                @Override // com.google.common.base.Predicate
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public boolean apply(Multiset.Entry entry) {
                    return FilteredMultiset.this.f87133f.apply(entry.mo80032a());
                }
            });
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return Iterators.m80438p(this.f87132d.iterator(), this.f87133f);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: q */
        public int mo79686q(Object obj, int i3) {
            Preconditions.m79298l(this.f87133f.apply(obj), "Element %s does not match predicate %s", obj, this.f87133f);
            return this.f87132d.mo79686q(obj, i3);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: w1 */
        public int mo79688w1(Object obj, int i3) {
            CollectPreconditions.m79768b(i3, "occurrences");
            if (i3 == 0) {
                return mo79679R1(obj);
            }
            if (contains(obj)) {
                return this.f87132d.mo79688w1(obj, i3);
            }
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class ImmutableEntry<E> extends AbstractEntry<E> implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Object f87135b;

        /* JADX INFO: renamed from: c */
        private final int f87136c;

        ImmutableEntry(Object obj, int i3) {
            this.f87135b = obj;
            this.f87136c = i3;
            CollectPreconditions.m79768b(i3, "count");
        }

        @Override // com.google.common.collect.Multiset.Entry
        /* JADX INFO: renamed from: a */
        public final Object mo80032a() {
            return this.f87135b;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            return this.f87136c;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class MultisetIteratorImpl<E> implements Iterator<E> {

        /* JADX INFO: renamed from: b */
        private final Multiset f87137b;

        /* JADX INFO: renamed from: c */
        private final Iterator f87138c;

        /* JADX INFO: renamed from: d */
        private Multiset.Entry f87139d;

        /* JADX INFO: renamed from: f */
        private int f87140f;

        /* JADX INFO: renamed from: g */
        private int f87141g;

        /* JADX INFO: renamed from: h */
        private boolean f87142h;

        MultisetIteratorImpl(Multiset multiset, Iterator it) {
            this.f87137b = multiset;
            this.f87138c = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f87140f > 0 || this.f87138c.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f87140f == 0) {
                Multiset.Entry entry = (Multiset.Entry) this.f87138c.next();
                this.f87139d = entry;
                int count = entry.getCount();
                this.f87140f = count;
                this.f87141g = count;
            }
            this.f87140f--;
            this.f87142h = true;
            Multiset.Entry entry2 = this.f87139d;
            java.util.Objects.requireNonNull(entry2);
            return entry2.mo80032a();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m79771e(this.f87142h);
            if (this.f87141g == 1) {
                this.f87138c.remove();
            } else {
                Multiset multiset = this.f87137b;
                Multiset.Entry entry = this.f87139d;
                java.util.Objects.requireNonNull(entry);
                multiset.remove(entry.mo80032a());
            }
            this.f87141g--;
            this.f87142h = false;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class UnmodifiableMultiset<E> extends ForwardingMultiset<E> implements Serializable {

        /* JADX INFO: renamed from: b */
        final Multiset f87143b;

        /* JADX INFO: renamed from: c */
        transient Set f87144c;

        /* JADX INFO: renamed from: d */
        transient Set f87145d;

        UnmodifiableMultiset(Multiset multiset) {
            this.f87143b = multiset;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Multiset mo80088M() {
            return this.f87143b;
        }

        /* JADX INFO: renamed from: L */
        Set mo80845L() {
            return Collections.unmodifiableSet(this.f87143b.mo79697i());
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: X0 */
        public int mo79680X0(Object obj, int i3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set entrySet() {
            Set set = this.f87145d;
            if (set != null) {
                return set;
            }
            Set setUnmodifiableSet = Collections.unmodifiableSet(this.f87143b.entrySet());
            this.f87145d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: i */
        public Set mo79697i() {
            Set set = this.f87144c;
            if (set != null) {
                return set;
            }
            Set setMo80845L = mo80845L();
            this.f87144c = setMo80845L;
            return setMo80845L;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Iterators.m80422N(this.f87143b.iterator());
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: q */
        public int mo79686q(Object obj, int i3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: r0 */
        public boolean mo79687r0(Object obj, int i3, int i4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: w1 */
        public int mo79688w1(Object obj, int i3) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class ViewMultiset<E> extends AbstractMultiset<E> {
        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo79697i().clear();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: e */
        int mo79681e() {
            return mo79697i().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator iterator() {
            return Multisets.m80830i(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return Multisets.m80831j(this);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m80822a(Multiset multiset, AbstractMapBasedMultiset abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.m79684j(multiset);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m80823b(Multiset multiset, Multiset multiset2) {
        if (multiset2 instanceof AbstractMapBasedMultiset) {
            return m80822a(multiset, (AbstractMapBasedMultiset) multiset2);
        }
        if (multiset2.isEmpty()) {
            return false;
        }
        for (Multiset.Entry entry : multiset2.entrySet()) {
            multiset.mo79686q(entry.mo80032a(), entry.getCount());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static boolean m80824c(Multiset multiset, Collection collection) {
        Preconditions.m79303q(multiset);
        Preconditions.m79303q(collection);
        if (collection instanceof Multiset) {
            return m80823b(multiset, m80825d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.m80423a(multiset, collection.iterator());
    }

    /* JADX INFO: renamed from: d */
    static Multiset m80825d(Iterable iterable) {
        return (Multiset) iterable;
    }

    /* JADX INFO: renamed from: e */
    static Iterator m80826e(Iterator it) {
        return new TransformedIterator<Multiset.Entry<Object>, Object>(it) { // from class: com.google.common.collect.Multisets.5
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object mo79727a(Multiset.Entry entry) {
                return entry.mo80032a();
            }
        };
    }

    /* JADX INFO: renamed from: f */
    static boolean m80827f(Multiset multiset, Object obj) {
        if (obj == multiset) {
            return true;
        }
        if (obj instanceof Multiset) {
            Multiset multiset2 = (Multiset) obj;
            if (multiset.size() == multiset2.size() && multiset.entrySet().size() == multiset2.entrySet().size()) {
                for (Multiset.Entry entry : multiset2.entrySet()) {
                    if (multiset.mo79679R1(entry.mo80032a()) != entry.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static Multiset.Entry m80828g(Object obj, int i3) {
        return new ImmutableEntry(obj, i3);
    }

    /* JADX INFO: renamed from: h */
    static int m80829h(Iterable iterable) {
        if (iterable instanceof Multiset) {
            return ((Multiset) iterable).mo79697i().size();
        }
        return 11;
    }

    /* JADX INFO: renamed from: i */
    static Iterator m80830i(Multiset multiset) {
        return new MultisetIteratorImpl(multiset, multiset.entrySet().iterator());
    }

    /* JADX INFO: renamed from: j */
    static int m80831j(Multiset multiset) {
        Iterator it = multiset.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) ((Multiset.Entry) it.next()).getCount();
        }
        return Ints.m81719m(count);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    static boolean m80832k(Multiset multiset, Collection collection) {
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo79697i();
        }
        return multiset.mo79697i().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    static boolean m80833l(Multiset multiset, Collection collection) {
        Preconditions.m79303q(collection);
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).mo79697i();
        }
        return multiset.mo79697i().retainAll(collection);
    }

    /* JADX INFO: renamed from: m */
    static int m80834m(Multiset multiset, Object obj, int i3) {
        CollectPreconditions.m79768b(i3, "count");
        int iMo79679R1 = multiset.mo79679R1(obj);
        int i4 = i3 - iMo79679R1;
        if (i4 > 0) {
            multiset.mo79686q(obj, i4);
        } else if (i4 < 0) {
            multiset.mo79688w1(obj, -i4);
        }
        return iMo79679R1;
    }

    /* JADX INFO: renamed from: n */
    static boolean m80835n(Multiset multiset, Object obj, int i3, int i4) {
        CollectPreconditions.m79768b(i3, "oldCount");
        CollectPreconditions.m79768b(i4, "newCount");
        if (multiset.mo79679R1(obj) != i3) {
            return false;
        }
        multiset.mo79680X0(obj, i4);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static SortedMultiset m80836o(SortedMultiset sortedMultiset) {
        return new UnmodifiableSortedMultiset((SortedMultiset) Preconditions.m79303q(sortedMultiset));
    }
}
