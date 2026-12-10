package androidx.media3.exoplayer.audio;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.media3.exoplayer.audio.x0 */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class ExecutorC2760x0 implements Executor {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Handler f41518b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f41518b.post(runnable);
    }
}
