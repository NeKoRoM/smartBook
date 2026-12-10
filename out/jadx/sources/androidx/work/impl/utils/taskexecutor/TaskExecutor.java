package androidx.work.impl.utils.taskexecutor;

import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public interface TaskExecutor {
    /* JADX INFO: renamed from: a */
    CoroutineDispatcher mo42540a();

    /* JADX INFO: renamed from: b */
    void mo42541b(Runnable runnable);

    /* JADX INFO: renamed from: c */
    Executor mo42542c();

    /* JADX INFO: renamed from: d */
    SerialExecutor mo42543d();
}
