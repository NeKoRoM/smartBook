package com.applovin.impl;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;

/* JADX INFO: renamed from: com.applovin.impl.fb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4357fb implements Map, Serializable {

    /* JADX INFO: renamed from: d */
    static final Map.Entry[] f54419d = new Map.Entry[0];

    /* JADX INFO: renamed from: a */
    private transient AbstractC4431hb f54420a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC4431hb f54421b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC4208bb f54422c;

    /* JADX INFO: renamed from: com.applovin.impl.fb$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        Comparator f54423a;

        /* JADX INFO: renamed from: b */
        Object[] f54424b;

        /* JADX INFO: renamed from: c */
        int f54425c;

        /* JADX INFO: renamed from: d */
        boolean f54426d;

        public a() {
            this(4);
        }

        a(int i3) {
            this.f54424b = new Object[i3 * 2];
            this.f54425c = 0;
            this.f54426d = false;
        }

        /* JADX INFO: renamed from: a */
        private void m47813a(int i3) {
            int i4 = i3 * 2;
            Object[] objArr = this.f54424b;
            if (i4 > objArr.length) {
                this.f54424b = Arrays.copyOf(objArr, AbstractC4208bb.b.m46532a(objArr.length, i4));
                this.f54426d = false;
            }
        }

        /* JADX INFO: renamed from: a */
        public a m47814a(Iterable iterable) {
            if (iterable instanceof Collection) {
                m47813a(this.f54425c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m47816a((Map.Entry) it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m47815a(Object obj, Object obj2) {
            m47813a(this.f54425c + 1);
            AbstractC4819p3.m50633a(obj, obj2);
            Object[] objArr = this.f54424b;
            int i3 = this.f54425c;
            int i4 = i3 * 2;
            objArr[i4] = obj;
            objArr[i4 + 1] = obj2;
            this.f54425c = i3 + 1;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m47816a(Map.Entry entry) {
            return m47815a(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: a */
        public AbstractC4357fb m47817a() {
            m47818b();
            this.f54426d = true;
            return C4760ni.m50277a(this.f54425c, this.f54424b);
        }

        /* JADX INFO: renamed from: b */
        void m47818b() {
            int i3;
            if (this.f54423a != null) {
                if (this.f54426d) {
                    this.f54424b = Arrays.copyOf(this.f54424b, this.f54425c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f54425c];
                int i4 = 0;
                while (true) {
                    i3 = this.f54425c;
                    if (i4 >= i3) {
                        break;
                    }
                    Object[] objArr = this.f54424b;
                    int i5 = i4 * 2;
                    entryArr[i4] = new AbstractMap.SimpleImmutableEntry(objArr[i5], objArr[i5 + 1]);
                    i4++;
                }
                Arrays.sort(entryArr, 0, i3, AbstractC5205vg.m53167a(this.f54423a).m53169a(AbstractC5164uc.m52917c()));
                for (int i6 = 0; i6 < this.f54425c; i6++) {
                    int i7 = i6 * 2;
                    this.f54424b[i7] = entryArr[i6].getKey();
                    this.f54424b[i7 + 1] = entryArr[i6].getValue();
                }
            }
        }
    }

    AbstractC4357fb() {
    }

    /* JADX INFO: renamed from: a */
    public static a m47802a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4357fb m47803a(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.m47814a(iterable);
        return aVar.m47817a();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4357fb m47804a(Map map) {
        if ((map instanceof AbstractC4357fb) && !(map instanceof SortedMap)) {
            AbstractC4357fb abstractC4357fb = (AbstractC4357fb) map;
            if (!abstractC4357fb.mo47810f()) {
                return abstractC4357fb;
            }
        }
        return m47803a(map.entrySet());
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC4357fb m47805h() {
        return C4760ni.f56942i;
    }

    /* JADX INFO: renamed from: b */
    abstract AbstractC4431hb mo47806b();

    /* JADX INFO: renamed from: c */
    abstract AbstractC4431hb mo47807c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    abstract AbstractC4208bb mo47808d();

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC4431hb entrySet() {
        AbstractC4431hb abstractC4431hb = this.f54420a;
        if (abstractC4431hb != null) {
            return abstractC4431hb;
        }
        AbstractC4431hb abstractC4431hbMo47806b = mo47806b();
        this.f54420a = abstractC4431hbMo47806b;
        return abstractC4431hbMo47806b;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return AbstractC5164uc.m52914a((Map) this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract boolean mo47810f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC4431hb keySet() {
        AbstractC4431hb abstractC4431hb = this.f54421b;
        if (abstractC4431hb != null) {
            return abstractC4431hb;
        }
        AbstractC4431hb abstractC4431hbMo47807c = mo47807c();
        this.f54421b = abstractC4431hbMo47807c;
        return abstractC4431hbMo47807c;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC4915rj.m51277a(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC4208bb values() {
        AbstractC4208bb abstractC4208bb = this.f54422c;
        if (abstractC4208bb != null) {
            return abstractC4208bb;
        }
        AbstractC4208bb abstractC4208bbMo47808d = mo47808d();
        this.f54422c = abstractC4208bbMo47808d;
        return abstractC4208bbMo47808d;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return AbstractC5164uc.m52911a(this);
    }
}
