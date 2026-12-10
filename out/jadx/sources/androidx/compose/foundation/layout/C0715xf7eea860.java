package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$waterfallPadding$$inlined$windowInsetsPadding$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "androidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C0715xf7eea860 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    /* JADX INFO: renamed from: b */
    public final Modifier m5613b(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(359872873);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(359872873, i3, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
        }
        WindowInsetsHolder windowInsetsHolderM5549c = WindowInsetsHolder.INSTANCE.m5549c(composer, 6);
        boolean zMo14935p = composer.mo14935p(windowInsetsHolderM5549c);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new InsetsPaddingModifier(windowInsetsHolderM5549c.getCom.ironsource.mediationsdk.d.g java.lang.String());
            composer.mo14902E(objMo14909L);
        }
        InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return insetsPaddingModifier;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m5613b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
