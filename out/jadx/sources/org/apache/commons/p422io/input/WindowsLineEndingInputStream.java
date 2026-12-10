package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes14.dex */
public class WindowsLineEndingInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private boolean f185056b;

    /* JADX INFO: renamed from: c */
    private boolean f185057c;

    /* JADX INFO: renamed from: d */
    private boolean f185058d;

    /* JADX INFO: renamed from: f */
    private final InputStream f185059f;

    /* JADX INFO: renamed from: g */
    private boolean f185060g;

    /* JADX INFO: renamed from: h */
    private final boolean f185061h;

    /* JADX INFO: renamed from: a */
    private int m162802a() {
        if (!this.f185061h) {
            return -1;
        }
        boolean z2 = this.f185058d;
        if (!z2 && !this.f185057c) {
            this.f185057c = true;
            return 13;
        }
        if (z2) {
            return -1;
        }
        this.f185057c = false;
        this.f185058d = true;
        return 10;
    }

    /* JADX INFO: renamed from: b */
    private int m162803b() throws IOException {
        int i3 = this.f185059f.read();
        boolean z2 = i3 == -1;
        this.f185056b = z2;
        if (z2) {
            return i3;
        }
        this.f185057c = i3 == 13;
        this.f185058d = i3 == 10;
        return i3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f185059f.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        throw UnsupportedOperationExceptions.m162793a();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f185056b) {
            return m162802a();
        }
        if (this.f185060g) {
            this.f185060g = false;
            return 10;
        }
        boolean z2 = this.f185057c;
        int iM162803b = m162803b();
        if (this.f185056b) {
            return m162802a();
        }
        if (iM162803b != 10 || z2) {
            return iM162803b;
        }
        this.f185060g = true;
        return 13;
    }
}
