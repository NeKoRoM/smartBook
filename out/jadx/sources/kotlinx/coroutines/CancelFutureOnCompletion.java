package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lkotlinx/coroutines/CancelFutureOnCompletion;", "Lkotlinx/coroutines/JobNode;", "", "cause", "", "v", "(Ljava/lang/Throwable;)V", "Ljava/util/concurrent/Future;", "g", "Ljava/util/concurrent/Future;", "future", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class CancelFutureOnCompletion extends JobNode {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Future future;

    @Override // kotlinx.coroutines.JobNode
    /* JADX INFO: renamed from: u */
    public boolean mo158268u() {
        return false;
    }

    @Override // kotlinx.coroutines.JobNode
    /* JADX INFO: renamed from: v */
    public void mo158269v(Throwable cause) {
        if (cause != null) {
            this.future.cancel(false);
        }
    }
}
