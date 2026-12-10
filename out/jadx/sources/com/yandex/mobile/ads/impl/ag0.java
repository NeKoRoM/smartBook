package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ag0<E> extends wf0<E> implements Set<E> {

    /* JADX INFO: renamed from: c */
    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient yf0<E> f149933c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ag0$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static class C21274a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        final Object[] f149934b;

        C21274a(Object[] objArr) {
            this.f149934b = objArr;
        }

        Object readResolve() {
            return ag0.m133946a(this.f149934b);
        }
    }

    ag0() {
    }

    /* JADX INFO: renamed from: a */
    static int m133942a(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: a */
    public static ag0 m133943a(String str, String str2) {
        return m133947b(2, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static ag0 m133944a(String str, String str2, String str3) {
        return m133947b(3, str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static ag0 m133945a(Set set) {
        if ((set instanceof ag0) && !(set instanceof SortedSet)) {
            ag0 ag0Var = (ag0) set;
            if (!ag0Var.mo133998f()) {
                return ag0Var;
            }
        }
        Object[] array = set.toArray();
        return m133947b(array.length, array);
    }

    /* JADX INFO: renamed from: a */
    public static <E> ag0<E> m133946a(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? m133947b(eArr.length, (Object[]) eArr.clone()) : new ks1(eArr[0]);
        }
        return ci1.f151034j;
    }

    /* JADX INFO: renamed from: b */
    private static <E> ag0<E> m133947b(int i3, Object... objArr) {
        if (i3 == 0) {
            return ci1.f151034j;
        }
        if (i3 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new ks1(obj);
        }
        int iM133942a = m133942a(i3);
        Object[] objArr2 = new Object[iM133942a];
        int i4 = iM133942a - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object obj2 = objArr[i7];
            if (obj2 == null) {
                throw new NullPointerException(C22550uc.m141386a("at index ", i7));
            }
            int iHashCode = obj2.hashCode();
            int iM136632a = gb0.m136632a(iHashCode);
            while (true) {
                int i8 = iM136632a & i4;
                Object obj3 = objArr2[i8];
                if (obj3 == null) {
                    objArr[i6] = obj2;
                    objArr2[i8] = obj2;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM136632a++;
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new ks1(obj4);
        }
        if (m133942a(i6) < iM133942a / 2) {
            return m133947b(i6, objArr);
        }
        int length = objArr.length;
        if (i6 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new ci1(objArr, i5, objArr2, i4, i6);
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    /* JADX INFO: renamed from: b */
    public yf0<E> mo133948b() {
        yf0<E> yf0Var = this.f149933c;
        if (yf0Var != null) {
            return yf0Var;
        }
        yf0<E> yf0VarMo133949g = mo133949g();
        this.f149933c = yf0VarMo133949g;
        return yf0VarMo133949g;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ag0) && (this instanceof ci1)) {
            ag0 ag0Var = (ag0) obj;
            ag0Var.getClass();
            if ((ag0Var instanceof ci1) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return cr1.m135056a(this, obj);
    }

    /* JADX INFO: renamed from: g */
    yf0<E> mo133949g() {
        Object[] array = toArray();
        int i3 = yf0.f161414d;
        return yf0.m143221b(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return cr1.m135052a(this);
    }

    @Override // com.yandex.mobile.ads.impl.wf0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.yandex.mobile.ads.impl.wf0
    Object writeReplace() {
        return new C21274a(toArray());
    }
}
