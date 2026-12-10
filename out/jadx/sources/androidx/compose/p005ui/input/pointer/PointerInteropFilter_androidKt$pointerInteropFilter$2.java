package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class PointerInteropFilter_androidKt$pointerInteropFilter$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f27903g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ RequestDisallowInterceptTouchEvent f27904h;

    /* JADX INFO: renamed from: b */
    public final Modifier m19456b(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(374375707);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(374375707, i3, -1, "androidx.compose.ui.input.pointer.pointerInteropFilter.<anonymous> (PointerInteropFilter.android.kt:78)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new PointerInteropFilter();
            composer.mo14902E(objMo14909L);
        }
        PointerInteropFilter pointerInteropFilter = (PointerInteropFilter) objMo14909L;
        pointerInteropFilter.m19443d(this.f27903g);
        pointerInteropFilter.m19444e(this.f27904h);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return pointerInteropFilter;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m19456b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
