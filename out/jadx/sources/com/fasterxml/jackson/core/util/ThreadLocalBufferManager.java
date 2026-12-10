package com.fasterxml.jackson.core.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
class ThreadLocalBufferManager {

    /* JADX INFO: renamed from: a */
    private final Object f69972a = new Object();

    /* JADX INFO: renamed from: b */
    private final Map f69973b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private final ReferenceQueue f69974c = new ReferenceQueue();

    private static final class ThreadLocalBufferManagerHolder {

        /* JADX INFO: renamed from: a */
        static final ThreadLocalBufferManager f69975a = new ThreadLocalBufferManager();
    }

    ThreadLocalBufferManager() {
    }

    /* JADX INFO: renamed from: a */
    public static ThreadLocalBufferManager m62850a() {
        return ThreadLocalBufferManagerHolder.f69975a;
    }

    /* JADX INFO: renamed from: b */
    private void m62851b() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f69974c.poll();
            if (softReference == null) {
                return;
            } else {
                this.f69973b.remove(softReference);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public SoftReference m62852c(BufferRecycler bufferRecycler) {
        SoftReference softReference = new SoftReference(bufferRecycler, this.f69974c);
        this.f69973b.put(softReference, Boolean.TRUE);
        m62851b();
        return softReference;
    }
}
