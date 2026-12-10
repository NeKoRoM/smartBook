package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.thrid.okhttp.ConnectionPool;
import com.mbridge.msdk.thrid.okhttp.Dispatcher;
import com.mbridge.msdk.thrid.okhttp.Headers;
import com.mbridge.msdk.thrid.okhttp.MediaType;
import com.mbridge.msdk.thrid.okhttp.OkHttpClient;
import com.mbridge.msdk.thrid.okhttp.Protocol;
import com.mbridge.msdk.thrid.okhttp.Request;
import com.mbridge.msdk.thrid.okhttp.RequestBody;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17152h;
import com.mbridge.msdk.tracker.network.C17161q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C17175k extends AbstractC17165a {

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f125662a;

    public C17175k() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Dispatcher dispatcher = new Dispatcher(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false)));
        dispatcher.setMaxRequestsPerHost(50);
        dispatcher.setMaxRequests(256);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.readTimeout(30L, timeUnit);
        builder.connectTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        builder.retryOnConnectionFailure(true);
        builder.connectionPool(new ConnectionPool(32, 5L, TimeUnit.MINUTES));
        builder.dispatcher(dispatcher);
        this.f125662a = builder.build();
    }

    /* JADX INFO: renamed from: a */
    private static RequestBody m114752a(AbstractC17179u abstractC17179u) {
        byte[] bArrM114782p;
        if (abstractC17179u == null || (bArrM114782p = abstractC17179u.m114782p()) == null) {
            return null;
        }
        return RequestBody.create((MediaType) null, bArrM114782p);
    }

    @Override // com.mbridge.msdk.tracker.network.toolbox.AbstractC17165a
    /* JADX INFO: renamed from: a */
    public final C17171g mo112845a(AbstractC17179u<?> abstractC17179u, Map<String, String> map) throws IOException {
        C17161q c17161qM114792z = abstractC17179u.m114792z();
        if (this.f125662a == null) {
            throw new IOException("okhttp client is null");
        }
        int iM114787u = abstractC17179u.m114787u() <= 0 ? 30000 : abstractC17179u.m114787u();
        long jM114788v = abstractC17179u.m114788v();
        String strM114735a = abstractC17179u.m114775i() == 0 ? C17168d.m114735a(abstractC17179u.m114777k(), abstractC17179u) : abstractC17179u.m114777k();
        if (c17161qM114792z != null) {
            c17161qM114792z.m114708a(strM114735a);
            long j3 = iM114787u;
            c17161qM114792z.m114713b(j3);
            c17161qM114792z.m114716c(j3);
            c17161qM114792z.m114719d(j3);
            c17161qM114792z.m114728j(abstractC17179u.m114773g());
        }
        if (c17161qM114792z != null) {
            try {
                c17161qM114792z.m114727i(abstractC17179u.m114783q());
            } catch (Exception unused) {
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Protocol.HTTP_1_1);
        arrayList.add(Protocol.HTTP_2);
        OkHttpClient.Builder builderProtocols = this.f125662a.newBuilder().protocols(arrayList);
        long j4 = iM114787u;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderCallTimeout = builderProtocols.readTimeout(j4, timeUnit).connectTimeout(j4, timeUnit).writeTimeout(j4, timeUnit).callTimeout(Math.max(jM114788v, 0L), timeUnit);
        if (c17161qM114792z != null && builderCallTimeout != null) {
            try {
                builderCallTimeout.eventListener(new OKHTTPEventListener(c17161qM114792z));
            } catch (Exception unused2) {
            }
        }
        Request.Builder builder = new Request.Builder();
        for (Map.Entry<String, String> entry : abstractC17179u.mo113933c().entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        builder.addHeader("Connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        switch (abstractC17179u.m114775i()) {
            case 0:
                builder.get();
                break;
            case 1:
                RequestBody requestBodyM114752a = m114752a(abstractC17179u);
                if (requestBodyM114752a == null) {
                    throw new IOException("can't create request body for post");
                }
                builder.post(requestBodyM114752a);
                break;
                break;
            case 2:
                RequestBody requestBodyM114752a2 = m114752a(abstractC17179u);
                if (requestBodyM114752a2 == null) {
                    throw new IOException("can't create request body for put");
                }
                builder.put(requestBodyM114752a2);
                break;
                break;
            case 3:
                builder.delete();
                break;
            case 4:
                builder.head();
                break;
            case 5:
                builder.method("OPTIONS", null);
                break;
            case 6:
                builder.method("TRACE", null);
                break;
            case 7:
                RequestBody requestBodyM114752a3 = m114752a(abstractC17179u);
                if (requestBodyM114752a3 == null) {
                    throw new IOException("can't create request body for patch");
                }
                builder.patch(requestBodyM114752a3);
                break;
                break;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
        Response responseExecute = builderCallTimeout.build().newCall(builder.url(strM114735a).build()).execute();
        Headers headers = responseExecute.headers();
        ArrayList arrayList2 = new ArrayList();
        int size = headers.size();
        for (int i3 = 0; i3 < size; i3++) {
            String strName = headers.name(i3);
            String strValue = headers.value(i3);
            if (strName != null) {
                arrayList2.add(new C17152h(strName, strValue));
            }
        }
        ResponseBody responseBodyBody = responseExecute.body();
        if (responseBodyBody == null) {
            return new C17171g(responseExecute.code(), arrayList2);
        }
        return new C17171g(responseExecute.code(), arrayList2, responseBodyBody.contentLength() > 2147483647L ? -1 : (int) responseBodyBody.contentLength(), responseBodyBody.byteStream());
    }
}
