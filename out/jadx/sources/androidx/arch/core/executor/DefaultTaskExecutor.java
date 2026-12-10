package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class DefaultTaskExecutor extends TaskExecutor {

    /* JADX INFO: renamed from: a */
    private final Object f3617a = new Object();

    /* JADX INFO: renamed from: b */
    private final ExecutorService f3618b = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: androidx.arch.core.executor.DefaultTaskExecutor.1

        /* JADX INFO: renamed from: b */
        private final AtomicInteger f3620b = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f3620b.getAndIncrement());
            return thread;
        }
    });

    /* JADX INFO: renamed from: c */
    private volatile Handler f3619c;

    @RequiresApi
    private static class Api28Impl {
        /* JADX INFO: renamed from: a */
        public static Handler m1960a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Handler m1959e(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.m1960a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: a */
    public void mo1956a(Runnable runnable) {
        this.f3618b.execute(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo1957c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: d */
    public void mo1958d(Runnable runnable) {
        if (this.f3619c == null) {
            synchronized (this.f3617a) {
                try {
                    if (this.f3619c == null) {
                        this.f3619c = m1959e(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f3619c.post(runnable);
    }
}
