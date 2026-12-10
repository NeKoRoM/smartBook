package dagger.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class Providers {
    /* JADX INFO: renamed from: a */
    public static Provider m143822a(final javax.inject.Provider provider) {
        Preconditions.m143817b(provider);
        return new Provider<Object>() { // from class: dagger.internal.Providers.1
            @Override // javax.inject.Provider
            public Object get() {
                return provider.get();
            }
        };
    }
}
