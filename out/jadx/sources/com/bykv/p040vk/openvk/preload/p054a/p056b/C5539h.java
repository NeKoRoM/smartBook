package com.bykv.p040vk.openvk.preload.p054a.p056b;

import com.json.C14170v8;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5539h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ boolean f62512f = true;

    /* JADX INFO: renamed from: g */
    private static final Comparator<Comparable> f62513g = new Comparator<Comparable>() { // from class: com.bykv.vk.openvk.preload.a.b.h.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: a */
    Comparator<? super K> f62514a;

    /* JADX INFO: renamed from: b */
    d<K, V> f62515b;

    /* JADX INFO: renamed from: c */
    int f62516c;

    /* JADX INFO: renamed from: d */
    int f62517d;

    /* JADX INFO: renamed from: e */
    final d<K, V> f62518e;

    /* JADX INFO: renamed from: h */
    private C5539h<K, V>.a f62519h;

    /* JADX INFO: renamed from: i */
    private C5539h<K, V>.b f62520i;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.h$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C5539h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C5539h.this.m55896a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new C5539h<K, V>.c<Map.Entry<K, V>>() { // from class: com.bykv.vk.openvk.preload.a.b.h.a.1
                {
                    C5539h c5539h = C5539h.this;
                }

                @Override // java.util.Iterator
                public final /* synthetic */ Object next() {
                    return m55898a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            d<K, V> dVarM55896a;
            if (!(obj instanceof Map.Entry) || (dVarM55896a = C5539h.this.m55896a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            C5539h.this.m55897a((d) dVarM55896a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C5539h.this.f62516c;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.h$b */
    /* JADX INFO: loaded from: classes4.dex */
    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            C5539h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return C5539h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new C5539h<K, V>.c<K>() { // from class: com.bykv.vk.openvk.preload.a.b.h.b.1
                {
                    C5539h c5539h = C5539h.this;
                }

                @Override // java.util.Iterator
                public final K next() {
                    return m55898a().f62534f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return C5539h.this.m55895a(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return C5539h.this.f62516c;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.h$c */
    /* JADX INFO: loaded from: classes3.dex */
    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        d<K, V> f62525b;

        /* JADX INFO: renamed from: c */
        d<K, V> f62526c = null;

        /* JADX INFO: renamed from: d */
        int f62527d;

        c() {
            this.f62525b = C5539h.this.f62518e.f62532d;
            this.f62527d = C5539h.this.f62517d;
        }

        /* JADX INFO: renamed from: a */
        final d<K, V> m55898a() {
            d<K, V> dVar = this.f62525b;
            C5539h c5539h = C5539h.this;
            if (dVar == c5539h.f62518e) {
                throw new NoSuchElementException();
            }
            if (c5539h.f62517d != this.f62527d) {
                throw new ConcurrentModificationException();
            }
            this.f62525b = dVar.f62532d;
            this.f62526c = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f62525b != C5539h.this.f62518e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f62526c;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            C5539h.this.m55897a((d) dVar, true);
            this.f62526c = null;
            this.f62527d = C5539h.this.f62517d;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.h$d */
    /* JADX INFO: loaded from: classes6.dex */
    static final class d<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        d<K, V> f62529a;

        /* JADX INFO: renamed from: b */
        d<K, V> f62530b;

        /* JADX INFO: renamed from: c */
        d<K, V> f62531c;

        /* JADX INFO: renamed from: d */
        d<K, V> f62532d;

        /* JADX INFO: renamed from: e */
        d<K, V> f62533e;

        /* JADX INFO: renamed from: f */
        final K f62534f;

        /* JADX INFO: renamed from: g */
        V f62535g;

        /* JADX INFO: renamed from: h */
        int f62536h;

        d() {
            this.f62534f = null;
            this.f62533e = this;
            this.f62532d = this;
        }

        d(d<K, V> dVar, K k3, d<K, V> dVar2, d<K, V> dVar3) {
            this.f62529a = dVar;
            this.f62534f = k3;
            this.f62536h = 1;
            this.f62532d = dVar2;
            this.f62533e = dVar3;
            dVar3.f62532d = this;
            dVar2.f62533e = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k3 = this.f62534f;
                if (k3 != null ? k3.equals(entry.getKey()) : entry.getKey() == null) {
                    V v2 = this.f62535g;
                    if (v2 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v2.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f62534f;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f62535g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k3 = this.f62534f;
            int iHashCode = k3 == null ? 0 : k3.hashCode();
            V v2 = this.f62535g;
            return iHashCode ^ (v2 != null ? v2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            V v3 = this.f62535g;
            this.f62535g = v2;
            return v3;
        }

        public final String toString() {
            return this.f62534f + C14170v8.i.f104242b + this.f62535g;
        }
    }

    public C5539h() {
        this(f62513g);
    }

    private C5539h(Comparator<? super K> comparator) {
        this.f62516c = 0;
        this.f62517d = 0;
        this.f62518e = new d<>();
        this.f62514a = comparator == null ? f62513g : comparator;
    }

    /* JADX INFO: renamed from: a */
    private d<K, V> m55889a(K k3, boolean z2) {
        int iCompareTo;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f62514a;
        d<K, V> dVar2 = this.f62515b;
        if (dVar2 != null) {
            Comparable comparable = comparator == f62513g ? (Comparable) k3 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(dVar2.f62534f) : comparator.compare(k3, dVar2.f62534f);
                if (iCompareTo != 0) {
                    d<K, V> dVar3 = iCompareTo < 0 ? dVar2.f62530b : dVar2.f62531c;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar2 = dVar3;
                } else {
                    return dVar2;
                }
            }
        } else {
            iCompareTo = 0;
        }
        if (!z2) {
            return null;
        }
        d<K, V> dVar4 = this.f62518e;
        if (dVar2 != null) {
            dVar = new d<>(dVar2, k3, dVar4, dVar4.f62533e);
            if (iCompareTo < 0) {
                dVar2.f62530b = dVar;
            } else {
                dVar2.f62531c = dVar;
            }
            m55894b(dVar2, true);
        } else {
            if (comparator == f62513g && !(k3 instanceof Comparable)) {
                throw new ClassCastException(k3.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k3, dVar4, dVar4.f62533e);
            this.f62515b = dVar;
        }
        this.f62516c++;
        this.f62517d++;
        return dVar;
    }

    /* JADX INFO: renamed from: a */
    private void m55890a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f62530b;
        d<K, V> dVar3 = dVar.f62531c;
        d<K, V> dVar4 = dVar3.f62530b;
        d<K, V> dVar5 = dVar3.f62531c;
        dVar.f62531c = dVar4;
        if (dVar4 != null) {
            dVar4.f62529a = dVar;
        }
        m55891a(dVar, dVar3);
        dVar3.f62530b = dVar;
        dVar.f62529a = dVar3;
        int iMax = Math.max(dVar2 != null ? dVar2.f62536h : 0, dVar4 != null ? dVar4.f62536h : 0) + 1;
        dVar.f62536h = iMax;
        dVar3.f62536h = Math.max(iMax, dVar5 != null ? dVar5.f62536h : 0) + 1;
    }

    /* JADX INFO: renamed from: a */
    private void m55891a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f62529a;
        dVar.f62529a = null;
        if (dVar2 != null) {
            dVar2.f62529a = dVar3;
        }
        if (dVar3 == null) {
            this.f62515b = dVar2;
            return;
        }
        if (dVar3.f62530b == dVar) {
            dVar3.f62530b = dVar2;
        } else {
            if (!f62512f && dVar3.f62531c != dVar) {
                throw new AssertionError();
            }
            dVar3.f62531c = dVar2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private d<K, V> m55892b(Object obj) {
        if (obj != 0) {
            try {
                return m55889a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m55893b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f62530b;
        d<K, V> dVar3 = dVar.f62531c;
        d<K, V> dVar4 = dVar2.f62530b;
        d<K, V> dVar5 = dVar2.f62531c;
        dVar.f62530b = dVar5;
        if (dVar5 != null) {
            dVar5.f62529a = dVar;
        }
        m55891a(dVar, dVar2);
        dVar2.f62531c = dVar;
        dVar.f62529a = dVar2;
        int iMax = Math.max(dVar3 != null ? dVar3.f62536h : 0, dVar5 != null ? dVar5.f62536h : 0) + 1;
        dVar.f62536h = iMax;
        dVar2.f62536h = Math.max(iMax, dVar4 != null ? dVar4.f62536h : 0) + 1;
    }

    /* JADX INFO: renamed from: b */
    private void m55894b(d<K, V> dVar, boolean z2) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f62530b;
            d<K, V> dVar3 = dVar.f62531c;
            int i3 = dVar2 != null ? dVar2.f62536h : 0;
            int i4 = dVar3 != null ? dVar3.f62536h : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                d<K, V> dVar4 = dVar3.f62530b;
                d<K, V> dVar5 = dVar3.f62531c;
                int i6 = (dVar4 != null ? dVar4.f62536h : 0) - (dVar5 != null ? dVar5.f62536h : 0);
                if (i6 == -1 || (i6 == 0 && !z2)) {
                    m55890a((d) dVar);
                } else {
                    if (!f62512f && i6 != 1) {
                        throw new AssertionError();
                    }
                    m55893b((d) dVar3);
                    m55890a((d) dVar);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 2) {
                d<K, V> dVar6 = dVar2.f62530b;
                d<K, V> dVar7 = dVar2.f62531c;
                int i7 = (dVar6 != null ? dVar6.f62536h : 0) - (dVar7 != null ? dVar7.f62536h : 0);
                if (i7 == 1 || (i7 == 0 && !z2)) {
                    m55893b((d) dVar);
                } else {
                    if (!f62512f && i7 != -1) {
                        throw new AssertionError();
                    }
                    m55890a((d) dVar2);
                    m55893b((d) dVar);
                }
                if (z2) {
                    return;
                }
            } else if (i5 == 0) {
                dVar.f62536h = i3 + 1;
                if (z2) {
                    return;
                }
            } else {
                if (!f62512f && i5 != -1 && i5 != 1) {
                    throw new AssertionError();
                }
                dVar.f62536h = Math.max(i3, i4) + 1;
                if (!z2) {
                    return;
                }
            }
            dVar = dVar.f62529a;
        }
    }

    /* JADX INFO: renamed from: a */
    final d<K, V> m55895a(Object obj) {
        d<K, V> dVarM55892b = m55892b(obj);
        if (dVarM55892b != null) {
            m55897a((d) dVarM55892b, true);
        }
        return dVarM55892b;
    }

    /* JADX INFO: renamed from: a */
    final d<K, V> m55896a(Map.Entry<?, ?> entry) {
        d<K, V> dVarM55892b = m55892b(entry.getKey());
        if (dVarM55892b == null) {
            return null;
        }
        V v2 = dVarM55892b.f62535g;
        Object value = entry.getValue();
        if (v2 == value || (v2 != null && v2.equals(value))) {
            return dVarM55892b;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    final void m55897a(d<K, V> dVar, boolean z2) {
        int i3;
        if (z2) {
            d<K, V> dVar2 = dVar.f62533e;
            dVar2.f62532d = dVar.f62532d;
            dVar.f62532d.f62533e = dVar2;
        }
        d<K, V> dVar3 = dVar.f62530b;
        d<K, V> dVar4 = dVar.f62531c;
        d<K, V> dVar5 = dVar.f62529a;
        int i4 = 0;
        if (dVar3 == null || dVar4 == null) {
            if (dVar3 != null) {
                m55891a(dVar, dVar3);
                dVar.f62530b = null;
            } else if (dVar4 != null) {
                m55891a(dVar, dVar4);
                dVar.f62531c = null;
            } else {
                m55891a(dVar, (d) null);
            }
            m55894b(dVar5, false);
            this.f62516c--;
            this.f62517d++;
            return;
        }
        if (dVar3.f62536h > dVar4.f62536h) {
            d<K, V> dVar6 = dVar3.f62531c;
            while (true) {
                d<K, V> dVar7 = dVar6;
                dVar4 = dVar3;
                dVar3 = dVar7;
                if (dVar3 == null) {
                    break;
                } else {
                    dVar6 = dVar3.f62531c;
                }
            }
        } else {
            while (true) {
                d<K, V> dVar8 = dVar4.f62530b;
                if (dVar8 == null) {
                    break;
                } else {
                    dVar4 = dVar8;
                }
            }
        }
        m55897a((d) dVar4, false);
        d<K, V> dVar9 = dVar.f62530b;
        if (dVar9 != null) {
            i3 = dVar9.f62536h;
            dVar4.f62530b = dVar9;
            dVar9.f62529a = dVar4;
            dVar.f62530b = null;
        } else {
            i3 = 0;
        }
        d<K, V> dVar10 = dVar.f62531c;
        if (dVar10 != null) {
            i4 = dVar10.f62536h;
            dVar4.f62531c = dVar10;
            dVar10.f62529a = dVar4;
            dVar.f62531c = null;
        }
        dVar4.f62536h = Math.max(i3, i4) + 1;
        m55891a(dVar, dVar4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f62515b = null;
        this.f62516c = 0;
        this.f62517d++;
        d<K, V> dVar = this.f62518e;
        dVar.f62533e = dVar;
        dVar.f62532d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return m55892b(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        C5539h<K, V>.a aVar = this.f62519h;
        if (aVar != null) {
            return aVar;
        }
        C5539h<K, V>.a aVar2 = new a();
        this.f62519h = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        d<K, V> dVarM55892b = m55892b(obj);
        if (dVarM55892b != null) {
            return dVarM55892b.f62535g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        C5539h<K, V>.b bVar = this.f62520i;
        if (bVar != null) {
            return bVar;
        }
        C5539h<K, V>.b bVar2 = new b();
        this.f62520i = bVar2;
        return bVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k3, V v2) {
        if (k3 == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> dVarM55889a = m55889a((Object) k3, true);
        V v3 = dVarM55889a.f62535g;
        dVarM55889a.f62535g = v2;
        return v3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        d<K, V> dVarM55895a = m55895a(obj);
        if (dVarM55895a != null) {
            return dVarM55895a.f62535g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f62516c;
    }
}
