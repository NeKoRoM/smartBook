package ru.sberbank.mobile.clickstream.network;

import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import ru.sberbank.mobile.clickstream.network.parser.AnalyticsJacksonParser;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes13.dex */
public class SendEventToNetworkRunnable implements Runnable {

    /* JADX INFO: renamed from: g */
    private static final MediaType f188009g = MediaType.parse("application/json; charset=utf-8");

    /* JADX INFO: renamed from: b */
    private final OkHttpClient f188010b;

    /* JADX INFO: renamed from: c */
    private final AnalyticsJacksonParser f188011c;

    /* JADX INFO: renamed from: d */
    private final DefaultSenderCallback f188012d;

    /* JADX INFO: renamed from: f */
    private final SberbankAnalyticsRequest f188013f;

    SendEventToNetworkRunnable(OkHttpClient okHttpClient, SberbankAnalyticsRequest sberbankAnalyticsRequest, AnalyticsJacksonParser analyticsJacksonParser, DefaultSenderCallback defaultSenderCallback) {
        this.f188010b = (OkHttpClient) Preconditions.m165884a(okHttpClient);
        this.f188013f = (SberbankAnalyticsRequest) Preconditions.m165884a(sberbankAnalyticsRequest);
        this.f188011c = (AnalyticsJacksonParser) Preconditions.m165884a(analyticsJacksonParser);
        this.f188012d = (DefaultSenderCallback) Preconditions.m165884a(defaultSenderCallback);
    }

    /* JADX INFO: renamed from: a */
    private Request m165873a(SberbankAnalyticsRequest sberbankAnalyticsRequest) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f188011c.m165875a(byteArrayOutputStream, sberbankAnalyticsRequest.m165868c());
        Request.Builder builderPost = new Request.Builder().url(sberbankAnalyticsRequest.m165870e()).post(RequestBody.create(byteArrayOutputStream.toByteArray(), f188009g));
        for (Map.Entry entry : sberbankAnalyticsRequest.m165869d().entrySet()) {
            builderPost.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        return builderPost.build();
    }

    /* JADX INFO: renamed from: b */
    private boolean m165874b(SberbankAnalyticsRequest sberbankAnalyticsRequest) {
        boolean zIsSuccessful = false;
        try {
            Response responseExecute = FirebasePerfOkHttpClient.execute(this.f188010b.newCall(m165873a(sberbankAnalyticsRequest)));
            try {
                zIsSuccessful = responseExecute.isSuccessful();
                responseExecute.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (responseExecute != null) {
                        try {
                            responseExecute.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (IOException e3) {
            Log.e("AnalyticsAsyncTask", e3.getMessage());
        }
        return zIsSuccessful;
    }

    @Override // java.lang.Runnable
    public void run() {
        SberbankAnalyticsNetworkResult sberbankAnalyticsNetworkResult = new SberbankAnalyticsNetworkResult(this.f188013f.m165868c());
        sberbankAnalyticsNetworkResult.m165864c(m165874b(this.f188013f));
        this.f188012d.mo165855a(sberbankAnalyticsNetworkResult);
    }
}
