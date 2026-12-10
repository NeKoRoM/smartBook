package androidx.work.impl.background.greedy;

import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.Scheduler;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class DelayedWorkTracker {

    /* JADX INFO: renamed from: e */
    static final String f48933e = Logger.m41906i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a */
    final Scheduler f48934a;

    /* JADX INFO: renamed from: b */
    private final RunnableScheduler f48935b;

    /* JADX INFO: renamed from: c */
    private final Clock f48936c;

    /* JADX INFO: renamed from: d */
    private final Map f48937d = new HashMap();

    public DelayedWorkTracker(Scheduler scheduler, RunnableScheduler runnableScheduler, Clock clock) {
        this.f48934a = scheduler;
        this.f48935b = runnableScheduler;
        this.f48936c = clock;
    }

    /* JADX INFO: renamed from: a */
    public void m42118a(final WorkSpec workSpec, long j3) {
        Runnable runnable = (Runnable) this.f48937d.remove(workSpec.id);
        if (runnable != null) {
            this.f48935b.mo41931a(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: androidx.work.impl.background.greedy.DelayedWorkTracker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.m41904e().mo41907a(DelayedWorkTracker.f48933e, "Scheduling work " + workSpec.id);
                DelayedWorkTracker.this.f48934a.mo42009c(workSpec);
            }
        };
        this.f48937d.put(workSpec.id, runnable2);
        this.f48935b.mo41932b(j3 - this.f48936c.currentTimeMillis(), runnable2);
    }

    /* JADX INFO: renamed from: b */
    public void m42119b(String str) {
        Runnable runnable = (Runnable) this.f48937d.remove(str);
        if (runnable != null) {
            this.f48935b.mo41931a(runnable);
        }
    }
}
