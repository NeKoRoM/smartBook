package ru.yoomoney.sdk.kassa.payments.p469di.module;

import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import ru.yoomoney.sdk.kassa.payments.api.C27013g;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27009e;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.YooKassaJacksonConverterFactory;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.x0 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27253x0 implements Factory<InterfaceC27009e> {

    /* JADX INFO: renamed from: a */
    public final C27247u0 f192583a;

    /* JADX INFO: renamed from: b */
    public final Provider f192584b;

    /* JADX INFO: renamed from: c */
    public final Provider f192585c;

    /* JADX INFO: renamed from: d */
    public final Provider f192586d;

    public C27253x0(C27247u0 c27247u0, Provider provider, Provider provider2, Provider provider3) {
        this.f192583a = c27247u0;
        this.f192584b = provider;
        this.f192585c = provider2;
        this.f192586d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27247u0 c27247u0 = this.f192583a;
        InterfaceC27271a hostProvider = (InterfaceC27271a) this.f192584b.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f192585c.get();
        InterfaceC27011a apiErrorMapper = (InterfaceC27011a) this.f192586d.get();
        c27247u0.getClass();
        Intrinsics.m151744j(hostProvider, "hostProvider");
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
        Retrofit.Builder builderM165536c = new Retrofit.Builder().m165540g(okHttpClient).m165536c(hostProvider.mo167013b() + '/');
        YooKassaJacksonConverterFactory.Companion companion = YooKassaJacksonConverterFactory.INSTANCE;
        ObjectMapper jacksonBaseObjectMapper = JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper();
        companion.getClass();
        if (jacksonBaseObjectMapper == null) {
            throw new NullPointerException("mapper == null");
        }
        Object objM165526b = builderM165536c.m165535b(new YooKassaJacksonConverterFactory(jacksonBaseObjectMapper, null)).m165534a(new C27013g(apiErrorMapper)).m165538e().m165526b(InterfaceC27009e.class);
        Intrinsics.m151743i(objM165526b, "Builder()\n            .c…reate(SBPApi::class.java)");
        return (InterfaceC27009e) Preconditions.m143820e((InterfaceC27009e) objM165526b);
    }
}
