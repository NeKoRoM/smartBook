package com.dynatrace.android.callback;

import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.util.Utility;
import java.util.WeakHashMap;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
class OkInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a */
    static final OkInterceptor f68975a = new OkInterceptor();

    /* JADX INFO: renamed from: b */
    private static final String f68976b = Global.f68522a + "OkInterceptor";

    /* JADX INFO: renamed from: c */
    static WeakHashMap f68977c = new WeakHashMap();

    private OkInterceptor() {
    }

    /* JADX INFO: renamed from: a */
    Request m61526a(Request request) {
        if (request == null) {
            return null;
        }
        if (f68977c.containsKey(request)) {
            return request;
        }
        Object objTag = request.tag();
        while (!request.equals(objTag) && (objTag instanceof Request)) {
            request = (Request) objTag;
            if (f68977c.containsKey(request)) {
                return request;
            }
            objTag = request.tag();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    Request m61527b(Request request, CbWebReqTracker cbWebReqTracker) {
        Request requestBuild;
        if (cbWebReqTracker == null) {
            return request;
        }
        OkRequestStateParms okRequestStateParms = (OkRequestStateParms) cbWebReqTracker.f68957d;
        WebReqTag webReqTag = cbWebReqTracker.f68958e;
        if (webReqTag != null) {
            requestBuild = request.newBuilder().header(Dynatrace.m61040e(), webReqTag.toString()).build();
            if (Global.f68523b) {
                Utility.m61509r(f68976b, String.format("Tagged WR %s (hc=%d) with %s", okRequestStateParms.mo61525c(), Integer.valueOf(okRequestStateParms.f68979d.hashCode()), webReqTag));
            }
        } else {
            requestBuild = null;
        }
        if (requestBuild != null) {
            return requestBuild;
        }
        cbWebReqTracker.m61523a(null);
        return request;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        WebReqTag webReqTag;
        if (!Global.f68524c.get()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Request requestM61526a = m61526a(request);
        CbWebReqTracker cbWebReqTracker = requestM61526a == null ? null : (CbWebReqTracker) f68977c.get(requestM61526a);
        if (cbWebReqTracker == null) {
            if (Global.f68523b) {
                Utility.m61509r(f68976b, String.format("missed request %s - orig hc=%s, cur hc=%s", request.url().getUrl(), Integer.valueOf(requestM61526a == null ? 0 : requestM61526a.hashCode()), Integer.valueOf(request.hashCode())));
            }
            return chain.proceed(request);
        }
        String strHeader = request.header(Dynatrace.m61040e());
        if (strHeader == null) {
            return chain.proceed(m61527b(request, cbWebReqTracker));
        }
        if (Global.f68523b) {
            Utility.m61509r(f68976b, String.format("Existing %s - linked to hc=%s", strHeader, Integer.valueOf(requestM61526a == null ? 0 : requestM61526a.hashCode())));
        }
        synchronized (f68977c) {
            f68977c.remove(requestM61526a);
        }
        DTXAutoAction dTXAutoAction = cbWebReqTracker.f68954a;
        if (dTXAutoAction != null && (webReqTag = cbWebReqTracker.f68958e) != null) {
            dTXAutoAction.m61032g0(webReqTag.m61064b());
        }
        cbWebReqTracker.m61523a(null);
        return chain.proceed(request);
    }
}
