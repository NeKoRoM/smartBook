package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"R", "P", "Lkotlin/Pair;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class MovableContentKt$movableContentWithReceiverOf$movableContent$2 extends Lambda implements Function3<Pair<Object, Object>, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function4 f24824g;

    /* JADX INFO: renamed from: b */
    public final void m15310b(Pair pair, Composer composer, int i3) {
        if ((i3 & 6) == 0) {
            i3 |= (i3 & 8) == 0 ? composer.mo14935p(pair) : composer.mo14911N(pair) ? 4 : 2;
        }
        if ((i3 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(812082854, i3, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:197)");
        }
        this.f24824g.mo2346z(pair.m150681e(), pair.m150682f(), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m15310b((Pair) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
