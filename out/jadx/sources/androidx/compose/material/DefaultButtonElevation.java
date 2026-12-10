package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Stable
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material/DefaultButtonElevation;", "Landroidx/compose/material/ButtonElevation;", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/runtime/State;", "a", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DefaultButtonElevation implements ButtonElevation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float disabledElevation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float focusedElevation;

    private DefaultButtonElevation(float f3, float f4, float f5, float f6, float f7) {
        this.defaultElevation = f3;
        this.pressedElevation = f4;
        this.disabledElevation = f5;
        this.hoveredElevation = f6;
        this.focusedElevation = f7;
    }

    public /* synthetic */ DefaultButtonElevation(float f3, float f4, float f5, float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6, f7);
    }

    @Override // androidx.compose.material.ButtonElevation
    /* JADX INFO: renamed from: a */
    public State mo9335a(boolean z2, InteractionSource interactionSource, Composer composer, int i3) {
        float f3;
        composer.mo14936q(-1588756907);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1588756907, i3, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:506)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt.m15823f();
            composer.mo14902E(objMo14909L);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objMo14909L;
        boolean z3 = true;
        boolean z4 = (((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(interactionSource)) || (i3 & 48) == 32;
        Object objMo14909L2 = composer.mo14909L();
        if (z4 || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new DefaultButtonElevation$elevation$1$1(interactionSource, snapshotStateList, null);
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15220e(interactionSource, (Function2) objMo14909L2, composer, (i3 >> 3) & 14);
        Interaction interaction = (Interaction) CollectionsKt.m151095I0(snapshotStateList);
        if (!z2) {
            f3 = this.disabledElevation;
        } else if (interaction instanceof PressInteraction.Press) {
            f3 = this.pressedElevation;
        } else if (interaction instanceof HoverInteraction.Enter) {
            f3 = this.hoveredElevation;
        } else {
            f3 = interaction instanceof FocusInteraction.Focus ? this.focusedElevation : this.defaultElevation;
        }
        float f4 = f3;
        Object objMo14909L3 = composer.mo14909L();
        if (objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Animatable(C1840Dp.m23551d(f4), VectorConvertersKt.m3692e(C1840Dp.INSTANCE), null, null, 12, null);
            composer.mo14902E(objMo14909L3);
        }
        Animatable animatable = (Animatable) objMo14909L3;
        C1840Dp c1840DpM23551d = C1840Dp.m23551d(f4);
        boolean zMo14911N = composer.mo14911N(animatable) | composer.mo14939t(f4) | ((((i3 & 14) ^ 6) > 4 && composer.mo14938s(z2)) || (i3 & 6) == 4);
        if ((((i3 & 896) ^ 384) <= 256 || !composer.mo14935p(this)) && (i3 & 384) != 256) {
            z3 = false;
        }
        boolean zMo14911N2 = zMo14911N | z3 | composer.mo14911N(interaction);
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L4 == companion.m14946a()) {
            Object defaultButtonElevation$elevation$2$1 = new DefaultButtonElevation$elevation$2$1(animatable, f4, z2, this, interaction, null);
            composer.mo14902E(defaultButtonElevation$elevation$2$1);
            objMo14909L4 = defaultButtonElevation$elevation$2$1;
        }
        EffectsKt.m15220e(c1840DpM23551d, (Function2) objMo14909L4, composer, 0);
        State stateM3188g = animatable.m3188g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM3188g;
    }
}
