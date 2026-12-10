package com.mbridge.msdk.foundation.same.p258e;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.e.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C16414c {

    /* JADX INFO: renamed from: a */
    private static volatile ThreadPoolExecutor f123186a;

    /* JADX INFO: renamed from: a */
    private static int m112549a(int i3, String str) {
        try {
            int iM112986a = C16491ah.m112977a().m112986a(str, i3);
            return iM112986a <= 0 ? i3 : iM112986a;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return i3;
            }
            C16489af.m112967b("CommonTaskLoaderThreadPool", e3.getMessage());
            return i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor m112550a() {
        if (f123186a == null) {
            int iM112549a = m112549a(10, "c_t_l_t_p_c");
            int iM112549a2 = m112549a(50, "c_t_l_t_p_m");
            int iM112549a3 = m112549a(5, "c_t_l_t_p_t");
            int i3 = iM112549a2 < iM112549a ? iM112549a : iM112549a2;
            try {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor for core " + iM112549a + " max " + i3 + " timeout " + iM112549a3);
                }
                long j3 = iM112549a3;
                if (j3 <= 0) {
                    j3 = 1;
                }
                f123186a = new ThreadPoolExecutor(iM112549a, i3, j3, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        Thread thread = new Thread(runnable);
                        thread.setName("mb-task-loader-thread");
                        return thread;
                    }
                }, new ThreadPoolExecutor.DiscardPolicy());
                f123186a.allowCoreThreadTimeOut(true);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor failed ", e3);
                }
            }
        }
        if (f123186a == null) {
            int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
            f123186a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-task-loader-thread");
                    return thread;
                }
            }, new ThreadPoolExecutor.DiscardPolicy());
            f123186a.allowCoreThreadTimeOut(true);
        }
        return f123186a;
    }
}
