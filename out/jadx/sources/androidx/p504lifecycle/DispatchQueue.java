package androidx.p504lifecycle;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Landroidx/lifecycle/DispatchQueue;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "", "f", "(Ljava/lang/Runnable;)V", "h", "i", "g", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Lkotlin/coroutines/CoroutineContext;", "context", "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "a", "Z", C14170v8.h.f104171e0, "finished", "isDraining", "Ljava/util/Queue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Queue;", "queue", "lifecycle-common"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DispatchQueue {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean finished;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isDraining;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean paused = true;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Queue queue = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m31308d(DispatchQueue this$0, Runnable runnable) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(runnable, "$runnable");
        this$0.m31309f(runnable);
    }

    /* JADX INFO: renamed from: f */
    private final void m31309f(Runnable runnable) {
        if (!this.queue.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        m31312e();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31310b() {
        return this.finished || !this.paused;
    }

    /* JADX INFO: renamed from: c */
    public final void m31311c(CoroutineContext context, final Runnable runnable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(runnable, "runnable");
        MainCoroutineDispatcher mainCoroutineDispatcherMo158676G0 = Dispatchers.m158455c().mo158676G0();
        if (mainCoroutineDispatcherMo158676G0.mo31394s0(context) || m31310b()) {
            mainCoroutineDispatcherMo158676G0.mo21117Q(context, new Runnable() { // from class: androidx.lifecycle.b
                @Override // java.lang.Runnable
                public final void run() {
                    DispatchQueue.m31308d(this.f38401b, runnable);
                }
            });
        } else {
            m31309f(runnable);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m31312e() {
        if (this.isDraining) {
            return;
        }
        try {
            this.isDraining = true;
            while (!this.queue.isEmpty() && m31310b()) {
                Runnable runnable = (Runnable) this.queue.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
            this.isDraining = false;
        } catch (Throwable th) {
            this.isDraining = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m31313g() {
        this.finished = true;
        m31312e();
    }

    /* JADX INFO: renamed from: h */
    public final void m31314h() {
        this.paused = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m31315i() {
        if (this.paused) {
            if (this.finished) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.paused = false;
            m31312e();
        }
    }
}
