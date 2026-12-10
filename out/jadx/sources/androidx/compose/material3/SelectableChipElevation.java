package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b$\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'²\u0006\u0010\u0010&\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/material3/SelectableChipElevation;", "", "Landroidx/compose/ui/unit/Dp;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/runtime/State;", "c", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "getElevation-D9Ej5fM", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getPressedElevation-D9Ej5fM", "getFocusedElevation-D9Ej5fM", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getHoveredElevation-D9Ej5fM", "e", "getDraggedElevation-D9Ej5fM", "getDisabledElevation-D9Ej5fM", "Landroidx/compose/foundation/interaction/Interaction;", "lastInteraction", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectableChipElevation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float elevation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float draggedElevation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float disabledElevation;

    private SelectableChipElevation(float f3, float f4, float f5, float f6, float f7, float f8) {
        this.elevation = f3;
        this.pressedElevation = f4;
        this.focusedElevation = f5;
        this.hoveredElevation = f6;
        this.draggedElevation = f7;
        this.disabledElevation = f8;
    }

    public /* synthetic */ SelectableChipElevation(float f3, float f4, float f5, float f6, float f7, float f8, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6, f7, f8);
    }

    /* JADX INFO: renamed from: c */
    private final State m12663c(boolean z2, InteractionSource interactionSource, Composer composer, int i3) {
        float f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(664514136, i3, -1, "androidx.compose.material3.SelectableChipElevation.animateElevation (Chip.kt:2318)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt.m15823f();
            composer.mo14902E(objMo14909L);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objMo14909L;
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
            composer.mo14902E(objMo14909L2);
        }
        MutableState mutableState = (MutableState) objMo14909L2;
        boolean z3 = true;
        boolean z4 = (((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(interactionSource)) || (i3 & 48) == 32;
        Object objMo14909L3 = composer.mo14909L();
        if (z4 || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new SelectableChipElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composer.mo14902E(objMo14909L3);
        }
        EffectsKt.m15220e(interactionSource, (Function2) objMo14909L3, composer, (i3 >> 3) & 14);
        Interaction interaction = (Interaction) CollectionsKt.m151095I0(snapshotStateList);
        if (!z2) {
            f3 = this.disabledElevation;
        } else if (interaction instanceof PressInteraction.Press) {
            f3 = this.pressedElevation;
        } else if (interaction instanceof HoverInteraction.Enter) {
            f3 = this.hoveredElevation;
        } else if (interaction instanceof FocusInteraction.Focus) {
            f3 = this.focusedElevation;
        } else {
            f3 = interaction instanceof DragInteraction.Start ? this.draggedElevation : this.elevation;
        }
        float f4 = f3;
        Object objMo14909L4 = composer.mo14909L();
        if (objMo14909L4 == companion.m14946a()) {
            objMo14909L4 = new Animatable(C1840Dp.m23551d(f4), VectorConvertersKt.m3692e(C1840Dp.INSTANCE), null, null, 12, null);
            composer.mo14902E(objMo14909L4);
        }
        Animatable animatable = (Animatable) objMo14909L4;
        C1840Dp c1840DpM23551d = C1840Dp.m23551d(f4);
        boolean zMo14911N = composer.mo14911N(animatable) | composer.mo14939t(f4);
        if ((((i3 & 14) ^ 6) <= 4 || !composer.mo14938s(z2)) && (i3 & 6) != 4) {
            z3 = false;
        }
        boolean zMo14911N2 = zMo14911N | z3 | composer.mo14911N(interaction);
        Object objMo14909L5 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L5 == companion.m14946a()) {
            Object selectableChipElevation$animateElevation$2$1 = new SelectableChipElevation$animateElevation$2$1(animatable, f4, z2, interaction, mutableState, null);
            composer.mo14902E(selectableChipElevation$animateElevation$2$1);
            objMo14909L5 = selectableChipElevation$animateElevation$2$1;
        }
        EffectsKt.m15220e(c1840DpM23551d, (Function2) objMo14909L5, composer, 0);
        State stateM3188g = animatable.m3188g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3188g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Interaction m12664d(MutableState mutableState) {
        return (Interaction) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m12665e(MutableState mutableState, Interaction interaction) {
        mutableState.setValue(interaction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof SelectableChipElevation)) {
            return false;
        }
        SelectableChipElevation selectableChipElevation = (SelectableChipElevation) other;
        return C1840Dp.m23555j(this.elevation, selectableChipElevation.elevation) && C1840Dp.m23555j(this.pressedElevation, selectableChipElevation.pressedElevation) && C1840Dp.m23555j(this.focusedElevation, selectableChipElevation.focusedElevation) && C1840Dp.m23555j(this.hoveredElevation, selectableChipElevation.hoveredElevation) && C1840Dp.m23555j(this.disabledElevation, selectableChipElevation.disabledElevation);
    }

    /* JADX INFO: renamed from: f */
    public final State m12666f(boolean z2, InteractionSource interactionSource, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1888175651, i3, -1, "androidx.compose.material3.SelectableChipElevation.shadowElevation (Chip.kt:2310)");
        }
        State stateM12663c = m12663c(z2, interactionSource, composer, i3 & 1022);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM12663c;
    }

    public int hashCode() {
        return (((((((C1840Dp.m23556k(this.elevation) * 31) + C1840Dp.m23556k(this.pressedElevation)) * 31) + C1840Dp.m23556k(this.focusedElevation)) * 31) + C1840Dp.m23556k(this.hoveredElevation)) * 31) + C1840Dp.m23556k(this.disabledElevation);
    }
}
