package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.a9 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0011a9 implements Factory<C0174q8> {

    /* JADX INFO: renamed from: a */
    public final Provider f67a;

    public C0011a9(Provider provider) {
        this.f67a = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0174q8((InterfaceC0087i1) this.f67a.get());
    }
}
