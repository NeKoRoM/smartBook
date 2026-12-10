package io.appmetrica.analytics.network.impl;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import io.appmetrica.analytics.network.internal.Call;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.network.impl.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C24679c implements Call {

    /* JADX INFO: renamed from: a */
    public final NetworkClient f166202a;

    /* JADX INFO: renamed from: b */
    public final Request f166203b;

    /* JADX INFO: renamed from: c */
    public final C24680d f166204c;

    public C24679c(@NotNull NetworkClient networkClient, @NotNull Request request) {
        this(networkClient, request, new C24680d());
    }

    @VisibleForTesting
    public C24679c(@NotNull NetworkClient networkClient, @NotNull Request request, @NotNull C24680d c24680d) {
        this.f166202a = networkClient;
        this.f166203b = request;
        this.f166204c = c24680d;
    }

    /* JADX INFO: renamed from: a */
    public final void m146043a(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        Iterator<T> it = this.f166203b.getHeaders().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Integer readTimeout = this.f166202a.getReadTimeout();
        if (readTimeout != null) {
            httpsURLConnection.setReadTimeout(readTimeout.intValue());
        }
        Integer connectTimeout = this.f166202a.getConnectTimeout();
        if (connectTimeout != null) {
            httpsURLConnection.setConnectTimeout(connectTimeout.intValue());
        }
        Boolean useCaches = this.f166202a.getUseCaches();
        if (useCaches != null) {
            httpsURLConnection.setUseCaches(useCaches.booleanValue());
        }
        Boolean instanceFollowRedirects = this.f166202a.getInstanceFollowRedirects();
        if (instanceFollowRedirects != null) {
            httpsURLConnection.setInstanceFollowRedirects(instanceFollowRedirects.booleanValue());
        }
        httpsURLConnection.setRequestMethod(this.f166203b.getMethod());
        SSLSocketFactory sslSocketFactory = this.f166202a.getSslSocketFactory();
        if (sslSocketFactory != null) {
            httpsURLConnection.setSSLSocketFactory(sslSocketFactory);
        }
    }

    @Override // io.appmetrica.analytics.network.internal.Call
    @NotNull
    public final Response execute() {
        Map<String, List<String>> headerFields;
        Throwable th;
        int responseCode;
        Throwable th2;
        byte[] bArr;
        byte[] bArrM146045a;
        int i3;
        Map<String, List<String>> map;
        boolean z2;
        try {
            C24680d c24680d = this.f166204c;
            String url = this.f166203b.getUrl();
            c24680d.getClass();
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(url).openConnection());
            HttpsURLConnection httpsURLConnection = uRLConnection instanceof HttpsURLConnection ? (HttpsURLConnection) uRLConnection : null;
            if (httpsURLConnection == null) {
                return new Response(new IllegalArgumentException("Connection created for " + this.f166203b.getUrl() + " does not represent https connection"));
            }
            byte[] bArrM146045a2 = new byte[0];
            byte[] bArr2 = new byte[0];
            try {
                m146043a(httpsURLConnection);
                if (Intrinsics.m151739e(this.f166203b.getMethod(), C13293am.f99295b)) {
                    httpsURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpsURLConnection.getOutputStream();
                    if (outputStream != null) {
                        try {
                            outputStream.write(this.f166203b.getBody());
                            outputStream.flush();
                            Unit unit = Unit.f175455a;
                            CloseableKt.m151481a(outputStream, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.m151481a(outputStream, th3);
                                throw th4;
                            }
                        }
                    }
                }
                responseCode = httpsURLConnection.getResponseCode();
                try {
                    headerFields = httpsURLConnection.getHeaderFields();
                    try {
                        bArrM146045a2 = AbstractC24681e.m146045a(this.f166202a.getMaxResponseSize(), new C24677a(httpsURLConnection));
                        th2 = null;
                        bArr = bArrM146045a2;
                        bArrM146045a = AbstractC24681e.m146045a(this.f166202a.getMaxResponseSize(), new C24678b(httpsURLConnection));
                        i3 = responseCode;
                        map = headerFields;
                        z2 = true;
                    } catch (Throwable th5) {
                        th = th5;
                        th2 = th;
                        bArr = bArrM146045a2;
                        bArrM146045a = bArr2;
                        i3 = responseCode;
                        map = headerFields;
                        z2 = false;
                    }
                } catch (Throwable th6) {
                    headerFields = null;
                    th = th6;
                }
            } catch (Throwable th7) {
                headerFields = null;
                th = th7;
                responseCode = 0;
            }
            try {
                httpsURLConnection.disconnect();
            } catch (Throwable unused) {
            }
            return new Response(z2, i3, bArr, bArrM146045a, map, th2);
        } catch (Throwable th8) {
            return new Response(th8);
        }
    }
}
