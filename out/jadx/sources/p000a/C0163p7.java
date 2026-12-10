package p000a;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.OkHttpClient;
import zone.bi.mobile.fingerprint.api.FingerprintSdkFactory;

/* JADX INFO: renamed from: a.p7 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0163p7 implements Factory<FingerprintSdkFactory> {

    /* JADX INFO: renamed from: a */
    public final C0063f7 f901a;

    /* JADX INFO: renamed from: b */
    public final Factory f902b;

    /* JADX INFO: renamed from: c */
    public final C0162p6 f903c;

    public C0163p7(C0063f7 c0063f7, Factory factory, C0162p6 c0162p6) {
        this.f901a = c0063f7;
        this.f902b = factory;
        this.f903c = c0162p6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0063f7 c0063f7 = this.f901a;
        Context context = (Context) this.f902b.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f903c.get();
        c0063f7.getClass();
        return (FingerprintSdkFactory) Preconditions.m143820e(C0063f7.m56a(context, okHttpClient));
    }
}
