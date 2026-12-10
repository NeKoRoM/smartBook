package com.mbridge.msdk.tracker.network.toolbox;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17152h;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.h */
/* JADX INFO: loaded from: classes8.dex */
public final class C17172h extends AbstractC17165a {

    /* JADX INFO: renamed from: a */
    private final b f125657a;

    /* JADX INFO: renamed from: b */
    private final SSLSocketFactory f125658b;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.h$a */
    /* JADX INFO: loaded from: classes12.dex */
    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: a */
        private final HttpURLConnection f125659a;

        a(HttpURLConnection httpURLConnection) {
            super(C17172h.m114750b(httpURLConnection));
            this.f125659a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.f125659a.disconnect();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.h$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b extends InterfaceC17177m {
    }

    public C17172h() {
        this(null);
    }

    private C17172h(b bVar) {
        this(bVar, null);
    }

    private C17172h(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f125657a = bVar;
        this.f125658b = sSLSocketFactory;
    }

    /* JADX INFO: renamed from: a */
    private static List<C17152h> m114747a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new C17152h(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m114748a(HttpURLConnection httpURLConnection, AbstractC17179u<?> abstractC17179u) throws IOException {
        byte[] bArrM114782p = abstractC17179u.m114782p();
        if (bArrM114782p != null) {
            m114749a(httpURLConnection, abstractC17179u, bArrM114782p);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114749a(HttpURLConnection httpURLConnection, AbstractC17179u<?> abstractC17179u, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", abstractC17179u.m114781o());
        }
        int length = bArr.length;
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static InputStream m114750b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    @Override // com.mbridge.msdk.tracker.network.toolbox.AbstractC17165a
    /* JADX INFO: renamed from: a */
    public final C17171g mo112845a(AbstractC17179u<?> abstractC17179u, Map<String, String> map) throws Throwable {
        SSLSocketFactory sSLSocketFactory;
        String strM114735a = abstractC17179u.m114775i() == 0 ? C17168d.m114735a(abstractC17179u.m114777k(), abstractC17179u) : abstractC17179u.m114777k();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(abstractC17179u.mo113933c());
        b bVar = this.f125657a;
        if (bVar != null) {
            String strM114754a = bVar.m114754a(strM114735a);
            if (strM114754a == null) {
                throw new IOException("URL blocked by rewriter: " + strM114735a);
            }
            strM114735a = strM114754a;
        }
        URL url = new URL(strM114735a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int iM114787u = abstractC17179u.m114787u();
        httpURLConnection.setConnectTimeout(iM114787u);
        httpURLConnection.setReadTimeout(iM114787u);
        boolean z2 = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (HttpRequest.DEFAULT_SCHEME.equals(url.getProtocol()) && (sSLSocketFactory = this.f125658b) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            switch (abstractC17179u.m114775i()) {
                case 0:
                    httpURLConnection.setRequestMethod(C13293am.f99294a);
                    break;
                case 1:
                    httpURLConnection.setRequestMethod(C13293am.f99295b);
                    m114748a(httpURLConnection, abstractC17179u);
                    break;
                case 2:
                    httpURLConnection.setRequestMethod("PUT");
                    m114748a(httpURLConnection, abstractC17179u);
                    break;
                case 3:
                    httpURLConnection.setRequestMethod("DELETE");
                    break;
                case 4:
                    httpURLConnection.setRequestMethod("HEAD");
                    break;
                case 5:
                    httpURLConnection.setRequestMethod("OPTIONS");
                    break;
                case 6:
                    httpURLConnection.setRequestMethod("TRACE");
                    break;
                case 7:
                    httpURLConnection.setRequestMethod("PATCH");
                    m114748a(httpURLConnection, abstractC17179u);
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (abstractC17179u.m114775i() == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                C17171g c17171g = new C17171g(responseCode, m114747a(httpURLConnection.getHeaderFields()));
                httpURLConnection.disconnect();
                return c17171g;
            }
            try {
                return new C17171g(responseCode, m114747a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new a(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z2 = true;
                if (!z2) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
