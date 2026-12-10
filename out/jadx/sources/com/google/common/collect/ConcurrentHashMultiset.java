package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ConcurrentHashMultiset<E> extends AbstractMultiset<E> implements Serializable {

    /* JADX INFO: renamed from: d */
    private final transient ConcurrentMap f86535d;

    /* JADX INFO: loaded from: classes13.dex */
    private class EntrySet extends AbstractMultiset<E>.EntrySet {
        private EntrySet() {
            super();
        }

        /* JADX INFO: renamed from: j */
        private List m79918j() {
            ArrayList arrayListM80517n = Lists.m80517n(size());
            Iterators.m80423a(arrayListM80517n, iterator());
            return arrayListM80517n;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMultiset.EntrySet, com.google.common.collect.Multisets.EntrySet
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public ConcurrentHashMultiset mo79699g() {
            return ConcurrentHashMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m79918j().toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m79918j().toArray(objArr);
        }
    }

    private static class FieldSettersHolder {

        /* JADX INFO: renamed from: a */
        static final Serialization.FieldSetter f86543a = Serialization.m80982a(ConcurrentHashMultiset.class, "countMap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    private List m79914k() {
        ArrayList arrayListM80517n = Lists.m80517n(size());
        for (Multiset.Entry entry : entrySet()) {
            Object objMo80032a = entry.mo80032a();
            for (int count = entry.getCount(); count > 0; count--) {
                arrayListM80517n.add(objMo80032a);
            }
        }
        return arrayListM80517n;
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m80669K(this.f86535d, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: X0 */
    public int mo79680X0(Object obj, int i3) {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        Preconditions.m79303q(obj);
        CollectPreconditions.m79768b(i3, "count");
        do {
            atomicInteger = (AtomicInteger) Maps.m80669K(this.f86535d, obj);
            if (atomicInteger != null || (i3 != 0 && (atomicInteger = (AtomicInteger) this.f86535d.putIfAbsent(obj, new AtomicInteger(i3))) != null)) {
                while (true) {
                    int i4 = atomicInteger.get();
                    if (i4 == 0) {
                        break;
                    }
                    if (atomicInteger.compareAndSet(i4, i3)) {
                        if (i3 == 0) {
                            this.f86535d.remove(obj, atomicInteger);
                        }
                        return i4;
                    }
                }
                if (i3 != 0) {
                    atomicInteger2 = new AtomicInteger(i3);
                    if (this.f86535d.putIfAbsent(obj, atomicInteger2) == null) {
                        break;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } while (!this.f86535d.replace(obj, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: b */
    Set mo79695b() {
        final Set setKeySet = this.f86535d.keySet();
        return new ForwardingSet<E>(this) { // from class: com.google.common.collect.ConcurrentHashMultiset.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public Set mo80088M() {
                return setKeySet;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return obj != null && Collections2.m79778g(setKeySet, obj);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean containsAll(Collection collection) {
                return m80071D(collection);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return obj != null && Collections2.m79779h(setKeySet, obj);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                return m80093L(collection);
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f86535d.clear();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: d */
    public Set mo79696d() {
        return new EntrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: e */
    int mo79681e() {
        return this.f86535d.size();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: f */
    Iterator mo79682f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: g */
    Iterator mo79683g() {
        final AbstractIterator<Multiset.Entry<E>> abstractIterator = new AbstractIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.ConcurrentHashMultiset.2

            /* JADX INFO: renamed from: d */
            private final Iterator f86537d;

            {
                this.f86537d = ConcurrentHashMultiset.this.f86535d.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry mo79611a() {
                while (this.f86537d.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f86537d.next();
                    int i3 = ((AtomicInteger) entry.getValue()).get();
                    if (i3 != 0) {
                        return Multisets.m80828g(entry.getKey(), i3);
                    }
                }
                return (Multiset.Entry) m79612b();
            }
        };
        return new ForwardingIterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.ConcurrentHashMultiset.3

            /* JADX INFO: renamed from: b */
            private Multiset.Entry f86539b;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingIterator, com.google.common.collect.ForwardingObject
            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
            public Iterator mo80088M() {
                return abstractIterator;
            }

            @Override // com.google.common.collect.ForwardingIterator, java.util.Iterator
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry next() {
                Multiset.Entry entry = (Multiset.Entry) super.next();
                this.f86539b = entry;
                return entry;
            }

            @Override // com.google.common.collect.ForwardingIterator, java.util.Iterator
            public void remove() {
                Preconditions.m79310x(this.f86539b != null, "no calls to next() since the last call to remove()");
                ConcurrentHashMultiset.this.mo79680X0(this.f86539b.mo80032a(), 0);
                this.f86539b = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ Set mo79697i() {
        return super.mo79697i();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f86535d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator iterator() {
        return Multisets.m80830i(this);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: q */
    public int mo79686q(Object obj, int i3) {
        AtomicInteger atomicInteger;
        int i4;
        AtomicInteger atomicInteger2;
        Preconditions.m79303q(obj);
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        CollectPreconditions.m79770d(i3, "occurrences");
        do {
            atomicInteger = (AtomicInteger) Maps.m80669K(this.f86535d, obj);
            if (atomicInteger == null && (atomicInteger = (AtomicInteger) this.f86535d.putIfAbsent(obj, new AtomicInteger(i3))) == null) {
                return 0;
            }
            do {
                i4 = atomicInteger.get();
                if (i4 == 0) {
                    atomicInteger2 = new AtomicInteger(i3);
                    if (this.f86535d.putIfAbsent(obj, atomicInteger2) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        StringBuilder sb = new StringBuilder(65);
                        sb.append("Overflow adding ");
                        sb.append(i3);
                        sb.append(" occurrences to a count of ");
                        sb.append(i4);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            } while (!atomicInteger.compareAndSet(i4, IntMath.m81575b(i4, i3)));
            return i4;
        } while (!this.f86535d.replace(obj, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public boolean mo79687r0(Object obj, int i3, int i4) {
        Preconditions.m79303q(obj);
        CollectPreconditions.m79768b(i3, "oldCount");
        CollectPreconditions.m79768b(i4, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m80669K(this.f86535d, obj);
        if (atomicInteger == null) {
            if (i3 != 0) {
                return false;
            }
            return i4 == 0 || this.f86535d.putIfAbsent(obj, new AtomicInteger(i4)) == null;
        }
        int i5 = atomicInteger.get();
        if (i5 == i3) {
            if (i5 == 0) {
                if (i4 == 0) {
                    this.f86535d.remove(obj, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i4);
                return this.f86535d.putIfAbsent(obj, atomicInteger2) == null || this.f86535d.replace(obj, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i5, i4)) {
                if (i4 == 0) {
                    this.f86535d.remove(obj, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        Iterator<E> it = this.f86535d.values().iterator();
        long j3 = 0;
        while (it.hasNext()) {
            j3 += (long) ((AtomicInteger) it.next()).get();
        }
        return Ints.m81719m(j3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return m79914k().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return m79914k().toArray(objArr);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public int mo79688w1(Object obj, int i3) {
        int i4;
        int iMax;
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        CollectPreconditions.m79770d(i3, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m80669K(this.f86535d, obj);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i4 = atomicInteger.get();
            if (i4 == 0) {
                return 0;
            }
            iMax = Math.max(0, i4 - i3);
        } while (!atomicInteger.compareAndSet(i4, iMax));
        if (iMax == 0) {
            this.f86535d.remove(obj, atomicInteger);
        }
        return i4;
    }
}
