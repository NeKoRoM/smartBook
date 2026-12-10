package com.applovin.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.base.Predicate;
import com.facebook.ads.AdError;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.applovin.impl.c6 */
/* JADX INFO: loaded from: classes13.dex */
public class C4239c6 extends AbstractC4121a2 implements InterfaceC4826pa {

    /* JADX INFO: renamed from: e */
    private final boolean f53536e;

    /* JADX INFO: renamed from: f */
    private final int f53537f;

    /* JADX INFO: renamed from: g */
    private final int f53538g;

    /* JADX INFO: renamed from: h */
    private final String f53539h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4826pa.f f53540i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC4826pa.f f53541j;

    /* JADX INFO: renamed from: k */
    private final boolean f53542k;

    /* JADX INFO: renamed from: l */
    private Predicate f53543l;

    /* JADX INFO: renamed from: m */
    private C4535k5 f53544m;

    /* JADX INFO: renamed from: n */
    private HttpURLConnection f53545n;

    /* JADX INFO: renamed from: o */
    private InputStream f53546o;

    /* JADX INFO: renamed from: p */
    private boolean f53547p;

    /* JADX INFO: renamed from: q */
    private int f53548q;

    /* JADX INFO: renamed from: r */
    private long f53549r;

    /* JADX INFO: renamed from: s */
    private long f53550s;

    /* JADX INFO: renamed from: com.applovin.impl.c6$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b implements InterfaceC4826pa.b {

        /* JADX INFO: renamed from: b */
        private InterfaceC5287xo f53552b;

        /* JADX INFO: renamed from: c */
        private Predicate f53553c;

        /* JADX INFO: renamed from: d */
        private String f53554d;

        /* JADX INFO: renamed from: g */
        private boolean f53557g;

        /* JADX INFO: renamed from: h */
        private boolean f53558h;

        /* JADX INFO: renamed from: a */
        private final InterfaceC4826pa.f f53551a = new InterfaceC4826pa.f();

        /* JADX INFO: renamed from: e */
        private int f53555e = 8000;

        /* JADX INFO: renamed from: f */
        private int f53556f = 8000;

        /* JADX INFO: renamed from: a */
        public b m46790a(String str) {
            this.f53554d = str;
            return this;
        }

        @Override // com.applovin.impl.InterfaceC4826pa.b, com.applovin.impl.InterfaceC4425h5.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4239c6 mo46791a() {
            C4239c6 c4239c6 = new C4239c6(this.f53554d, this.f53555e, this.f53556f, this.f53557g, this.f53551a, this.f53553c, this.f53558h);
            InterfaceC5287xo interfaceC5287xo = this.f53552b;
            if (interfaceC5287xo != null) {
                c4239c6.mo45733a(interfaceC5287xo);
            }
            return c4239c6;
        }
    }

    private C4239c6(String str, int i3, int i4, boolean z2, InterfaceC4826pa.f fVar, Predicate predicate, boolean z3) {
        super(true);
        this.f53539h = str;
        this.f53537f = i3;
        this.f53538g = i4;
        this.f53536e = z2;
        this.f53540i = fVar;
        this.f53543l = predicate;
        this.f53541j = new InterfaceC4826pa.f();
        this.f53542k = z3;
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m46781a(URL url, int i3, byte[] bArr, long j3, long j4, boolean z2, boolean z3, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM46789a = m46789a(url);
        httpURLConnectionM46789a.setConnectTimeout(this.f53537f);
        httpURLConnectionM46789a.setReadTimeout(this.f53538g);
        HashMap map2 = new HashMap();
        InterfaceC4826pa.f fVar = this.f53540i;
        if (fVar != null) {
            map2.putAll(fVar.m50659a());
        }
        map2.putAll(this.f53541j.m50659a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM46789a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM51211a = AbstractC4906ra.m51211a(j3, j4);
        if (strM51211a != null) {
            httpURLConnectionM46789a.setRequestProperty(Command.HTTP_HEADER_RANGE, strM51211a);
        }
        String str = this.f53539h;
        if (str != null) {
            httpURLConnectionM46789a.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM46789a.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnectionM46789a.setInstanceFollowRedirects(z3);
        httpURLConnectionM46789a.setDoOutput(bArr != null);
        httpURLConnectionM46789a.setRequestMethod(C4535k5.m49221a(i3));
        if (bArr != null) {
            httpURLConnectionM46789a.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionM46789a.connect();
            OutputStream outputStream = httpURLConnectionM46789a.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionM46789a.connect();
        }
        return httpURLConnectionM46789a;
    }

    /* JADX INFO: renamed from: a */
    private URL m46782a(URL url, String str, C4535k5 c4535k5) throws InterfaceC4826pa.c {
        if (str == null) {
            throw new InterfaceC4826pa.c("Null location redirect", c4535k5, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new InterfaceC4826pa.c("Unsupported protocol redirect: " + protocol, c4535k5, 2001, 1);
            }
            if (this.f53536e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new InterfaceC4826pa.c("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c4535k5, 2001, 1);
        } catch (MalformedURLException e3) {
            throw new InterfaceC4826pa.c(e3, c4535k5, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46783a(long j3, C4535k5 c4535k5) throws IOException {
        if (j3 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j3 > 0) {
            int i3 = ((InputStream) AbstractC5288xp.m53932a((Object) this.f53546o)).read(bArr, 0, (int) Math.min(j3, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterfaceC4826pa.c(new InterruptedIOException(), c4535k5, 2000, 1);
            }
            if (i3 == -1) {
                throw new InterfaceC4826pa.c(c4535k5, AdError.REMOTE_ADS_SERVICE_ERROR, 1);
            }
            j3 -= (long) i3;
            m45736d(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m46784a(HttpURLConnection httpURLConnection, long j3) {
        int i3;
        if (httpURLConnection == null || (i3 = AbstractC5288xp.f60487a) < 19 || i3 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j3 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j3 <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) AbstractC4198b1.m46363a(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m46785a(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: d */
    private HttpURLConnection m46786d(C4535k5 c4535k5) throws IOException {
        URL url = new URL(c4535k5.f55699a.toString());
        int i3 = c4535k5.f55701c;
        byte[] bArr = c4535k5.f55702d;
        long j3 = c4535k5.f55705g;
        long j4 = c4535k5.f55706h;
        boolean zM49224b = c4535k5.m49224b(1);
        if (!this.f53536e && !this.f53542k) {
            return m46781a(url, i3, bArr, j3, j4, zM49224b, true, c4535k5.f55703e);
        }
        int i4 = 0;
        URL urlM46782a = url;
        int i5 = i3;
        byte[] bArr2 = bArr;
        while (true) {
            int i6 = i4 + 1;
            if (i4 > 20) {
                throw new InterfaceC4826pa.c(new NoRouteToHostException("Too many redirects: " + i6), c4535k5, 2001, 1);
            }
            long j5 = j3;
            long j6 = j3;
            int i7 = i5;
            URL url2 = urlM46782a;
            long j7 = j4;
            HttpURLConnection httpURLConnectionM46781a = m46781a(urlM46782a, i5, bArr2, j5, j4, zM49224b, false, c4535k5.f55703e);
            int responseCode = httpURLConnectionM46781a.getResponseCode();
            String headerField = httpURLConnectionM46781a.getHeaderField(HttpHeaders.LOCATION);
            if ((i7 == 1 || i7 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM46781a.disconnect();
                urlM46782a = m46782a(url2, headerField, c4535k5);
                i5 = i7;
            } else {
                if (i7 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM46781a;
                }
                httpURLConnectionM46781a.disconnect();
                if (this.f53542k && responseCode == 302) {
                    i5 = i7;
                } else {
                    bArr2 = null;
                    i5 = 1;
                }
                urlM46782a = m46782a(url2, headerField, c4535k5);
            }
            i4 = i6;
            j3 = j6;
            j4 = j7;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m46787e(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f53549r;
        if (j3 != -1) {
            long j4 = j3 - this.f53550s;
            if (j4 == 0) {
                return -1;
            }
            i4 = (int) Math.min(i4, j4);
        }
        int i5 = ((InputStream) AbstractC5288xp.m53932a((Object) this.f53546o)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        this.f53550s += (long) i5;
        m45736d(i5);
        return i5;
    }

    /* JADX INFO: renamed from: h */
    private void m46788h() {
        HttpURLConnection httpURLConnection = this.f53545n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                AbstractC4791oc.m50446a("DefaultHttpDataSource", "Unexpected error while disconnecting", e3);
            }
            this.f53545n = null;
        }
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws InterfaceC4826pa.c {
        try {
            return m46787e(bArr, i3, i4);
        } catch (IOException e3) {
            throw InterfaceC4826pa.c.m50658a(e3, (C4535k5) AbstractC5288xp.m53932a(this.f53544m), 2);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws InterfaceC4826pa.c {
        byte[] bArrM53950a;
        this.f53544m = c4535k5;
        long j3 = 0;
        this.f53550s = 0L;
        this.f53549r = 0L;
        m45734b(c4535k5);
        try {
            HttpURLConnection httpURLConnectionM46786d = m46786d(c4535k5);
            this.f53545n = httpURLConnectionM46786d;
            this.f53548q = httpURLConnectionM46786d.getResponseCode();
            String responseMessage = httpURLConnectionM46786d.getResponseMessage();
            int i3 = this.f53548q;
            if (i3 < 200 || i3 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM46786d.getHeaderFields();
                if (this.f53548q == 416) {
                    if (c4535k5.f55705g == AbstractC4906ra.m51209a(httpURLConnectionM46786d.getHeaderField("Content-Range"))) {
                        this.f53547p = true;
                        m45735c(c4535k5);
                        long j4 = c4535k5.f55706h;
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM46786d.getErrorStream();
                try {
                    bArrM53950a = errorStream != null ? AbstractC5288xp.m53950a(errorStream) : AbstractC5288xp.f60492f;
                } catch (IOException unused) {
                    bArrM53950a = AbstractC5288xp.f60492f;
                }
                byte[] bArr = bArrM53950a;
                m46788h();
                throw new InterfaceC4826pa.e(this.f53548q, responseMessage, this.f53548q == 416 ? new C4462i5(AdError.REMOTE_ADS_SERVICE_ERROR) : null, headerFields, c4535k5, bArr);
            }
            String contentType = httpURLConnectionM46786d.getContentType();
            Predicate predicate = this.f53543l;
            if (predicate != null && !predicate.apply(contentType)) {
                m46788h();
                throw new InterfaceC4826pa.d(contentType, c4535k5);
            }
            if (this.f53548q == 200) {
                long j5 = c4535k5.f55705g;
                if (j5 != 0) {
                    j3 = j5;
                }
            }
            boolean zM46785a = m46785a(httpURLConnectionM46786d);
            if (zM46785a) {
                this.f53549r = c4535k5.f55706h;
            } else {
                long j6 = c4535k5.f55706h;
                if (j6 != -1) {
                    this.f53549r = j6;
                } else {
                    long jM51210a = AbstractC4906ra.m51210a(httpURLConnectionM46786d.getHeaderField("Content-Length"), httpURLConnectionM46786d.getHeaderField("Content-Range"));
                    this.f53549r = jM51210a != -1 ? jM51210a - j3 : -1L;
                }
            }
            try {
                this.f53546o = httpURLConnectionM46786d.getInputStream();
                if (zM46785a) {
                    this.f53546o = new GZIPInputStream(this.f53546o);
                }
                this.f53547p = true;
                m45735c(c4535k5);
                try {
                    m46783a(j3, c4535k5);
                    return this.f53549r;
                } catch (IOException e3) {
                    m46788h();
                    if (e3 instanceof InterfaceC4826pa.c) {
                        throw ((InterfaceC4826pa.c) e3);
                    }
                    throw new InterfaceC4826pa.c(e3, c4535k5, 2000, 1);
                }
            } catch (IOException e4) {
                m46788h();
                throw new InterfaceC4826pa.c(e4, c4535k5, 2000, 1);
            }
        } catch (IOException e5) {
            m46788h();
            throw InterfaceC4826pa.c.m50658a(e5, c4535k5, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    HttpURLConnection m46789a(URL url) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        HttpURLConnection httpURLConnection = this.f53545n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        try {
            InputStream inputStream = this.f53546o;
            if (inputStream != null) {
                long j3 = this.f53549r;
                long j4 = -1;
                if (j3 != -1) {
                    j4 = j3 - this.f53550s;
                }
                m46784a(this.f53545n, j4);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    throw new InterfaceC4826pa.c(e3, (C4535k5) AbstractC5288xp.m53932a(this.f53544m), 2000, 3);
                }
            }
            this.f53546o = null;
            m46788h();
            if (this.f53547p) {
                this.f53547p = false;
                m45738g();
            }
        } catch (Throwable th) {
            this.f53546o = null;
            m46788h();
            if (this.f53547p) {
                this.f53547p = false;
                m45738g();
            }
            throw th;
        }
    }

    @Override // com.applovin.impl.AbstractC4121a2, com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: e */
    public Map mo45737e() {
        HttpURLConnection httpURLConnection = this.f53545n;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }
}
