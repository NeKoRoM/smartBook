package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class ClickableKt$clickableWithIndicationIfNeeded$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Indication f5675g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function2 f5676h;

    /* JADX INFO: renamed from: b */
    public final Modifier m3957b(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(-1525724089);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1525724089, i3, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = InteractionSourceKt.m4968a();
            composer.mo14902E(objMo14909L);
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L;
        Modifier modifierMo2732j0 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, this.f5675g).mo2732j0((Modifier) this.f5676h.invoke(mutableInteractionSource, null));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierMo2732j0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3957b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
