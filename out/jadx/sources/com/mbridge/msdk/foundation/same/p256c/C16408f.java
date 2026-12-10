package com.mbridge.msdk.foundation.same.p256c;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C16408f {

    /* JADX INFO: renamed from: a */
    private static ThreadPoolExecutor f123168a;

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m112535a() {
        if (f123168a == null) {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            f123168a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.c.f.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-image-loader-thread");
                    return thread;
                }
            }, new ThreadPoolExecutor.DiscardPolicy());
        }
        f123168a.allowCoreThreadTimeOut(true);
        return f123168a;
    }
}
