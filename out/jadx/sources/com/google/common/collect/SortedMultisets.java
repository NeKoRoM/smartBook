package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SortedMultisets {

    /* JADX INFO: loaded from: classes3.dex */
    static class ElementSet<E> extends Multisets.ElementSet<E> implements SortedSet<E> {

        /* JADX INFO: renamed from: b */
        private final SortedMultiset f87289b;

        ElementSet(SortedMultiset sortedMultiset) {
            this.f87289b = sortedMultiset;
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo79698g().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return SortedMultisets.m81019d(mo79698g().firstEntry());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multisets.ElementSet
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final SortedMultiset mo79698g() {
            return this.f87289b;
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return mo79698g().mo79985y0(obj, BoundType.OPEN).mo79697i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Multisets.m80826e(mo79698g().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public Object last() {
            return SortedMultisets.m81019d(mo79698g().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return mo79698g().mo79713s1(obj, BoundType.CLOSED, obj2, BoundType.OPEN).mo79697i();
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return mo79698g().mo79979T1(obj, BoundType.CLOSED).mo79697i();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @GwtIncompatible
    static class NavigableElementSet<E> extends ElementSet<E> implements NavigableSet<E> {
        NavigableElementSet(SortedMultiset sortedMultiset) {
            super(sortedMultiset);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return SortedMultisets.m81018c(mo79698g().mo79979T1(obj, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new NavigableElementSet(mo79698g().mo79712r());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return SortedMultisets.m81018c(mo79698g().mo79985y0(obj, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return new NavigableElementSet(mo79698g().mo79985y0(obj, BoundType.m79761b(z2)));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return SortedMultisets.m81018c(mo79698g().mo79979T1(obj, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return SortedMultisets.m81018c(mo79698g().mo79985y0(obj, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return SortedMultisets.m81018c(mo79698g().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return SortedMultisets.m81018c(mo79698g().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return new NavigableElementSet(mo79698g().mo79713s1(obj, BoundType.m79761b(z2), obj2, BoundType.m79761b(z3)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return new NavigableElementSet(mo79698g().mo79979T1(obj, BoundType.m79761b(z2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static Object m81018c(Multiset.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.mo80032a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static Object m81019d(Multiset.Entry entry) {
        if (entry != null) {
            return entry.mo80032a();
        }
        throw new NoSuchElementException();
    }
}
