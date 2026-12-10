package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Collections2 {

    /* JADX INFO: loaded from: classes3.dex */
    static class FilteredCollection<E> extends AbstractCollection<E> {

        /* JADX INFO: renamed from: b */
        final Collection f86475b;

        /* JADX INFO: renamed from: c */
        final Predicate f86476c;

        FilteredCollection(Collection collection, Predicate predicate) {
            this.f86475b = collection;
            this.f86476c = predicate;
        }

        /* JADX INFO: renamed from: a */
        FilteredCollection m79782a(Predicate predicate) {
            return new FilteredCollection(this.f86475b, Predicates.m79315c(this.f86476c, predicate));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            Preconditions.m79290d(this.f86476c.apply(obj));
            return this.f86475b.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                Preconditions.m79290d(this.f86476c.apply(it.next()));
            }
            return this.f86475b.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            Iterables.m80398n(this.f86475b, this.f86476c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (Collections2.m79778g(this.f86475b, obj)) {
                return this.f86476c.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return Collections2.m79773b(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !Iterables.m80386b(this.f86475b, this.f86476c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80438p(this.f86475b.iterator(), this.f86476c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f86475b.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator<E> it = this.f86475b.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f86476c.apply(next) && collection.contains(next)) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator<E> it = this.f86475b.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f86476c.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.f86475b.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (this.f86476c.apply(it.next())) {
                    i3++;
                }
            }
            return i3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.m80514k(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return Lists.m80514k(iterator()).toArray(objArr);
        }
    }

    private static final class OrderedPermutationCollection<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: b */
        final ImmutableList f86477b;

        /* JADX INFO: renamed from: c */
        final Comparator f86478c;

        /* JADX INFO: renamed from: d */
        final int f86479d;

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.m79776e(this.f86477b, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new OrderedPermutationIterator(this.f86477b, this.f86478c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f86479d;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String strValueOf = String.valueOf(this.f86477b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 30);
            sb.append("orderedPermutationCollection(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class OrderedPermutationIterator<E> extends AbstractIterator<List<E>> {

        /* JADX INFO: renamed from: d */
        List f86480d;

        /* JADX INFO: renamed from: f */
        final Comparator f86481f;

        OrderedPermutationIterator(List list, Comparator comparator) {
            this.f86480d = Lists.m80513j(list);
            this.f86481f = comparator;
        }

        /* JADX INFO: renamed from: d */
        void m79783d() {
            int iM79785f = m79785f();
            if (iM79785f == -1) {
                this.f86480d = null;
                return;
            }
            Objects.requireNonNull(this.f86480d);
            Collections.swap(this.f86480d, iM79785f, m79786g(iM79785f));
            Collections.reverse(this.f86480d.subList(iM79785f + 1, this.f86480d.size()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List mo79611a() {
            List list = this.f86480d;
            if (list == null) {
                return (List) m79612b();
            }
            ImmutableList immutableListM80205u = ImmutableList.m80205u(list);
            m79783d();
            return immutableListM80205u;
        }

        /* JADX INFO: renamed from: f */
        int m79785f() {
            Objects.requireNonNull(this.f86480d);
            for (int size = this.f86480d.size() - 2; size >= 0; size--) {
                if (this.f86481f.compare(this.f86480d.get(size), this.f86480d.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: g */
        int m79786g(int i3) {
            Objects.requireNonNull(this.f86480d);
            Object obj = this.f86480d.get(i3);
            for (int size = this.f86480d.size() - 1; size > i3; size--) {
                if (this.f86481f.compare(obj, this.f86480d.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class PermutationCollection<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: b */
        final ImmutableList f86482b;

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.m79776e(this.f86482b, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new PermutationIterator(this.f86482b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IntMath.m81578e(this.f86482b.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String strValueOf = String.valueOf(this.f86482b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
            sb.append("permutations(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class PermutationIterator<E> extends AbstractIterator<List<E>> {

        /* JADX INFO: renamed from: d */
        final List f86483d;

        /* JADX INFO: renamed from: f */
        final int[] f86484f;

        /* JADX INFO: renamed from: g */
        final int[] f86485g;

        /* JADX INFO: renamed from: h */
        int f86486h;

        PermutationIterator(List list) {
            this.f86483d = new ArrayList(list);
            int size = list.size();
            int[] iArr = new int[size];
            this.f86484f = iArr;
            int[] iArr2 = new int[size];
            this.f86485g = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 1);
            this.f86486h = Integer.MAX_VALUE;
        }

        /* JADX INFO: renamed from: d */
        void m79787d() {
            int size = this.f86483d.size() - 1;
            this.f86486h = size;
            if (size == -1) {
                return;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.f86484f;
                int i4 = this.f86486h;
                int i5 = iArr[i4];
                int i6 = this.f86485g[i4] + i5;
                if (i6 < 0) {
                    m79789f();
                } else if (i6 != i4 + 1) {
                    Collections.swap(this.f86483d, (i4 - i5) + i3, (i4 - i6) + i3);
                    this.f86484f[this.f86486h] = i6;
                    return;
                } else {
                    if (i4 == 0) {
                        return;
                    }
                    i3++;
                    m79789f();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List mo79611a() {
            if (this.f86486h <= 0) {
                return (List) m79612b();
            }
            ImmutableList immutableListM80205u = ImmutableList.m80205u(this.f86483d);
            m79787d();
            return immutableListM80205u;
        }

        /* JADX INFO: renamed from: f */
        void m79789f() {
            int[] iArr = this.f86485g;
            int i3 = this.f86486h;
            iArr[i3] = -iArr[i3];
            this.f86486h = i3 - 1;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class TransformedCollection<F, T> extends AbstractCollection<T> {

        /* JADX INFO: renamed from: b */
        final Collection f86487b;

        /* JADX INFO: renamed from: c */
        final Function f86488c;

        TransformedCollection(Collection collection, Function function) {
            this.f86487b = (Collection) Preconditions.m79303q(collection);
            this.f86488c = (Function) Preconditions.m79303q(function);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f86487b.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f86487b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Iterators.m80421M(this.f86487b.iterator(), this.f86488c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f86487b.size();
        }
    }

    /* JADX INFO: renamed from: b */
    static boolean m79773b(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static ObjectCountHashMap m79774c(Collection collection) {
        ObjectCountHashMap objectCountHashMap = new ObjectCountHashMap();
        for (Object obj : collection) {
            objectCountHashMap.m80892u(obj, objectCountHashMap.m80882f(obj) + 1);
        }
        return objectCountHashMap;
    }

    /* JADX INFO: renamed from: d */
    public static Collection m79775d(Collection collection, Predicate predicate) {
        return collection instanceof FilteredCollection ? ((FilteredCollection) collection).m79782a(predicate) : new FilteredCollection((Collection) Preconditions.m79303q(collection), (Predicate) Preconditions.m79303q(predicate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static boolean m79776e(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        ObjectCountHashMap objectCountHashMapM79774c = m79774c(list);
        ObjectCountHashMap objectCountHashMapM79774c2 = m79774c(list2);
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (objectCountHashMapM79774c.m80885k(i3) != objectCountHashMapM79774c2.m80882f(objectCountHashMapM79774c.m80884i(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    static StringBuilder m79777f(int i3) {
        CollectPreconditions.m79768b(i3, "size");
        return new StringBuilder((int) Math.min(((long) i3) * 8, 1073741824L));
    }

    /* JADX INFO: renamed from: g */
    static boolean m79778g(Collection collection, Object obj) {
        Preconditions.m79303q(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    static boolean m79779h(Collection collection, Object obj) {
        Preconditions.m79303q(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    static String m79780i(Collection collection) {
        StringBuilder sbM79777f = m79777f(collection.size());
        sbM79777f.append('[');
        boolean z2 = true;
        for (Object obj : collection) {
            if (!z2) {
                sbM79777f.append(", ");
            }
            if (obj == collection) {
                sbM79777f.append("(this Collection)");
            } else {
                sbM79777f.append(obj);
            }
            z2 = false;
        }
        sbM79777f.append(']');
        return sbM79777f.toString();
    }

    /* JADX INFO: renamed from: j */
    public static Collection m79781j(Collection collection, Function function) {
        return new TransformedCollection(collection, function);
    }
}
