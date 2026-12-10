package com.json.environment.workerthread;

import com.json.C13582i9;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class WorkerManager<T> {

    /* JADX INFO: renamed from: a */
    List<Callable<T>> f100058a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final ExecutorService f100059b;

    /* JADX INFO: loaded from: classes2.dex */
    public interface WorkEndedListener<T> {
        void onWorkCompleted(List<WorkerResult<T>> list, long j3);

        void onWorkFailed(String str);
    }

    public WorkerManager(@NotNull ExecutorService executorService) {
        this.f100059b = executorService;
    }

    public void addCallable(@NotNull Callable<T> callable) {
        this.f100058a.add(callable);
    }

    public void startWork(@NotNull WorkEndedListener<T> workEndedListener, long j3, @NotNull TimeUnit timeUnit) {
        WorkerResult.Canceled canceled;
        if (this.f100059b.isShutdown()) {
            workEndedListener.onWorkFailed("can not start work, executor has been shut down");
            return;
        }
        if (this.f100058a.isEmpty()) {
            workEndedListener.onWorkFailed("can not start work, callable list is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            List<Future<T>> listInvokeAll = this.f100059b.invokeAll(this.f100058a, j3, timeUnit);
            for (int i3 = 0; i3 < listInvokeAll.size(); i3++) {
                Future<T> future = listInvokeAll.get(i3);
                if (!future.isDone() || future.isCancelled()) {
                    canceled = new WorkerResult.Canceled(this.f100058a.get(i3));
                } else {
                    try {
                        arrayList.add(new WorkerResult.Completed(future.get()));
                    } catch (InterruptedException e3) {
                        e = e3;
                        C13582i9.m95343d().m95345a(e);
                        arrayList.add(new WorkerResult.Failed(this.f100058a.get(i3), e));
                    } catch (CancellationException e4) {
                        C13582i9.m95343d().m95345a(e4);
                        canceled = new WorkerResult.Canceled(this.f100058a.get(i3));
                        arrayList.add(canceled);
                    } catch (ExecutionException e5) {
                        e = e5;
                        C13582i9.m95343d().m95345a(e);
                        arrayList.add(new WorkerResult.Failed(this.f100058a.get(i3), e));
                    }
                }
                arrayList.add(canceled);
            }
            workEndedListener.onWorkCompleted(arrayList, System.currentTimeMillis() - jCurrentTimeMillis);
            this.f100059b.shutdownNow();
        } catch (Exception e6) {
            C13582i9.m95343d().m95345a(e6);
            IronLog.INTERNAL.error(e6.toString());
            workEndedListener.onWorkFailed("failed to invoke callables, error= " + e6.getMessage());
            this.f100059b.shutdownNow();
        }
    }
}
