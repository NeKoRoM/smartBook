package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/runtime/State;", "", "a", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PressInteractionKt {
    /* JADX INFO: renamed from: a */
    public static final State m4975a(InteractionSource interactionSource, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1692965168, i3, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:83)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
            composer.mo14902E(objMo14909L);
        }
        MutableState mutableState = (MutableState) objMo14909L;
        int i4 = i3 & 14;
        boolean z2 = ((i4 ^ 6) > 4 && composer.mo14935p(interactionSource)) || (i3 & 6) == 4;
        Object objMo14909L2 = composer.mo14909L();
        if (z2 || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new PressInteractionKt$collectIsPressedAsState$1$1(interactionSource, mutableState, null);
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15220e(interactionSource, (Function2) objMo14909L2, composer, i4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return mutableState;
    }
}
