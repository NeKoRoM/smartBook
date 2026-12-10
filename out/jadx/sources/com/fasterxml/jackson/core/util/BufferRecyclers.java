package com.fasterxml.jackson.core.util;

import com.json.mediationsdk.metadata.C13781a;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes6.dex */
public class BufferRecyclers {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocalBufferManager f69919a;

    /* JADX INFO: renamed from: b */
    protected static final ThreadLocal f69920b;

    static {
        boolean zEquals;
        try {
            zEquals = C13781a.f101796g.equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        f69919a = zEquals ? ThreadLocalBufferManager.m62850a() : null;
        f69920b = new ThreadLocal();
    }

    /* JADX INFO: renamed from: a */
    public static BufferRecycler m62787a() {
        ThreadLocal threadLocal = f69920b;
        SoftReference softReference = (SoftReference) threadLocal.get();
        BufferRecycler bufferRecycler = softReference == null ? null : (BufferRecycler) softReference.get();
        if (bufferRecycler == null) {
            bufferRecycler = new BufferRecycler();
            ThreadLocalBufferManager threadLocalBufferManager = f69919a;
            threadLocal.set(threadLocalBufferManager != null ? threadLocalBufferManager.m62852c(bufferRecycler) : new SoftReference(bufferRecycler));
        }
        return bufferRecycler;
    }
}
