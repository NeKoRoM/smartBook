package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class ToggleableKt$triStateToggleable$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ToggleableState f9474g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ boolean f9475h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Role f9476i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f9477j;

    /* JADX INFO: renamed from: b */
    public final Modifier m6851b(Modifier modifier, Composer composer, int i3) {
        MutableInteractionSource mutableInteractionSource;
        composer.mo14936q(-1808118329);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1808118329, i3, -1, "androidx.compose.foundation.selection.triStateToggleable.<anonymous> (Toggleable.kt:306)");
        }
        Indication indication = (Indication) composer.mo14900C(IndicationKt.m4096a());
        if (indication instanceof IndicationNodeFactory) {
            composer.mo14936q(-1060535216);
            composer.mo14933n();
            mutableInteractionSource = null;
        } else {
            composer.mo14936q(-1060427243);
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = InteractionSourceKt.m4968a();
                composer.mo14902E(objMo14909L);
            }
            mutableInteractionSource = (MutableInteractionSource) objMo14909L;
            composer.mo14933n();
        }
        Modifier modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, this.f9474g, mutableInteractionSource, indication, this.f9475h, this.f9476i, this.f9477j);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM6847e;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m6851b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
