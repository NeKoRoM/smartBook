package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0002H\u000b¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"P1", "P2", "P3", "p1", "p2", "p3", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class MovableContentKt$movableContentOf$4 extends Lambda implements Function5<Object, Object, Object, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MovableContent f24813g;

    /* JADX INFO: renamed from: b */
    public final void m15298b(Object obj, Object obj2, Object obj3, Composer composer, int i3) {
        int i4;
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composer.mo14935p(obj) : composer.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composer.mo14935p(obj2) : composer.mo14911N(obj2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? composer.mo14935p(obj3) : composer.mo14911N(obj3) ? 256 : 128;
        }
        if ((i4 & 1171) == 1170 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1083870185, i4, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:118)");
        }
        composer.mo14904G(this.f24813g, TuplesKt.m150704a(TuplesKt.m150704a(obj, obj2), obj3));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: w */
    public /* bridge */ /* synthetic */ Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        m15298b(obj, obj2, obj3, (Composer) obj4, ((Number) obj5).intValue());
        return Unit.f175455a;
    }
}
