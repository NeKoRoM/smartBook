package androidx.work.impl;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.Clock;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.PackageManagerHelper;
import androidx.work.impl.utils.SynchronousExecutor;
import androidx.work.impl.utils.WorkForegroundRunnable;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.WorkProgressUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class WorkerWrapper implements Runnable {

    /* JADX INFO: renamed from: u */
    static final String f48895u = Logger.m41906i("WorkerWrapper");

    /* JADX INFO: renamed from: b */
    Context f48896b;

    /* JADX INFO: renamed from: c */
    private final String f48897c;

    /* JADX INFO: renamed from: d */
    private WorkerParameters.RuntimeExtras f48898d;

    /* JADX INFO: renamed from: f */
    WorkSpec f48899f;

    /* JADX INFO: renamed from: g */
    ListenableWorker f48900g;

    /* JADX INFO: renamed from: h */
    TaskExecutor f48901h;

    /* JADX INFO: renamed from: j */
    private Configuration f48903j;

    /* JADX INFO: renamed from: k */
    private Clock f48904k;

    /* JADX INFO: renamed from: l */
    private ForegroundProcessor f48905l;

    /* JADX INFO: renamed from: m */
    private WorkDatabase f48906m;

    /* JADX INFO: renamed from: n */
    private WorkSpecDao f48907n;

    /* JADX INFO: renamed from: o */
    private DependencyDao f48908o;

    /* JADX INFO: renamed from: p */
    private List f48909p;

    /* JADX INFO: renamed from: q */
    private String f48910q;

    /* JADX INFO: renamed from: i */
    ListenableWorker.Result f48902i = ListenableWorker.Result.m41897a();

    /* JADX INFO: renamed from: r */
    SettableFuture f48911r = SettableFuture.m42539s();

    /* JADX INFO: renamed from: s */
    final SettableFuture f48912s = SettableFuture.m42539s();

    /* JADX INFO: renamed from: t */
    private volatile int f48913t = -256;

    /* JADX INFO: loaded from: classes3.dex */
    @RestrictTo
    public static class Builder {

        /* JADX INFO: renamed from: a */
        Context f48918a;

        /* JADX INFO: renamed from: b */
        ListenableWorker f48919b;

        /* JADX INFO: renamed from: c */
        ForegroundProcessor f48920c;

        /* JADX INFO: renamed from: d */
        TaskExecutor f48921d;

        /* JADX INFO: renamed from: e */
        Configuration f48922e;

        /* JADX INFO: renamed from: f */
        WorkDatabase f48923f;

        /* JADX INFO: renamed from: g */
        WorkSpec f48924g;

        /* JADX INFO: renamed from: h */
        private final List f48925h;

        /* JADX INFO: renamed from: i */
        WorkerParameters.RuntimeExtras f48926i = new WorkerParameters.RuntimeExtras();

        public Builder(Context context, Configuration configuration, TaskExecutor taskExecutor, ForegroundProcessor foregroundProcessor, WorkDatabase workDatabase, WorkSpec workSpec, List list) {
            this.f48918a = context.getApplicationContext();
            this.f48921d = taskExecutor;
            this.f48920c = foregroundProcessor;
            this.f48922e = configuration;
            this.f48923f = workDatabase;
            this.f48924g = workSpec;
            this.f48925h = list;
        }

        /* JADX INFO: renamed from: b */
        public WorkerWrapper m42116b() {
            return new WorkerWrapper(this);
        }

        /* JADX INFO: renamed from: c */
        public Builder m42117c(WorkerParameters.RuntimeExtras runtimeExtras) {
            if (runtimeExtras != null) {
                this.f48926i = runtimeExtras;
            }
            return this;
        }
    }

    WorkerWrapper(Builder builder) {
        this.f48896b = builder.f48918a;
        this.f48901h = builder.f48921d;
        this.f48905l = builder.f48920c;
        WorkSpec workSpec = builder.f48924g;
        this.f48899f = workSpec;
        this.f48897c = workSpec.id;
        this.f48898d = builder.f48926i;
        this.f48900g = builder.f48919b;
        Configuration configuration = builder.f48922e;
        this.f48903j = configuration;
        this.f48904k = configuration.getClock();
        WorkDatabase workDatabase = builder.f48923f;
        this.f48906m = workDatabase;
        this.f48907n = workDatabase.mo42043L();
        this.f48908o = this.f48906m.mo42037F();
        this.f48909p = builder.f48925h;
    }

    /* JADX INFO: renamed from: b */
    private String m42097b(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f48897c);
        sb.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    private void m42098f(ListenableWorker.Result result) {
        if (result instanceof ListenableWorker.Result.Success) {
            Logger.m41904e().mo41911f(f48895u, "Worker result SUCCESS for " + this.f48910q);
            if (this.f48899f.m42352m()) {
                m42102l();
                return;
            } else {
                m42106q();
                return;
            }
        }
        if (result instanceof ListenableWorker.Result.Retry) {
            Logger.m41904e().mo41911f(f48895u, "Worker result RETRY for " + this.f48910q);
            m42101k();
            return;
        }
        Logger.m41904e().mo41911f(f48895u, "Worker result FAILURE for " + this.f48910q);
        if (this.f48899f.m42352m()) {
            m42102l();
        } else {
            m42114p();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m42099h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f48907n.mo42372f(str2) != WorkInfo.State.CANCELLED) {
                this.f48907n.mo42378l(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.f48908o.mo42290b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m42100i(ListenableFuture listenableFuture) {
        if (this.f48912s.isCancelled()) {
            listenableFuture.cancel(true);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m42101k() {
        this.f48906m.m40520e();
        try {
            this.f48907n.mo42378l(WorkInfo.State.ENQUEUED, this.f48897c);
            this.f48907n.mo42379m(this.f48897c, this.f48904k.currentTimeMillis());
            this.f48907n.mo42386t(this.f48897c, this.f48899f.getNextScheduleTimeOverrideGeneration());
            this.f48907n.mo42359A(this.f48897c, -1L);
            this.f48906m.m40517D();
        } finally {
            this.f48906m.m40524i();
            m42103m(true);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m42102l() {
        this.f48906m.m40520e();
        try {
            this.f48907n.mo42379m(this.f48897c, this.f48904k.currentTimeMillis());
            this.f48907n.mo42378l(WorkInfo.State.ENQUEUED, this.f48897c);
            this.f48907n.mo42383q(this.f48897c);
            this.f48907n.mo42386t(this.f48897c, this.f48899f.getNextScheduleTimeOverrideGeneration());
            this.f48907n.mo42387u(this.f48897c);
            this.f48907n.mo42359A(this.f48897c, -1L);
            this.f48906m.m40517D();
        } finally {
            this.f48906m.m40524i();
            m42103m(false);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m42103m(boolean z2) {
        this.f48906m.m40520e();
        try {
            if (!this.f48906m.mo42043L().mo42381o()) {
                PackageManagerHelper.m42481c(this.f48896b, RescheduleReceiver.class, false);
            }
            if (z2) {
                this.f48907n.mo42378l(WorkInfo.State.ENQUEUED, this.f48897c);
                this.f48907n.mo42367a(this.f48897c, this.f48913t);
                this.f48907n.mo42359A(this.f48897c, -1L);
            }
            this.f48906m.m40517D();
            this.f48906m.m40524i();
            this.f48911r.mo42528o(Boolean.valueOf(z2));
        } catch (Throwable th) {
            this.f48906m.m40524i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m42104n() {
        WorkInfo.State stateMo42372f = this.f48907n.mo42372f(this.f48897c);
        if (stateMo42372f == WorkInfo.State.RUNNING) {
            Logger.m41904e().mo41907a(f48895u, "Status for " + this.f48897c + " is RUNNING; not doing any work and rescheduling for later execution");
            m42103m(true);
            return;
        }
        Logger.m41904e().mo41907a(f48895u, "Status for " + this.f48897c + " is " + stateMo42372f + " ; not doing any work");
        m42103m(false);
    }

    /* JADX INFO: renamed from: o */
    private void m42105o() {
        Data dataMo41816a;
        if (m42107r()) {
            return;
        }
        this.f48906m.m40520e();
        try {
            WorkSpec workSpec = this.f48899f;
            if (workSpec.state != WorkInfo.State.ENQUEUED) {
                m42104n();
                this.f48906m.m40517D();
                Logger.m41904e().mo41907a(f48895u, this.f48899f.workerClassName + " is not in ENQUEUED state. Nothing more to do");
                this.f48906m.m40524i();
                return;
            }
            if ((workSpec.m42352m() || this.f48899f.m42351l()) && this.f48904k.currentTimeMillis() < this.f48899f.m42343c()) {
                Logger.m41904e().mo41907a(f48895u, String.format("Delaying execution for %s because it is being executed before schedule.", this.f48899f.workerClassName));
                m42103m(true);
                this.f48906m.m40517D();
                this.f48906m.m40524i();
                return;
            }
            this.f48906m.m40517D();
            this.f48906m.m40524i();
            if (this.f48899f.m42352m()) {
                dataMo41816a = this.f48899f.input;
            } else {
                InputMerger inputMergerM41893b = this.f48903j.getInputMergerFactory().m41893b(this.f48899f.inputMergerClassName);
                if (inputMergerM41893b == null) {
                    Logger.m41904e().mo41909c(f48895u, "Could not create Input Merger " + this.f48899f.inputMergerClassName);
                    m42114p();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f48899f.input);
                arrayList.addAll(this.f48907n.mo42375i(this.f48897c));
                dataMo41816a = inputMergerM41893b.mo41816a(arrayList);
            }
            Data data = dataMo41816a;
            UUID uuidFromString = UUID.fromString(this.f48897c);
            List list = this.f48909p;
            WorkerParameters.RuntimeExtras runtimeExtras = this.f48898d;
            WorkSpec workSpec2 = this.f48899f;
            WorkerParameters workerParameters = new WorkerParameters(uuidFromString, data, list, runtimeExtras, workSpec2.runAttemptCount, workSpec2.getGeneration(), this.f48903j.getExecutor(), this.f48901h, this.f48903j.getWorkerFactory(), new WorkProgressUpdater(this.f48906m, this.f48901h), new WorkForegroundUpdater(this.f48906m, this.f48905l, this.f48901h));
            if (this.f48900g == null) {
                this.f48900g = this.f48903j.getWorkerFactory().m41966b(this.f48896b, this.f48899f.workerClassName, workerParameters);
            }
            ListenableWorker listenableWorker = this.f48900g;
            if (listenableWorker == null) {
                Logger.m41904e().mo41909c(f48895u, "Could not create Worker " + this.f48899f.workerClassName);
                m42114p();
                return;
            }
            if (listenableWorker.isUsed()) {
                Logger.m41904e().mo41909c(f48895u, "Received an already-used Worker " + this.f48899f.workerClassName + "; Worker Factory should return new instances");
                m42114p();
                return;
            }
            this.f48900g.setUsed();
            if (!m42108s()) {
                m42104n();
                return;
            }
            if (m42107r()) {
                return;
            }
            WorkForegroundRunnable workForegroundRunnable = new WorkForegroundRunnable(this.f48896b, this.f48899f, this.f48900g, workerParameters.m41968b(), this.f48901h);
            this.f48901h.mo42542c().execute(workForegroundRunnable);
            final ListenableFuture listenableFutureM42506b = workForegroundRunnable.m42506b();
            this.f48912s.addListener(new Runnable() { // from class: androidx.work.impl.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f49141b.m42100i(listenableFutureM42506b);
                }
            }, new SynchronousExecutor());
            listenableFutureM42506b.addListener(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (WorkerWrapper.this.f48912s.isCancelled()) {
                        return;
                    }
                    try {
                        listenableFutureM42506b.get();
                        Logger.m41904e().mo41907a(WorkerWrapper.f48895u, "Starting work for " + WorkerWrapper.this.f48899f.workerClassName);
                        WorkerWrapper workerWrapper = WorkerWrapper.this;
                        workerWrapper.f48912s.mo42530q(workerWrapper.f48900g.startWork());
                    } catch (Throwable th) {
                        WorkerWrapper.this.f48912s.mo42529p(th);
                    }
                }
            }, this.f48901h.mo42542c());
            final String str = this.f48910q;
            this.f48912s.addListener(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            ListenableWorker.Result result = (ListenableWorker.Result) WorkerWrapper.this.f48912s.get();
                            if (result == null) {
                                Logger.m41904e().mo41909c(WorkerWrapper.f48895u, WorkerWrapper.this.f48899f.workerClassName + " returned a null result. Treating it as a failure.");
                            } else {
                                Logger.m41904e().mo41907a(WorkerWrapper.f48895u, WorkerWrapper.this.f48899f.workerClassName + " returned a " + result + ".");
                                WorkerWrapper.this.f48902i = result;
                            }
                        } catch (InterruptedException e3) {
                            e = e3;
                            Logger.m41904e().mo41910d(WorkerWrapper.f48895u, str + " failed because it threw an exception/error", e);
                        } catch (CancellationException e4) {
                            Logger.m41904e().mo41912g(WorkerWrapper.f48895u, str + " was cancelled", e4);
                        } catch (ExecutionException e5) {
                            e = e5;
                            Logger.m41904e().mo41910d(WorkerWrapper.f48895u, str + " failed because it threw an exception/error", e);
                        }
                        WorkerWrapper.this.m42113j();
                    } catch (Throwable th) {
                        WorkerWrapper.this.m42113j();
                        throw th;
                    }
                }
            }, this.f48901h.mo42543d());
        } catch (Throwable th) {
            this.f48906m.m40524i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m42106q() {
        this.f48906m.m40520e();
        try {
            this.f48907n.mo42378l(WorkInfo.State.SUCCEEDED, this.f48897c);
            this.f48907n.mo42362D(this.f48897c, ((ListenableWorker.Result.Success) this.f48902i).m41903f());
            long jCurrentTimeMillis = this.f48904k.currentTimeMillis();
            for (String str : this.f48908o.mo42290b(this.f48897c)) {
                if (this.f48907n.mo42372f(str) == WorkInfo.State.BLOCKED && this.f48908o.mo42291c(str)) {
                    Logger.m41904e().mo41911f(f48895u, "Setting status to enqueued for " + str);
                    this.f48907n.mo42378l(WorkInfo.State.ENQUEUED, str);
                    this.f48907n.mo42379m(str, jCurrentTimeMillis);
                }
            }
            this.f48906m.m40517D();
        } finally {
            this.f48906m.m40524i();
            m42103m(false);
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m42107r() {
        if (this.f48913t == -256) {
            return false;
        }
        Logger.m41904e().mo41907a(f48895u, "Work interrupted for " + this.f48910q);
        WorkInfo.State stateMo42372f = this.f48907n.mo42372f(this.f48897c);
        if (stateMo42372f == null) {
            m42103m(false);
        } else {
            m42103m(!stateMo42372f.m41937b());
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private boolean m42108s() {
        boolean z2;
        this.f48906m.m40520e();
        try {
            if (this.f48907n.mo42372f(this.f48897c) == WorkInfo.State.ENQUEUED) {
                this.f48907n.mo42378l(WorkInfo.State.RUNNING, this.f48897c);
                this.f48907n.mo42365G(this.f48897c);
                this.f48907n.mo42367a(this.f48897c, -256);
                z2 = true;
            } else {
                z2 = false;
            }
            this.f48906m.m40517D();
            return z2;
        } finally {
            this.f48906m.m40524i();
        }
    }

    /* JADX INFO: renamed from: c */
    public ListenableFuture m42109c() {
        return this.f48911r;
    }

    /* JADX INFO: renamed from: d */
    public WorkGenerationalId m42110d() {
        return WorkSpecKt.m42408a(this.f48899f);
    }

    /* JADX INFO: renamed from: e */
    public WorkSpec m42111e() {
        return this.f48899f;
    }

    /* JADX INFO: renamed from: g */
    public void m42112g(int i3) {
        this.f48913t = i3;
        m42107r();
        this.f48912s.cancel(true);
        if (this.f48900g != null && this.f48912s.isCancelled()) {
            this.f48900g.stop(i3);
            return;
        }
        Logger.m41904e().mo41907a(f48895u, "WorkSpec " + this.f48899f + " is already done. Not interrupting.");
    }

    /* JADX INFO: renamed from: j */
    void m42113j() {
        if (m42107r()) {
            return;
        }
        this.f48906m.m40520e();
        try {
            WorkInfo.State stateMo42372f = this.f48907n.mo42372f(this.f48897c);
            this.f48906m.mo42042K().mo42335b(this.f48897c);
            if (stateMo42372f == null) {
                m42103m(false);
            } else if (stateMo42372f == WorkInfo.State.RUNNING) {
                m42098f(this.f48902i);
            } else if (!stateMo42372f.m41937b()) {
                this.f48913t = -512;
                m42101k();
            }
            this.f48906m.m40517D();
        } finally {
            this.f48906m.m40524i();
        }
    }

    /* JADX INFO: renamed from: p */
    void m42114p() {
        this.f48906m.m40520e();
        try {
            m42099h(this.f48897c);
            Data dataM41902f = ((ListenableWorker.Result.Failure) this.f48902i).m41902f();
            this.f48907n.mo42386t(this.f48897c, this.f48899f.getNextScheduleTimeOverrideGeneration());
            this.f48907n.mo42362D(this.f48897c, dataM41902f);
            this.f48906m.m40517D();
        } finally {
            this.f48906m.m40524i();
            m42103m(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f48910q = m42097b(this.f48909p);
        m42105o();
    }
}
