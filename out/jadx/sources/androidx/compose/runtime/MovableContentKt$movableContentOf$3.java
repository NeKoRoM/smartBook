package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"P1", "P2", "p1", "p2", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class MovableContentKt$movableContentOf$3 extends Lambda implements Function4<Object, Object, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MovableContent f24812g;

    /* JADX INFO: renamed from: b */
    public final void m15297b(Object obj, Object obj2, Composer composer, int i3) {
        int i4;
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composer.mo14935p(obj) : composer.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composer.mo14935p(obj2) : composer.mo14911N(obj2) ? 32 : 16;
        }
        if ((i4 & 147) == 146 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1200019734, i4, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:89)");
        }
        composer.mo14904G(this.f24812g, TuplesKt.m150704a(obj, obj2));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        m15297b(obj, obj2, (Composer) obj3, ((Number) obj4).intValue());
        return Unit.f175455a;
    }
}
