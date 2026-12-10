package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.h7 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0083h7 implements Factory<InterfaceC0029c5> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f472a;

    public C0083h7(C0078h2 c0078h2) {
        this.f472a = c0078h2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f472a.getClass();
        return (InterfaceC0029c5) Preconditions.m143820e(new C0131m5());
    }
}
