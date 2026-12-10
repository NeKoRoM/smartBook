package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.ConstraintsState;
import androidx.work.impl.constraints.OnConstraintsStateChangedListener;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.SynchronousExecutor;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.ListenableFuture;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR8\u0010$\u001a&\u0012\f\u0012\n !*\u0004\u0018\u00010\r0\r !*\u0012\u0012\f\u0012\n !*\u0004\u0018\u00010\r0\r\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R(\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010%\u001a\u0004\u0018\u00010\u00018G@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/ListenableWorker;", "Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/work/ListenableWorker$Result;", "startWork", "()Lcom/google/common/util/concurrent/ListenableFuture;", "onStopped", "Landroidx/work/impl/model/WorkSpec;", "workSpec", "Landroidx/work/impl/constraints/ConstraintsState;", "state", "e", "(Landroidx/work/impl/model/WorkSpec;Landroidx/work/impl/constraints/ConstraintsState;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/work/WorkerParameters;", "", "c", "Ljava/lang/Object;", "lock", "", "Z", "areConstraintsUnmet", "Landroidx/work/impl/utils/futures/SettableFuture;", "kotlin.jvm.PlatformType", "f", "Landroidx/work/impl/utils/futures/SettableFuture;", "future", "<set-?>", "g", "Landroidx/work/ListenableWorker;", "getDelegate", "()Landroidx/work/ListenableWorker;", "delegate", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
@SourceDebugExtension
public final class ConstraintTrackingWorker extends ListenableWorker implements OnConstraintsStateChangedListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WorkerParameters workerParameters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile boolean areConstraintsUnmet;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final SettableFuture future;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private ListenableWorker delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@NotNull Context appContext, @NotNull WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(workerParameters, "workerParameters");
        this.workerParameters = workerParameters;
        this.lock = new Object();
        this.future = SettableFuture.m42539s();
    }

    /* JADX INFO: renamed from: d */
    private final void m42549d() {
        if (this.future.isCancelled()) {
            return;
        }
        String strM41878k = getInputData().m41878k("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        Logger loggerM41904e = Logger.m41904e();
        Intrinsics.m151743i(loggerM41904e, "get()");
        if (strM41878k == null || strM41878k.length() == 0) {
            loggerM41904e.mo41909c(ConstraintTrackingWorkerKt.f49445a, "No worker to delegate to.");
            SettableFuture future = this.future;
            Intrinsics.m151743i(future, "future");
            ConstraintTrackingWorkerKt.m42556d(future);
            return;
        }
        ListenableWorker listenableWorkerM41966b = getWorkerFactory().m41966b(getApplicationContext(), strM41878k, this.workerParameters);
        this.delegate = listenableWorkerM41966b;
        if (listenableWorkerM41966b == null) {
            loggerM41904e.mo41907a(ConstraintTrackingWorkerKt.f49445a, "No worker to delegate to.");
            SettableFuture future2 = this.future;
            Intrinsics.m151743i(future2, "future");
            ConstraintTrackingWorkerKt.m42556d(future2);
            return;
        }
        WorkManagerImpl workManagerImplM42073l = WorkManagerImpl.m42073l(getApplicationContext());
        Intrinsics.m151743i(workManagerImplM42073l, "getInstance(applicationContext)");
        WorkSpecDao workSpecDaoMo42043L = workManagerImplM42073l.m42080q().mo42043L();
        String string = getId().toString();
        Intrinsics.m151743i(string, "id.toString()");
        WorkSpec workSpecMo42391y = workSpecDaoMo42043L.mo42391y(string);
        if (workSpecMo42391y == null) {
            SettableFuture future3 = this.future;
            Intrinsics.m151743i(future3, "future");
            ConstraintTrackingWorkerKt.m42556d(future3);
            return;
        }
        Trackers trackersM42079p = workManagerImplM42073l.m42079p();
        Intrinsics.m151743i(trackersM42079p, "workManagerImpl.trackers");
        WorkConstraintsTracker workConstraintsTracker = new WorkConstraintsTracker(trackersM42079p);
        CoroutineDispatcher coroutineDispatcherMo42540a = workManagerImplM42073l.m42081r().mo42540a();
        Intrinsics.m151743i(coroutineDispatcherMo42540a, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
        final Job jobM42217b = WorkConstraintsTrackerKt.m42217b(workConstraintsTracker, workSpecMo42391y, coroutineDispatcherMo42540a, this);
        this.future.addListener(new Runnable() { // from class: j.b
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.m42550f(jobM42217b);
            }
        }, new SynchronousExecutor());
        if (!workConstraintsTracker.m42211a(workSpecMo42391y)) {
            loggerM41904e.mo41907a(ConstraintTrackingWorkerKt.f49445a, "Constraints not met for delegate " + strM41878k + ". Requesting retry.");
            SettableFuture future4 = this.future;
            Intrinsics.m151743i(future4, "future");
            ConstraintTrackingWorkerKt.m42557e(future4);
            return;
        }
        loggerM41904e.mo41907a(ConstraintTrackingWorkerKt.f49445a, "Constraints met for delegate " + strM41878k);
        try {
            ListenableWorker listenableWorker = this.delegate;
            Intrinsics.m151741g(listenableWorker);
            final ListenableFuture listenableFutureStartWork = listenableWorker.startWork();
            Intrinsics.m151743i(listenableFutureStartWork, "delegate!!.startWork()");
            listenableFutureStartWork.addListener(new Runnable() { // from class: j.c
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintTrackingWorker.m42551g(this.f175375b, listenableFutureStartWork);
                }
            }, getBackgroundExecutor());
        } catch (Throwable th) {
            loggerM41904e.mo41908b(ConstraintTrackingWorkerKt.f49445a, "Delegated worker " + strM41878k + " threw exception in startWork.", th);
            synchronized (this.lock) {
                try {
                    if (!this.areConstraintsUnmet) {
                        SettableFuture future5 = this.future;
                        Intrinsics.m151743i(future5, "future");
                        ConstraintTrackingWorkerKt.m42556d(future5);
                    } else {
                        loggerM41904e.mo41907a(ConstraintTrackingWorkerKt.f49445a, "Constraints were unmet, Retrying.");
                        SettableFuture future6 = this.future;
                        Intrinsics.m151743i(future6, "future");
                        ConstraintTrackingWorkerKt.m42557e(future6);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m42550f(Job job) {
        Intrinsics.m151744j(job, "$job");
        job.mo148631c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m42551g(ConstraintTrackingWorker this$0, ListenableFuture innerFuture) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(innerFuture, "$innerFuture");
        synchronized (this$0.lock) {
            try {
                if (this$0.areConstraintsUnmet) {
                    SettableFuture future = this$0.future;
                    Intrinsics.m151743i(future, "future");
                    ConstraintTrackingWorkerKt.m42557e(future);
                } else {
                    this$0.future.mo42530q(innerFuture);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m42552h(ConstraintTrackingWorker this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m42549d();
    }

    @Override // androidx.work.impl.constraints.OnConstraintsStateChangedListener
    /* JADX INFO: renamed from: e */
    public void mo42124e(WorkSpec workSpec, ConstraintsState state) {
        Intrinsics.m151744j(workSpec, "workSpec");
        Intrinsics.m151744j(state, "state");
        Logger.m41904e().mo41907a(ConstraintTrackingWorkerKt.f49445a, "Constraints changed for " + workSpec);
        if (state instanceof ConstraintsState.ConstraintsNotMet) {
            synchronized (this.lock) {
                this.areConstraintsUnmet = true;
                Unit unit = Unit.f175455a;
            }
        }
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.delegate;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        listenableWorker.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new Runnable() { // from class: j.a
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintTrackingWorker.m42552h(this.f175373b);
            }
        });
        SettableFuture future = this.future;
        Intrinsics.m151743i(future, "future");
        return future;
    }
}
