package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Predicate;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* JADX INFO: renamed from: e */
    private final boolean f80096e;

    /* JADX INFO: renamed from: f */
    private final int f80097f;

    /* JADX INFO: renamed from: g */
    private final int f80098g;

    /* JADX INFO: renamed from: h */
    private final String f80099h;

    /* JADX INFO: renamed from: i */
    private final HttpDataSource.RequestProperties f80100i;

    /* JADX INFO: renamed from: j */
    private final HttpDataSource.RequestProperties f80101j;

    /* JADX INFO: renamed from: k */
    private final boolean f80102k;

    /* JADX INFO: renamed from: l */
    private Predicate f80103l;

    /* JADX INFO: renamed from: m */
    private DataSpec f80104m;

    /* JADX INFO: renamed from: n */
    private HttpURLConnection f80105n;

    /* JADX INFO: renamed from: o */
    private InputStream f80106o;

    /* JADX INFO: renamed from: p */
    private boolean f80107p;

    /* JADX INFO: renamed from: q */
    private int f80108q;

    /* JADX INFO: renamed from: r */
    private long f80109r;

    /* JADX INFO: renamed from: s */
    private long f80110s;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Factory implements HttpDataSource.Factory {

        /* JADX INFO: renamed from: b */
        private TransferListener f80112b;

        /* JADX INFO: renamed from: c */
        private Predicate f80113c;

        /* JADX INFO: renamed from: d */
        private String f80114d;

        /* JADX INFO: renamed from: g */
        private boolean f80117g;

        /* JADX INFO: renamed from: h */
        private boolean f80118h;

        /* JADX INFO: renamed from: a */
        private final HttpDataSource.RequestProperties f80111a = new HttpDataSource.RequestProperties();

        /* JADX INFO: renamed from: e */
        private int f80115e = 8000;

        /* JADX INFO: renamed from: f */
        private int f80116f = 8000;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultHttpDataSource createDataSource() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.f80114d, this.f80115e, this.f80116f, this.f80117g, this.f80111a, this.f80113c, this.f80118h);
            TransferListener transferListener = this.f80112b;
            if (transferListener != null) {
                defaultHttpDataSource.mo70780d(transferListener);
            }
            return defaultHttpDataSource;
        }

        /* JADX INFO: renamed from: b */
        public Factory m73335b(String str) {
            this.f80114d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    static class NullFilteringHeadersMap extends ForwardingMap<String, List<String>> {

        /* JADX INFO: renamed from: b */
        private final Map f80119b;

        public NullFilteringHeadersMap(Map map) {
            this.f80119b = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I */
        public static /* synthetic */ boolean m73338I(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L */
        public static /* synthetic */ boolean m73339L(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Map mo80088M() {
            return this.f80119b;
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean containsValue(Object obj) {
            return super.m80080C(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set entrySet() {
            return Sets.m80986d(super.entrySet(), new Predicate() { // from class: com.google.android.exoplayer2.upstream.g
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m73338I((Map.Entry) obj);
                }
            });
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m80081D(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public int hashCode() {
            return super.m80082E();
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set keySet() {
            return Sets.m80986d(super.keySet(), new Predicate() { // from class: com.google.android.exoplayer2.upstream.f
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m73339L((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private DefaultHttpDataSource(String str, int i3, int i4, boolean z2, HttpDataSource.RequestProperties requestProperties, Predicate predicate, boolean z3) {
        super(true);
        this.f80099h = str;
        this.f80097f = i3;
        this.f80098g = i4;
        this.f80096e = z2;
        this.f80100i = requestProperties;
        this.f80103l = predicate;
        this.f80101j = new HttpDataSource.RequestProperties();
        this.f80102k = z3;
    }

    /* JADX INFO: renamed from: m */
    private void m73325m() {
        HttpURLConnection httpURLConnection = this.f80105n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                Log.m73737d("DefaultHttpDataSource", "Unexpected error while disconnecting", e3);
            }
            this.f80105n = null;
        }
    }

    /* JADX INFO: renamed from: n */
    private URL m73326n(URL url, String str, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource.HttpDataSourceException("Unsupported protocol redirect: " + protocol, dataSpec, 2001, 1);
            }
            if (this.f80096e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", dataSpec, 2001, 1);
        } catch (MalformedURLException e3) {
            throw new HttpDataSource.HttpDataSourceException(e3, dataSpec, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: o */
    private static boolean m73327o(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: p */
    private HttpURLConnection m73328p(DataSpec dataSpec) throws IOException {
        URL url = new URL(dataSpec.f80035a.toString());
        int i3 = dataSpec.f80037c;
        byte[] bArr = dataSpec.f80038d;
        long j3 = dataSpec.f80041g;
        long j4 = dataSpec.f80042h;
        boolean zM73291d = dataSpec.m73291d(1);
        if (!this.f80096e && !this.f80102k) {
            return m73329q(url, i3, bArr, j3, j4, zM73291d, true, dataSpec.f80039e);
        }
        int i4 = 0;
        URL urlM73326n = url;
        int i5 = i3;
        byte[] bArr2 = bArr;
        while (true) {
            int i6 = i4 + 1;
            if (i4 > 20) {
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i6), dataSpec, 2001, 1);
            }
            long j5 = j3;
            long j6 = j3;
            int i7 = i5;
            URL url2 = urlM73326n;
            long j7 = j4;
            HttpURLConnection httpURLConnectionM73329q = m73329q(urlM73326n, i5, bArr2, j5, j4, zM73291d, false, dataSpec.f80039e);
            int responseCode = httpURLConnectionM73329q.getResponseCode();
            String headerField = httpURLConnectionM73329q.getHeaderField(HttpHeaders.LOCATION);
            if ((i7 == 1 || i7 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM73329q.disconnect();
                urlM73326n = m73326n(url2, headerField, dataSpec);
                i5 = i7;
            } else {
                if (i7 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM73329q;
                }
                httpURLConnectionM73329q.disconnect();
                if (this.f80102k && responseCode == 302) {
                    i5 = i7;
                } else {
                    bArr2 = null;
                    i5 = 1;
                }
                urlM73326n = m73326n(url2, headerField, dataSpec);
            }
            i4 = i6;
            j3 = j6;
            j4 = j7;
        }
    }

    /* JADX INFO: renamed from: q */
    private HttpURLConnection m73329q(URL url, int i3, byte[] bArr, long j3, long j4, boolean z2, boolean z3, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM73333s = m73333s(url);
        httpURLConnectionM73333s.setConnectTimeout(this.f80097f);
        httpURLConnectionM73333s.setReadTimeout(this.f80098g);
        HashMap map2 = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f80100i;
        if (requestProperties != null) {
            map2.putAll(requestProperties.m73353a());
        }
        map2.putAll(this.f80101j.m73353a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM73333s.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM73354a = HttpUtil.m73354a(j3, j4);
        if (strM73354a != null) {
            httpURLConnectionM73333s.setRequestProperty(Command.HTTP_HEADER_RANGE, strM73354a);
        }
        String str = this.f80099h;
        if (str != null) {
            httpURLConnectionM73333s.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM73333s.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnectionM73333s.setInstanceFollowRedirects(z3);
        httpURLConnectionM73333s.setDoOutput(bArr != null);
        httpURLConnectionM73333s.setRequestMethod(DataSpec.m73288c(i3));
        if (bArr != null) {
            httpURLConnectionM73333s.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionM73333s.connect();
            OutputStream outputStream = httpURLConnectionM73333s.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionM73333s.connect();
        }
        return httpURLConnectionM73333s;
    }

    /* JADX INFO: renamed from: r */
    private static void m73330r(HttpURLConnection httpURLConnection, long j3) {
        int i3;
        if (httpURLConnection == null || (i3 = Util.f80617a) < 19 || i3 > 20) {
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
                Method declaredMethod = ((Class) Assertions.m73586e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private int m73331t(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f80109r;
        if (j3 != -1) {
            long j4 = j3 - this.f80110s;
            if (j4 == 0) {
                return -1;
            }
            i4 = (int) Math.min(i4, j4);
        }
        int i5 = ((InputStream) Util.m74036j(this.f80106o)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        this.f80110s += (long) i5;
        m73213i(i5);
        return i5;
    }

    /* JADX INFO: renamed from: u */
    private void m73332u(long j3, DataSpec dataSpec) throws IOException {
        if (j3 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j3 > 0) {
            int i3 = ((InputStream) Util.m74036j(this.f80106o)).read(bArr, 0, (int) Math.min(j3, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), dataSpec, 2000, 1);
            }
            if (i3 == -1) {
                throw new HttpDataSource.HttpDataSourceException(dataSpec, AdError.REMOTE_ADS_SERVICE_ERROR, 1);
            }
            j3 -= (long) i3;
            m73213i(i3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrM74011a1;
        this.f80104m = dataSpec;
        long j3 = 0;
        this.f80110s = 0L;
        this.f80109r = 0L;
        m73215k(dataSpec);
        try {
            HttpURLConnection httpURLConnectionM73328p = m73328p(dataSpec);
            this.f80105n = httpURLConnectionM73328p;
            this.f80108q = httpURLConnectionM73328p.getResponseCode();
            String responseMessage = httpURLConnectionM73328p.getResponseMessage();
            int i3 = this.f80108q;
            if (i3 < 200 || i3 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM73328p.getHeaderFields();
                if (this.f80108q == 416) {
                    if (dataSpec.f80041g == HttpUtil.m73356c(httpURLConnectionM73328p.getHeaderField("Content-Range"))) {
                        this.f80107p = true;
                        m73216l(dataSpec);
                        long j4 = dataSpec.f80042h;
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM73328p.getErrorStream();
                try {
                    bArrM74011a1 = errorStream != null ? Util.m74011a1(errorStream) : Util.f80622f;
                } catch (IOException unused) {
                    bArrM74011a1 = Util.f80622f;
                }
                byte[] bArr = bArrM74011a1;
                m73325m();
                throw new HttpDataSource.InvalidResponseCodeException(this.f80108q, responseMessage, this.f80108q == 416 ? new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionM73328p.getContentType();
            Predicate predicate = this.f80103l;
            if (predicate != null && !predicate.apply(contentType)) {
                m73325m();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f80108q == 200) {
                long j5 = dataSpec.f80041g;
                if (j5 != 0) {
                    j3 = j5;
                }
            }
            boolean zM73327o = m73327o(httpURLConnectionM73328p);
            if (zM73327o) {
                this.f80109r = dataSpec.f80042h;
            } else {
                long j6 = dataSpec.f80042h;
                if (j6 != -1) {
                    this.f80109r = j6;
                } else {
                    long jM73355b = HttpUtil.m73355b(httpURLConnectionM73328p.getHeaderField("Content-Length"), httpURLConnectionM73328p.getHeaderField("Content-Range"));
                    this.f80109r = jM73355b != -1 ? jM73355b - j3 : -1L;
                }
            }
            try {
                this.f80106o = httpURLConnectionM73328p.getInputStream();
                if (zM73327o) {
                    this.f80106o = new GZIPInputStream(this.f80106o);
                }
                this.f80107p = true;
                m73216l(dataSpec);
                try {
                    m73332u(j3, dataSpec);
                    return this.f80109r;
                } catch (IOException e3) {
                    m73325m();
                    if (e3 instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e3);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e3, dataSpec, 2000, 1);
                }
            } catch (IOException e4) {
                m73325m();
                throw new HttpDataSource.HttpDataSourceException(e4, dataSpec, 2000, 1);
            }
        } catch (IOException e5) {
            m73325m();
            throw HttpDataSource.HttpDataSourceException.m73352c(e5, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        try {
            InputStream inputStream = this.f80106o;
            if (inputStream != null) {
                long j3 = this.f80109r;
                long j4 = -1;
                if (j3 != -1) {
                    j4 = j3 - this.f80110s;
                }
                m73330r(this.f80105n, j4);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    throw new HttpDataSource.HttpDataSourceException(e3, (DataSpec) Util.m74036j(this.f80104m), 2000, 3);
                }
            }
            this.f80106o = null;
            m73325m();
            if (this.f80107p) {
                this.f80107p = false;
                m73214j();
            }
        } catch (Throwable th) {
            this.f80106o = null;
            m73325m();
            if (this.f80107p) {
                this.f80107p = false;
                m73214j();
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BaseDataSource, com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f80105n;
        return httpURLConnection == null ? ImmutableMap.m80234p() : new NullFilteringHeadersMap(httpURLConnection.getHeaderFields());
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f80105n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws HttpDataSource.HttpDataSourceException {
        try {
            return m73331t(bArr, i3, i4);
        } catch (IOException e3) {
            throw HttpDataSource.HttpDataSourceException.m73352c(e3, (DataSpec) Util.m74036j(this.f80104m), 2);
        }
    }

    /* JADX INFO: renamed from: s */
    HttpURLConnection m73333s(URL url) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }
}
