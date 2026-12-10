package androidx.core.os;

import android.os.Handler;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes10.dex */
public final class ExecutorCompat {

    /* JADX INFO: loaded from: classes11.dex */
    private static class HandlerExecutor implements Executor {

        /* JADX INFO: renamed from: b */
        private final Handler f35686b;

        HandlerExecutor(Handler handler) {
            this.f35686b = (Handler) Preconditions.m27670h(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f35686b.post((Runnable) Preconditions.m27670h(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f35686b + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m27432a(Handler handler) {
        return new HandlerExecutor(handler);
    }
}
