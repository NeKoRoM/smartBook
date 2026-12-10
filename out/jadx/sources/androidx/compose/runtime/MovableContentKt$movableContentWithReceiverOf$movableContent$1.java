package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"R", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class MovableContentKt$movableContentWithReceiverOf$movableContent$1 extends Lambda implements Function3<Object, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function3 f24823g;

    /* JADX INFO: renamed from: b */
    public final void m15309b(Object obj, Composer composer, int i3) {
        if ((i3 & 6) == 0) {
            i3 |= (i3 & 8) == 0 ? composer.mo14935p(obj) : composer.mo14911N(obj) ? 4 : 2;
        }
        if ((i3 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(250838178, i3, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:170)");
        }
        this.f24823g.invoke(obj, composer, Integer.valueOf(i3 & 14));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m15309b(obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
