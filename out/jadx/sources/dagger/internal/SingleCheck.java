package dagger.internal;

/* JADX INFO: loaded from: classes14.dex */
public final class SingleCheck<T> implements Provider<T> {

    /* JADX INFO: renamed from: c */
    private static final Object f162402c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Provider f162403a;

    /* JADX INFO: renamed from: b */
    private volatile Object f162404b = f162402c;

    private SingleCheck(Provider provider) {
        this.f162403a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static Provider m143824a(Provider provider) {
        return ((provider instanceof SingleCheck) || (provider instanceof DoubleCheck)) ? provider : new SingleCheck((Provider) Preconditions.m143817b(provider));
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj = this.f162404b;
        if (obj != f162402c) {
            return obj;
        }
        Provider provider = this.f162403a;
        if (provider == null) {
            return this.f162404b;
        }
        Object obj2 = provider.get();
        this.f162404b = obj2;
        this.f162403a = null;
        return obj2;
    }
}
