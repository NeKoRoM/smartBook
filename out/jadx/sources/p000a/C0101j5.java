package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.Interceptor;

/* JADX INFO: renamed from: a.j5 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0101j5 implements Factory<Interceptor> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f566a;

    /* JADX INFO: renamed from: b */
    public final C0147o1 f567b;

    public C0101j5(C0260z4 c0260z4, C0147o1 c0147o1) {
        this.f566a = c0260z4;
        this.f567b = c0147o1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return (Interceptor) Preconditions.m143820e(this.f566a.m164a((C0055f) this.f567b.get()));
    }
}
