package com.yandex.mobile.ads.impl;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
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

/* JADX INFO: loaded from: classes4.dex */
public final class ee0 extends AbstractC22006li {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21540b f151919a;

    /* JADX INFO: renamed from: b */
    private final SSLSocketFactory f151920b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee0$a */
    /* JADX INFO: loaded from: classes2.dex */
    static class C21539a extends FilterInputStream {

        /* JADX INFO: renamed from: b */
        private final HttpURLConnection f151921b;

        C21539a(HttpURLConnection httpURLConnection) {
            super(ee0.m135777a(httpURLConnection));
            this.f151921b = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.f151921b.disconnect();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC21540b extends j12 {
    }

    public ee0(InterfaceC21540b interfaceC21540b, SSLSocketFactory sSLSocketFactory) {
        this.f151919a = interfaceC21540b;
        this.f151920b = sSLSocketFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static InputStream m135777a(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    static ArrayList m135778a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new hb0((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    static void m135779a(kj1 kj1Var, HttpURLConnection httpURLConnection) throws C21478dg, IOException {
        switch (kj1Var.m138251f()) {
            case -1:
                return;
            case 0:
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                return;
            case 1:
                httpURLConnection.setRequestMethod(C13293am.f99295b);
                byte[] bArrMo138247b = kj1Var.mo138247b();
                if (bArrMo138247b != null) {
                    m135780a(httpURLConnection, kj1Var, bArrMo138247b);
                    return;
                }
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                byte[] bArrMo138247b2 = kj1Var.mo138247b();
                if (bArrMo138247b2 != null) {
                    m135780a(httpURLConnection, kj1Var, bArrMo138247b2);
                    return;
                }
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                byte[] bArrMo138247b3 = kj1Var.mo138247b();
                if (bArrMo138247b3 != null) {
                    m135780a(httpURLConnection, kj1Var, bArrMo138247b3);
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m135780a(HttpURLConnection httpURLConnection, kj1 kj1Var, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22006li
    /* JADX INFO: renamed from: a */
    public final xd0 mo133932a(kj1<?> kj1Var, Map<String, String> map) throws Throwable {
        SSLSocketFactory sSLSocketFactory;
        String strMo138256l = kj1Var.mo138256l();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(kj1Var.mo135231e());
        InterfaceC21540b interfaceC21540b = this.f151919a;
        if (interfaceC21540b != null) {
            String strMo134659a = interfaceC21540b.mo134659a(strMo138256l);
            if (strMo134659a == null) {
                throw new IOException("URL blocked by rewriter: " + strMo138256l);
            }
            strMo138256l = strMo134659a;
        }
        URL url = new URL(strMo138256l);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int iM138254j = kj1Var.m138254j();
        httpURLConnection.setConnectTimeout(iM138254j);
        httpURLConnection.setReadTimeout(iM138254j);
        boolean z2 = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (HttpRequest.DEFAULT_SCHEME.equals(url.getProtocol()) && (sSLSocketFactory = this.f151920b) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            m135779a(kj1Var, httpURLConnection);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (kj1Var.m138251f() == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                xd0 xd0Var = new xd0(responseCode, m135778a(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return xd0Var;
            }
            try {
                return new xd0(responseCode, m135778a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new C21539a(httpURLConnection));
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
