package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m150671d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "parameters", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        WorkManagerImpl workManagerImplM42073l = WorkManagerImpl.m42073l(getApplicationContext());
        Intrinsics.m151743i(workManagerImplM42073l, "getInstance(applicationContext)");
        WorkDatabase workDatabaseM42080q = workManagerImplM42073l.m42080q();
        Intrinsics.m151743i(workDatabaseM42080q, "workManager.workDatabase");
        WorkSpecDao workSpecDaoMo42043L = workDatabaseM42080q.mo42043L();
        WorkNameDao workNameDaoMo42041J = workDatabaseM42080q.mo42041J();
        WorkTagDao workTagDaoMo42044M = workDatabaseM42080q.mo42044M();
        SystemIdInfoDao systemIdInfoDaoMo42040I = workDatabaseM42080q.mo42040I();
        List listMo42388v = workSpecDaoMo42043L.mo42388v(workManagerImplM42073l.m42075j().getClock().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listMo42363E = workSpecDaoMo42043L.mo42363E();
        List listMo42377k = workSpecDaoMo42043L.mo42377k(200);
        if (!listMo42388v.isEmpty()) {
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, "Recently completed work:\n\n");
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, DiagnosticsWorkerKt.m42561d(workNameDaoMo42041J, workTagDaoMo42044M, systemIdInfoDaoMo42040I, listMo42388v));
        }
        if (!listMo42363E.isEmpty()) {
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, "Running work:\n\n");
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, DiagnosticsWorkerKt.m42561d(workNameDaoMo42041J, workTagDaoMo42044M, systemIdInfoDaoMo42040I, listMo42363E));
        }
        if (!listMo42377k.isEmpty()) {
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, "Enqueued work:\n\n");
            Logger.m41904e().mo41911f(DiagnosticsWorkerKt.f49446a, DiagnosticsWorkerKt.m42561d(workNameDaoMo42041J, workTagDaoMo42044M, systemIdInfoDaoMo42040I, listMo42377k));
        }
        ListenableWorker.Result resultM41900d = ListenableWorker.Result.m41900d();
        Intrinsics.m151743i(resultM41900d, "success()");
        return resultM41900d;
    }
}
