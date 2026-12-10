package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Throwables;
import com.json.C14170v8;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class MoreExecutors {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.MoreExecutors$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class RunnableC114621 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BlockingQueue f88526b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ListenableFuture f88527c;

        @Override // java.lang.Runnable
        public void run() {
            this.f88526b.add(this.f88527c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.MoreExecutors$3 */
    /* JADX INFO: loaded from: classes10.dex */
    class C114643 extends WrappingExecutorService {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Supplier f88530c;

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* JADX INFO: renamed from: c */
        protected Runnable mo82170c(Runnable runnable) {
            return Callables.m82019e(runnable, this.f88530c);
        }

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* JADX INFO: renamed from: d */
        protected Callable mo82171d(Callable callable) {
            return Callables.m82020f(callable, this.f88530c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.MoreExecutors$4 */
    /* JADX INFO: loaded from: classes13.dex */
    class C114654 extends WrappingScheduledExecutorService {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Supplier f88531d;

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* JADX INFO: renamed from: c */
        protected Runnable mo82170c(Runnable runnable) {
            return Callables.m82019e(runnable, this.f88531d);
        }

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* JADX INFO: renamed from: d */
        protected Callable mo82171d(Callable callable) {
            return Callables.m82020f(callable, this.f88531d);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @VisibleForTesting
    @GwtIncompatible
    static class Application {

        /* JADX INFO: renamed from: com.google.common.util.concurrent.MoreExecutors$Application$1 */
        /* JADX INFO: loaded from: classes7.dex */
        class RunnableC114671 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ExecutorService f88534b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ long f88535c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ TimeUnit f88536d;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f88534b.shutdown();
                    this.f88534b.awaitTermination(this.f88535c, this.f88536d);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @GwtIncompatible
    private static final class DirectExecutorService extends AbstractListeningExecutorService {

        /* JADX INFO: renamed from: b */
        private final Object f88537b;

        /* JADX INFO: renamed from: c */
        private int f88538c;

        /* JADX INFO: renamed from: d */
        private boolean f88539d;

        /* JADX INFO: renamed from: a */
        private void m82172a() {
            synchronized (this.f88537b) {
                try {
                    int i3 = this.f88538c - 1;
                    this.f88538c = i3;
                    if (i3 == 0) {
                        this.f88537b.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m82173b() {
            synchronized (this.f88537b) {
                try {
                    if (this.f88539d) {
                        throw new RejectedExecutionException("Executor already shutdown");
                    }
                    this.f88538c++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j3, TimeUnit timeUnit) {
            long nanos = timeUnit.toNanos(j3);
            synchronized (this.f88537b) {
                while (true) {
                    try {
                        if (this.f88539d && this.f88538c == 0) {
                            return true;
                        }
                        if (nanos <= 0) {
                            return false;
                        }
                        long jNanoTime = System.nanoTime();
                        TimeUnit.NANOSECONDS.timedWait(this.f88537b, nanos);
                        nanos -= System.nanoTime() - jNanoTime;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            m82173b();
            try {
                runnable.run();
            } finally {
                m82172a();
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            boolean z2;
            synchronized (this.f88537b) {
                z2 = this.f88539d;
            }
            return z2;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            boolean z2;
            synchronized (this.f88537b) {
                try {
                    z2 = this.f88539d && this.f88538c == 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            synchronized (this.f88537b) {
                try {
                    this.f88539d = true;
                    if (this.f88538c == 0) {
                        this.f88537b.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public List shutdownNow() {
            shutdown();
            return Collections.emptyList();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @GwtIncompatible
    private static class ListeningDecorator extends AbstractListeningExecutorService {

        /* JADX INFO: renamed from: b */
        private final ExecutorService f88540b;

        ListeningDecorator(ExecutorService executorService) {
            this.f88540b = (ExecutorService) Preconditions.m79303q(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j3, TimeUnit timeUnit) {
            return this.f88540b.awaitTermination(j3, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f88540b.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f88540b.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f88540b.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f88540b.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f88540b.shutdownNow();
        }

        public final String toString() {
            String string = super.toString();
            String strValueOf = String.valueOf(this.f88540b);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2 + strValueOf.length());
            sb.append(string);
            sb.append(C14170v8.i.f104246d);
            sb.append(strValueOf);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @GwtIncompatible
    private static final class ScheduledListeningDecorator extends ListeningDecorator implements ListeningScheduledExecutorService {

        /* JADX INFO: renamed from: c */
        final ScheduledExecutorService f88541c;

        /* JADX INFO: loaded from: classes14.dex */
        private static final class ListenableScheduledTask<V> extends ForwardingListenableFuture.SimpleForwardingListenableFuture<V> implements ListenableScheduledFuture<V> {

            /* JADX INFO: renamed from: c */
            private final ScheduledFuture f88542c;

            public ListenableScheduledTask(ListenableFuture listenableFuture, ScheduledFuture scheduledFuture) {
                super(listenableFuture);
                this.f88542c = scheduledFuture;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f88542c.compareTo(delayed);
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean cancel(boolean z2) {
                boolean zCancel = super.cancel(z2);
                if (zCancel) {
                    this.f88542c.cancel(z2);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f88542c.getDelay(timeUnit);
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @GwtIncompatible
        private static final class NeverSuccessfulListenableFutureTask extends AbstractFuture.TrustedFuture<Void> implements Runnable {

            /* JADX INFO: renamed from: j */
            private final Runnable f88543j;

            public NeverSuccessfulListenableFutureTask(Runnable runnable) {
                this.f88543j = (Runnable) Preconditions.m79303q(runnable);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f88543j.run();
                } catch (Throwable th) {
                    mo81939C(th);
                    throw Throwables.m79382j(th);
                }
            }

            @Override // com.google.common.util.concurrent.AbstractFuture
            /* JADX INFO: renamed from: y */
            protected String mo81903y() {
                String strValueOf = String.valueOf(this.f88543j);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 7);
                sb.append("task=[");
                sb.append(strValueOf);
                sb.append(C14170v8.i.f104248e);
                return sb.toString();
            }
        }

        ScheduledListeningDecorator(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f88541c = (ScheduledExecutorService) Preconditions.m79303q(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListenableScheduledFuture schedule(Runnable runnable, long j3, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskM82229G = TrustedListenableFutureTask.m82229G(runnable, null);
            return new ListenableScheduledTask(trustedListenableFutureTaskM82229G, this.f88541c.schedule(trustedListenableFutureTaskM82229G, j3, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ListenableScheduledFuture schedule(Callable callable, long j3, TimeUnit timeUnit) {
            TrustedListenableFutureTask trustedListenableFutureTaskM82230H = TrustedListenableFutureTask.m82230H(callable);
            return new ListenableScheduledTask(trustedListenableFutureTaskM82230H, this.f88541c.schedule(trustedListenableFutureTaskM82230H, j3, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ListenableScheduledFuture scheduleAtFixedRate(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
            NeverSuccessfulListenableFutureTask neverSuccessfulListenableFutureTask = new NeverSuccessfulListenableFutureTask(runnable);
            return new ListenableScheduledTask(neverSuccessfulListenableFutureTask, this.f88541c.scheduleAtFixedRate(neverSuccessfulListenableFutureTask, j3, j4, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ListenableScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
            NeverSuccessfulListenableFutureTask neverSuccessfulListenableFutureTask = new NeverSuccessfulListenableFutureTask(runnable);
            return new ListenableScheduledTask(neverSuccessfulListenableFutureTask, this.f88541c.scheduleWithFixedDelay(neverSuccessfulListenableFutureTask, j3, j4, timeUnit));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m82163a() {
        return DirectExecutor.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m82164b() {
        if (System.getProperty("com.google.appengine.runtime.environment") == null) {
            return false;
        }
        try {
            Class.forName("com.google.appengine.api.utils.SystemProperty");
            return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ListeningExecutorService m82165c(ExecutorService executorService) {
        if (executorService instanceof ListeningExecutorService) {
            return (ListeningExecutorService) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new ScheduledListeningDecorator((ScheduledExecutorService) executorService) : new ListeningDecorator(executorService);
    }

    /* JADX INFO: renamed from: d */
    static Thread m82166d(String str, Runnable runnable) {
        Preconditions.m79303q(str);
        Preconditions.m79303q(runnable);
        Thread threadNewThread = m82167e().newThread(runnable);
        try {
            threadNewThread.setName(str);
        } catch (SecurityException unused) {
        }
        return threadNewThread;
    }

    /* JADX INFO: renamed from: e */
    public static ThreadFactory m82167e() {
        if (!m82164b()) {
            return Executors.defaultThreadFactory();
        }
        try {
            return (ThreadFactory) Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", null).invoke(null, null);
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e3);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e5);
        } catch (InvocationTargetException e6) {
            throw Throwables.m79382j(e6.getCause());
        }
    }

    /* JADX INFO: renamed from: f */
    static Executor m82168f(final Executor executor, final AbstractFuture abstractFuture) {
        Preconditions.m79303q(executor);
        Preconditions.m79303q(abstractFuture);
        return executor == m82163a() ? executor : new Executor() { // from class: com.google.common.util.concurrent.MoreExecutors.5
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e3) {
                    abstractFuture.mo81939C(e3);
                }
            }
        };
    }

    /* JADX INFO: renamed from: g */
    static Executor m82169g(final Executor executor, final Supplier supplier) {
        Preconditions.m79303q(executor);
        Preconditions.m79303q(supplier);
        return new Executor() { // from class: com.google.common.util.concurrent.MoreExecutors.2
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                executor.execute(Callables.m82019e(runnable, supplier));
            }
        };
    }
}
