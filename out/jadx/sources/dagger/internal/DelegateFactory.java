package dagger.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class DelegateFactory<T> implements Factory<T> {

    /* JADX INFO: renamed from: a */
    private Provider f162384a;

    @Override // javax.inject.Provider
    public Object get() {
        Provider provider = this.f162384a;
        if (provider != null) {
            return provider.get();
        }
        throw new IllegalStateException();
    }
}
