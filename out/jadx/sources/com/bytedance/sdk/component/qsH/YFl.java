package com.bytedance.sdk.component.qsH;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.YoT;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
class YFl extends ThreadPoolExecutor {
    private String YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C28284YFl {
        private RejectedExecutionHandler qsH;
        private String YFl = "io";

        /* JADX INFO: renamed from: Sg */
        private int f64575Sg = 1;

        /* JADX INFO: renamed from: tN */
        private long f64576tN = 30;
        private TimeUnit AlY = TimeUnit.SECONDS;

        /* JADX INFO: renamed from: wN */
        private int f64578wN = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: vc */
        private BlockingQueue<Runnable> f64577vc = null;
        private ThreadFactory DSW = null;
        private int NjR = 5;

        /* JADX INFO: renamed from: Sg */
        public C28284YFl m57415Sg(int i3) {
            this.NjR = i3;
            return this;
        }

        public C28284YFl YFl(int i3) {
            this.f64575Sg = i3;
            return this;
        }

        public C28284YFl YFl(long j3) {
            this.f64576tN = j3;
            return this;
        }

        public C28284YFl YFl(String str) {
            this.YFl = str;
            return this;
        }

        public C28284YFl YFl(BlockingQueue<Runnable> blockingQueue) {
            this.f64577vc = blockingQueue;
            return this;
        }

        public C28284YFl YFl(RejectedExecutionHandler rejectedExecutionHandler) {
            this.qsH = rejectedExecutionHandler;
            return this;
        }

        public C28284YFl YFl(ThreadFactory threadFactory) {
            this.DSW = threadFactory;
            return this;
        }

        public C28284YFl YFl(TimeUnit timeUnit) {
            this.AlY = timeUnit;
            return this;
        }

        public YFl YFl() {
            if (this.DSW == null) {
                this.DSW = C6120wN.YFl().createThreadFactory(this.NjR, this.YFl);
            }
            if (this.qsH == null) {
                this.qsH = C6119vc.qsH();
            }
            if (this.f64577vc == null) {
                this.f64577vc = new LinkedBlockingQueue();
            }
            return new YFl(this.YFl, this.f64575Sg, this.f64578wN, this.f64576tN, this.AlY, this.f64577vc, this.DSW, this.qsH);
        }
    }

    public YFl(String str, int i3, int i4, long j3, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i3, i4, j3, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.YFl = str;
    }

    private void YFl(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e3) {
            YFl(runnable, e3);
        } catch (Throwable th) {
            YFl(runnable, th);
        }
    }

    private void YFl(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        YFl(runnable, (Throwable) outOfMemoryError);
    }

    private void YFl(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                YoT.YFl("", "try exc failed", th2);
            }
        }
    }

    private void YFl(BlockingQueue<Runnable> blockingQueue, int i3) {
        if (getCorePoolSize() == i3 || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i3);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    private void YFl(BlockingQueue<Runnable> blockingQueue, int i3, int i4) {
        if (getCorePoolSize() == i3 || blockingQueue == null || blockingQueue.size() < i4) {
            return;
        }
        try {
            setCorePoolSize(i3);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    public String YFl() {
        return this.YFl;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!C6119vc.DSW() || TextUtils.isEmpty(this.YFl) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.YFl;
        str.hashCode();
        switch (str) {
            case "io":
                YFl(queue, 2);
                break;
            case "log":
                YFl(queue, 4);
                break;
            case "aidl":
                YFl(queue, 2);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof qsH) {
            YFl(new RunnableC6106Sg((qsH) runnable, this));
        } else {
            YFl(new RunnableC6106Sg(new qsH("unknown") { // from class: com.bytedance.sdk.component.qsH.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!C6119vc.DSW() || TextUtils.isEmpty(this.YFl) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.YFl;
        str.hashCode();
        switch (str) {
            case "io":
                YFl(queue, C6119vc.YFl + 2, getCorePoolSize() * 2);
                break;
            case "log":
                YFl(queue, 8, 8);
                break;
            case "aidl":
                YFl(queue, 5, 5);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.YFl) || "aidl".equals(this.YFl)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return ("io".equals(this.YFl) || "aidl".equals(this.YFl)) ? Collections.emptyList() : super.shutdownNow();
    }
}
