package org.apache.commons.p422io.output;

/* JADX INFO: loaded from: classes10.dex */
public class CountingOutputStream extends ProxyOutputStream {

    /* JADX INFO: renamed from: b */
    private long f185179b;

    @Override // org.apache.commons.p422io.output.ProxyOutputStream
    /* JADX INFO: renamed from: b */
    protected synchronized void mo162896b(int i3) {
        this.f185179b += (long) i3;
    }
}
