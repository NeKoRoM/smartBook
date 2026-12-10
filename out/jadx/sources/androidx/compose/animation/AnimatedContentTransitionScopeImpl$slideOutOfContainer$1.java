package androidx.compose.animation;

import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"S", "", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Integer;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class AnimatedContentTransitionScopeImpl$slideOutOfContainer$1 extends Lambda implements Function1<Integer, Integer> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AnimatedContentTransitionScopeImpl f4304g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f4305h;

    /* JADX INFO: renamed from: b */
    public final Integer m2743b(int i3) {
        State state = (State) this.f4304g.getTargetSizeMap().m2595d(this.f4304g.getTransition().m3612q());
        return (Integer) this.f4305h.invoke(Integer.valueOf((-IntOffset.m23601h(this.f4304g.m2712g(IntSizeKt.m23642a(i3, i3), state != null ? ((IntSize) state.getValue()).getPackedValue() : IntSize.INSTANCE.m23641a()))) - i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m2743b(((Number) obj).intValue());
    }
}
