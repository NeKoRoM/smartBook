package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes13.dex */
public class UnixLineEndingInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private boolean f185039b;

    /* JADX INFO: renamed from: c */
    private boolean f185040c;

    /* JADX INFO: renamed from: d */
    private boolean f185041d;

    /* JADX INFO: renamed from: f */
    private final InputStream f185042f;

    /* JADX INFO: renamed from: g */
    private final boolean f185043g;

    /* JADX INFO: renamed from: a */
    private int m162791a(boolean z2) {
        if (z2 || !this.f185043g || this.f185041d) {
            return -1;
        }
        this.f185041d = true;
        return 10;
    }

    /* JADX INFO: renamed from: b */
    private int m162792b() throws IOException {
        int i3 = this.f185042f.read();
        boolean z2 = i3 == -1;
        this.f185039b = z2;
        if (z2) {
            return i3;
        }
        this.f185040c = i3 == 13;
        this.f185041d = i3 == 10;
        return i3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f185042f.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        throw UnsupportedOperationExceptions.m162793a();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        boolean z2 = this.f185040c;
        if (this.f185039b) {
            return m162791a(z2);
        }
        int iM162792b = m162792b();
        if (this.f185039b) {
            return m162791a(z2);
        }
        if (this.f185040c) {
            return 10;
        }
        return (z2 && this.f185041d) ? read() : iM162792b;
    }
}
