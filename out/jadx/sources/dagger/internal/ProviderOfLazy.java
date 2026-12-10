package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes3.dex */
public final class ProviderOfLazy<T> implements Provider<Lazy<T>> {

    /* JADX INFO: renamed from: a */
    private final Provider f162397a;

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Lazy get() {
        return DoubleCheck.m143795a(this.f162397a);
    }
}
