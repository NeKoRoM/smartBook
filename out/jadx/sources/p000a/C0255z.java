package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: a.z */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0255z implements Factory<InterfaceC0087i1> {

    /* JADX INFO: renamed from: a */
    public final C0115l f1324a;

    public C0255z(C0115l c0115l) {
        this.f1324a = c0115l;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f1324a.getClass();
        return (InterfaceC0087i1) Preconditions.m143820e(new C0187s1());
    }
}
