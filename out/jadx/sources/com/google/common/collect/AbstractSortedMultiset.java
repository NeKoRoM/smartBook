package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractSortedMultiset<E> extends AbstractMultiset<E> implements SortedMultiset<E> {

    /* JADX INFO: renamed from: d */
    final Comparator f86433d;

    /* JADX INFO: renamed from: f */
    private transient SortedMultiset f86434f;

    AbstractSortedMultiset() {
        this(Ordering.m80903f());
    }

    AbstractSortedMultiset(Comparator comparator) {
        this.f86433d = (Comparator) Preconditions.m79303q(comparator);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return this.f86433d;
    }

    Iterator descendingIterator() {
        return Multisets.m80830i(mo79712r());
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        Iterator itMo79683g = mo79683g();
        if (itMo79683g.hasNext()) {
            return (Multiset.Entry) itMo79683g.next();
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public NavigableSet mo79697i() {
        return (NavigableSet) super.mo79697i();
    }

    /* JADX INFO: renamed from: j */
    SortedMultiset m79709j() {
        return new DescendingMultiset<E>() { // from class: com.google.common.collect.AbstractSortedMultiset.1DescendingMultisetImpl
            @Override // com.google.common.collect.DescendingMultiset
            /* JADX INFO: renamed from: M */
            Iterator mo79714M() {
                return AbstractSortedMultiset.this.mo79711m();
            }

            @Override // com.google.common.collect.DescendingMultiset
            /* JADX INFO: renamed from: N */
            SortedMultiset mo79715N() {
                return AbstractSortedMultiset.this;
            }

            @Override // com.google.common.collect.DescendingMultiset, com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return AbstractSortedMultiset.this.descendingIterator();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public NavigableSet mo79695b() {
        return new SortedMultisets.NavigableElementSet(this);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        Iterator itMo79711m = mo79711m();
        if (itMo79711m.hasNext()) {
            return (Multiset.Entry) itMo79711m.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    abstract Iterator mo79711m();

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        Iterator itMo79683g = mo79683g();
        if (!itMo79683g.hasNext()) {
            return null;
        }
        Multiset.Entry entry = (Multiset.Entry) itMo79683g.next();
        Multiset.Entry entryM80828g = Multisets.m80828g(entry.mo80032a(), entry.getCount());
        itMo79683g.remove();
        return entryM80828g;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        Iterator itMo79711m = mo79711m();
        if (!itMo79711m.hasNext()) {
            return null;
        }
        Multiset.Entry entry = (Multiset.Entry) itMo79711m.next();
        Multiset.Entry entryM80828g = Multisets.m80828g(entry.mo80032a(), entry.getCount());
        itMo79711m.remove();
        return entryM80828g;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public SortedMultiset mo79712r() {
        SortedMultiset sortedMultiset = this.f86434f;
        if (sortedMultiset != null) {
            return sortedMultiset;
        }
        SortedMultiset sortedMultisetM79709j = m79709j();
        this.f86434f = sortedMultisetM79709j;
        return sortedMultisetM79709j;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s1 */
    public SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        Preconditions.m79303q(boundType);
        Preconditions.m79303q(boundType2);
        return mo79979T1(obj, boundType).mo79985y0(obj2, boundType2);
    }
}
