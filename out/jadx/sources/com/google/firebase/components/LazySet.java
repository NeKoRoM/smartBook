package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
class LazySet<T> implements Provider<Set<T>> {

    /* JADX INFO: renamed from: b */
    private volatile Set f88970b = null;

    /* JADX INFO: renamed from: a */
    private volatile Set f88969a = Collections.newSetFromMap(new ConcurrentHashMap());

    LazySet(Collection collection) {
        this.f88969a.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    static LazySet m82544b(Collection collection) {
        return new LazySet((Set) collection);
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m82545d() {
        try {
            Iterator it = this.f88969a.iterator();
            while (it.hasNext()) {
                this.f88970b.add(((Provider) it.next()).get());
            }
            this.f88969a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    synchronized void m82546a(Provider provider) {
        try {
            if (this.f88970b == null) {
                this.f88969a.add(provider);
            } else {
                this.f88970b.add(provider.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.firebase.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f88970b == null) {
            synchronized (this) {
                try {
                    if (this.f88970b == null) {
                        this.f88970b = Collections.newSetFromMap(new ConcurrentHashMap());
                        m82545d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f88970b);
    }
}
