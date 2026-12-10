package org.apache.commons.p422io.input;

/* JADX INFO: loaded from: classes9.dex */
public class MarkShieldInputStream extends ProxyInputStream {
    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i3) {
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw UnsupportedOperationExceptions.m162795c();
    }
}
