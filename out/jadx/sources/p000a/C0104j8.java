package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.j8 */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0104j8 implements Factory<C0094i8> {

    /* JADX INFO: renamed from: a */
    public final C0063f7 f571a;

    public C0104j8(C0063f7 c0063f7) {
        this.f571a = c0063f7;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f571a.getClass();
        return (C0094i8) Preconditions.m143820e(new C0094i8());
    }
}
