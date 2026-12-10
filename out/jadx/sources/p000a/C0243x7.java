package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.x7 */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0243x7 implements Factory<C0127m1> {

    /* JADX INFO: renamed from: a */
    public final C0143n7 f1286a;

    public C0243x7(C0143n7 c0143n7) {
        this.f1286a = c0143n7;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f1286a.getClass();
        return (C0127m1) Preconditions.m143820e(new C0127m1());
    }
}
