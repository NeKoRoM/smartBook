package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.URLWrapper;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    /* JADX INFO: renamed from: a */
    static Object m85899a(URLWrapper uRLWrapper, TransportManager transportManager, Timer timer) throws IOException {
        timer.m86090i();
        long jM86089g = timer.m86089g();
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            URLConnection uRLConnectionM86094a = uRLWrapper.m86094a();
            if (uRLConnectionM86094a instanceof HttpsURLConnection) {
                return new InstrHttpsURLConnection((HttpsURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getContent();
            }
            return uRLConnectionM86094a instanceof HttpURLConnection ? new InstrHttpURLConnection((HttpURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getContent() : uRLConnectionM86094a.getContent();
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85839r(jM86089g);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85828C(uRLWrapper.toString());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    static Object m85900b(URLWrapper uRLWrapper, Class[] clsArr, TransportManager transportManager, Timer timer) throws IOException {
        timer.m86090i();
        long jM86089g = timer.m86089g();
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            URLConnection uRLConnectionM86094a = uRLWrapper.m86094a();
            if (uRLConnectionM86094a instanceof HttpsURLConnection) {
                return new InstrHttpsURLConnection((HttpsURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getContent(clsArr);
            }
            return uRLConnectionM86094a instanceof HttpURLConnection ? new InstrHttpURLConnection((HttpURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getContent(clsArr) : uRLConnectionM86094a.getContent(clsArr);
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85839r(jM86089g);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85828C(uRLWrapper.toString());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: c */
    static InputStream m85901c(URLWrapper uRLWrapper, TransportManager transportManager, Timer timer) throws IOException {
        if (!TransportManager.m86041k().m86059u()) {
            return uRLWrapper.m86094a().getInputStream();
        }
        timer.m86090i();
        long jM86089g = timer.m86089g();
        NetworkRequestMetricBuilder networkRequestMetricBuilderM85822d = NetworkRequestMetricBuilder.m85822d(transportManager);
        try {
            URLConnection uRLConnectionM86094a = uRLWrapper.m86094a();
            if (uRLConnectionM86094a instanceof HttpsURLConnection) {
                return new InstrHttpsURLConnection((HttpsURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getInputStream();
            }
            return uRLConnectionM86094a instanceof HttpURLConnection ? new InstrHttpURLConnection((HttpURLConnection) uRLConnectionM86094a, timer, networkRequestMetricBuilderM85822d).getInputStream() : uRLConnectionM86094a.getInputStream();
        } catch (IOException e3) {
            networkRequestMetricBuilderM85822d.m85839r(jM86089g);
            networkRequestMetricBuilderM85822d.m85826A(timer.m86087e());
            networkRequestMetricBuilderM85822d.m85828C(uRLWrapper.toString());
            NetworkRequestMetricBuilderUtil.m85959d(networkRequestMetricBuilderM85822d);
            throw e3;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return m85899a(new URLWrapper(url), TransportManager.m86041k(), new Timer());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return m85900b(new URLWrapper(url), clsArr, TransportManager.m86041k(), new Timer());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new InstrHttpsURLConnection((HttpsURLConnection) obj, new Timer(), NetworkRequestMetricBuilder.m85822d(TransportManager.m86041k()));
        }
        return obj instanceof HttpURLConnection ? new InstrHttpURLConnection((HttpURLConnection) obj, new Timer(), NetworkRequestMetricBuilder.m85822d(TransportManager.m86041k())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return m85901c(new URLWrapper(url), TransportManager.m86041k(), new Timer());
    }
}
