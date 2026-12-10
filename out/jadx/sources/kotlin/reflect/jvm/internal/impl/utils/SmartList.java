package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: b */
    private int f180228b;

    /* JADX INFO: renamed from: c */
    private Object f180229c;

    /* JADX INFO: loaded from: classes10.dex */
    private static class EmptyIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private static final EmptyIterator f180230b = new EmptyIterator();

        private EmptyIterator() {
        }

        /* JADX INFO: renamed from: a */
        public static EmptyIterator m157727a() {
            return f180230b;
        }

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
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class SingletonIterator extends SingletonIteratorBase<E> {

        /* JADX INFO: renamed from: c */
        private final int f180231c;

        public SingletonIterator() {
            super();
            this.f180231c = ((AbstractList) SmartList.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        /* JADX INFO: renamed from: a */
        protected void mo157728a() {
            if (((AbstractList) SmartList.this).modCount == this.f180231c) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.f180231c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.SingletonIteratorBase
        /* JADX INFO: renamed from: b */
        protected Object mo157729b() {
            return SmartList.this.f180229c;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo157728a();
            SmartList.this.clear();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class SingletonIteratorBase<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private boolean f180233b;

        private SingletonIteratorBase() {
        }

        /* JADX INFO: renamed from: a */
        protected abstract void mo157728a();

        /* JADX INFO: renamed from: b */
        protected abstract Object mo157729b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f180233b;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f180233b) {
                throw new NoSuchElementException();
            }
            this.f180233b = true;
            mo157728a();
            return mo157729b();
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157722a(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : 3];
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i3 == 2 || i3 == 3) {
            objArr[1] = "iterator";
        } else if (i3 == 5 || i3 == 6 || i3 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6 && i3 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i3, Object obj) {
        int i4;
        if (i3 < 0 || i3 > (i4 = this.f180228b)) {
            throw new IndexOutOfBoundsException("Index: " + i3 + ", Size: " + this.f180228b);
        }
        if (i4 == 0) {
            this.f180229c = obj;
        } else if (i4 == 1 && i3 == 0) {
            this.f180229c = new Object[]{obj, this.f180229c};
        } else {
            Object[] objArr = new Object[i4 + 1];
            if (i4 == 1) {
                objArr[0] = this.f180229c;
            } else {
                Object[] objArr2 = (Object[]) this.f180229c;
                System.arraycopy(objArr2, 0, objArr, 0, i3);
                System.arraycopy(objArr2, i3, objArr, i3 + 1, this.f180228b - i3);
            }
            objArr[i3] = obj;
            this.f180229c = objArr;
        }
        this.f180228b++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i3 = this.f180228b;
        if (i3 == 0) {
            this.f180229c = obj;
        } else if (i3 == 1) {
            this.f180229c = new Object[]{this.f180229c, obj};
        } else {
            Object[] objArr = (Object[]) this.f180229c;
            int length = objArr.length;
            if (i3 >= length) {
                int i4 = ((length * 3) / 2) + 1;
                int i5 = i3 + 1;
                if (i4 < i5) {
                    i4 = i5;
                }
                Object[] objArr2 = new Object[i4];
                this.f180229c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f180228b] = obj;
        }
        this.f180228b++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f180229c = null;
        this.f180228b = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i3) {
        int i4;
        if (i3 >= 0 && i3 < (i4 = this.f180228b)) {
            return i4 == 1 ? this.f180229c : ((Object[]) this.f180229c)[i3];
        }
        throw new IndexOutOfBoundsException("Index: " + i3 + ", Size: " + this.f180228b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int i3 = this.f180228b;
        if (i3 == 0) {
            EmptyIterator emptyIteratorM157727a = EmptyIterator.m157727a();
            if (emptyIteratorM157727a == null) {
                m157722a(2);
            }
            return emptyIteratorM157727a;
        }
        if (i3 == 1) {
            return new SingletonIterator();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            m157722a(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i3) {
        int i4;
        Object obj;
        if (i3 < 0 || i3 >= (i4 = this.f180228b)) {
            throw new IndexOutOfBoundsException("Index: " + i3 + ", Size: " + this.f180228b);
        }
        if (i4 == 1) {
            obj = this.f180229c;
            this.f180229c = null;
        } else {
            Object[] objArr = (Object[]) this.f180229c;
            Object obj2 = objArr[i3];
            if (i4 == 2) {
                this.f180229c = objArr[1 - i3];
            } else {
                int i5 = (i4 - i3) - 1;
                if (i5 > 0) {
                    System.arraycopy(objArr, i3 + 1, objArr, i3, i5);
                }
                objArr[this.f180228b - 1] = null;
            }
            obj = obj2;
        }
        this.f180228b--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i3, Object obj) {
        int i4;
        if (i3 < 0 || i3 >= (i4 = this.f180228b)) {
            throw new IndexOutOfBoundsException("Index: " + i3 + ", Size: " + this.f180228b);
        }
        if (i4 == 1) {
            Object obj2 = this.f180229c;
            this.f180229c = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f180229c;
        Object obj3 = objArr[i3];
        objArr[i3] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f180228b;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i3 = this.f180228b;
        if (i3 >= 2) {
            Arrays.sort((Object[]) this.f180229c, 0, i3, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            m157722a(4);
        }
        int length = objArr.length;
        int i3 = this.f180228b;
        if (i3 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f180229c;
                return objArr2;
            }
            objArr[0] = this.f180229c;
        } else {
            if (length < i3) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f180229c, i3, objArr.getClass());
                if (objArrCopyOf == null) {
                    m157722a(6);
                }
                return objArrCopyOf;
            }
            if (i3 != 0) {
                System.arraycopy(this.f180229c, 0, objArr, 0, i3);
            }
        }
        int i4 = this.f180228b;
        if (length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
