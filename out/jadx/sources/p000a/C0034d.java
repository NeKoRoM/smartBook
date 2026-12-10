package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.d */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0034d implements Factory<C0125m> {

    /* JADX INFO: renamed from: a */
    public final C0224v8 f255a;

    public C0034d(C0224v8 c0224v8) {
        this.f255a = c0224v8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f255a.getClass();
        return (C0125m) Preconditions.m143820e(new C0125m());
    }
}
