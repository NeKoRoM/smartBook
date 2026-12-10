package org.apache.commons.p422io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class CloseableURLConnection extends URLConnection implements AutoCloseable {

    /* JADX INFO: renamed from: b */
    private final URLConnection f184572b;

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f184572b.addRequestProperty(str, str2);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        IOUtils.m162260j(this.f184572b);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f184572b.connect();
    }

    public boolean equals(Object obj) {
        return this.f184572b.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f184572b.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f184572b.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        return this.f184572b.getContent();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) {
        return this.f184572b.getContent(clsArr);
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f184572b.getContentEncoding();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f184572b.getContentLength();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f184572b.getContentLengthLong();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f184572b.getContentType();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f184572b.getDate();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f184572b.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f184572b.getDoInput();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f184572b.getDoOutput();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f184572b.getExpiration();
    }

    @Override // java.net.URLConnection
    public String getHeaderField(int i3) {
        return this.f184572b.getHeaderField(i3);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f184572b.getHeaderField(str);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldDate(String str, long j3) {
        return this.f184572b.getHeaderFieldDate(str, j3);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i3) {
        return this.f184572b.getHeaderFieldInt(str, i3);
    }

    @Override // java.net.URLConnection
    public String getHeaderFieldKey(int i3) {
        return this.f184572b.getHeaderFieldKey(i3);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j3) {
        return this.f184572b.getHeaderFieldLong(str, j3);
    }

    @Override // java.net.URLConnection
    public Map getHeaderFields() {
        return this.f184572b.getHeaderFields();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f184572b.getIfModifiedSince();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return this.f184572b.getInputStream();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f184572b.getLastModified();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        return this.f184572b.getOutputStream();
    }

    @Override // java.net.URLConnection
    public Permission getPermission() {
        return this.f184572b.getPermission();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f184572b.getReadTimeout();
    }

    @Override // java.net.URLConnection
    public Map getRequestProperties() {
        return this.f184572b.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f184572b.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f184572b.getURL();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f184572b.getUseCaches();
    }

    public int hashCode() {
        return this.f184572b.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z2) {
        this.f184572b.setAllowUserInteraction(z2);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i3) {
        this.f184572b.setConnectTimeout(i3);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z2) {
        this.f184572b.setDefaultUseCaches(z2);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z2) {
        this.f184572b.setDoInput(z2);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z2) {
        this.f184572b.setDoOutput(z2);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j3) {
        this.f184572b.setIfModifiedSince(j3);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i3) {
        this.f184572b.setReadTimeout(i3);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f184572b.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z2) {
        this.f184572b.setUseCaches(z2);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f184572b.toString();
    }
}
