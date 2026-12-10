package com.applovin.impl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.gb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4394gb extends AbstractC4199b2 implements Serializable {

    /* JADX INFO: renamed from: d */
    final transient AbstractC4357fb f54694d;

    /* JADX INFO: renamed from: f */
    final transient int f54695f;

    /* JADX INFO: renamed from: com.applovin.impl.gb$a */
    class a extends AbstractC4841pp {

        /* JADX INFO: renamed from: a */
        Iterator f54696a;

        /* JADX INFO: renamed from: b */
        Iterator f54697b = AbstractC5237wb.m53436a();

        a() {
            this.f54696a = AbstractC4394gb.this.f54694d.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f54697b.hasNext() || this.f54696a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f54697b.hasNext()) {
                this.f54697b = ((AbstractC4208bb) this.f54696a.next()).iterator();
            }
            return this.f54697b.next();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.gb$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        Map f54699a = AbstractC4722mh.m50137a();

        /* JADX INFO: renamed from: b */
        Comparator f54700b;

        /* JADX INFO: renamed from: c */
        Comparator f54701c;

        /* JADX INFO: renamed from: a */
        public b mo47580a(Object obj, Iterable iterable) {
            if (obj == null) {
                throw new NullPointerException("null key in entry: null=" + AbstractC5200vb.m53148d(iterable));
            }
            Collection collection = (Collection) this.f54699a.get(obj);
            if (collection != null) {
                for (Object obj2 : iterable) {
                    AbstractC4819p3.m50633a(obj, obj2);
                    collection.add(obj2);
                }
                return this;
            }
            Iterator it = iterable.iterator();
            if (!it.hasNext()) {
                return this;
            }
            Collection collectionM48245b = m48245b();
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC4819p3.m50633a(obj, next);
                collectionM48245b.add(next);
            }
            this.f54699a.put(obj, collectionM48245b);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m48243a(Object obj, Object... objArr) {
            return mo47580a(obj, Arrays.asList(objArr));
        }

        /* JADX INFO: renamed from: a */
        public AbstractC4394gb m48244a() {
            Collection collectionEntrySet = this.f54699a.entrySet();
            Comparator comparator = this.f54700b;
            if (comparator != null) {
                collectionEntrySet = AbstractC5205vg.m53167a(comparator).m53170b().m53168a(collectionEntrySet);
            }
            return C4320eb.m47576a(collectionEntrySet, this.f54701c);
        }

        /* JADX INFO: renamed from: b */
        Collection m48245b() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.gb$c */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class c extends AbstractC4208bb {

        /* JADX INFO: renamed from: b */
        private final transient AbstractC4394gb f54702b;

        c(AbstractC4394gb abstractC4394gb) {
            this.f54702b = abstractC4394gb;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: a */
        int mo46524a(Object[] objArr, int i3) {
            AbstractC4841pp it = this.f54702b.f54694d.values().iterator();
            while (it.hasNext()) {
                i3 = ((AbstractC4208bb) it.next()).mo46524a(objArr, i3);
            }
            return i3;
        }

        @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f54702b.mo48236a(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public AbstractC4841pp iterator() {
            return this.f54702b.mo47722f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f54702b.size();
        }
    }

    AbstractC4394gb(AbstractC4357fb abstractC4357fb, int i3) {
        this.f54694d = abstractC4357fb;
        this.f54695f = i3;
    }

    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: a */
    public boolean mo48236a(Object obj) {
        return obj != null && super.mo48236a(obj);
    }

    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: b */
    Map mo48237b() {
        throw new AssertionError("should never be called");
    }

    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: c */
    Set mo48238c() {
        throw new AssertionError("unreachable");
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.AbstractC4419h
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.applovin.impl.AbstractC4419h, com.applovin.impl.InterfaceC5130tf
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC4357fb mo47403a() {
        return this.f54694d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC4208bb mo47721d() {
        return new c(this);
    }

    @Override // com.applovin.impl.AbstractC4419h
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.impl.AbstractC4419h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC4841pp mo47722f() {
        return new a();
    }

    @Override // com.applovin.impl.AbstractC4419h, com.applovin.impl.InterfaceC5130tf
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC4208bb values() {
        return (AbstractC4208bb) super.values();
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public int size() {
        return this.f54695f;
    }

    @Override // com.applovin.impl.AbstractC4419h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
