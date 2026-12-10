package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.Logger;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkSpecKt;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class WorkForegroundUpdater implements ForegroundUpdater {

    /* JADX INFO: renamed from: d */
    private static final String f49377d = Logger.m41906i("WMFgUpdater");

    /* JADX INFO: renamed from: a */
    private final TaskExecutor f49378a;

    /* JADX INFO: renamed from: b */
    final ForegroundProcessor f49379b;

    /* JADX INFO: renamed from: c */
    final WorkSpecDao f49380c;

    public WorkForegroundUpdater(WorkDatabase workDatabase, ForegroundProcessor foregroundProcessor, TaskExecutor taskExecutor) {
        this.f49379b = foregroundProcessor;
        this.f49378a = taskExecutor;
        this.f49380c = workDatabase.mo42043L();
    }

    @Override // androidx.work.ForegroundUpdater
    /* JADX INFO: renamed from: a */
    public ListenableFuture mo41891a(final Context context, final UUID uuid, final ForegroundInfo foregroundInfo) {
        final SettableFuture settableFutureM42539s = SettableFuture.m42539s();
        this.f49378a.mo42541b(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!settableFutureM42539s.isCancelled()) {
                        String string = uuid.toString();
                        WorkSpec workSpecMo42391y = WorkForegroundUpdater.this.f49380c.mo42391y(string);
                        if (workSpecMo42391y == null || workSpecMo42391y.state.m41937b()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        WorkForegroundUpdater.this.f49379b.mo41996a(string, foregroundInfo);
                        context.startService(SystemForegroundDispatcher.m42266f(context, WorkSpecKt.m42408a(workSpecMo42391y), foregroundInfo));
                    }
                    settableFutureM42539s.mo42528o(null);
                } catch (Throwable th) {
                    settableFutureM42539s.mo42529p(th);
                }
            }
        });
        return settableFutureM42539s;
    }
}
