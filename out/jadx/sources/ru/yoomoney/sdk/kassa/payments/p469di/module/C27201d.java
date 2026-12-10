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
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.YooKassaJacksonConverterFactory;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.d */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27201d implements Factory<InterfaceC27004c> {

    /* JADX INFO: renamed from: a */
    public final C27192a f192471a;

    /* JADX INFO: renamed from: b */
    public final Provider f192472b;

    /* JADX INFO: renamed from: c */
    public final Provider f192473c;

    /* JADX INFO: renamed from: d */
    public final Provider f192474d;

    public C27201d(C27192a c27192a, Provider provider, Provider provider2, Provider provider3) {
        this.f192471a = c27192a;
        this.f192472b = provider;
        this.f192473c = provider2;
        this.f192474d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27192a c27192a = this.f192471a;
        InterfaceC27271a hostProvider = (InterfaceC27271a) this.f192472b.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f192473c.get();
        InterfaceC27011a apiErrorMapper = (InterfaceC27011a) this.f192474d.get();
        c27192a.getClass();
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
        Object objM165526b = builderM165536c.m165535b(new YooKassaJacksonConverterFactory(jacksonBaseObjectMapper, null)).m165534a(new C27013g(apiErrorMapper)).m165538e().m165526b(InterfaceC27004c.class);
        Intrinsics.m151743i(objM165526b, "Builder()\n            .c…(PaymentsApi::class.java)");
        return (InterfaceC27004c) Preconditions.m143820e((InterfaceC27004c) objM165526b);
    }
}
