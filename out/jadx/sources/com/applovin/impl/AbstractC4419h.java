package com.applovin.impl;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.h */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4419h implements InterfaceC5130tf {

    /* JADX INFO: renamed from: a */
    private transient Set f54809a;

    /* JADX INFO: renamed from: b */
    private transient Collection f54810b;

    /* JADX INFO: renamed from: c */
    private transient Map f54811c;

    /* JADX INFO: renamed from: com.applovin.impl.h$a */
    class a extends AbstractCollection {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC4419h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC4419h.this.mo48236a(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC4419h.this.mo47722f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC4419h.this.size();
        }
    }

    AbstractC4419h() {
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    /* JADX INFO: renamed from: a */
    public Map mo47403a() {
        Map map = this.f54811c;
        if (map != null) {
            return map;
        }
        Map mapMo48237b = mo48237b();
        this.f54811c = mapMo48237b;
        return mapMo48237b;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo48236a(Object obj) {
        Iterator it = mo47403a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    abstract Map mo48237b();

    /* JADX INFO: renamed from: c */
    abstract Set mo48238c();

    /* JADX INFO: renamed from: d */
    abstract Collection mo47721d();

    /* JADX INFO: renamed from: e */
    public Set m48362e() {
        Set set = this.f54809a;
        if (set != null) {
            return set;
        }
        Set setMo48238c = mo48238c();
        this.f54809a = setMo48238c;
        return setMo48238c;
    }

    public boolean equals(Object obj) {
        return AbstractC5241wf.m53494a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract Iterator mo47722f();

    public int hashCode() {
        return mo47403a().hashCode();
    }

    public String toString() {
        return mo47403a().toString();
    }

    @Override // com.applovin.impl.InterfaceC5130tf
    public Collection values() {
        Collection collection = this.f54810b;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo47721d = mo47721d();
        this.f54810b = collectionMo47721d;
        return collectionMo47721d;
    }
}
