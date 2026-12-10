package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class WorkForegroundRunnable implements Runnable {

    /* JADX INFO: renamed from: i */
    static final String f49368i = Logger.m41906i("WorkForegroundRunnable");

    /* JADX INFO: renamed from: b */
    final SettableFuture f49369b = SettableFuture.m42539s();

    /* JADX INFO: renamed from: c */
    final Context f49370c;

    /* JADX INFO: renamed from: d */
    final WorkSpec f49371d;

    /* JADX INFO: renamed from: f */
    final ListenableWorker f49372f;

    /* JADX INFO: renamed from: g */
    final ForegroundUpdater f49373g;

    /* JADX INFO: renamed from: h */
    final TaskExecutor f49374h;

    public WorkForegroundRunnable(Context context, WorkSpec workSpec, ListenableWorker listenableWorker, ForegroundUpdater foregroundUpdater, TaskExecutor taskExecutor) {
        this.f49370c = context;
        this.f49371d = workSpec;
        this.f49372f = listenableWorker;
        this.f49373g = foregroundUpdater;
        this.f49374h = taskExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m42505c(SettableFuture settableFuture) {
        if (this.f49369b.isCancelled()) {
            settableFuture.cancel(true);
        } else {
            settableFuture.mo42530q(this.f49372f.getForegroundInfoAsync());
        }
    }

    /* JADX INFO: renamed from: b */
    public ListenableFuture m42506b() {
        return this.f49369b;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f49371d.expedited || Build.VERSION.SDK_INT >= 31) {
            this.f49369b.mo42528o(null);
            return;
        }
        final SettableFuture settableFutureM42539s = SettableFuture.m42539s();
        this.f49374h.mo42542c().execute(new Runnable() { // from class: androidx.work.impl.utils.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f49433b.m42505c(settableFutureM42539s);
            }
        });
        settableFutureM42539s.addListener(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                if (WorkForegroundRunnable.this.f49369b.isCancelled()) {
                    return;
                }
                try {
                    ForegroundInfo foregroundInfo = (ForegroundInfo) settableFutureM42539s.get();
                    if (foregroundInfo == null) {
                        throw new IllegalStateException("Worker was marked important (" + WorkForegroundRunnable.this.f49371d.workerClassName + ") but did not provide ForegroundInfo");
                    }
                    Logger.m41904e().mo41907a(WorkForegroundRunnable.f49368i, "Updating notification for " + WorkForegroundRunnable.this.f49371d.workerClassName);
                    WorkForegroundRunnable workForegroundRunnable = WorkForegroundRunnable.this;
                    workForegroundRunnable.f49369b.mo42530q(workForegroundRunnable.f49373g.mo41891a(workForegroundRunnable.f49370c, workForegroundRunnable.f49372f.getId(), foregroundInfo));
                } catch (Throwable th) {
                    WorkForegroundRunnable.this.f49369b.mo42529p(th);
                }
            }
        }, this.f49374h.mo42542c());
    }
}
