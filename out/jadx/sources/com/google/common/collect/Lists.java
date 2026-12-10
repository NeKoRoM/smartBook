package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Lists {

    /* JADX INFO: renamed from: com.google.common.collect.Lists$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C111501 extends RandomAccessListWrapper<Object> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i3) {
            return this.f86906b.listIterator(i3);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lists$2 */
    /* JADX INFO: loaded from: classes11.dex */
    class C111512 extends AbstractListWrapper<Object> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i3) {
            return this.f86906b.listIterator(i3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class AbstractListWrapper<E> extends AbstractList<E> {

        /* JADX INFO: renamed from: b */
        final List f86906b;

        @Override // java.util.AbstractList, java.util.List
        public void add(int i3, Object obj) {
            this.f86906b.add(i3, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i3, Collection collection) {
            return this.f86906b.addAll(i3, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f86906b.contains(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            return this.f86906b.get(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i3) {
            return this.f86906b.remove(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i3, Object obj) {
            return this.f86906b.set(i3, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86906b.size();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CharSequenceAsList extends AbstractList<Character> {

        /* JADX INFO: renamed from: b */
        private final CharSequence f86907b;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character get(int i3) {
            Preconditions.m79301o(i3, size());
            return Character.valueOf(this.f86907b.charAt(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86907b.length();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* JADX INFO: renamed from: b */
        final Object f86908b;

        /* JADX INFO: renamed from: c */
        final Object[] f86909c;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            Preconditions.m79301o(i3, size());
            return i3 == 0 ? this.f86908b : this.f86909c[i3 - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m81583j(this.f86909c.length, 1);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class Partition<T> extends AbstractList<List<T>> {

        /* JADX INFO: renamed from: b */
        final List f86910b;

        /* JADX INFO: renamed from: c */
        final int f86911c;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get(int i3) {
            Preconditions.m79301o(i3, size());
            int i4 = this.f86911c;
            int i5 = i3 * i4;
            return this.f86910b.subList(i5, Math.min(i4 + i5, this.f86910b.size()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f86910b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m81577d(this.f86910b.size(), this.f86911c, RoundingMode.CEILING);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class RandomAccessListWrapper<E> extends AbstractListWrapper<E> implements RandomAccess {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class RandomAccessPartition<T> extends Partition<T> implements RandomAccess {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class RandomAccessReverseList<T> extends ReverseList<T> implements RandomAccess {
        RandomAccessReverseList(List list) {
            super(list);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class ReverseList<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: b */
        private final List f86912b;

        ReverseList(List list) {
            this.f86912b = (List) Preconditions.m79303q(list);
        }

        /* JADX INFO: renamed from: d */
        private int m80523d(int i3) {
            int size = size();
            Preconditions.m79301o(i3, size);
            return (size - 1) - i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public int m80524e(int i3) {
            int size = size();
            Preconditions.m79306t(i3, size);
            return size - i3;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i3, Object obj) {
            this.f86912b.add(m80524e(i3), obj);
        }

        /* JADX INFO: renamed from: b */
        List m80525b() {
            return this.f86912b;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f86912b.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            return this.f86912b.get(m80523d(i3));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i3) {
            final ListIterator listIterator = this.f86912b.listIterator(m80524e(i3));
            return new ListIterator<T>() { // from class: com.google.common.collect.Lists.ReverseList.1

                /* JADX INFO: renamed from: b */
                boolean f86913b;

                @Override // java.util.ListIterator
                public void add(Object obj) {
                    listIterator.add(obj);
                    listIterator.previous();
                    this.f86913b = false;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public boolean hasNext() {
                    return listIterator.hasPrevious();
                }

                @Override // java.util.ListIterator
                public boolean hasPrevious() {
                    return listIterator.hasNext();
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public Object next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.f86913b = true;
                    return listIterator.previous();
                }

                @Override // java.util.ListIterator
                public int nextIndex() {
                    return ReverseList.this.m80524e(listIterator.nextIndex());
                }

                @Override // java.util.ListIterator
                public Object previous() {
                    if (!hasPrevious()) {
                        throw new NoSuchElementException();
                    }
                    this.f86913b = true;
                    return listIterator.next();
                }

                @Override // java.util.ListIterator
                public int previousIndex() {
                    return nextIndex() - 1;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public void remove() {
                    CollectPreconditions.m79771e(this.f86913b);
                    listIterator.remove();
                    this.f86913b = false;
                }

                @Override // java.util.ListIterator
                public void set(Object obj) {
                    Preconditions.m79309w(this.f86913b);
                    listIterator.set(obj);
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i3) {
            return this.f86912b.remove(m80523d(i3));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i3, int i4) {
            subList(i3, i4).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i3, Object obj) {
            return this.f86912b.set(m80523d(i3), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86912b.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            return Lists.m80518o(this.f86912b.subList(m80524e(i4), m80524e(i3)));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class StringAsImmutableList extends ImmutableList<Character> {

        /* JADX INFO: renamed from: d */
        private final String f86916d;

        StringAsImmutableList(String str) {
            this.f86916d = str;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* JADX INFO: renamed from: H */
        public ImmutableList subList(int i3, int i4) {
            Preconditions.m79308v(i3, i4, size());
            return Lists.m80505b(this.f86916d.substring(i3, i4));
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Character get(int i3) {
            Preconditions.m79301o(i3, size());
            return Character.valueOf(this.f86916d.charAt(i3));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f86916d.indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f86916d.lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86916d.length();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        final List f86917b;

        /* JADX INFO: renamed from: c */
        final Function f86918c;

        TransformingRandomAccessList(List list, Function function) {
            this.f86917b = (List) Preconditions.m79303q(list);
            this.f86918c = (Function) Preconditions.m79303q(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f86917b.clear();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            return this.f86918c.apply(this.f86917b.get(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f86917b.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i3) {
            return new TransformedListIterator<F, T>(this.f86917b.listIterator(i3)) { // from class: com.google.common.collect.Lists.TransformingRandomAccessList.1
                @Override // com.google.common.collect.TransformedIterator
                /* JADX INFO: renamed from: a */
                Object mo79727a(Object obj) {
                    return TransformingRandomAccessList.this.f86918c.apply(obj);
                }
            };
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i3) {
            return this.f86918c.apply(this.f86917b.remove(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86917b.size();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: b */
        final List f86920b;

        /* JADX INFO: renamed from: c */
        final Function f86921c;

        TransformingSequentialList(List list, Function function) {
            this.f86920b = (List) Preconditions.m79303q(list);
            this.f86921c = (Function) Preconditions.m79303q(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f86920b.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i3) {
            return new TransformedListIterator<F, T>(this.f86920b.listIterator(i3)) { // from class: com.google.common.collect.Lists.TransformingSequentialList.1
                @Override // com.google.common.collect.TransformedIterator
                /* JADX INFO: renamed from: a */
                Object mo79727a(Object obj) {
                    return TransformingSequentialList.this.f86921c.apply(obj);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86920b.size();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* JADX INFO: renamed from: b */
        final Object f86923b;

        /* JADX INFO: renamed from: c */
        final Object f86924c;

        /* JADX INFO: renamed from: d */
        final Object[] f86925d;

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            if (i3 == 0) {
                return this.f86923b;
            }
            if (i3 == 1) {
                return this.f86924c;
            }
            Preconditions.m79301o(i3, size());
            return this.f86925d[i3 - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m81583j(this.f86925d.length, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    static List m80504a(Iterable iterable) {
        return (List) iterable;
    }

    /* JADX INFO: renamed from: b */
    public static ImmutableList m80505b(String str) {
        return new StringAsImmutableList((String) Preconditions.m79303q(str));
    }

    /* JADX INFO: renamed from: c */
    static int m80506c(int i3) {
        CollectPreconditions.m79768b(i3, "arraySize");
        return Ints.m81719m(((long) i3) + 5 + ((long) (i3 / 10)));
    }

    /* JADX INFO: renamed from: d */
    static boolean m80507d(List list, Object obj) {
        if (obj == Preconditions.m79303q(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return Iterators.m80434l(list.iterator(), list2.iterator());
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (!Objects.m79272a(list.get(i3), list2.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    static int m80508e(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m80509f(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (Objects.m79272a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static int m80509f(List list, Object obj) {
        int size = list.size();
        int i3 = 0;
        if (obj == null) {
            while (i3 < size) {
                if (list.get(i3) == null) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        while (i3 < size) {
            if (obj.equals(list.get(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    static int m80510g(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m80511h(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (Objects.m79272a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private static int m80511h(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList m80512i() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: j */
    public static ArrayList m80513j(Iterable iterable) {
        Preconditions.m79303q(iterable);
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : m80514k(iterable.iterator());
    }

    /* JADX INFO: renamed from: k */
    public static ArrayList m80514k(Iterator it) {
        ArrayList arrayListM80512i = m80512i();
        Iterators.m80423a(arrayListM80512i, it);
        return arrayListM80512i;
    }

    /* JADX INFO: renamed from: l */
    public static ArrayList m80515l(Object... objArr) {
        Preconditions.m79303q(objArr);
        ArrayList arrayList = new ArrayList(m80506c(objArr.length));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList m80516m(int i3) {
        CollectPreconditions.m79768b(i3, "initialArraySize");
        return new ArrayList(i3);
    }

    /* JADX INFO: renamed from: n */
    public static ArrayList m80517n(int i3) {
        return new ArrayList(m80506c(i3));
    }

    /* JADX INFO: renamed from: o */
    public static List m80518o(List list) {
        if (list instanceof ImmutableList) {
            return ((ImmutableList) list).mo80209F();
        }
        if (list instanceof ReverseList) {
            return ((ReverseList) list).m80525b();
        }
        return list instanceof RandomAccess ? new RandomAccessReverseList(list) : new ReverseList(list);
    }

    /* JADX INFO: renamed from: p */
    public static List m80519p(List list, Function function) {
        return list instanceof RandomAccess ? new TransformingRandomAccessList(list, function) : new TransformingSequentialList(list, function);
    }
}
