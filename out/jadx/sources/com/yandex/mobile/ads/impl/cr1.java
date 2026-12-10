package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
public final class cr1 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cr1$a */
    /* JADX INFO: loaded from: classes8.dex */
    static class C21423a<E> extends C21682go<E> implements Set<E> {
        C21423a(Set<E> set, vd1<? super E> vd1Var) {
            super(set, vd1Var);
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(@CheckForNull Object obj) {
            return cr1.m135056a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            return cr1.m135052a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cr1$b */
    /* JADX INFO: loaded from: classes14.dex */
    private static class C21424b<E> extends C21423a<E> implements SortedSet<E> {
        C21424b(SortedSet<E> sortedSet, vd1<? super E> vd1Var) {
            super(sortedSet, vd1Var);
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public final Comparator<? super E> comparator() {
            return ((SortedSet) this.f152865b).comparator();
        }

        @Override // java.util.SortedSet
        public final E first() {
            Iterator<E> it = this.f152865b.iterator();
            vd1<? super E> vd1Var = this.f152866c;
            it.getClass();
            vd1Var.getClass();
            while (it.hasNext()) {
                E next = it.next();
                if (vd1Var.apply(next)) {
                    return next;
                }
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> headSet(E e3) {
            return new C21424b(((SortedSet) this.f152865b).headSet(e3), this.f152866c);
        }

        @Override // java.util.SortedSet
        public final E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f152865b;
            while (true) {
                E e3 = (Object) sortedSetHeadSet.last();
                if (this.f152866c.apply(e3)) {
                    return e3;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e3);
            }
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> subSet(E e3, E e4) {
            return new C21424b(((SortedSet) this.f152865b).subSet(e3, e4), this.f152866c);
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> tailSet(E e3) {
            return new C21424b(((SortedSet) this.f152865b).tailSet(e3), this.f152866c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cr1$c */
    /* JADX INFO: loaded from: classes3.dex */
    static abstract class AbstractC21425c<E> extends AbstractSet<E> {
        AbstractC21425c() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            collection.getClass();
            if (collection instanceof xy0) {
                collection = ((xy0) collection).m142887a();
            }
            boolean zRemove = false;
            if (!(collection instanceof Set) || collection.size() <= size()) {
                Iterator<?> it = collection.iterator();
                while (it.hasNext()) {
                    zRemove |= remove(it.next());
                }
            } else {
                Iterator<E> it2 = iterator();
                while (it2.hasNext()) {
                    if (collection.contains(it2.next())) {
                        it2.remove();
                        zRemove = true;
                    }
                }
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            collection.getClass();
            return super.retainAll(collection);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cr1$d */
    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class AbstractC21426d<E> extends AbstractSet<E> {
        private AbstractC21426d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        @DoNotCall
        @Deprecated
        public final boolean add(E e3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        @DoNotCall
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @DoNotCall
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        @DoNotCall
        @Deprecated
        public final boolean remove(@CheckForNull Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        @DoNotCall
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        @DoNotCall
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: a */
    static int m135052a(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3 = ~(~(i3 + (next != null ? next.hashCode() : 0)));
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC21426d m135053a(ag0 ag0Var, ag0 ag0Var2) {
        if (ag0Var == null) {
            throw new NullPointerException("set1");
        }
        if (ag0Var2 != null) {
            return new br1(ag0Var, ag0Var2);
        }
        throw new NullPointerException("set2");
    }

    /* JADX INFO: renamed from: a */
    public static <E> Set<E> m135054a() {
        return Collections.newSetFromMap(new IdentityHashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <E> Set<E> m135055a(Set<E> set, vd1<? super E> vd1Var) {
        if (!(set instanceof SortedSet)) {
            if (set instanceof C21423a) {
                C21423a c21423a = (C21423a) set;
                return new C21423a((Set) c21423a.f152865b, wd1.m142396a(c21423a.f152866c, vd1Var));
            }
            set.getClass();
            vd1Var.getClass();
            return new C21423a(set, vd1Var);
        }
        SortedSet sortedSet = (SortedSet) set;
        if (sortedSet instanceof C21423a) {
            C21423a c21423a2 = (C21423a) sortedSet;
            return new C21424b((SortedSet) c21423a2.f152865b, wd1.m142396a(c21423a2.f152866c, vd1Var));
        }
        sortedSet.getClass();
        vd1Var.getClass();
        return new C21424b(sortedSet, vd1Var);
    }

    /* JADX INFO: renamed from: a */
    static boolean m135056a(Set<?> set, @CheckForNull Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
