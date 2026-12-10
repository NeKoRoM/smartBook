package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: a.u7 */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0213u7 implements Factory<Retrofit> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f1122a;

    /* JADX INFO: renamed from: b */
    public final Provider f1123b;

    public C0213u7(C0260z4 c0260z4, C0162p6 c0162p6) {
        this.f1122a = c0260z4;
        this.f1123b = c0162p6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        String str;
        C0260z4 c0260z4 = this.f1122a;
        OkHttpClient okHttpClient = (OkHttpClient) this.f1123b.get();
        c0260z4.getClass();
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        Retrofit.Builder builder = new Retrofit.Builder();
        int i3 = C0092i6.f507a;
        if (i3 == 0) {
            throw null;
        }
        switch (i3 - 1) {
            case 0:
                str = "https://gate1.spaymentsplus.ru/sdk-gateway/v1/";
                break;
            case 1:
                str = "https://psi.gate1.spaymentsplus.ru/sdk-gateway/v1/";
                break;
            case 2:
                str = "https://ift.gate1.spaymentsplus.ru/sdk-gateway/v1/";
                break;
            case 3:
            case 4:
                str = "https://api.mocki.io/v2/071c7c55/";
                break;
            case 5:
            case 6:
                str = "https://ift.gate2.spaymentsplus.ru/sdk-gateway/v1/";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Retrofit retrofitM165538e = builder.m165536c(str).m165540g(okHttpClient).m165535b(C0236x0.f1263a).m165538e();
        Intrinsics.m151743i(retrofitM165538e, "Builder()\n            .b…ory)\n            .build()");
        return (Retrofit) Preconditions.m143820e(retrofitM165538e);
    }
}
