package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public class FirebasePerfHttpClient {
    /* JADX INFO: renamed from: a */
    static Object m85890a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m85835k(httpRequest.getRequestLine().getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            return httpClient.execute(httpHost, httpRequest, new InstrumentApacheHttpResponseHandler(responseHandler, timer, networkRequestMetricBuilderM85822d));
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    static Object m85891b(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m85835k(httpRequest.getRequestLine().getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            return httpClient.execute(httpHost, httpRequest, new InstrumentApacheHttpResponseHandler(responseHandler, timer, networkRequestMetricBuilderM85822d), httpContext);
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: c */
    static Object m85892c(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpUriRequest.getURI().toString()).m85835k(httpUriRequest.getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpUriRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            return httpClient.execute(httpUriRequest, new InstrumentApacheHttpResponseHandler(responseHandler, timer, networkRequestMetricBuilderM85822d));
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: d */
    static Object m85893d(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpUriRequest.getURI().toString()).m85835k(httpUriRequest.getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpUriRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            return httpClient.execute(httpUriRequest, new InstrumentApacheHttpResponseHandler(responseHandler, timer, networkRequestMetricBuilderM85822d), httpContext);
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: e */
    static HttpResponse m85894e(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m85835k(httpRequest.getRequestLine().getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85836l(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM85956a2 = NetworkRequestMetricBuilderUtil.m85956a(httpResponseExecute);
            if (lM85956a2 != null) {
                networkRequestMetricBuilderM85822d.m85841y(lM85956a2.longValue());
            }
            String strM85957b = NetworkRequestMetricBuilderUtil.m85957b(httpResponseExecute);
            if (strM85957b != null) {
                networkRequestMetricBuilderM85822d.m85840t(strM85957b);
            }
            networkRequestMetricBuilderM85822d.m85831c();
            return httpResponseExecute;
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) m85890a(httpClient, httpHost, httpRequest, responseHandler, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m85891b(httpClient, httpHost, httpRequest, responseHandler, httpContext, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) m85892c(httpClient, httpUriRequest, responseHandler, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m85893d(httpClient, httpUriRequest, responseHandler, httpContext, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return m85894e(httpClient, httpHost, httpRequest, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return m85895f(httpClient, httpHost, httpRequest, httpContext, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return m85896g(httpClient, httpUriRequest, new Timer(), TransportManager.m86041k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return m85897h(httpClient, httpUriRequest, httpContext, new Timer(), TransportManager.m86041k());
    }

    /* JADX INFO: renamed from: f */
    static HttpResponse m85895f(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m85835k(httpRequest.getRequestLine().getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85836l(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM85956a2 = NetworkRequestMetricBuilderUtil.m85956a(httpResponseExecute);
            if (lM85956a2 != null) {
                networkRequestMetricBuilderM85822d.m85841y(lM85956a2.longValue());
            }
            String strM85957b = NetworkRequestMetricBuilderUtil.m85957b(httpResponseExecute);
            if (strM85957b != null) {
                networkRequestMetricBuilderM85822d.m85840t(strM85957b);
            }
            networkRequestMetricBuilderM85822d.m85831c();
            return httpResponseExecute;
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: g */
    static HttpResponse m85896g(HttpClient httpClient, HttpUriRequest httpUriRequest, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpUriRequest.getURI().toString()).m85835k(httpUriRequest.getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpUriRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85836l(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM85956a2 = NetworkRequestMetricBuilderUtil.m85956a(httpResponseExecute);
            if (lM85956a2 != null) {
                networkRequestMetricBuilderM85822d.m85841y(lM85956a2.longValue());
            }
            String strM85957b = NetworkRequestMetricBuilderUtil.m85957b(httpResponseExecute);
            if (strM85957b != null) {
                networkRequestMetricBuilderM85822d.m85840t(strM85957b);
            }
            networkRequestMetricBuilderM85822d.m85831c();
            return httpResponseExecute;
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: h */
    static HttpResponse m85897h(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, Timer timer, TransportManager transportManager) throws IOException {
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            networkRequestMetricBuilderM85822d.m85828C(httpUriRequest.getURI().toString()).m85835k(httpUriRequest.getMethod());
            Long lM85956a = NetworkRequestMetricBuilderUtil.m85956a(httpUriRequest);
            if (lM85956a != null) {
                networkRequestMetricBuilderM85822d.m85838q(lM85956a.longValue());
            }
            timer.m86090i();
            networkRequestMetricBuilderM85822d.m85839r(timer.m86089g());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85836l(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM85956a2 = NetworkRequestMetricBuilderUtil.m85956a(httpResponseExecute);
            if (lM85956a2 != null) {
                networkRequestMetricBuilderM85822d.m85841y(lM85956a2.longValue());
            }
            String strM85957b = NetworkRequestMetricBuilderUtil.m85957b(httpResponseExecute);
            if (strM85957b != null) {
                networkRequestMetricBuilderM85822d.m85840t(strM85957b);
            }
            networkRequestMetricBuilderM85822d.m85831c();
            return httpResponseExecute;
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }
}
