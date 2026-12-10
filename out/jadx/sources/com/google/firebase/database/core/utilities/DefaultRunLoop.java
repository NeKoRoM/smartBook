package com.google.firebase.database.core.utilities;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.core.RunLoop;
import com.google.firebase.database.core.ThreadInitializer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DefaultRunLoop implements RunLoop {

    /* JADX INFO: renamed from: a */
    private ScheduledThreadPoolExecutor f90630a;

    /* JADX INFO: loaded from: classes.dex */
    private class FirebaseThreadFactory implements ThreadFactory {
        private FirebaseThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = DefaultRunLoop.this.m84539e().newThread(runnable);
            ThreadInitializer threadInitializerM84540f = DefaultRunLoop.this.m84540f();
            threadInitializerM84540f.mo84405a(threadNewThread, "FirebaseDatabaseWorker");
            threadInitializerM84540f.mo84406b(threadNewThread, true);
            threadInitializerM84540f.mo84407c(threadNewThread, new Thread.UncaughtExceptionHandler() { // from class: com.google.firebase.database.core.utilities.DefaultRunLoop.FirebaseThreadFactory.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    DefaultRunLoop.this.mo83780g(th);
                }
            });
            return threadNewThread;
        }
    }

    public DefaultRunLoop() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new FirebaseThreadFactory()) { // from class: com.google.firebase.database.core.utilities.DefaultRunLoop.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                if (th == null && (runnable instanceof Future)) {
                    Future future = (Future) runnable;
                    try {
                        if (future.isDone()) {
                            future.get();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (CancellationException unused2) {
                    } catch (ExecutionException e3) {
                        th = e3.getCause();
                    }
                }
                if (th != null) {
                    DefaultRunLoop.this.mo83780g(th);
                }
            }
        };
        this.f90630a = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: h */
    public static String m84537h(Throwable th) {
        if (th instanceof OutOfMemoryError) {
            return "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data";
        }
        if (th instanceof NoClassDefFoundError) {
            return "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk";
        }
        if (th instanceof DatabaseException) {
            return "";
        }
        return "Uncaught exception in Firebase Database runloop (" + FirebaseDatabase.m83714g() + "). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk";
    }

    @Override // com.google.firebase.database.core.RunLoop
    /* JADX INFO: renamed from: a */
    public void mo84297a() {
        this.f90630a.setCorePoolSize(1);
    }

    @Override // com.google.firebase.database.core.RunLoop
    /* JADX INFO: renamed from: b */
    public void mo84298b(Runnable runnable) {
        this.f90630a.execute(runnable);
    }

    @Override // com.google.firebase.database.core.RunLoop
    /* JADX INFO: renamed from: c */
    public ScheduledFuture mo84299c(Runnable runnable, long j3) {
        return this.f90630a.schedule(runnable, j3, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: d */
    public ScheduledExecutorService m84538d() {
        return this.f90630a;
    }

    /* JADX INFO: renamed from: e */
    protected ThreadFactory m84539e() {
        return Executors.defaultThreadFactory();
    }

    /* JADX INFO: renamed from: f */
    protected ThreadInitializer m84540f() {
        return ThreadInitializer.f90535a;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo83780g(Throwable th);

    @Override // com.google.firebase.database.core.RunLoop
    public void shutdown() {
        this.f90630a.setCorePoolSize(0);
    }
}
