package ru.yoomoney.sdk.kassa.payments.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.io.InputStream;
import java.util.Scanner;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.api.C27013g;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.YooKassaJacksonConverterFactory;
import ru.yoomoney.sdk.kassa.payments.api.config.C27006b;
import ru.yoomoney.sdk.kassa.payments.api.config.InterfaceC27007c;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.HostParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27339q;
import ru.yoomoney.sdk.kassa.payments.model.C27382i;
import ru.yoomoney.sdk.kassa.payments.model.Config;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.config.d */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27025d implements Factory<InterfaceC27026e> {

    /* JADX INFO: renamed from: a */
    public final C27024c f191791a;

    /* JADX INFO: renamed from: b */
    public final Provider f191792b;

    /* JADX INFO: renamed from: c */
    public final Provider f191793c;

    /* JADX INFO: renamed from: d */
    public final Provider f191794d;

    /* JADX INFO: renamed from: e */
    public final Provider f191795e;

    /* JADX INFO: renamed from: f */
    public final Provider f191796f;

    public C27025d(C27024c c27024c, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f191791a = c27024c;
        this.f191792b = provider;
        this.f191793c = provider2;
        this.f191794d = provider3;
        this.f191795e = provider4;
        this.f191796f = provider5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Object c27022a;
        C27024c c27024c = this.f191791a;
        Context context = (Context) this.f191792b.get();
        InterfaceC27339q errorReporter = (InterfaceC27339q) this.f191793c.get();
        TestParameters testParameters = (TestParameters) this.f191794d.get();
        OkHttpClient okHttpClient = (OkHttpClient) this.f191795e.get();
        InterfaceC27011a apiErrorMapper = (InterfaceC27011a) this.f191796f.get();
        c27024c.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(okHttpClient, "okHttpClient");
        Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.f191460o);
        Intrinsics.m151743i(inputStreamOpenRawResource, "context.resources.openRa…(R.raw.ym_default_config)");
        Intrinsics.m151744j(inputStreamOpenRawResource, "<this>");
        String next = new Scanner(inputStreamOpenRawResource).useDelimiter("\\A").next();
        Intrinsics.m151743i(next, "Scanner(this)\n        .u…er(\"\\\\A\")\n        .next()");
        Config configM167031a = C27382i.m167031a(next, testParameters.getHostParameters());
        if (testParameters.getMockConfiguration() != null) {
            c27022a = new C27027f(configM167031a);
        } else {
            HostParameters hostParameters = testParameters.getHostParameters();
            SharedPreferences sharedPreferences = context.getSharedPreferences("configPrefs", 0);
            C27023b c27023b = new C27023b(testParameters);
            C27006b c27006b = new C27006b(JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper(), apiErrorMapper);
            Retrofit.Builder builderM165536c = new Retrofit.Builder().m165540g(okHttpClient).m165536c((String) c27023b.invoke());
            YooKassaJacksonConverterFactory.Companion companion = YooKassaJacksonConverterFactory.INSTANCE;
            ObjectMapper jacksonBaseObjectMapper = JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper();
            companion.getClass();
            if (jacksonBaseObjectMapper == null) {
                throw new NullPointerException("mapper == null");
            }
            Object objM165526b = builderM165536c.m165535b(new YooKassaJacksonConverterFactory(jacksonBaseObjectMapper, null)).m165534a(new C27013g(c27006b)).m165538e().m165526b(InterfaceC27007c.class);
            Intrinsics.m151743i(objM165526b, "Builder()\n            .c…igRequestApi::class.java)");
            Intrinsics.m151743i(sharedPreferences, "getSharedPreferences(CONFIG_PREFS, MODE_PRIVATE)");
            c27022a = new C27022a(hostParameters, configM167031a, (InterfaceC27007c) objM165526b, sharedPreferences, errorReporter);
        }
        return (InterfaceC27026e) Preconditions.m143820e(c27022a);
    }
}
