package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.ProgressUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class WorkProgressUpdater implements ProgressUpdater {

    /* JADX INFO: renamed from: c */
    static final String f49386c = Logger.m41906i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a */
    final WorkDatabase f49387a;

    /* JADX INFO: renamed from: b */
    final TaskExecutor f49388b;

    public WorkProgressUpdater(WorkDatabase workDatabase, TaskExecutor taskExecutor) {
        this.f49387a = workDatabase;
        this.f49388b = taskExecutor;
    }

    @Override // androidx.work.ProgressUpdater
    /* JADX INFO: renamed from: a */
    public ListenableFuture mo41930a(Context context, final UUID uuid, final Data data) {
        final SettableFuture settableFutureM42539s = SettableFuture.m42539s();
        this.f49388b.mo42541b(new Runnable() { // from class: androidx.work.impl.utils.WorkProgressUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                String string = uuid.toString();
                Logger loggerM41904e = Logger.m41904e();
                String str = WorkProgressUpdater.f49386c;
                loggerM41904e.mo41907a(str, "Updating progress for " + uuid + " (" + data + ")");
                WorkProgressUpdater.this.f49387a.m40520e();
                try {
                    WorkSpec workSpecMo42391y = WorkProgressUpdater.this.f49387a.mo42043L().mo42391y(string);
                    if (workSpecMo42391y == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (workSpecMo42391y.state == WorkInfo.State.RUNNING) {
                        WorkProgressUpdater.this.f49387a.mo42042K().mo42337d(new WorkProgress(string, data));
                    } else {
                        Logger.m41904e().mo41914k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                    }
                    settableFutureM42539s.mo42528o(null);
                    WorkProgressUpdater.this.f49387a.m40517D();
                } catch (Throwable th) {
                    try {
                        Logger.m41904e().mo41910d(WorkProgressUpdater.f49386c, "Error updating Worker progress", th);
                        settableFutureM42539s.mo42529p(th);
                    } finally {
                        WorkProgressUpdater.this.f49387a.m40524i();
                    }
                }
            }
        });
        return settableFutureM42539s;
    }
}
