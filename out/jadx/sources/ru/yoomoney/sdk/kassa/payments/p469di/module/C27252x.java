package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import android.os.Build;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.extensions.C27264e;
import ru.yoomoney.sdk.kassa.payments.http.C27274d;
import ru.yoomoney.sdk.kassa.payments.http.C27276f;
import ru.yoomoney.sdk.kassa.payments.http.C27277g;
import ru.yoomoney.sdk.kassa.payments.http.C27278h;
import ru.yoomoney.sdk.kassa.payments.http.C27279i;
import ru.yoomoney.sdk.kassa.payments.http.C27280j;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.x */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27252x implements Factory<OkHttpClient> {

    /* JADX INFO: renamed from: a */
    public final C27250w f192578a;

    /* JADX INFO: renamed from: b */
    public final Provider f192579b;

    /* JADX INFO: renamed from: c */
    public final Provider f192580c;

    /* JADX INFO: renamed from: d */
    public final Provider f192581d;

    /* JADX INFO: renamed from: e */
    public final Provider f192582e;

    public C27252x(C27250w c27250w, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f192578a = c27250w;
        this.f192579b = provider;
        this.f192580c = provider2;
        this.f192581d = provider3;
        this.f192582e = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() throws NoSuchAlgorithmException, KeyManagementException {
        C27250w c27250w = this.f192578a;
        Context context = (Context) this.f192579b.get();
        TestParameters testParameters = (TestParameters) this.f192580c.get();
        String shopToken = (String) this.f192581d.get();
        C27728i tokensStorage = (C27728i) this.f192582e.get();
        c27250w.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(shopToken, "clientApplicationKey");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        boolean showLogs = testParameters.getShowLogs();
        boolean isDevHost = testParameters.getHostParameters().getIsDevHost();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(shopToken, "shopToken");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        OkHttpClient.Builder builderM167015a = C27279i.m167015a(context, showLogs, isDevHost);
        Intrinsics.m151744j(builderM167015a, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(context, "context");
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder("YooKassa.SDK.Client.Android/6.9.4 Android/");
        sb.append(str);
        sb.append(' ');
        sb.append(C27264e.m167001d(context) ? "tablet" : "smartphone");
        return (OkHttpClient) Preconditions.m143820e(builderM167015a.addInterceptor(new C27280j(sb.toString())).addInterceptor(new C27277g()).addInterceptor(new C27278h()).addInterceptor(new C27274d(shopToken)).addInterceptor(new C27276f(tokensStorage)).build());
    }
}
