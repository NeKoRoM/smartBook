package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
public abstract class wf0<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: b */
    private static final Object[] f160509b = new Object[0];

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf0$a */
    static abstract class AbstractC22689a<E> extends AbstractC22690b<E> {

        /* JADX INFO: renamed from: a */
        Object[] f160510a;

        /* JADX INFO: renamed from: b */
        int f160511b;

        /* JADX INFO: renamed from: c */
        boolean f160512c;

        AbstractC22689a() {
            C21621fo.m136251a(4, "initialCapacity");
            this.f160510a = new Object[4];
            this.f160511b = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: a */
        public final AbstractC22690b m142410a(List list) {
            if (list instanceof Collection) {
                int size = list.size() + this.f160511b;
                Object[] objArr = this.f160510a;
                if (objArr.length < size) {
                    int length = objArr.length;
                    if (size < 0) {
                        throw new AssertionError("cannot store more than MAX_VALUE elements");
                    }
                    int iHighestOneBit = length + (length >> 1) + 1;
                    if (iHighestOneBit < size) {
                        iHighestOneBit = Integer.highestOneBit(size - 1) << 1;
                    }
                    if (iHighestOneBit < 0) {
                        iHighestOneBit = Integer.MAX_VALUE;
                    }
                    this.f160510a = Arrays.copyOf(objArr, iHighestOneBit);
                    this.f160512c = false;
                } else if (this.f160512c) {
                    this.f160510a = (Object[]) objArr.clone();
                    this.f160512c = false;
                }
                if (list instanceof wf0) {
                    this.f160511b = ((wf0) list).mo133994a(this.f160511b, this.f160510a);
                    return this;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((yf0.C22831a) this).m142411a(it.next());
            }
            return this;
        }

        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: a */
        public final void m142411a(Object obj) {
            obj.getClass();
            int i3 = this.f160511b;
            int i4 = i3 + 1;
            Object[] objArr = this.f160510a;
            if (objArr.length < i4) {
                int length = objArr.length;
                if (i4 < 0) {
                    throw new AssertionError("cannot store more than MAX_VALUE elements");
                }
                int iHighestOneBit = length + (length >> 1) + 1;
                if (iHighestOneBit < i4) {
                    iHighestOneBit = Integer.highestOneBit(i3) << 1;
                }
                if (iHighestOneBit < 0) {
                    iHighestOneBit = Integer.MAX_VALUE;
                }
                this.f160510a = Arrays.copyOf(objArr, iHighestOneBit);
                this.f160512c = false;
            } else if (this.f160512c) {
                this.f160510a = (Object[]) objArr.clone();
                this.f160512c = false;
            }
            Object[] objArr2 = this.f160510a;
            int i5 = this.f160511b;
            this.f160511b = i5 + 1;
            objArr2[i5] = obj;
        }

        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: b */
        public void m142412b(Object obj) {
            m142411a(obj);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wf0$b */
    @DoNotMock
    public static abstract class AbstractC22690b<E> {
        AbstractC22690b() {
        }
    }

    wf0() {
    }

    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    int mo133994a(int i3, Object[] objArr) {
        z02<E> it = iterator();
        while (it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean add(E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public yf0<E> mo133948b() {
        if (isEmpty()) {
            int i3 = yf0.f161414d;
            return (yf0<E>) ai1.f149962g;
        }
        Object[] array = toArray(f160509b);
        int i4 = yf0.f161414d;
        return yf0.m143221b(array.length, array);
    }

    @CheckForNull
    /* JADX INFO: renamed from: c */
    Object[] mo133995c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@CheckForNull Object obj);

    /* JADX INFO: renamed from: d */
    int mo133996d() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    int mo133997e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: f */
    abstract boolean mo133998f();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract z02<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f160509b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int size = size();
        if (tArr.length < size) {
            Object[] objArrMo133995c = mo133995c();
            if (objArrMo133995c != null) {
                return (T[]) pb1.m139765a(objArrMo133995c, mo133997e(), mo133996d(), tArr);
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo133994a(0, tArr);
        return tArr;
    }

    Object writeReplace() {
        return new yf0.C22833c(toArray(f160509b));
    }
}
