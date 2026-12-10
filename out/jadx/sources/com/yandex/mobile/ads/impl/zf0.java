package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.json.C13832nb;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
@DoNotMock
public abstract class zf0<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: b */
    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ag0<Map.Entry<K, V>> f161879b;

    /* JADX INFO: renamed from: c */
    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ag0<K> f161880c;

    /* JADX INFO: renamed from: d */
    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient wf0<V> f161881d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf0$a */
    /* JADX INFO: loaded from: classes.dex */
    @DoNotMock
    public static class C22888a<K, V> {

        /* JADX INFO: renamed from: a */
        Object[] f161882a;

        /* JADX INFO: renamed from: b */
        int f161883b;

        public C22888a() {
            this(4);
        }

        C22888a(int i3) {
            this.f161882a = new Object[i3 * 2];
            this.f161883b = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m143548a(int i3) {
            int i4 = i3 * 2;
            Object[] objArr = this.f161882a;
            if (i4 > objArr.length) {
                int length = objArr.length;
                if (i4 < 0) {
                    throw new AssertionError("cannot store more than MAX_VALUE elements");
                }
                int iHighestOneBit = length + (length >> 1) + 1;
                if (iHighestOneBit < i4) {
                    iHighestOneBit = Integer.highestOneBit(i4 - 1) << 1;
                }
                if (iHighestOneBit < 0) {
                    iHighestOneBit = Integer.MAX_VALUE;
                }
                this.f161882a = Arrays.copyOf(objArr, iHighestOneBit);
            }
        }

        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: a */
        public final C22888a<K, V> m143550a(K k3, V v2) {
            m143548a(this.f161883b + 1);
            if (k3 == null) {
                throw new NullPointerException("null key in entry: null=" + v2);
            }
            if (v2 == null) {
                throw new NullPointerException("null value in entry: " + k3 + "=null");
            }
            Object[] objArr = this.f161882a;
            int i3 = this.f161883b;
            int i4 = i3 * 2;
            objArr[i4] = k3;
            objArr[i4 + 1] = v2;
            this.f161883b = i3 + 1;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final zf0<K, V> m143551a() {
            return bi1.m134488a(this.f161883b, this.f161882a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf0$b */
    /* JADX INFO: loaded from: classes4.dex */
    static class C22889b<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        private final Object[] f161884b;

        /* JADX INFO: renamed from: c */
        private final Object[] f161885c;

        C22889b(zf0<K, V> zf0Var) {
            Object[] objArr = new Object[zf0Var.size()];
            Object[] objArr2 = new Object[zf0Var.size()];
            z02<Map.Entry<K, V>> it = zf0Var.entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i3] = next.getKey();
                objArr2[i3] = next.getValue();
                i3++;
            }
            this.f161884b = objArr;
            this.f161885c = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final Object readResolve() {
            Object[] objArr = this.f161884b;
            if (!(objArr instanceof ag0)) {
                Object[] objArr2 = this.f161885c;
                C22888a c22888a = new C22888a(objArr.length);
                for (int i3 = 0; i3 < objArr.length; i3++) {
                    c22888a.m143550a(objArr[i3], objArr2[i3]);
                }
                return bi1.m134488a(c22888a.f161883b, c22888a.f161882a);
            }
            ag0 ag0Var = (ag0) objArr;
            wf0 wf0Var = (wf0) this.f161885c;
            C22888a c22888a2 = new C22888a(ag0Var.size());
            Iterator it = ag0Var.iterator();
            z02 it2 = wf0Var.iterator();
            while (it.hasNext()) {
                c22888a2.m143550a(it.next(), it2.next());
            }
            return bi1.m134488a(c22888a2.f161883b, c22888a2.f161882a);
        }
    }

    zf0() {
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> C22888a<K, V> m143542a() {
        return new C22888a<>(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static zf0 m143543a(HashMap map) {
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        boolean z2 = setEntrySet instanceof Collection;
        C22888a c22888a = new C22888a(z2 ? setEntrySet.size() : 4);
        if (z2) {
            c22888a.m143548a(setEntrySet.size());
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c22888a.m143550a(entry.getKey(), entry.getValue());
        }
        return bi1.m134488a(c22888a.f161883b, c22888a.f161882a);
    }

    /* JADX INFO: renamed from: g */
    public static <K, V> zf0<K, V> m143544g() {
        return (zf0<K, V>) bi1.f150426h;
    }

    /* JADX INFO: renamed from: b */
    abstract ag0<Map.Entry<K, V>> mo134490b();

    /* JADX INFO: renamed from: c */
    abstract ag0<K> mo134491c();

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    abstract wf0<V> mo134492d();

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ag0<Map.Entry<K, V>> entrySet() {
        ag0<Map.Entry<K, V>> ag0Var = this.f161879b;
        if (ag0Var != null) {
            return ag0Var;
        }
        ag0<Map.Entry<K, V>> ag0VarMo134490b = mo134490b();
        this.f161879b = ag0VarMo134490b;
        return ag0VarMo134490b;
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((ag0) entrySet()).equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ag0<K> keySet() {
        ag0<K> ag0Var = this.f161880c;
        if (ag0Var != null) {
            return ag0Var;
        }
        ag0<K> ag0VarMo134491c = mo134491c();
        this.f161880c = ag0VarMo134491c;
        return ag0VarMo134491c;
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract V get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final V getOrDefault(@CheckForNull Object obj, @CheckForNull V v2) {
        V v3 = get(obj);
        return v3 != null ? v3 : v2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final wf0<V> values() {
        wf0<V> wf0Var = this.f161881d;
        if (wf0Var != null) {
            return wf0Var;
        }
        wf0<V> wf0VarMo134492d = mo134492d();
        this.f161881d = wf0VarMo134492d;
        return wf0VarMo134492d;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return cr1.m135052a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V put(K k3, V v2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @DoNotCall
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    @Deprecated
    public final V remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        C21621fo.m136251a(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z2 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append(C13832nb.f102278T);
            sb.append(entry.getValue());
            z2 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    Object writeReplace() {
        return new C22889b(this);
    }
}
