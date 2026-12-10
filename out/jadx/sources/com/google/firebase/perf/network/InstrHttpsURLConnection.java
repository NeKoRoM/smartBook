package com.google.firebase.perf.network;

import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes11.dex */
public final class InstrHttpsURLConnection extends HttpsURLConnection {

    /* JADX INFO: renamed from: a */
    private final InstrURLConnectionBase f91568a;

    /* JADX INFO: renamed from: b */
    private final HttpsURLConnection f91569b;

    InstrHttpsURLConnection(HttpsURLConnection httpsURLConnection, Timer timer, NetworkRequestMetricBuilder networkRequestMetricBuilder) {
        super(httpsURLConnection.getURL());
        this.f91569b = httpsURLConnection;
        this.f91568a = new InstrURLConnectionBase(httpsURLConnection, timer, networkRequestMetricBuilder);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f91568a.m85929a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() {
        this.f91568a.m85930b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f91568a.m85932c();
    }

    public boolean equals(Object obj) {
        return this.f91568a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f91568a.m85933d();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.f91569b.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f91568a.m85934e();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        return this.f91568a.m85935f();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) {
        return this.f91568a.m85936g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f91568a.m85937h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f91568a.m85938i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f91568a.m85939j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f91568a.m85940k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f91568a.m85941l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f91568a.m85942m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f91568a.m85943n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f91568a.m85944o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f91568a.m85945p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f91568a.m85946q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i3) {
        return this.f91568a.m85947r(i3);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f91568a.m85948s(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j3) {
        return this.f91568a.m85949t(str, j3);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i3) {
        return this.f91568a.m85950u(str, i3);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i3) {
        return this.f91568a.m85951v(i3);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j3) {
        return this.f91568a.m85952w(str, j3);
    }

    @Override // java.net.URLConnection
    public Map getHeaderFields() {
        return this.f91568a.m85953x();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.f91569b.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f91568a.m85954y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return this.f91568a.m85955z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f91568a.m85903A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f91568a.m85904B();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.f91569b.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.f91569b.getLocalPrincipal();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        return this.f91568a.m85905C();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() {
        return this.f91569b.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return this.f91568a.m85906D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f91568a.m85907E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f91568a.m85908F();
    }

    @Override // java.net.URLConnection
    public Map getRequestProperties() {
        return this.f91568a.m85909G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f91568a.m85910H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        return this.f91568a.m85911I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() {
        return this.f91568a.m85912J();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.f91569b.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() {
        return this.f91569b.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f91568a.m85913K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f91568a.m85914L();
    }

    public int hashCode() {
        return this.f91568a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z2) {
        this.f91568a.m85915M(z2);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i3) {
        this.f91568a.m85916N(i3);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i3) {
        this.f91568a.m85917O(i3);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z2) {
        this.f91568a.m85918P(z2);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z2) {
        this.f91568a.m85919Q(z2);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z2) {
        this.f91568a.m85920R(z2);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i3) {
        this.f91568a.m85921S(i3);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j3) {
        this.f91568a.m85922T(j3);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f91569b.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j3) {
        this.f91568a.m85923U(j3);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z2) {
        this.f91568a.m85924V(z2);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i3) {
        this.f91568a.m85925W(i3);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
        this.f91568a.m85926X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f91568a.m85927Y(str, str2);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f91569b.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z2) {
        this.f91568a.m85928Z(z2);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f91568a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f91568a.m85931b0();
    }
}
