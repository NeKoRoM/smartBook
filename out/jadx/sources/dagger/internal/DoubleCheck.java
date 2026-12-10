package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes12.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {

    /* JADX INFO: renamed from: c */
    private static final Object f162385c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Provider f162386a;

    /* JADX INFO: renamed from: b */
    private volatile Object f162387b = f162385c;

    private DoubleCheck(Provider provider) {
        this.f162386a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static Lazy m143795a(Provider provider) {
        return provider instanceof Lazy ? (Lazy) provider : new DoubleCheck((Provider) Preconditions.m143817b(provider));
    }

    /* JADX INFO: renamed from: b */
    public static Lazy m143796b(javax.inject.Provider provider) {
        return m143795a(Providers.m143822a(provider));
    }

    /* JADX INFO: renamed from: c */
    public static Provider m143797c(Provider provider) {
        Preconditions.m143817b(provider);
        return provider instanceof DoubleCheck ? provider : new DoubleCheck(provider);
    }

    /* JADX INFO: renamed from: d */
    public static javax.inject.Provider m143798d(javax.inject.Provider provider) {
        return m143797c(Providers.m143822a(provider));
    }

    /* JADX INFO: renamed from: e */
    private static Object m143799e(Object obj, Object obj2) {
        if (obj == f162385c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.f162387b;
        Object obj2 = f162385c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f162387b;
                    if (obj == obj2) {
                        obj = this.f162386a.get();
                        this.f162387b = m143799e(this.f162387b, obj);
                        this.f162386a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
