package com.apm.insight.p033k;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.apm.insight.k.m */
/* JADX INFO: loaded from: classes14.dex */
public class C3965m extends GZIPOutputStream {
    public C3965m(OutputStream outputStream) {
        super(outputStream);
    }

    /* JADX INFO: renamed from: a */
    public void m44890a() {
        super.close();
    }

    /* JADX INFO: renamed from: b */
    public void m44891b() throws IOException {
        super.finish();
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.zip.GZIPOutputStream, java.util.zip.DeflaterOutputStream
    public void finish() {
    }
}
