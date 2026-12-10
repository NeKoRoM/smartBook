package androidx.compose.animation;

import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"S", "", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Integer;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class AnimatedContentTransitionScopeImpl$slideIntoContainer$1 extends Lambda implements Function1<Integer, Integer> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f4296g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ AnimatedContentTransitionScopeImpl f4297h;

    /* JADX INFO: renamed from: b */
    public final Integer m2739b(int i3) {
        return (Integer) this.f4296g.invoke(Integer.valueOf(IntSize.m23637g(this.f4297h.m2715l()) - IntOffset.m23601h(this.f4297h.m2712g(IntSizeKt.m23642a(i3, i3), this.f4297h.m2715l()))));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m2739b(((Number) obj).intValue());
    }
}
