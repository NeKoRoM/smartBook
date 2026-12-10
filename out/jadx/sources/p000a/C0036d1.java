package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.d1 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0036d1 implements Factory<C0096j0> {

    /* JADX INFO: renamed from: a */
    public final C0216v0 f256a;

    public C0036d1(C0216v0 c0216v0) {
        this.f256a = c0216v0;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f256a.getClass();
        return (C0096j0) Preconditions.m143820e(new C0096j0());
    }
}
