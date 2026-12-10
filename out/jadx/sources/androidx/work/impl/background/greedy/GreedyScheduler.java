package androidx.work.impl.background.greedy;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.Scheduler;
import androidx.work.impl.StartStopToken;
import androidx.work.impl.StartStopTokens;
import androidx.work.impl.WorkLauncher;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.ProcessUtils;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class GreedyScheduler implements Scheduler, OnConstraintsStateChangedListener, ExecutionListener {

    /* JADX INFO: renamed from: q */
    private static final String f48940q = Logger.m41906i("GreedyScheduler");

    /* JADX INFO: renamed from: b */
    private final Context f48941b;

    /* JADX INFO: renamed from: d */
    private DelayedWorkTracker f48943d;

    /* JADX INFO: renamed from: f */
    private boolean f48944f;

    /* JADX INFO: renamed from: i */
    private final Processor f48947i;

    /* JADX INFO: renamed from: j */
    private final WorkLauncher f48948j;

    /* JADX INFO: renamed from: k */
    private final Configuration f48949k;

    /* JADX INFO: renamed from: m */
    Boolean f48951m;

    /* JADX INFO: renamed from: n */
    private final WorkConstraintsTracker f48952n;

    /* JADX INFO: renamed from: o */
    private final TaskExecutor f48953o;

    /* JADX INFO: renamed from: p */
    private final TimeLimiter f48954p;

    /* JADX INFO: renamed from: c */
    private final Map f48942c = new HashMap();

    /* JADX INFO: renamed from: g */
    private final Object f48945g = new Object();

    /* JADX INFO: renamed from: h */
    private final StartStopTokens f48946h = new StartStopTokens();

    /* JADX INFO: renamed from: l */
    private final Map f48950l = new HashMap();

    private static class AttemptData {

        /* JADX INFO: renamed from: a */
        final int f48955a;

        /* JADX INFO: renamed from: b */
        final long f48956b;

        private AttemptData(int i3, long j3) {
            this.f48955a = i3;
            this.f48956b = j3;
        }
    }

    public GreedyScheduler(Context context, Configuration configuration, Trackers trackers, Processor processor, WorkLauncher workLauncher, TaskExecutor taskExecutor) {
        this.f48941b = context;
        RunnableScheduler runnableScheduler = configuration.getRunnableScheduler();
        this.f48943d = new DelayedWorkTracker(this, runnableScheduler, configuration.getClock());
        this.f48954p = new TimeLimiter(runnableScheduler, workLauncher);
        this.f48953o = taskExecutor;
        this.f48952n = new WorkConstraintsTracker(trackers);
        this.f48949k = configuration;
        this.f48947i = processor;
        this.f48948j = workLauncher;
    }

    /* JADX INFO: renamed from: f */
    private void m42120f() {
        this.f48951m = Boolean.valueOf(ProcessUtils.m42490b(this.f48941b, this.f48949k));
    }

    /* JADX INFO: renamed from: g */
    private void m42121g() {
        if (this.f48944f) {
            return;
        }
        this.f48947i.m41997e(this);
        this.f48944f = true;
    }

    /* JADX INFO: renamed from: h */
    private void m42122h(WorkGenerationalId workGenerationalId) {
        Job job;
        synchronized (this.f48945g) {
            job = (Job) this.f48942c.remove(workGenerationalId);
        }
        if (job != null) {
            Logger.m41904e().mo41907a(f48940q, "Stopping tracking for " + workGenerationalId);
            job.mo148631c(null);
        }
    }

    /* JADX INFO: renamed from: i */
    private long m42123i(WorkSpec workSpec) {
        long jMax;
        synchronized (this.f48945g) {
            try {
                WorkGenerationalId workGenerationalIdM42408a = WorkSpecKt.m42408a(workSpec);
                AttemptData attemptData = (AttemptData) this.f48950l.get(workGenerationalIdM42408a);
                if (attemptData == null) {
                    attemptData = new AttemptData(workSpec.runAttemptCount, this.f48949k.getClock().currentTimeMillis());
                    this.f48950l.put(workGenerationalIdM42408a, attemptData);
                }
                jMax = attemptData.f48956b + (((long) Math.max((workSpec.runAttemptCount - attemptData.f48955a) - 5, 0)) * 30000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jMax;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: a */
    public boolean mo42007a() {
        return false;
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: b */
    public void mo42008b(String str) {
        if (this.f48951m == null) {
            m42120f();
        }
        if (!this.f48951m.booleanValue()) {
            Logger.m41904e().mo41911f(f48940q, "Ignoring schedule request in non-main process");
            return;
        }
        m42121g();
        Logger.m41904e().mo41907a(f48940q, "Cancelling work ID " + str);
        DelayedWorkTracker delayedWorkTracker = this.f48943d;
        if (delayedWorkTracker != null) {
            delayedWorkTracker.m42119b(str);
        }
        for (StartStopToken startStopToken : this.f48946h.m42022c(str)) {
            this.f48954p.m42127b(startStopToken);
            this.f48948j.mo42070e(startStopToken);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* JADX INFO: renamed from: c */
    public void mo42009c(WorkSpec... workSpecArr) {
        if (this.f48951m == null) {
            m42120f();
        }
        if (!this.f48951m.booleanValue()) {
            Logger.m41904e().mo41911f(f48940q, "Ignoring schedule request in a secondary process");
            return;
        }
        m42121g();
        HashSet<WorkSpec> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkSpec workSpec : workSpecArr) {
            if (!this.f48946h.m42020a(WorkSpecKt.m42408a(workSpec))) {
                long jMax = Math.max(workSpec.m42343c(), m42123i(workSpec));
                long jCurrentTimeMillis = this.f48949k.getClock().currentTimeMillis();
                if (workSpec.state == WorkInfo.State.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        DelayedWorkTracker delayedWorkTracker = this.f48943d;
                        if (delayedWorkTracker != null) {
                            delayedWorkTracker.m42118a(workSpec, jMax);
                        }
                    } else if (workSpec.m42350k()) {
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 23 && workSpec.constraints.getRequiresDeviceIdle()) {
                            Logger.m41904e().mo41907a(f48940q, "Ignoring " + workSpec + ". Requires device idle.");
                        } else if (i3 < 24 || !workSpec.constraints.m41856e()) {
                            hashSet.add(workSpec);
                            hashSet2.add(workSpec.id);
                        } else {
                            Logger.m41904e().mo41907a(f48940q, "Ignoring " + workSpec + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f48946h.m42020a(WorkSpecKt.m42408a(workSpec))) {
                        Logger.m41904e().mo41907a(f48940q, "Starting work for " + workSpec.id);
                        StartStopToken startStopTokenM42024e = this.f48946h.m42024e(workSpec);
                        this.f48954p.m42128c(startStopTokenM42024e);
                        this.f48948j.mo42067b(startStopTokenM42024e);
                    }
                }
            }
        }
        synchronized (this.f48945g) {
            try {
                if (!hashSet.isEmpty()) {
                    Logger.m41904e().mo41907a(f48940q, "Starting tracking for " + TextUtils.join(StringUtils.COMMA, hashSet2));
                    for (WorkSpec workSpec2 : hashSet) {
                        WorkGenerationalId workGenerationalIdM42408a = WorkSpecKt.m42408a(workSpec2);
                        if (!this.f48942c.containsKey(workGenerationalIdM42408a)) {
                            this.f48942c.put(workGenerationalIdM42408a, WorkConstraintsTrackerKt.m42217b(this.f48952n, workSpec2, this.f48953o.mo42540a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* JADX INFO: renamed from: d */
    public void mo41982d(WorkGenerationalId workGenerationalId, boolean z2) {
        StartStopToken startStopTokenM42021b = this.f48946h.m42021b(workGenerationalId);
        if (startStopTokenM42021b != null) {
            this.f48954p.m42127b(startStopTokenM42021b);
        }
        m42122h(workGenerationalId);
        if (z2) {
            return;
        }
        synchronized (this.f48945g) {
            this.f48950l.remove(workGenerationalId);
        }
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    /* JADX INFO: renamed from: e */
    public void mo42124e(WorkSpec workSpec, ConstraintsState constraintsState) {
        WorkGenerationalId workGenerationalIdM42408a = WorkSpecKt.m42408a(workSpec);
        if (constraintsState instanceof ConstraintsState.ConstraintsMet) {
            if (this.f48946h.m42020a(workGenerationalIdM42408a)) {
                return;
            }
            Logger.m41904e().mo41907a(f48940q, "Constraints met: Scheduling work ID " + workGenerationalIdM42408a);
            StartStopToken startStopTokenM42023d = this.f48946h.m42023d(workGenerationalIdM42408a);
            this.f48954p.m42128c(startStopTokenM42023d);
            this.f48948j.mo42067b(startStopTokenM42023d);
            return;
        }
        Logger.m41904e().mo41907a(f48940q, "Constraints not met: Cancelling work ID " + workGenerationalIdM42408a);
        StartStopToken startStopTokenM42021b = this.f48946h.m42021b(workGenerationalIdM42408a);
        if (startStopTokenM42021b != null) {
            this.f48954p.m42127b(startStopTokenM42021b);
            this.f48948j.mo42066a(startStopTokenM42021b, ((ConstraintsState.ConstraintsNotMet) constraintsState).getReason());
        }
    }
}
