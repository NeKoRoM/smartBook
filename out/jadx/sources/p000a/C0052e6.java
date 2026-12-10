package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: renamed from: a.e6 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0052e6 implements Factory<OkHttpClient.Builder> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f367a;

    /* JADX INFO: renamed from: b */
    public final Provider f368b;

    /* JADX INFO: renamed from: c */
    public final C0101j5 f369c;

    /* JADX INFO: renamed from: d */
    public final C0201t5 f370d;

    public C0052e6(C0260z4 c0260z4, Provider provider, C0101j5 c0101j5, C0201t5 c0201t5) {
        this.f367a = c0260z4;
        this.f368b = provider;
        this.f369c = c0101j5;
        this.f370d = c0201t5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0260z4 c0260z4 = this.f367a;
        InterfaceC0231w5 interfaceC0231w5 = (InterfaceC0231w5) this.f368b.get();
        Interceptor interceptor = (Interceptor) this.f369c.get();
        HttpLoggingInterceptor httpLoggingInterceptor = (HttpLoggingInterceptor) this.f370d.get();
        c0260z4.getClass();
        return (OkHttpClient.Builder) Preconditions.m143820e(C0260z4.m159b(interfaceC0231w5, interceptor, httpLoggingInterceptor));
    }
}
