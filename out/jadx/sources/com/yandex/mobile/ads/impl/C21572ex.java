package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdError;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.ByteArrayOutputStream;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ex */
/* JADX INFO: loaded from: classes13.dex */
public class C21572ex extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final boolean f152164e;

    /* JADX INFO: renamed from: f */
    private final int f152165f;

    /* JADX INFO: renamed from: g */
    private final int f152166g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final String f152167h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final qd0 f152168i;

    /* JADX INFO: renamed from: j */
    private final qd0 f152169j;

    /* JADX INFO: renamed from: k */
    private final boolean f152170k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private vd1<String> f152171l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private HttpURLConnection f152172m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private InputStream f152173n;

    /* JADX INFO: renamed from: o */
    private boolean f152174o;

    /* JADX INFO: renamed from: p */
    private int f152175p;

    /* JADX INFO: renamed from: q */
    private long f152176q;

    /* JADX INFO: renamed from: r */
    private long f152177r;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ex$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a implements InterfaceC21568et.a {

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f152179b;

        /* JADX INFO: renamed from: a */
        private final qd0 f152178a = new qd0();

        /* JADX INFO: renamed from: c */
        private int f152180c = 8000;

        /* JADX INFO: renamed from: d */
        private int f152181d = 8000;

        @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC21568et mo135984a() {
            return new C21572ex(this.f152179b, this.f152180c, this.f152181d, this.f152178a);
        }

        /* JADX INFO: renamed from: b */
        public final a m136007b() {
            this.f152179b = null;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ex$b */
    /* JADX INFO: loaded from: classes12.dex */
    static class b extends n80<String, List<String>> {

        /* JADX INFO: renamed from: b */
        private final Map<String, List<String>> f152182b;

        public b(Map<String, List<String>> map) {
            this.f152182b = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m136008a(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m136009a(Map.Entry entry) {
            return entry.getKey() != null;
        }

        @Override // com.yandex.mobile.ads.impl.o80
        /* JADX INFO: renamed from: a */
        protected final Map mo136012a() {
            return this.f152182b;
        }

        @Override // com.yandex.mobile.ads.impl.n80
        /* JADX INFO: renamed from: b */
        protected final Map<String, List<String>> mo136013b() {
            return this.f152182b;
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        public final boolean containsKey(@Nullable Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(@Nullable Object obj) {
            Iterator it = (Iterator) ud1.m141394a(entrySet().iterator());
            if (obj == null) {
                while (it.hasNext()) {
                    if (((Map.Entry) it.next()).getValue() == null) {
                        return true;
                    }
                }
                return false;
            }
            while (it.hasNext()) {
                if (obj.equals(((Map.Entry) it.next()).getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        public final Set<Map.Entry<String, List<String>>> entrySet() {
            return cr1.m135055a(super.entrySet(), new vd1() { // from class: com.yandex.mobile.ads.impl.ek2
                @Override // com.yandex.mobile.ads.impl.vd1
                public final boolean apply(Object obj) {
                    return C21572ex.b.m136009a((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public final boolean equals(@Nullable Object obj) {
            return obj != null && m139078a(obj);
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        @Nullable
        public final Object get(@Nullable Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return m139079c();
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        public final boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        public final Set<String> keySet() {
            return cr1.m135055a(super.keySet(), new vd1() { // from class: com.yandex.mobile.ads.impl.dk2
                @Override // com.yandex.mobile.ads.impl.vd1
                public final boolean apply(Object obj) {
                    return C21572ex.b.m136008a((String) obj);
                }
            });
        }

        @Override // com.yandex.mobile.ads.impl.n80, java.util.Map
        public final int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    public C21572ex(@Nullable String str, int i3, int i4, @Nullable qd0 qd0Var) {
        super(true);
        this.f152167h = str;
        this.f152165f = i3;
        this.f152166g = i4;
        this.f152164e = false;
        this.f152168i = qd0Var;
        this.f152171l = null;
        this.f152169j = new qd0();
        this.f152170k = false;
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m136000a(URL url, int i3, @Nullable byte[] bArr, long j3, long j4, boolean z2, boolean z3, Map<String, String> map) throws IOException {
        String string;
        HttpURLConnection httpURLConnectionMo136006a = mo136006a(url);
        httpURLConnectionMo136006a.setConnectTimeout(this.f152165f);
        httpURLConnectionMo136006a.setReadTimeout(this.f152166g);
        HashMap map2 = new HashMap();
        qd0 qd0Var = this.f152168i;
        if (qd0Var != null) {
            map2.putAll(qd0Var.m140038a());
        }
        map2.putAll(this.f152169j.m140038a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionMo136006a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        int i4 = ce0.f150945c;
        if (j3 == 0 && j4 == -1) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder("bytes=");
            sb.append(j3);
            sb.append("-");
            if (j4 != -1) {
                sb.append((j3 + j4) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            httpURLConnectionMo136006a.setRequestProperty(Command.HTTP_HEADER_RANGE, string);
        }
        String str = this.f152167h;
        if (str != null) {
            httpURLConnectionMo136006a.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionMo136006a.setRequestProperty("Accept-Encoding", z2 ? "gzip" : "identity");
        httpURLConnectionMo136006a.setInstanceFollowRedirects(z3);
        httpURLConnectionMo136006a.setDoOutput(bArr != null);
        httpURLConnectionMo136006a.setRequestMethod(C21884jt.m137832a(i3));
        if (bArr != null) {
            httpURLConnectionMo136006a.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionMo136006a.connect();
            OutputStream outputStream = httpURLConnectionMo136006a.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionMo136006a.connect();
        }
        return httpURLConnectionMo136006a;
    }

    /* JADX INFO: renamed from: a */
    private URL m136001a(URL url, @Nullable String str) throws nd0 {
        if (str == null) {
            throw new nd0("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new nd0("Unsupported protocol redirect: " + protocol, 2001);
            }
            if (this.f152164e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new nd0("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e3) {
            throw new nd0(e3, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m136002a(long j3) throws IOException {
        if (j3 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j3 > 0) {
            int iMin = (int) Math.min(j3, 4096);
            InputStream inputStream = this.f152173n;
            int i3 = u12.f159069a;
            int i4 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new nd0(new InterruptedIOException(), 2000, 1);
            }
            if (i4 == -1) {
                throw new nd0(AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            j3 -= (long) i4;
            m137024c(i4);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m136003a(@Nullable HttpURLConnection httpURLConnection, long j3) {
        int i3;
        if (httpURLConnection == null || (i3 = u12.f159069a) < 19 || i3 > 20) {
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
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private HttpURLConnection m136004d(C21884jt c21884jt) throws IOException {
        c21884jt = c21884jt;
        URL url = new URL(c21884jt.f154280a.toString());
        int i3 = c21884jt.f154282c;
        byte[] bArr = c21884jt.f154283d;
        long j3 = c21884jt.f154285f;
        long j4 = c21884jt.f154286g;
        int i4 = 0;
        boolean z2 = (c21884jt.f154288i & 1) == 1;
        if (!this.f152164e && !this.f152170k) {
            return m136000a(url, i3, bArr, j3, j4, z2, true, c21884jt.f154284e);
        }
        URL urlM136001a = url;
        int i5 = i3;
        byte[] bArr2 = bArr;
        while (true) {
            int i6 = i4 + 1;
            if (i4 > 20) {
                throw new nd0(new NoRouteToHostException(C22550uc.m141386a("Too many redirects: ", i6)), 2001, 1);
            }
            Map<String, String> map = c21884jt.f154284e;
            int i7 = i5;
            i4 = i6;
            URL url2 = urlM136001a;
            j4 = j4;
            HttpURLConnection httpURLConnectionM136000a = m136000a(urlM136001a, i5, bArr2, j3, j4, z2, false, map);
            int responseCode = httpURLConnectionM136000a.getResponseCode();
            String headerField = httpURLConnectionM136000a.getHeaderField(HttpHeaders.LOCATION);
            if ((i7 == 1 || i7 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM136000a.disconnect();
                urlM136001a = m136001a(url2, headerField);
                i5 = i7;
            } else {
                if (i7 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM136000a;
                }
                httpURLConnectionM136000a.disconnect();
                if (this.f152170k && responseCode == 302) {
                    i5 = i7;
                } else {
                    bArr2 = null;
                    i5 = 1;
                }
                urlM136001a = m136001a(url2, headerField);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m136005f() {
        HttpURLConnection httpURLConnection = this.f152172m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                oo0.m139502a("DefaultHttpDataSource", "Unexpected error while disconnecting", e3);
            }
            this.f152172m = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws nd0 {
        long j3 = 0;
        this.f152177r = 0L;
        this.f152176q = 0L;
        m137023b(c21884jt);
        try {
            HttpURLConnection httpURLConnectionM136004d = m136004d(c21884jt);
            this.f152172m = httpURLConnectionM136004d;
            this.f152175p = httpURLConnectionM136004d.getResponseCode();
            httpURLConnectionM136004d.getResponseMessage();
            int i3 = this.f152175p;
            if (i3 < 200 || i3 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM136004d.getHeaderFields();
                if (this.f152175p == 416) {
                    if (c21884jt.f154285f == ce0.m134880a(httpURLConnectionM136004d.getHeaderField("Content-Range"))) {
                        this.f152174o = true;
                        m137025c(c21884jt);
                        long j4 = c21884jt.f154286g;
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM136004d.getErrorStream();
                try {
                    if (errorStream != null) {
                        int i4 = u12.f159069a;
                        byte[] bArr = new byte[4096];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i5 = errorStream.read(bArr);
                            if (i5 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i5);
                        }
                        byteArrayOutputStream.toByteArray();
                    } else {
                        int i6 = u12.f159069a;
                    }
                } catch (IOException unused) {
                    int i7 = u12.f159069a;
                }
                m136005f();
                throw new pd0(this.f152175p, this.f152175p == 416 ? new C21626ft(AdError.REMOTE_ADS_SERVICE_ERROR) : null, headerFields);
            }
            String contentType = httpURLConnectionM136004d.getContentType();
            vd1<String> vd1Var = this.f152171l;
            if (vd1Var != null && !vd1Var.apply(contentType)) {
                m136005f();
                throw new od0(contentType);
            }
            if (this.f152175p == 200) {
                long j5 = c21884jt.f154285f;
                if (j5 != 0) {
                    j3 = j5;
                }
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionM136004d.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                this.f152176q = c21884jt.f154286g;
            } else {
                long j6 = c21884jt.f154286g;
                if (j6 != -1) {
                    this.f152176q = j6;
                } else {
                    long jM134881a = ce0.m134881a(httpURLConnectionM136004d.getHeaderField("Content-Length"), httpURLConnectionM136004d.getHeaderField("Content-Range"));
                    this.f152176q = jM134881a != -1 ? jM134881a - j3 : -1L;
                }
            }
            try {
                this.f152173n = httpURLConnectionM136004d.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f152173n = new GZIPInputStream(this.f152173n);
                }
                this.f152174o = true;
                m137025c(c21884jt);
                try {
                    m136002a(j3);
                    return this.f152176q;
                } catch (IOException e3) {
                    m136005f();
                    if (e3 instanceof nd0) {
                        throw ((nd0) e3);
                    }
                    throw new nd0(e3, 2000, 1);
                }
            } catch (IOException e4) {
                m136005f();
                throw new nd0(e4, 2000, 1);
            }
        } catch (IOException e5) {
            m136005f();
            throw nd0.m139116a(e5, 1);
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public HttpURLConnection mo136006a(URL url) throws IOException {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws nd0 {
        try {
            InputStream inputStream = this.f152173n;
            if (inputStream != null) {
                long j3 = this.f152176q;
                long j4 = -1;
                if (j3 != -1) {
                    j4 = j3 - this.f152177r;
                }
                m136003a(this.f152172m, j4);
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    int i3 = u12.f159069a;
                    throw new nd0(e3, 2000, 3);
                }
            }
            this.f152173n = null;
            m136005f();
            if (this.f152174o) {
                this.f152174o = false;
                m137026e();
            }
        } catch (Throwable th) {
            this.f152173n = null;
            m136005f();
            if (this.f152174o) {
                this.f152174o = false;
                m137026e();
            }
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21736hi, com.yandex.mobile.ads.impl.InterfaceC21568et
    public final Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f152172m;
        return httpURLConnection == null ? zf0.m143544g() : new b(httpURLConnection.getHeaderFields());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f152172m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[Catch: IOException -> 0x001e, TRY_LEAVE, TryCatch #0 {IOException -> 0x001e, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0017, B:12:0x0020, B:15:0x002c), top: B:19:0x0004 }] */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws nd0 {
        int i5;
        if (i4 == 0) {
            return 0;
        }
        try {
            long j3 = this.f152176q;
            if (j3 != -1) {
                long j4 = j3 - this.f152177r;
                if (j4 != 0) {
                    i4 = (int) Math.min(i4, j4);
                    InputStream inputStream = this.f152173n;
                    int i6 = u12.f159069a;
                    i5 = inputStream.read(bArr, i3, i4);
                    if (i5 != -1) {
                        this.f152177r += (long) i5;
                        m137024c(i5);
                        return i5;
                    }
                }
            } else {
                InputStream inputStream2 = this.f152173n;
                int i7 = u12.f159069a;
                i5 = inputStream2.read(bArr, i3, i4);
                if (i5 != -1) {
                    this.f152177r += (long) i5;
                    m137024c(i5);
                    return i5;
                }
            }
            return -1;
        } catch (IOException e3) {
            int i8 = u12.f159069a;
            throw nd0.m139116a(e3, 2);
        }
    }
}
