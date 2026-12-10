package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.json.C14170v8;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class AbstractScheduledService implements Service {

    /* JADX INFO: renamed from: b */
    private static final Logger f88280b = Logger.getLogger(AbstractScheduledService.class.getName());

    /* JADX INFO: renamed from: a */
    private final AbstractService f88281a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C114131 extends Service.Listener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ScheduledExecutorService f88282a;

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: a */
        public void mo81968a(Service.State state, Throwable th) {
            this.f88282a.shutdown();
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* JADX INFO: renamed from: e */
        public void mo81969e(Service.State state) {
            this.f88282a.shutdown();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$1ThreadFactoryImpl, reason: invalid class name */
    class C1ThreadFactoryImpl implements ThreadFactory {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractScheduledService f88283b;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return MoreExecutors.m82166d(this.f88283b.m81965f(), runnable);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    interface Cancellable {
        void cancel(boolean z2);

        boolean isCancelled();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class CustomScheduler extends Scheduler {

        /* JADX INFO: loaded from: classes.dex */
        private final class ReschedulableCallable implements Callable<Void> {

            /* JADX INFO: renamed from: b */
            private final Runnable f88284b;

            /* JADX INFO: renamed from: c */
            private final ScheduledExecutorService f88285c;

            /* JADX INFO: renamed from: d */
            private final AbstractService f88286d;

            /* JADX INFO: renamed from: f */
            private final ReentrantLock f88287f = new ReentrantLock();

            /* JADX INFO: renamed from: g */
            private SupplantableFuture f88288g;

            ReschedulableCallable(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                this.f88284b = runnable;
                this.f88285c = scheduledExecutorService;
                this.f88286d = abstractService;
            }

            /* JADX INFO: renamed from: b */
            private Cancellable m81972b(Schedule schedule) {
                SupplantableFuture supplantableFuture = this.f88288g;
                if (supplantableFuture == null) {
                    SupplantableFuture supplantableFuture2 = new SupplantableFuture(this.f88287f, m81973d(schedule));
                    this.f88288g = supplantableFuture2;
                    return supplantableFuture2;
                }
                if (!supplantableFuture.f88293b.isCancelled()) {
                    this.f88288g.f88293b = m81973d(schedule);
                }
                return this.f88288g;
            }

            /* JADX INFO: renamed from: d */
            private ScheduledFuture m81973d(Schedule schedule) {
                return this.f88285c.schedule(this, schedule.f88290a, schedule.f88291b);
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.f88284b.run();
                m81975c();
                return null;
            }

            /* JADX INFO: renamed from: c */
            public Cancellable m81975c() {
                Cancellable futureAsCancellable;
                try {
                    Schedule scheduleM81971b = CustomScheduler.this.m81971b();
                    this.f88287f.lock();
                    try {
                        futureAsCancellable = m81972b(scheduleM81971b);
                        this.f88287f.unlock();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            futureAsCancellable = new FutureAsCancellable(Futures.m82127c());
                            this.f88287f.unlock();
                        } catch (Throwable th2) {
                            this.f88287f.unlock();
                            throw th2;
                        }
                    }
                    if (th != null) {
                        this.f88286d.m81993h(th);
                    }
                    return futureAsCancellable;
                } catch (Throwable th3) {
                    this.f88286d.m81993h(th3);
                    return new FutureAsCancellable(Futures.m82127c());
                }
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        protected static final class Schedule {

            /* JADX INFO: renamed from: a */
            private final long f88290a;

            /* JADX INFO: renamed from: b */
            private final TimeUnit f88291b;
        }

        /* JADX INFO: loaded from: classes10.dex */
        private static final class SupplantableFuture implements Cancellable {

            /* JADX INFO: renamed from: a */
            private final ReentrantLock f88292a;

            /* JADX INFO: renamed from: b */
            private Future f88293b;

            SupplantableFuture(ReentrantLock reentrantLock, Future future) {
                this.f88292a = reentrantLock;
                this.f88293b = future;
            }

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
            public void cancel(boolean z2) {
                this.f88292a.lock();
                try {
                    this.f88293b.cancel(z2);
                } finally {
                    this.f88292a.unlock();
                }
            }

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
            public boolean isCancelled() {
                this.f88292a.lock();
                try {
                    return this.f88293b.isCancelled();
                } finally {
                    this.f88292a.unlock();
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
        /* JADX INFO: renamed from: a */
        final Cancellable mo81970a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
            return new ReschedulableCallable(abstractService, scheduledExecutorService, runnable).m81975c();
        }

        /* JADX INFO: renamed from: b */
        protected abstract Schedule m81971b();
    }

    private static final class FutureAsCancellable implements Cancellable {

        /* JADX INFO: renamed from: a */
        private final Future f88294a;

        FutureAsCancellable(Future future) {
            this.f88294a = future;
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
        public void cancel(boolean z2) {
            this.f88294a.cancel(z2);
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Cancellable
        public boolean isCancelled() {
            return this.f88294a.isCancelled();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class Scheduler {

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$Scheduler$1 */
        /* JADX INFO: loaded from: classes5.dex */
        class C114141 extends Scheduler {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ long f88295a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ long f88296b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ TimeUnit f88297c;

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
            /* JADX INFO: renamed from: a */
            public Cancellable mo81970a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                return new FutureAsCancellable(scheduledExecutorService.scheduleWithFixedDelay(runnable, this.f88295a, this.f88296b, this.f88297c));
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$Scheduler$2 */
        /* JADX INFO: loaded from: classes2.dex */
        class C114152 extends Scheduler {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ long f88298a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ long f88299b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ TimeUnit f88300c;

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
            /* JADX INFO: renamed from: a */
            public Cancellable mo81970a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                return new FutureAsCancellable(scheduledExecutorService.scheduleAtFixedRate(runnable, this.f88298a, this.f88299b, this.f88300c));
            }
        }

        /* JADX INFO: renamed from: a */
        abstract Cancellable mo81970a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class ServiceDelegate extends AbstractService {

        /* JADX INFO: renamed from: l */
        private volatile Cancellable f88301l;

        /* JADX INFO: renamed from: m */
        private volatile ScheduledExecutorService f88302m;

        /* JADX INFO: renamed from: n */
        private final ReentrantLock f88303n;

        /* JADX INFO: renamed from: o */
        private final Runnable f88304o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AbstractScheduledService f88305p;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$1 */
        /* JADX INFO: loaded from: classes13.dex */
        class C114161 implements Supplier<String> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ServiceDelegate f88306b;

            @Override // com.google.common.base.Supplier
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String get() {
                String strM81965f = this.f88306b.f88305p.m81965f();
                String strValueOf = String.valueOf(this.f88306b.mo81908a());
                StringBuilder sb = new StringBuilder(String.valueOf(strM81965f).length() + 1 + strValueOf.length());
                sb.append(strM81965f);
                sb.append(" ");
                sb.append(strValueOf);
                return sb.toString();
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$2 */
        /* JADX INFO: loaded from: classes7.dex */
        class RunnableC114172 implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ServiceDelegate f88307b;

            @Override // java.lang.Runnable
            public void run() {
                this.f88307b.f88303n.lock();
                try {
                    this.f88307b.f88305p.m81967h();
                    ServiceDelegate serviceDelegate = this.f88307b;
                    serviceDelegate.f88301l = serviceDelegate.f88305p.m81964e().mo81970a(this.f88307b.f88305p.f88281a, this.f88307b.f88302m, this.f88307b.f88304o);
                    this.f88307b.m81994i();
                } catch (Throwable th) {
                    try {
                        this.f88307b.m81993h(th);
                        if (this.f88307b.f88301l != null) {
                            this.f88307b.f88301l.cancel(false);
                        }
                    } finally {
                        this.f88307b.f88303n.unlock();
                    }
                }
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        class Task implements Runnable {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ServiceDelegate f88309b;

            @Override // java.lang.Runnable
            public void run() {
                this.f88309b.f88303n.lock();
                try {
                    Cancellable cancellable = this.f88309b.f88301l;
                    Objects.requireNonNull(cancellable);
                    if (cancellable.isCancelled()) {
                        this.f88309b.f88303n.unlock();
                        return;
                    }
                    this.f88309b.f88305p.m81963d();
                } catch (Throwable th) {
                    try {
                        try {
                            this.f88309b.f88305p.m81966g();
                        } catch (Exception e3) {
                            AbstractScheduledService.f88280b.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e3);
                        }
                        this.f88309b.m81993h(th);
                        Cancellable cancellable2 = this.f88309b.f88301l;
                        Objects.requireNonNull(cancellable2);
                        cancellable2.cancel(false);
                    } finally {
                        this.f88309b.f88303n.unlock();
                    }
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* JADX INFO: renamed from: c */
        protected final void mo81914c() {
            Objects.requireNonNull(this.f88301l);
            Objects.requireNonNull(this.f88302m);
            this.f88301l.cancel(false);
            this.f88302m.execute(new Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ServiceDelegate.this.f88303n.lock();
                        try {
                            if (ServiceDelegate.this.mo81908a() != Service.State.STOPPING) {
                                ServiceDelegate.this.f88303n.unlock();
                                return;
                            }
                            ServiceDelegate.this.f88305p.m81966g();
                            ServiceDelegate.this.f88303n.unlock();
                            ServiceDelegate.this.m81995j();
                        } catch (Throwable th) {
                            ServiceDelegate.this.f88303n.unlock();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ServiceDelegate.this.m81993h(th2);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return this.f88305p.toString();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    /* JADX INFO: renamed from: a */
    public final Service.State mo81908a() {
        return this.f88281a.mo81908a();
    }

    /* JADX INFO: renamed from: d */
    protected abstract void m81963d();

    /* JADX INFO: renamed from: e */
    protected abstract Scheduler m81964e();

    /* JADX INFO: renamed from: f */
    protected String m81965f() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: g */
    protected void m81966g() {
    }

    /* JADX INFO: renamed from: h */
    protected void m81967h() {
    }

    public String toString() {
        String strM81965f = m81965f();
        String strValueOf = String.valueOf(mo81908a());
        StringBuilder sb = new StringBuilder(String.valueOf(strM81965f).length() + 3 + strValueOf.length());
        sb.append(strM81965f);
        sb.append(" [");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
