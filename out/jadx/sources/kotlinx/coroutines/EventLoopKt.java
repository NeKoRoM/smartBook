package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlinx/coroutines/EventLoop;", "a", "()Lkotlinx/coroutines/EventLoop;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EventLoopKt {
    /* JADX INFO: renamed from: a */
    public static final EventLoop m158493a() {
        return new BlockingEventLoop(Thread.currentThread());
    }

    /* JADX INFO: renamed from: b */
    public static final long m158494b() {
        EventLoop eventLoopM158651a = ThreadLocalEventLoop.f180811a.m158651a();
        if (eventLoopM158651a != null) {
            return eventLoopM158651a.mo158467W0();
        }
        return Long.MAX_VALUE;
    }
}
