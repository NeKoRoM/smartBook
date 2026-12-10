package ru.sberbank.mobile.clickstream.factory;

import okhttp3.OkHttpClient;
import ru.sberbank.mobile.clickstream.network.AnalyticsEventSender;
import ru.sberbank.mobile.clickstream.network.OkHttpAnalyticsEventSender;
import ru.sberbank.mobile.clickstream.network.parser.AnalyticsJacksonParser;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class CustomClientNetworkFactory implements NetworkFactory {

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f187917a;

    public CustomClientNetworkFactory(OkHttpClient okHttpClient) {
        this.f187917a = (OkHttpClient) Preconditions.m165884a(okHttpClient);
    }

    @Override // ru.sberbank.mobile.clickstream.factory.NetworkFactory
    /* JADX INFO: renamed from: a */
    public AnalyticsEventSender mo165752a() {
        return new OkHttpAnalyticsEventSender(this.f187917a, new AnalyticsJacksonParser());
    }
}
