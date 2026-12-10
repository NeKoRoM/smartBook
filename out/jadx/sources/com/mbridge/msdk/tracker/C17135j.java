package com.mbridge.msdk.tracker;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.j */
/* JADX INFO: loaded from: classes6.dex */
final class C17135j {

    /* JADX INFO: renamed from: a */
    private final Executor f125507a;

    /* JADX INFO: renamed from: b */
    private final Executor f125508b;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.j$a */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Runnable f125511a;

        public a(Runnable runnable) {
            this.f125511a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C17195y.m114871a(this.f125511a)) {
                return;
            }
            try {
                this.f125511a.run();
            } catch (Exception e3) {
                if (C17126a.f125474a) {
                    Log.e("TrackManager", "execute error", e3);
                }
            }
        }
    }

    public C17135j() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f125507a = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.tracker.j.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeTrackThread");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
        this.f125508b = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.tracker.j.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeTrackDatabaseThread");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* JADX INFO: renamed from: a */
    public final void m114607a(Runnable runnable) {
        this.f125507a.execute(new a(runnable));
    }

    /* JADX INFO: renamed from: b */
    public final void m114608b(Runnable runnable) {
        this.f125508b.execute(new a(runnable));
    }
}
