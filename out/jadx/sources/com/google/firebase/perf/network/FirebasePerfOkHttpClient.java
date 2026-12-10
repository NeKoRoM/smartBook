package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public class FirebasePerfOkHttpClient {
    /* JADX INFO: renamed from: a */
    static void m85898a(Response response, NetworkRequestMetricBuilder networkRequestMetricBuilder, long j3, long j4) throws IOException {
        Request request = response.request();
        if (request == null) {
            return;
        }
        networkRequestMetricBuilder.m85828C(request.url().url().toString());
        networkRequestMetricBuilder.m85835k(request.method());
        if (request.body() != null) {
            long jContentLength = request.body().contentLength();
            if (jContentLength != -1) {
                networkRequestMetricBuilder.m85838q(jContentLength);
            }
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            long j5 = responseBodyBody.getContentLength();
            if (j5 != -1) {
                networkRequestMetricBuilder.m85841y(j5);
            }
            MediaType mediaType = responseBodyBody.get$contentType();
            if (mediaType != null) {
                networkRequestMetricBuilder.m85840t(mediaType.getMediaType());
            }
        }
        networkRequestMetricBuilder.m85836l(response.code());
        networkRequestMetricBuilder.m85839r(j3);
        networkRequestMetricBuilder.m85826A(j4);
        networkRequestMetricBuilder.m85831c();
    }

    @Keep
    public static void enqueue(Call call, Callback callback) {
        Timer timer = new Timer();
        call.enqueue(new InstrumentOkHttpEnqueueCallback(callback, TransportManager.m86041k(), timer, timer.m86089g()));
    }

    @Keep
    public static Response execute(Call call) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(TransportManager.m86041k());
        Timer timer = new Timer();
        long jM86089g = timer.m86089g();
        try {
            Response responseExecute = call.execute();
            m85898a(responseExecute, networkRequestMetricBuilderM85822d, jM86089g, timer.m86087e());
            return responseExecute;
        } catch (IOException e3) {
            Request request = call.request();
            if (request != null) {
                HttpUrl httpUrlUrl = request.url();
                if (httpUrlUrl != null) {
                    networkRequestMetricBuilderM85822d.m85828C(httpUrlUrl.url().toString());
                }
                if (request.method() != null) {
                    networkRequestMetricBuilderM85822d.m85835k(request.method());
                }
            }
            networkRequestMetricBuilderM85822d.m85839r(jM86089g);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }
}
