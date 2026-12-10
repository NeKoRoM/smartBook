package com.yandex.mobile.ads.impl;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes13.dex */
final class bl1 extends BufferedOutputStream {

    /* JADX INFO: renamed from: b */
    private boolean f150473b;

    public bl1(FileOutputStream fileOutputStream, int i3) {
        super(fileOutputStream, i3);
    }

    public bl1(OutputStream outputStream) {
        super(outputStream);
    }

    /* JADX INFO: renamed from: a */
    public final void m134532a(OutputStream outputStream) {
        if (!this.f150473b) {
            throw new IllegalStateException();
        }
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f150473b = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f150473b = true;
        flush();
        th = null;
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        if (th == null) {
            return;
        }
        int i3 = u12.f159069a;
        throw th;
    }
}
