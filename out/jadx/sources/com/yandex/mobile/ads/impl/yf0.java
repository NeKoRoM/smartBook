package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.InlineMe;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class yf0<E> extends wf0<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: c */
    private static final a12<Object> f161413c = new C22832b(0, ai1.f149962g);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f161414d = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22831a<E> extends wf0.AbstractC22689a<E> {
        public C22831a() {
            this(0);
        }

        C22831a(int i3) {
        }

        /* JADX INFO: renamed from: a */
        public final yf0<E> m143227a() {
            this.f160512c = true;
            return yf0.m143221b(this.f160511b, this.f160510a);
        }

        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: b */
        public final C22831a m143228b(List list) {
            m142410a(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf0$b */
    /* JADX INFO: loaded from: classes7.dex */
    static class C22832b<E> extends AbstractC21825j<E> {

        /* JADX INFO: renamed from: d */
        private final yf0<E> f161415d;

        C22832b(int i3, yf0 yf0Var) {
            super(yf0Var.size(), i3);
            this.f161415d = yf0Var;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21825j
        /* JADX INFO: renamed from: a */
        protected final E mo137632a(int i3) {
            return this.f161415d.get(i3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf0$c */
    /* JADX INFO: loaded from: classes12.dex */
    static class C22833c implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        final Object[] f161416b;

        C22833c(Object[] objArr) {
            this.f161416b = objArr;
        }

        Object readResolve() {
            return yf0.m143222b(this.f161416b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf0$d */
    class C22834d extends yf0<E> {

        /* JADX INFO: renamed from: e */
        final transient int f161417e;

        /* JADX INFO: renamed from: f */
        final transient int f161418f;

        C22834d(int i3, int i4) {
            this.f161417e = i3;
            this.f161418f = i4;
        }

        @Override // com.yandex.mobile.ads.impl.yf0, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yf0<E> subList(int i3, int i4) {
            ud1.m141397a(i3, i4, this.f161418f);
            yf0 yf0Var = yf0.this;
            int i5 = this.f161417e;
            return yf0Var.subList(i3 + i5, i4 + i5);
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        @CheckForNull
        /* JADX INFO: renamed from: c */
        final Object[] mo133995c() {
            return yf0.this.mo133995c();
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: d */
        final int mo133996d() {
            return yf0.this.mo133997e() + this.f161417e + this.f161418f;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: e */
        final int mo133997e() {
            return yf0.this.mo133997e() + this.f161417e;
        }

        @Override // com.yandex.mobile.ads.impl.wf0
        /* JADX INFO: renamed from: f */
        final boolean mo133998f() {
            return true;
        }

        @Override // java.util.List
        public final E get(int i3) {
            ud1.m141396a(i3, this.f161418f);
            return yf0.this.get(i3 + this.f161417e);
        }

        @Override // com.yandex.mobile.ads.impl.yf0, com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // com.yandex.mobile.ads.impl.yf0, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.yandex.mobile.ads.impl.yf0, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i3) {
            return listIterator(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f161418f;
        }
    }

    yf0() {
    }

    /* JADX INFO: renamed from: a */
    public static yf0 m143216a(Long l2, Long l3, Long l4, Long l5, Long l6) {
        return m143220a(l2, l3, l4, l5, l6);
    }

    /* JADX INFO: renamed from: a */
    public static <E> yf0<E> m143217a(E e3) {
        return m143220a(e3);
    }

    /* JADX INFO: renamed from: a */
    public static <E> yf0<E> m143218a(E e3, E e4) {
        return m143220a(e3, e4);
    }

    /* JADX INFO: renamed from: a */
    public static <E> yf0<E> m143219a(Collection<? extends E> collection) {
        if (!(collection instanceof wf0)) {
            return m143220a(collection.toArray());
        }
        yf0<E> yf0VarMo133948b = ((wf0) collection).mo133948b();
        if (!yf0VarMo133948b.mo133998f()) {
            return yf0VarMo133948b;
        }
        Object[] array = yf0VarMo133948b.toArray();
        return m143221b(array.length, array);
    }

    /* JADX INFO: renamed from: a */
    private static <E> yf0<E> m143220a(Object... objArr) {
        int length = objArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (objArr[i3] == null) {
                throw new NullPointerException(C22550uc.m141386a("at index ", i3));
            }
        }
        return m143221b(objArr.length, objArr);
    }

    /* JADX INFO: renamed from: b */
    static yf0 m143221b(int i3, Object[] objArr) {
        return i3 == 0 ? ai1.f149962g : new ai1(i3, objArr);
    }

    /* JADX INFO: renamed from: b */
    public static <E> yf0<E> m143222b(E[] eArr) {
        return eArr.length == 0 ? (yf0<E>) ai1.f149962g : m143220a((Object[]) eArr.clone());
    }

    /* JADX INFO: renamed from: g */
    public static <E> C22831a<E> m143223g() {
        return new C22831a<>();
    }

    /* JADX INFO: renamed from: h */
    public static <E> yf0<E> m143224h() {
        return (yf0<E>) ai1.f149962g;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: a */
    int mo133994a(int i3, Object[] objArr) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i3 + i4] = get(i4);
        }
        return i3 + size;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a12<E> listIterator(int i3) {
        ud1.m141399b(i3, size());
        return isEmpty() ? (a12<E>) f161413c : new C22832b(i3, this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: a */
    public yf0<E> subList(int i3, int i4) {
        ud1.m141397a(i3, i4, size());
        int i5 = i4 - i3;
        if (i5 == size()) {
            return this;
        }
        return i5 == 0 ? (yf0<E>) ai1.f149962g : new C22834d(i3, i5);
    }

    @Override // java.util.List
    @DoNotCall
    @Deprecated
    public final void add(int i3, E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(int i3, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    @InlineMe
    @Deprecated
    /* JADX INFO: renamed from: b */
    public final yf0<E> mo133948b() {
        return this;
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i3 = 0; i3 < size; i3++) {
                        if (e81.m135727a(get(i3), list.get(i3))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && e81.m135727a(it.next(), it2.next())) {
                    }
                }
                return true ^ it2.hasNext();
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i3 = 1;
        for (int i4 = 0; i4 < size; i4++) {
            i3 = ~(~(get(i4).hashCode() + (i3 * 31)));
        }
        return i3;
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        if (obj != null) {
            int size = size();
            for (int i3 = 0; i3 < size; i3++) {
                if (obj.equals(get(i3))) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final z02<E> iterator() {
        return listIterator(0);
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        if (obj != null) {
            for (int size = size() - 1; size >= 0; size--) {
                if (obj.equals(get(size))) {
                    return size;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final E remove(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final E set(int i3, E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    Object writeReplace() {
        return new C22833c(toArray());
    }
}
