package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: renamed from: a.t5 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0201t5 implements Factory<HttpLoggingInterceptor> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f1061a;

    public C0201t5(C0260z4 c0260z4) {
        this.f1061a = c0260z4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        this.f1061a.getClass();
        return (HttpLoggingInterceptor) Preconditions.m143820e(new HttpLoggingInterceptor(new C0194s8()).setLevel(HttpLoggingInterceptor.Level.BODY));
    }
}
