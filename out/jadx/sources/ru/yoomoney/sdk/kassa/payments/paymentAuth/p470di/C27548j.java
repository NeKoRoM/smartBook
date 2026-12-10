package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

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
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27008d;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.YooKassaJacksonConverterFactory;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.j */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27548j implements Factory<InterfaceC27008d> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193258a;

    /* JADX INFO: renamed from: b */
    public final Provider f193259b;

    /* JADX INFO: renamed from: c */
    public final Provider f193260c;

    /* JADX INFO: renamed from: d */
    public final Provider f193261d;

    public C27548j(C27544f c27544f, Provider provider, Provider provider2, Provider provider3) {
        this.f193258a = c27544f;
        this.f193259b = provider;
        this.f193260c = provider2;
        this.f193261d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193258a;
        InterfaceC27271a hostProvider = (InterfaceC27271a) this.f193259b.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f193260c.get();
        InterfaceC27011a apiErrorMapper = (InterfaceC27011a) this.f193261d.get();
        c27544f.getClass();
        Intrinsics.m151744j(hostProvider, "hostProvider");
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
        Retrofit.Builder builderM165536c = new Retrofit.Builder().m165540g(okHttpClient).m165536c(hostProvider.mo167012a() + '/');
        YooKassaJacksonConverterFactory.Companion companion = YooKassaJacksonConverterFactory.INSTANCE;
        ObjectMapper jacksonBaseObjectMapper = JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper();
        companion.getClass();
        if (jacksonBaseObjectMapper == null) {
            throw new NullPointerException("mapper == null");
        }
        Object objM165526b = builderM165536c.m165535b(new YooKassaJacksonConverterFactory(jacksonBaseObjectMapper, null)).m165534a(new C27013g(apiErrorMapper)).m165538e().m165526b(InterfaceC27008d.class);
        Intrinsics.m151743i(objM165526b, "Builder()\n            .c…mentsAuthApi::class.java)");
        return (InterfaceC27008d) Preconditions.m143820e((InterfaceC27008d) objM165526b);
    }
}
