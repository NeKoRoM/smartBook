package ru.sberbank.mobile.clickstream.network;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import okhttp3.OkHttpClient;
import ru.sberbank.mobile.clickstream.network.parser.AnalyticsJacksonParser;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public class OkHttpAnalyticsEventSender implements AnalyticsEventSender {

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f187992a;

    /* JADX INFO: renamed from: b */
    private final AnalyticsJacksonParser f187993b;

    /* JADX INFO: renamed from: d */
    private AnalyticsEventSender.OnEventSentListener f187995d;

    /* JADX INFO: renamed from: e */
    private DefaultSenderCallback f187996e = new SenderCallback();

    /* JADX INFO: renamed from: c */
    private final ExecutorService f187994c = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: ru.sberbank.mobile.clickstream.network.a
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return OkHttpAnalyticsEventSender.m165860e(runnable);
        }
    });

    /* JADX INFO: loaded from: classes11.dex */
    private class SenderCallback implements DefaultSenderCallback {
        private SenderCallback() {
        }

        @Override // ru.sberbank.mobile.clickstream.network.DefaultSenderCallback
        /* JADX INFO: renamed from: a */
        public void mo165855a(SberbankAnalyticsNetworkResult sberbankAnalyticsNetworkResult) {
            if (OkHttpAnalyticsEventSender.this.f187995d != null) {
                OkHttpAnalyticsEventSender.this.f187995d.mo165854a(sberbankAnalyticsNetworkResult);
            }
        }
    }

    public OkHttpAnalyticsEventSender(OkHttpClient okHttpClient, AnalyticsJacksonParser analyticsJacksonParser) {
        this.f187992a = (OkHttpClient) Preconditions.m165884a(okHttpClient);
        this.f187993b = (AnalyticsJacksonParser) Preconditions.m165884a(analyticsJacksonParser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Thread m165860e(Runnable runnable) {
        return new Thread(runnable, "Clickstream Network Worker");
    }

    @Override // ru.sberbank.mobile.clickstream.network.AnalyticsEventSender
    /* JADX INFO: renamed from: a */
    public void mo165852a(SberbankAnalyticsRequest sberbankAnalyticsRequest) {
        this.f187994c.execute(new SendEventToNetworkRunnable(this.f187992a, sberbankAnalyticsRequest, this.f187993b, this.f187996e));
    }

    @Override // ru.sberbank.mobile.clickstream.network.AnalyticsEventSender
    /* JADX INFO: renamed from: b */
    public void mo165853b(AnalyticsEventSender.OnEventSentListener onEventSentListener) {
        this.f187995d = (AnalyticsEventSender.OnEventSentListener) Preconditions.m165884a(onEventSentListener);
    }
}
