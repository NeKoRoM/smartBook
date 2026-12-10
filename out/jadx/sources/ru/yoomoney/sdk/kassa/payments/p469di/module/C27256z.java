package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.http.C27279i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.z */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27256z implements Factory<OkHttpClient> {

    /* JADX INFO: renamed from: a */
    public final C27250w f192592a;

    /* JADX INFO: renamed from: b */
    public final Provider f192593b;

    /* JADX INFO: renamed from: c */
    public final Provider f192594c;

    public C27256z(C27250w c27250w, Provider provider, Provider provider2) {
        this.f192592a = c27250w;
        this.f192593b = provider;
        this.f192594c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27250w c27250w = this.f192592a;
        Context context = (Context) this.f192593b.get();
        TestParameters testParameters = (TestParameters) this.f192594c.get();
        c27250w.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(testParameters, "testParameters");
        boolean showLogs = testParameters.getShowLogs();
        boolean isDevHost = testParameters.getHostParameters().getIsDevHost();
        Intrinsics.m151744j(context, "context");
        return (OkHttpClient) Preconditions.m143820e(C27279i.m167015a(context, showLogs, isDevHost).build());
    }
}
