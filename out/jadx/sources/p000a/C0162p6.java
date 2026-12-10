package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: a.p6 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0162p6 implements Factory<OkHttpClient> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f899a;

    /* JADX INFO: renamed from: b */
    public final C0052e6 f900b;

    public C0162p6(C0260z4 c0260z4, C0052e6 c0052e6) {
        this.f899a = c0260z4;
        this.f900b = c0052e6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0260z4 c0260z4 = this.f899a;
        OkHttpClient.Builder builder = (OkHttpClient.Builder) this.f900b.get();
        c0260z4.getClass();
        return (OkHttpClient) Preconditions.m143820e(C0260z4.m160c(builder));
    }
}
