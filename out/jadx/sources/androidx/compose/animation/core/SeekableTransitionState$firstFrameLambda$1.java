package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"S", "", "frameTimeNanos", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SeekableTransitionState$firstFrameLambda$1 extends Lambda implements Function1<Long, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SeekableTransitionState f5108g;

    /* JADX INFO: renamed from: b */
    public final void m3505b(long j3) {
        this.f5108g.lastFrameTimeNanos = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m3505b(((Number) obj).longValue());
        return Unit.f175455a;
    }
}
