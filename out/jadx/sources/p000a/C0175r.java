package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.r */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0175r implements Factory<C0075h> {

    /* JADX INFO: renamed from: a */
    public final C0034d f961a;

    /* JADX INFO: renamed from: b */
    public final Provider f962b;

    public C0175r(C0034d c0034d, Provider provider) {
        this.f961a = c0034d;
        this.f962b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0075h((C0125m) this.f961a.get(), (InterfaceC0087i1) this.f962b.get());
    }
}
