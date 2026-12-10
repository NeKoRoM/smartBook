package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC22282q<K, V> implements sy0<K, V> {

    /* JADX INFO: renamed from: b */
    @CheckForNull
    @LazyInit
    private transient Set<K> f157029b;

    /* JADX INFO: renamed from: c */
    @CheckForNull
    @LazyInit
    private transient Collection<V> f157030c;

    /* JADX INFO: renamed from: d */
    @CheckForNull
    @LazyInit
    private transient Map<K, Collection<V>> f157031d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q$a */
    class a extends AbstractCollection<V> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC22282q f157032b;

        a(AbstractC22155o abstractC22155o) {
            this.f157032b = abstractC22155o;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            ((AbstractC22155o) this.f157032b).m139305d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(@CheckForNull Object obj) {
            Iterator<V> it = ((rp0) this.f157032b.mo138685a()).values().iterator();
            while (it.hasNext()) {
                if (((Collection) it.next()).contains(obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            AbstractC22155o abstractC22155o = (AbstractC22155o) this.f157032b;
            abstractC22155o.getClass();
            return new C22101n(abstractC22155o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return ((AbstractC22155o) this.f157032b).m139308g();
        }
    }

    AbstractC22282q() {
    }

    @Override // com.yandex.mobile.ads.impl.sy0
    /* JADX INFO: renamed from: a */
    public Map<K, Collection<V>> mo138685a() {
        Map<K, Collection<V>> map = this.f157031d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapM139306e = ((wy0) this).m139306e();
        this.f157031d = mapM139306e;
        return mapM139306e;
    }

    /* JADX INFO: renamed from: b */
    public final Set<K> m139932b() {
        Set<K> set = this.f157029b;
        if (set != null) {
            return set;
        }
        Set<K> setM139307f = ((wy0) this).m139307f();
        this.f157029b = setM139307f;
        return setM139307f;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sy0)) {
            return false;
        }
        return ((AbstractC22155o.a) ((AbstractC22031m) this).mo138685a()).equals(((sy0) obj).mo138685a());
    }

    public final int hashCode() {
        return ((AbstractC22155o.a) mo138685a()).f156068d.hashCode();
    }

    public final String toString() {
        return ((AbstractC22155o.a) mo138685a()).f156068d.toString();
    }

    @Override // com.yandex.mobile.ads.impl.sy0
    public Collection<V> values() {
        Collection<V> collection = this.f157030c;
        if (collection != null) {
            return collection;
        }
        a aVar = new a((AbstractC22155o) this);
        this.f157030c = aVar;
        return aVar;
    }
}
