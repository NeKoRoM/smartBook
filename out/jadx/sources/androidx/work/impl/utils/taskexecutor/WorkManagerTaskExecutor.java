package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.SerialExecutorImpl;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class WorkManagerTaskExecutor implements TaskExecutor {

    /* JADX INFO: renamed from: a */
    private final SerialExecutorImpl f49435a;

    /* JADX INFO: renamed from: b */
    private final CoroutineDispatcher f49436b;

    /* JADX INFO: renamed from: c */
    final Handler f49437c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    private final Executor f49438d = new Executor() { // from class: androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            WorkManagerTaskExecutor.this.f49437c.post(runnable);
        }
    };

    public WorkManagerTaskExecutor(Executor executor) {
        SerialExecutorImpl serialExecutorImpl = new SerialExecutorImpl(executor);
        this.f49435a = serialExecutorImpl;
        this.f49436b = ExecutorsKt.m158506b(serialExecutorImpl);
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    /* JADX INFO: renamed from: a */
    public CoroutineDispatcher mo42540a() {
        return this.f49436b;
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo42541b(Runnable runnable) {
        AbstractC3715a.m42545a(this, runnable);
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    /* JADX INFO: renamed from: c */
    public Executor mo42542c() {
        return this.f49438d;
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SerialExecutorImpl mo42543d() {
        return this.f49435a;
    }
}
