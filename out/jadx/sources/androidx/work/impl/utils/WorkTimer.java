package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.model.WorkGenerationalId;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public class WorkTimer {

    /* JADX INFO: renamed from: e */
    private static final String f49393e = Logger.m41906i("WorkTimer");

    /* JADX INFO: renamed from: a */
    final RunnableScheduler f49394a;

    /* JADX INFO: renamed from: b */
    final Map f49395b = new HashMap();

    /* JADX INFO: renamed from: c */
    final Map f49396c = new HashMap();

    /* JADX INFO: renamed from: d */
    final Object f49397d = new Object();

    /* JADX INFO: loaded from: classes4.dex */
    @RestrictTo
    public interface TimeLimitExceededListener {
        /* JADX INFO: renamed from: a */
        void mo42160a(WorkGenerationalId workGenerationalId);
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RestrictTo
    public static class WorkTimerRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final WorkTimer f49398b;

        /* JADX INFO: renamed from: c */
        private final WorkGenerationalId f49399c;

        WorkTimerRunnable(WorkTimer workTimer, WorkGenerationalId workGenerationalId) {
            this.f49398b = workTimer;
            this.f49399c = workGenerationalId;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f49398b.f49397d) {
                try {
                    if (((WorkTimerRunnable) this.f49398b.f49395b.remove(this.f49399c)) != null) {
                        TimeLimitExceededListener timeLimitExceededListener = (TimeLimitExceededListener) this.f49398b.f49396c.remove(this.f49399c);
                        if (timeLimitExceededListener != null) {
                            timeLimitExceededListener.mo42160a(this.f49399c);
                        }
                    } else {
                        Logger.m41904e().mo41907a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f49399c));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public WorkTimer(RunnableScheduler runnableScheduler) {
        this.f49394a = runnableScheduler;
    }

    /* JADX INFO: renamed from: a */
    public void m42507a(WorkGenerationalId workGenerationalId, long j3, TimeLimitExceededListener timeLimitExceededListener) {
        synchronized (this.f49397d) {
            Logger.m41904e().mo41907a(f49393e, "Starting timer for " + workGenerationalId);
            m42508b(workGenerationalId);
            WorkTimerRunnable workTimerRunnable = new WorkTimerRunnable(this, workGenerationalId);
            this.f49395b.put(workGenerationalId, workTimerRunnable);
            this.f49396c.put(workGenerationalId, timeLimitExceededListener);
            this.f49394a.mo41932b(j3, workTimerRunnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42508b(WorkGenerationalId workGenerationalId) {
        synchronized (this.f49397d) {
            try {
                if (((WorkTimerRunnable) this.f49395b.remove(workGenerationalId)) != null) {
                    Logger.m41904e().mo41907a(f49393e, "Stopping timer for " + workGenerationalId);
                    this.f49396c.remove(workGenerationalId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
