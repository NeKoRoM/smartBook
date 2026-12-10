package com.google.firebase.perf.network;

import android.os.Build;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import com.json.C13293am;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Permission;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class InstrURLConnectionBase {

    /* JADX INFO: renamed from: f */
    private static final AndroidLogger f91570f = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final HttpURLConnection f91571a;

    /* JADX INFO: renamed from: b */
    private final NetworkRequestMetricBuilder f91572b;

    /* JADX INFO: renamed from: c */
    private long f91573c = -1;

    /* JADX INFO: renamed from: d */
    private long f91574d = -1;

    /* JADX INFO: renamed from: e */
    private final Timer f91575e;

    public InstrURLConnectionBase(HttpURLConnection httpURLConnection, Timer timer, NetworkRequestMetricBuilder networkRequestMetricBuilder) {
        this.f91571a = httpURLConnection;
        this.f91572b = networkRequestMetricBuilder;
        this.f91575e = timer;
        networkRequestMetricBuilder.m85828C(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: a0 */
    private void m85902a0() {
        if (this.f91573c == -1) {
            this.f91575e.m86090i();
            long jM86089g = this.f91575e.m86089g();
            this.f91573c = jM86089g;
            this.f91572b.m85839r(jM86089g);
        }
        String strM85908F = m85908F();
        if (strM85908F != null) {
            this.f91572b.m85835k(strM85908F);
        } else if (m85944o()) {
            this.f91572b.m85835k(C13293am.f99295b);
        } else {
            this.f91572b.m85835k(C13293am.f99294a);
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m85903A() {
        return this.f91571a.getInstanceFollowRedirects();
    }

    /* JADX INFO: renamed from: B */
    public long m85904B() {
        m85902a0();
        return this.f91571a.getLastModified();
    }

    /* JADX INFO: renamed from: C */
    public OutputStream m85905C() throws IOException {
        try {
            OutputStream outputStream = this.f91571a.getOutputStream();
            return outputStream != null ? new InstrHttpOutputStream(outputStream, this.f91572b, this.f91575e) : outputStream;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: D */
    public Permission m85906D() throws IOException {
        try {
            return this.f91571a.getPermission();
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: E */
    public int m85907E() {
        return this.f91571a.getReadTimeout();
    }

    /* JADX INFO: renamed from: F */
    public String m85908F() {
        return this.f91571a.getRequestMethod();
    }

    /* JADX INFO: renamed from: G */
    public Map m85909G() {
        return this.f91571a.getRequestProperties();
    }

    /* JADX INFO: renamed from: H */
    public String m85910H(String str) {
        return this.f91571a.getRequestProperty(str);
    }

    /* JADX INFO: renamed from: I */
    public int m85911I() throws IOException {
        m85902a0();
        if (this.f91574d == -1) {
            long jM86087e = this.f91575e.m86087e();
            this.f91574d = jM86087e;
            this.f91572b.m85827B(jM86087e);
        }
        try {
            int responseCode = this.f91571a.getResponseCode();
            this.f91572b.m85836l(responseCode);
            return responseCode;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: J */
    public String m85912J() throws IOException {
        m85902a0();
        if (this.f91574d == -1) {
            long jM86087e = this.f91575e.m86087e();
            this.f91574d = jM86087e;
            this.f91572b.m85827B(jM86087e);
        }
        try {
            String responseMessage = this.f91571a.getResponseMessage();
            this.f91572b.m85836l(this.f91571a.getResponseCode());
            return responseMessage;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: K */
    public URL m85913K() {
        return this.f91571a.getURL();
    }

    /* JADX INFO: renamed from: L */
    public boolean m85914L() {
        return this.f91571a.getUseCaches();
    }

    /* JADX INFO: renamed from: M */
    public void m85915M(boolean z2) {
        this.f91571a.setAllowUserInteraction(z2);
    }

    /* JADX INFO: renamed from: N */
    public void m85916N(int i3) {
        this.f91571a.setChunkedStreamingMode(i3);
    }

    /* JADX INFO: renamed from: O */
    public void m85917O(int i3) {
        this.f91571a.setConnectTimeout(i3);
    }

    /* JADX INFO: renamed from: P */
    public void m85918P(boolean z2) {
        this.f91571a.setDefaultUseCaches(z2);
    }

    /* JADX INFO: renamed from: Q */
    public void m85919Q(boolean z2) {
        this.f91571a.setDoInput(z2);
    }

    /* JADX INFO: renamed from: R */
    public void m85920R(boolean z2) {
        this.f91571a.setDoOutput(z2);
    }

    /* JADX INFO: renamed from: S */
    public void m85921S(int i3) {
        this.f91571a.setFixedLengthStreamingMode(i3);
    }

    /* JADX INFO: renamed from: T */
    public void m85922T(long j3) {
        this.f91571a.setFixedLengthStreamingMode(j3);
    }

    /* JADX INFO: renamed from: U */
    public void m85923U(long j3) {
        this.f91571a.setIfModifiedSince(j3);
    }

    /* JADX INFO: renamed from: V */
    public void m85924V(boolean z2) {
        this.f91571a.setInstanceFollowRedirects(z2);
    }

    /* JADX INFO: renamed from: W */
    public void m85925W(int i3) {
        this.f91571a.setReadTimeout(i3);
    }

    /* JADX INFO: renamed from: X */
    public void m85926X(String str) {
        this.f91571a.setRequestMethod(str);
    }

    /* JADX INFO: renamed from: Y */
    public void m85927Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f91572b.m85829D(str2);
        }
        this.f91571a.setRequestProperty(str, str2);
    }

    /* JADX INFO: renamed from: Z */
    public void m85928Z(boolean z2) {
        this.f91571a.setUseCaches(z2);
    }

    /* JADX INFO: renamed from: a */
    public void m85929a(String str, String str2) {
        this.f91571a.addRequestProperty(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m85930b() {
        if (this.f91573c == -1) {
            this.f91575e.m86090i();
            long jM86089g = this.f91575e.m86089g();
            this.f91573c = jM86089g;
            this.f91572b.m85839r(jM86089g);
        }
        try {
            this.f91571a.connect();
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m85931b0() {
        return this.f91571a.usingProxy();
    }

    /* JADX INFO: renamed from: c */
    public void m85932c() {
        this.f91572b.m85826A(this.f91575e.m86087e());
        this.f91572b.m85831c();
        this.f91571a.disconnect();
    }

    /* JADX INFO: renamed from: d */
    public boolean m85933d() {
        return this.f91571a.getAllowUserInteraction();
    }

    /* JADX INFO: renamed from: e */
    public int m85934e() {
        return this.f91571a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.f91571a.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public Object m85935f() throws IOException {
        m85902a0();
        this.f91572b.m85836l(this.f91571a.getResponseCode());
        try {
            Object content = this.f91571a.getContent();
            if (content instanceof InputStream) {
                this.f91572b.m85840t(this.f91571a.getContentType());
                return new InstrHttpInputStream((InputStream) content, this.f91572b, this.f91575e);
            }
            this.f91572b.m85840t(this.f91571a.getContentType());
            this.f91572b.m85841y(this.f91571a.getContentLength());
            this.f91572b.m85826A(this.f91575e.m86087e());
            this.f91572b.m85831c();
            return content;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: g */
    public Object m85936g(Class[] clsArr) throws IOException {
        m85902a0();
        this.f91572b.m85836l(this.f91571a.getResponseCode());
        try {
            Object content = this.f91571a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f91572b.m85840t(this.f91571a.getContentType());
                return new InstrHttpInputStream((InputStream) content, this.f91572b, this.f91575e);
            }
            this.f91572b.m85840t(this.f91571a.getContentType());
            this.f91572b.m85841y(this.f91571a.getContentLength());
            this.f91572b.m85826A(this.f91575e.m86087e());
            this.f91572b.m85831c();
            return content;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: h */
    public String m85937h() {
        m85902a0();
        return this.f91571a.getContentEncoding();
    }

    public int hashCode() {
        return this.f91571a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public int m85938i() {
        m85902a0();
        return this.f91571a.getContentLength();
    }

    /* JADX INFO: renamed from: j */
    public long m85939j() {
        m85902a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f91571a.getContentLengthLong();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public String m85940k() {
        m85902a0();
        return this.f91571a.getContentType();
    }

    /* JADX INFO: renamed from: l */
    public long m85941l() {
        m85902a0();
        return this.f91571a.getDate();
    }

    /* JADX INFO: renamed from: m */
    public boolean m85942m() {
        return this.f91571a.getDefaultUseCaches();
    }

    /* JADX INFO: renamed from: n */
    public boolean m85943n() {
        return this.f91571a.getDoInput();
    }

    /* JADX INFO: renamed from: o */
    public boolean m85944o() {
        return this.f91571a.getDoOutput();
    }

    /* JADX INFO: renamed from: p */
    public InputStream m85945p() {
        m85902a0();
        try {
            this.f91572b.m85836l(this.f91571a.getResponseCode());
        } catch (IOException unused) {
            f91570f.m85771a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f91571a.getErrorStream();
        return errorStream != null ? new InstrHttpInputStream(errorStream, this.f91572b, this.f91575e) : errorStream;
    }

    /* JADX INFO: renamed from: q */
    public long m85946q() {
        m85902a0();
        return this.f91571a.getExpiration();
    }

    /* JADX INFO: renamed from: r */
    public String m85947r(int i3) {
        m85902a0();
        return this.f91571a.getHeaderField(i3);
    }

    /* JADX INFO: renamed from: s */
    public String m85948s(String str) {
        m85902a0();
        return this.f91571a.getHeaderField(str);
    }

    /* JADX INFO: renamed from: t */
    public long m85949t(String str, long j3) {
        m85902a0();
        return this.f91571a.getHeaderFieldDate(str, j3);
    }

    public String toString() {
        return this.f91571a.toString();
    }

    /* JADX INFO: renamed from: u */
    public int m85950u(String str, int i3) {
        m85902a0();
        return this.f91571a.getHeaderFieldInt(str, i3);
    }

    /* JADX INFO: renamed from: v */
    public String m85951v(int i3) {
        m85902a0();
        return this.f91571a.getHeaderFieldKey(i3);
    }

    /* JADX INFO: renamed from: w */
    public long m85952w(String str, long j3) {
        m85902a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f91571a.getHeaderFieldLong(str, j3);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: x */
    public Map m85953x() {
        m85902a0();
        return this.f91571a.getHeaderFields();
    }

    /* JADX INFO: renamed from: y */
    public long m85954y() {
        return this.f91571a.getIfModifiedSince();
    }

    /* JADX INFO: renamed from: z */
    public InputStream m85955z() throws IOException {
        m85902a0();
        this.f91572b.m85836l(this.f91571a.getResponseCode());
        this.f91572b.m85840t(this.f91571a.getContentType());
        try {
            InputStream inputStream = this.f91571a.getInputStream();
            return inputStream != null ? new InstrHttpInputStream(inputStream, this.f91572b, this.f91575e) : inputStream;
        } catch (IOException e3) {
            this.f91572b.m85826A(this.f91575e.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91572b);
            throw e3;
        }
    }
}
