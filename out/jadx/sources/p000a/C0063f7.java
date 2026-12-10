package p000a;

import android.content.Context;
import dagger.Module;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import zone.bi.mobile.fingerprint.api.FingerprintApi;
import zone.bi.mobile.fingerprint.api.FingerprintSdkFactory;
import zone.bi.mobile.sdk.BmsSdkDependencies;

/* JADX INFO: renamed from: a.f7 */
/* JADX INFO: loaded from: classes.dex */
@Module
public final class C0063f7 {
    /* JADX INFO: renamed from: a */
    public static FingerprintSdkFactory m56a(Context context, final OkHttpClient okHttpClient) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        FingerprintApi fingerprintApi = new C0204t8(context, new C0044d9(context), new BmsSdkDependencies() { // from class: b.j
        }).f1070a.getApiProvider().getFingerprintApi();
        Intrinsics.m151743i(fingerprintApi, "bmsSdk.apiProvider.fingerprintApi");
        FingerprintSdkFactory fingerprintSdkFactory = fingerprintApi.getFingerprintSdkFactory();
        Intrinsics.m151743i(fingerprintSdkFactory, "fingerprintApi.fingerprintSdkFactory");
        return fingerprintSdkFactory;
    }
}
