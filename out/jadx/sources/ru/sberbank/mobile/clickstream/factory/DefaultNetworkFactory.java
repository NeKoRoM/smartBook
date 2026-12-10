package ru.sberbank.mobile.clickstream.factory;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import ru.sberbank.mobile.clickstream.network.AnalyticsEventSender;
import ru.sberbank.mobile.clickstream.network.OkHttpAnalyticsEventSender;
import ru.sberbank.mobile.clickstream.network.parser.AnalyticsJacksonParser;

/* JADX INFO: loaded from: classes.dex */
public class DefaultNetworkFactory implements NetworkFactory {
    /* JADX INFO: renamed from: b */
    private OkHttpClient m165753b() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(3000L, timeUnit).readTimeout(3000L, timeUnit).writeTimeout(3000L, timeUnit).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true).build();
    }

    @Override // ru.sberbank.mobile.clickstream.factory.NetworkFactory
    /* JADX INFO: renamed from: a */
    public AnalyticsEventSender mo165752a() {
        return new OkHttpAnalyticsEventSender(m165753b(), new AnalyticsJacksonParser());
    }
}
