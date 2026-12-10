package org.apache.commons.p422io.input;

/* JADX INFO: loaded from: classes10.dex */
public class CountingInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: b */
    private long f184932b;

    @Override // org.apache.commons.p422io.input.ProxyInputStream
    /* JADX INFO: renamed from: a */
    protected synchronized void mo162618a(int i3) {
        if (i3 != -1) {
            this.f184932b += (long) i3;
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j3) {
        long jSkip;
        jSkip = super.skip(j3);
        this.f184932b += jSkip;
        return jSkip;
    }
}
