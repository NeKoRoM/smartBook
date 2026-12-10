package androidx.media3.datasource;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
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
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* JADX INFO: renamed from: e */
    private final boolean f40112e;

    /* JADX INFO: renamed from: f */
    private final int f40113f;

    /* JADX INFO: renamed from: g */
    private final int f40114g;

    /* JADX INFO: renamed from: h */
    private final String f40115h;

    /* JADX INFO: renamed from: i */
    private final HttpDataSource.RequestProperties f40116i;

    /* JADX INFO: renamed from: j */
    private final HttpDataSource.RequestProperties f40117j;

    /* JADX INFO: renamed from: k */
    private final boolean f40118k;

    /* JADX INFO: renamed from: l */
    private Predicate f40119l;

    /* JADX INFO: renamed from: m */
    private DataSpec f40120m;

    /* JADX INFO: renamed from: n */
    private HttpURLConnection f40121n;

    /* JADX INFO: renamed from: o */
    private InputStream f40122o;

    /* JADX INFO: renamed from: p */
    private boolean f40123p;

    /* JADX INFO: renamed from: q */
    private int f40124q;

    /* JADX INFO: renamed from: r */
    private long f40125r;

    /* JADX INFO: renamed from: s */
    private long f40126s;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Factory implements HttpDataSource.Factory {

        /* JADX INFO: renamed from: b */
        private TransferListener f40128b;

        /* JADX INFO: renamed from: c */
        private Predicate f40129c;

        /* JADX INFO: renamed from: d */
        private String f40130d;

        /* JADX INFO: renamed from: g */
        private boolean f40133g;

        /* JADX INFO: renamed from: h */
        private boolean f40134h;

        /* JADX INFO: renamed from: a */
        private final HttpDataSource.RequestProperties f40127a = new HttpDataSource.RequestProperties();

        /* JADX INFO: renamed from: e */
        private int f40131e = 8000;

        /* JADX INFO: renamed from: f */
        private int f40132f = 8000;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultHttpDataSource createDataSource() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.f40130d, this.f40131e, this.f40132f, this.f40133g, this.f40127a, this.f40129c, this.f40134h);
            TransferListener transferListener = this.f40128b;
            if (transferListener != null) {
                defaultHttpDataSource.mo33107c(transferListener);
            }
            return defaultHttpDataSource;
        }

        /* JADX INFO: renamed from: b */
        public Factory m33162b(String str) {
            this.f40130d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    static class NullFilteringHeadersMap extends ForwardingMap<String, List<String>> {

        /* JADX INFO: renamed from: b */
        private final Map f40135b;

        public NullFilteringHeadersMap(Map map) {
            this.f40135b = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I */
        public static /* synthetic */ boolean m33165I(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L */
        public static /* synthetic */ boolean m33166L(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Map mo79608I() {
            return this.f40135b;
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
            return Sets.m80986d(super.entrySet(), new Predicate() { // from class: androidx.media3.datasource.c
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m33165I((Map.Entry) obj);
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
            return Sets.m80986d(super.keySet(), new Predicate() { // from class: androidx.media3.datasource.d
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultHttpDataSource.NullFilteringHeadersMap.m33166L((String) obj);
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
        this.f40115h = str;
        this.f40113f = i3;
        this.f40114g = i4;
        this.f40112e = z2;
        this.f40116i = requestProperties;
        this.f40119l = predicate;
        this.f40117j = new HttpDataSource.RequestProperties();
        this.f40118k = z3;
    }

    /* JADX INFO: renamed from: h */
    private void m33152h() {
        HttpURLConnection httpURLConnection = this.f40121n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                Log.m32762d("DefaultHttpDataSource", "Unexpected error while disconnecting", e3);
            }
            this.f40121n = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private URL m33153i(URL url, String str, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource.HttpDataSourceException("Unsupported protocol redirect: " + protocol, dataSpec, 2001, 1);
            }
            if (this.f40112e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", dataSpec, 2001, 1);
        } catch (MalformedURLException e3) {
            throw new HttpDataSource.HttpDataSourceException(e3, dataSpec, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m33154j(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: k */
    private HttpURLConnection m33155k(DataSpec dataSpec) throws IOException {
        URL url = new URL(dataSpec.f40074a.toString());
        int i3 = dataSpec.f40076c;
        byte[] bArr = dataSpec.f40077d;
        long j3 = dataSpec.f40080g;
        long j4 = dataSpec.f40081h;
        boolean zM33126d = dataSpec.m33126d(1);
        if (!this.f40112e && !this.f40118k) {
            return m33156l(url, i3, bArr, j3, j4, zM33126d, true, dataSpec.f40078e);
        }
        int i4 = 0;
        URL urlM33153i = url;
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
            URL url2 = urlM33153i;
            long j7 = j4;
            HttpURLConnection httpURLConnectionM33156l = m33156l(urlM33153i, i5, bArr2, j5, j4, zM33126d, false, dataSpec.f40078e);
            int responseCode = httpURLConnectionM33156l.getResponseCode();
            String headerField = httpURLConnectionM33156l.getHeaderField(HttpHeaders.LOCATION);
            if ((i7 == 1 || i7 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM33156l.disconnect();
                urlM33153i = m33153i(url2, headerField, dataSpec);
                i5 = i7;
            } else {
                if (i7 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM33156l;
                }
                httpURLConnectionM33156l.disconnect();
                if (this.f40118k && responseCode == 302) {
                    i5 = i7;
                } else {
                    bArr2 = null;
                    i5 = 1;
                }
                urlM33153i = m33153i(url2, headerField, dataSpec);
            }
            i4 = i6;
            j3 = j6;
            j4 = j7;
        }
    }

    /* JADX INFO: renamed from: l */
    private HttpURLConnection m33156l(URL url, int i3, byte[] bArr, long j3, long j4, boolean z2, boolean z3, Map map) throws IOException {
        HttpURLConnection httpURLConnectionM33160n = m33160n(url);
        httpURLConnectionM33160n.setConnectTimeout(this.f40113f);
        httpURLConnectionM33160n.setReadTimeout(this.f40114g);
        HashMap map2 = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f40116i;
        if (requestProperties != null) {
            map2.putAll(requestProperties.m33177a());
        }
        map2.putAll(this.f40117j.m33177a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM33160n.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM33178a = HttpUtil.m33178a(j3, j4);
        if (strM33178a != null) {
            httpURLConnectionM33160n.setRequestProperty(Command.HTTP_HEADER_RANGE, strM33178a);
        }
        String str = this.f40115h;
        if (str != null) {
            httpURLConnectionM33160n.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM33160n.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnectionM33160n.setInstanceFollowRedirects(z3);
        httpURLConnectionM33160n.setDoOutput(bArr != null);
        httpURLConnectionM33160n.setRequestMethod(DataSpec.m33123c(i3));
        if (bArr != null) {
            httpURLConnectionM33160n.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionM33160n.connect();
            OutputStream outputStream = httpURLConnectionM33160n.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionM33160n.connect();
        }
        return httpURLConnectionM33160n;
    }

    /* JADX INFO: renamed from: m */
    private static void m33157m(HttpURLConnection httpURLConnection, long j3) {
        int i3;
        if (httpURLConnection == null || (i3 = Util.f39943a) < 19 || i3 > 20) {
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
                Method declaredMethod = ((Class) Assertions.m32644e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    private int m33158o(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f40125r;
        if (j3 != -1) {
            long j4 = j3 - this.f40126s;
            if (j4 == 0) {
                return -1;
            }
            i4 = (int) Math.min(i4, j4);
        }
        int i5 = ((InputStream) Util.m32999i(this.f40122o)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        this.f40126s += (long) i5;
        m33113d(i5);
        return i5;
    }

    /* JADX INFO: renamed from: p */
    private void m33159p(long j3, DataSpec dataSpec) throws IOException {
        if (j3 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j3 > 0) {
            int i3 = ((InputStream) Util.m32999i(this.f40122o)).read(bArr, 0, (int) Math.min(j3, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), dataSpec, 2000, 1);
            }
            if (i3 == -1) {
                throw new HttpDataSource.HttpDataSourceException(dataSpec, AdError.REMOTE_ADS_SERVICE_ERROR, 1);
            }
            j3 -= (long) i3;
            m33113d(i3);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrM32995g1;
        this.f40120m = dataSpec;
        long j3 = 0;
        this.f40126s = 0L;
        this.f40125r = 0L;
        m33115f(dataSpec);
        try {
            HttpURLConnection httpURLConnectionM33155k = m33155k(dataSpec);
            this.f40121n = httpURLConnectionM33155k;
            this.f40124q = httpURLConnectionM33155k.getResponseCode();
            String responseMessage = httpURLConnectionM33155k.getResponseMessage();
            int i3 = this.f40124q;
            if (i3 < 200 || i3 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM33155k.getHeaderFields();
                if (this.f40124q == 416) {
                    if (dataSpec.f40080g == HttpUtil.m33180c(httpURLConnectionM33155k.getHeaderField("Content-Range"))) {
                        this.f40123p = true;
                        m33116g(dataSpec);
                        long j4 = dataSpec.f40081h;
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM33155k.getErrorStream();
                try {
                    bArrM32995g1 = errorStream != null ? Util.m32995g1(errorStream) : Util.f39948f;
                } catch (IOException unused) {
                    bArrM32995g1 = Util.f39948f;
                }
                byte[] bArr = bArrM32995g1;
                m33152h();
                throw new HttpDataSource.InvalidResponseCodeException(this.f40124q, responseMessage, this.f40124q == 416 ? new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionM33155k.getContentType();
            Predicate predicate = this.f40119l;
            if (predicate != null && !predicate.apply(contentType)) {
                m33152h();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f40124q == 200) {
                long j5 = dataSpec.f40080g;
                if (j5 != 0) {
                    j3 = j5;
                }
            }
            boolean zM33154j = m33154j(httpURLConnectionM33155k);
            if (zM33154j) {
                this.f40125r = dataSpec.f40081h;
            } else {
                long j6 = dataSpec.f40081h;
                if (j6 != -1) {
                    this.f40125r = j6;
                } else {
                    long jM33179b = HttpUtil.m33179b(httpURLConnectionM33155k.getHeaderField("Content-Length"), httpURLConnectionM33155k.getHeaderField("Content-Range"));
                    this.f40125r = jM33179b != -1 ? jM33179b - j3 : -1L;
                }
            }
            try {
                this.f40122o = httpURLConnectionM33155k.getInputStream();
                if (zM33154j) {
                    this.f40122o = new GZIPInputStream(this.f40122o);
                }
                this.f40123p = true;
                m33116g(dataSpec);
                try {
                    m33159p(j3, dataSpec);
                    return this.f40125r;
                } catch (IOException e3) {
                    m33152h();
                    if (e3 instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e3);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e3, dataSpec, 2000, 1);
                }
            } catch (IOException e4) {
                m33152h();
                throw new HttpDataSource.HttpDataSourceException(e4, dataSpec, 2000, 1);
            }
        } catch (IOException e5) {
            m33152h();
            throw HttpDataSource.HttpDataSourceException.m33176c(e5, dataSpec, 1);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        try {
            InputStream inputStream = this.f40122o;
            if (inputStream != null) {
                long j3 = this.f40125r;
                long j4 = -1;
                if (j3 != -1) {
                    j4 = j3 - this.f40126s;
                }
                m33157m(this.f40121n, j4);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    throw new HttpDataSource.HttpDataSourceException(e3, (DataSpec) Util.m32999i(this.f40120m), 2000, 3);
                }
            }
            this.f40122o = null;
            m33152h();
            if (this.f40123p) {
                this.f40123p = false;
                m33114e();
            }
        } catch (Throwable th) {
            this.f40122o = null;
            m33152h();
            if (this.f40123p) {
                this.f40123p = false;
                m33114e();
            }
            throw th;
        }
    }

    @Override // androidx.media3.datasource.BaseDataSource, androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f40121n;
        return httpURLConnection == null ? ImmutableMap.m80234p() : new NullFilteringHeadersMap(httpURLConnection.getHeaderFields());
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f40121n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: n */
    HttpURLConnection m33160n(URL url) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws HttpDataSource.HttpDataSourceException {
        try {
            return m33158o(bArr, i3, i4);
        } catch (IOException e3) {
            throw HttpDataSource.HttpDataSourceException.m33176c(e3, (DataSpec) Util.m32999i(this.f40120m), 2);
        }
    }
}
