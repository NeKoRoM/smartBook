package androidx.compose.runtime;

import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u00022\u0006\u0010\u0007\u001a\u00028\u0003H\u000b¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"P1", "P2", "P3", "P4", "p1", "p2", "p3", "p4", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class MovableContentKt$movableContentOf$5 extends Lambda implements Function6<Object, Object, Object, Object, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MovableContent f24814g;

    /* JADX INFO: renamed from: b */
    public final void m15300b(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i3) {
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
        if ((i3 & 3072) == 0) {
            i4 |= (i3 & 4096) == 0 ? composer.mo14935p(obj4) : composer.mo14911N(obj4) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 9363) == 9362 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1741877681, i4, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:147)");
        }
        composer.mo14904G(this.f24814g, TuplesKt.m150704a(TuplesKt.m150704a(obj, obj2), TuplesKt.m150704a(obj3, obj4)));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        m15300b(obj, obj2, obj3, obj4, (Composer) obj5, ((Number) obj6).intValue());
        return Unit.f175455a;
    }
}
