package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
final class HandlerScheduler extends Scheduler {

    /* JADX INFO: renamed from: d */
    private final Handler f170683d;

    /* JADX INFO: renamed from: f */
    private final boolean f170684f;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class HandlerWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: b */
        private final Handler f170685b;

        /* JADX INFO: renamed from: c */
        private final boolean f170686c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f170687d;

        HandlerWorker(Handler handler, boolean z2) {
            this.f170685b = handler;
            this.f170686c = z2;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f170687d) {
                return Disposables.m149462a();
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.f170685b, RxJavaPlugins.m150540u(runnable));
            Message messageObtain = Message.obtain(this.f170685b, scheduledRunnable);
            messageObtain.obj = this;
            if (this.f170686c) {
                messageObtain.setAsynchronous(true);
            }
            this.f170685b.sendMessageDelayed(messageObtain, timeUnit.toMillis(j3));
            if (!this.f170687d) {
                return scheduledRunnable;
            }
            this.f170685b.removeCallbacks(scheduledRunnable);
            return Disposables.m149462a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170687d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170687d = true;
            this.f170685b.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class ScheduledRunnable implements Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        private final Handler f170688b;

        /* JADX INFO: renamed from: c */
        private final Runnable f170689c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f170690d;

        ScheduledRunnable(Handler handler, Runnable runnable) {
            this.f170688b = handler;
            this.f170689c = runnable;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170690d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170688b.removeCallbacks(this);
            this.f170690d = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f170689c.run();
            } catch (Throwable th) {
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    HandlerScheduler(Handler handler, boolean z2) {
        this.f170683d = handler;
        this.f170684f = z2;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new HandlerWorker(this.f170683d, this.f170684f);
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.f170683d, RxJavaPlugins.m150540u(runnable));
        Message messageObtain = Message.obtain(this.f170683d, scheduledRunnable);
        if (this.f170684f) {
            messageObtain.setAsynchronous(true);
        }
        this.f170683d.sendMessageDelayed(messageObtain, timeUnit.toMillis(j3));
        return scheduledRunnable;
    }
}
