package com.google.firebase.perf.network;

import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: loaded from: classes10.dex */
public class InstrumentApacheHttpResponseHandler<T> implements ResponseHandler<T> {

    /* JADX INFO: renamed from: a */
    private final ResponseHandler f91576a;

    /* JADX INFO: renamed from: b */
    private final Timer f91577b;

    /* JADX INFO: renamed from: c */
    private final NetworkRequestMetricBuilder f91578c;

    public InstrumentApacheHttpResponseHandler(ResponseHandler responseHandler, Timer timer, NetworkRequestMetricBuilder networkRequestMetricBuilder) {
        this.f91576a = responseHandler;
        this.f91577b = timer;
        this.f91578c = networkRequestMetricBuilder;
    }

    @Override // org.apache.http.client.ResponseHandler
    public Object handleResponse(HttpResponse httpResponse) {
        this.f91578c.m85826A(this.f91577b.m86087e());
        this.f91578c.m85836l(httpResponse.getStatusLine().getStatusCode());
        Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpResponse);
        if (lM85956a != null) {
            this.f91578c.m85841y(lM85956a.longValue());
        }
        String strM85957b = NetworkRequestMetricBuilderUtil.m85957b(httpResponse);
        if (strM85957b != null) {
            this.f91578c.m85840t(strM85957b);
        }
        this.f91578c.m85831c();
        return this.f91576a.handleResponse(httpResponse);
    }
}
