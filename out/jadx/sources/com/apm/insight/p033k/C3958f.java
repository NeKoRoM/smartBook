package com.apm.insight.p033k;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.apm.insight.k.f */
/* JADX INFO: loaded from: classes12.dex */
public class C3958f extends DataOutputStream {
    public C3958f(OutputStream outputStream) {
        super(outputStream);
    }

    /* JADX INFO: renamed from: a */
    public void m44855a() {
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
