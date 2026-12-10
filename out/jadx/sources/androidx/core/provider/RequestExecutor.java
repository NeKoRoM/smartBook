package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
class RequestExecutor {

    /* JADX INFO: loaded from: classes2.dex */
    private static class DefaultThreadFactory implements ThreadFactory {

        /* JADX INFO: renamed from: b */
        private String f35748b;

        /* JADX INFO: renamed from: c */
        private int f35749c;

        /* JADX INFO: loaded from: classes14.dex */
        private static class ProcessPriorityThread extends Thread {

            /* JADX INFO: renamed from: b */
            private final int f35750b;

            ProcessPriorityThread(Runnable runnable, String str, int i3) {
                super(runnable, str);
                this.f35750b = i3;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f35750b);
                super.run();
            }
        }

        DefaultThreadFactory(String str, int i3) {
            this.f35748b = str;
            this.f35749c = i3;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new ProcessPriorityThread(runnable, this.f35748b, this.f35749c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class HandlerExecutor implements Executor {

        /* JADX INFO: renamed from: b */
        private final Handler f35751b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f35751b.post((Runnable) Preconditions.m27670h(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f35751b + " is shutting down");
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class ReplyRunnable<T> implements Runnable {

        /* JADX INFO: renamed from: b */
        private Callable f35752b;

        /* JADX INFO: renamed from: c */
        private Consumer f35753c;

        /* JADX INFO: renamed from: d */
        private Handler f35754d;

        ReplyRunnable(Handler handler, Callable callable, Consumer consumer) {
            this.f35752b = callable;
            this.f35753c = consumer;
            this.f35754d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            final Object objCall;
            try {
                objCall = this.f35752b.call();
            } catch (Exception unused) {
                objCall = null;
            }
            final Consumer consumer = this.f35753c;
            this.f35754d.post(new Runnable() { // from class: androidx.core.provider.RequestExecutor.ReplyRunnable.1
                @Override // java.lang.Runnable
                public void run() {
                    consumer.accept(objCall);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    static ThreadPoolExecutor m27540a(String str, int i3, int i4) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i4, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new DefaultThreadFactory(str, i3));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    static void m27541b(Executor executor, Callable callable, Consumer consumer) {
        executor.execute(new ReplyRunnable(CalleeHandler.m27492a(), callable, consumer));
    }

    /* JADX INFO: renamed from: c */
    static Object m27542c(ExecutorService executorService, Callable callable, int i3) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i3, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e3) {
            throw e3;
        } catch (ExecutionException e4) {
            throw new RuntimeException(e4);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
