package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C16520r {

    /* JADX INFO: renamed from: a */
    static volatile Executor f123640a;

    /* JADX INFO: renamed from: b */
    static FastKV.InterfaceC16474b f123641b = new FastKV.InterfaceC16474b() { // from class: com.mbridge.msdk.foundation.tools.r.1
        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16474b
        /* JADX INFO: renamed from: a */
        public final void mo112859a(String str, Exception exc) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("FastKVConfig", str, exc);
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16474b
        /* JADX INFO: renamed from: a */
        public final void mo112860a(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112969c("FastKVConfig", str + " " + str2);
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC16474b
        /* JADX INFO: renamed from: b */
        public final void mo112861b(String str, Exception exc) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112970c("FastKVConfig", str, exc);
            }
        }
    };

    private C16520r() {
    }

    /* JADX INFO: renamed from: a */
    static Executor m113168a() {
        if (f123640a == null) {
            synchronized (C16520r.class) {
                try {
                    if (f123640a == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 10L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.tools.r.2
                            @Override // java.util.concurrent.ThreadFactory
                            public final Thread newThread(Runnable runnable) {
                                return new Thread(runnable, "mb-sp-handler");
                            }
                        }, new ThreadPoolExecutor.DiscardPolicy());
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        f123640a = threadPoolExecutor;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123640a;
    }
}
