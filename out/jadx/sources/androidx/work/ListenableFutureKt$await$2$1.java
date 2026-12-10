package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m150671d2 = {"<anonymous>", "", "R", "run"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ListenableFutureKt$await$2$1 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ CancellableContinuation f48721b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ListenableFuture f48722c;

    public ListenableFutureKt$await$2$1(CancellableContinuation cancellableContinuation, ListenableFuture listenableFuture) {
        this.f48721b = cancellableContinuation;
        this.f48722c = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            CancellableContinuation cancellableContinuation = this.f48721b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m150685b(this.f48722c.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.f48721b.mo158302m(cause);
                return;
            }
            CancellableContinuation cancellableContinuation2 = this.f48721b;
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
        }
    }
}
