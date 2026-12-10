package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "z", "Landroidx/compose/ui/geometry/Offset;", TtmlNode.TAG_P, "r", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FJF)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class TransformableStateKt$rememberTransformableState$1$1 extends Lambda implements Function3<Float, Offset, Float, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ State f7073g;

    /* JADX INFO: renamed from: b */
    public final void m4856b(float f3, long j3, float f4) {
        ((Function3) this.f7073g.getValue()).invoke(Float.valueOf(f3), Offset.m17453d(j3), Float.valueOf(f4));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m4856b(((Number) obj).floatValue(), ((Offset) obj2).getPackedValue(), ((Number) obj3).floatValue());
        return Unit.f175455a;
    }
}
