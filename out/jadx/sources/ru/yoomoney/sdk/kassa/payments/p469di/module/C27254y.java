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
import ru.yoomoney.sdk.kassa.payments.http.C27273c;
import ru.yoomoney.sdk.kassa.payments.http.C27275e;
import ru.yoomoney.sdk.kassa.payments.http.C27279i;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.y */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27254y implements Factory<OkHttpClient> {

    /* JADX INFO: renamed from: a */
    public final C27250w f192587a;

    /* JADX INFO: renamed from: b */
    public final Provider f192588b;

    /* JADX INFO: renamed from: c */
    public final Provider f192589c;

    /* JADX INFO: renamed from: d */
    public final Provider f192590d;

    /* JADX INFO: renamed from: e */
    public final Provider f192591e;

    public C27254y(C27250w c27250w, Provider provider, Provider provider2, Factory factory, Provider provider3) {
        this.f192587a = c27250w;
        this.f192588b = provider;
        this.f192589c = provider2;
        this.f192590d = factory;
        this.f192591e = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27250w c27250w = this.f192587a;
        Context context = (Context) this.f192588b.get();
        TestParameters testParameters = (TestParameters) this.f192589c.get();
        String shopToken = (String) this.f192590d.get();
        C27728i tokensStorage = (C27728i) this.f192591e.get();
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
        return (OkHttpClient) Preconditions.m143820e(C27279i.m167015a(context, showLogs, isDevHost).addInterceptor(new C27273c(shopToken)).addInterceptor(new C27275e(tokensStorage)).build());
    }
}
