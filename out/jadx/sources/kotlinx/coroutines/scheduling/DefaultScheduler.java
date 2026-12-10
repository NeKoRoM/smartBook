package kotlinx.coroutines.scheduling;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/DefaultScheduler;", "Lkotlinx/coroutines/scheduling/SchedulerCoroutineDispatcher;", "<init>", "()V", "", "parallelism", "", "name", "Lkotlinx/coroutines/CoroutineDispatcher;", "y0", "(ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DefaultScheduler extends SchedulerCoroutineDispatcher {

    /* JADX INFO: renamed from: j */
    public static final DefaultScheduler f182335j = new DefaultScheduler();

    private DefaultScheduler() {
        super(TasksKt.f182355c, TasksKt.f182356d, TasksKt.f182357e, TasksKt.f182353a);
    }

    @Override // kotlinx.coroutines.scheduling.SchedulerCoroutineDispatcher, kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.Default";
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: y0 */
    public CoroutineDispatcher mo158394y0(int parallelism, String name) {
        LimitedDispatcherKt.m159439a(parallelism);
        return parallelism >= TasksKt.f182355c ? LimitedDispatcherKt.m159440b(this, name) : super.mo158394y0(parallelism, name);
    }
}
