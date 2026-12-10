package com.google.firebase.perf.network;

import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes12.dex */
public class InstrumentOkHttpEnqueueCallback implements Callback {

    /* JADX INFO: renamed from: b */
    private final Callback f91579b;

    /* JADX INFO: renamed from: c */
    private final NetworkRequestMetricBuilder f91580c;

    /* JADX INFO: renamed from: d */
    private final Timer f91581d;

    /* JADX INFO: renamed from: f */
    private final long f91582f;

    public InstrumentOkHttpEnqueueCallback(Callback callback, TransportManager transportManager, Timer timer, long j3) {
        this.f91579b = callback;
        this.f91580c = NetworkRequestMetricBuilder.m85822d(transportManager);
        this.f91582f = j3;
        this.f91581d = timer;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Request request = call.request();
        if (request != null) {
            HttpUrl httpUrlUrl = request.url();
            if (httpUrlUrl != null) {
                this.f91580c.m85828C(httpUrlUrl.url().toString());
            }
            if (request.method() != null) {
                this.f91580c.m85835k(request.method());
            }
        }
        this.f91580c.m85839r(this.f91582f);
        this.f91580c.m85826A(this.f91581d.m86087e());
        NetworkRequestMetricBuilderUtil.m85959d(this.f91580c);
        this.f91579b.onFailure(call, iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        FirebasePerfOkHttpClient.m85898a(response, this.f91580c, this.f91582f, this.f91581d.m86087e());
        this.f91579b.onResponse(call, response);
    }
}
