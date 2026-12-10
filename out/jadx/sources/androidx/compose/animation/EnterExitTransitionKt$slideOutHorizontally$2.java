package androidx.compose.animation;

import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/ui/unit/IntSize;", "it", "Landroidx/compose/ui/unit/IntOffset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J"}, m150672k = 3, m150673mv = {1, 8, 0})
final class EnterExitTransitionKt$slideOutHorizontally$2 extends Lambda implements Function1<IntSize, IntOffset> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f4531g;

    /* JADX INFO: renamed from: b */
    public final long m2904b(long j3) {
        return IntOffsetKt.m23610a(((Number) this.f4531g.invoke(Integer.valueOf(IntSize.m23637g(j3)))).intValue(), 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return IntOffset.m23595b(m2904b(((IntSize) obj).getPackedValue()));
    }
}
