package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {

    /* JADX INFO: renamed from: c */
    private static final Object f73081c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Provider f73082a;

    /* JADX INFO: renamed from: b */
    private volatile Object f73083b = f73081c;

    private DoubleCheck(Provider provider) {
        this.f73082a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static Provider m66855a(Provider provider) {
        Preconditions.m66859b(provider);
        return provider instanceof DoubleCheck ? provider : new DoubleCheck(provider);
    }

    /* JADX INFO: renamed from: b */
    private static Object m66856b(Object obj, Object obj2) {
        if (obj == f73081c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.f73083b;
        Object obj2 = f73081c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f73083b;
                    if (obj == obj2) {
                        obj = this.f73082a.get();
                        this.f73083b = m66856b(this.f73083b, obj);
                        this.f73082a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
