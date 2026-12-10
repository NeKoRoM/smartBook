package retrofit2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class AndroidMainExecutor implements Executor {

    /* JADX INFO: renamed from: b */
    private final Handler f187596b = new Handler(Looper.getMainLooper());

    AndroidMainExecutor() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f187596b.post(runnable);
    }
}
