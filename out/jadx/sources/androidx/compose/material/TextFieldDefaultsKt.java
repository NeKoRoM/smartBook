package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aH\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m150671d2 = {"", "enabled", "isError", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/material/TextFieldColors;", "colors", "Landroidx/compose/ui/unit/Dp;", "focusedBorderThickness", "unfocusedBorderThickness", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "focused", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldDefaultsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final State m10392b(boolean z2, boolean z3, InteractionSource interactionSource, TextFieldColors textFieldColors, float f3, float f4, Composer composer, int i3) {
        State stateM15832o;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1097899920, i3, -1, "androidx.compose.material.animateBorderStrokeAsState (TextFieldDefaults.kt:982)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        State stateMo9512e = textFieldColors.mo9512e(z2, z3, interactionSource, composer, i3 & 8190);
        float f5 = m10393c(stateM4962a) ? f3 : f4;
        if (z2) {
            composer.mo14936q(772641254);
            stateM15832o = AnimateAsStateKt.m3211c(f5, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(772737540);
            stateM15832o = SnapshotStateKt.m15832o(C1840Dp.m23551d(f4), composer, (i3 >> 15) & 14);
            composer.mo14933n();
        }
        State stateM15832o2 = SnapshotStateKt.m15832o(new BorderStroke(((C1840Dp) stateM15832o.getValue()).getValue(), new SolidColor(((Color) stateMo9512e.getValue()).getValue(), null), null), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o2;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m10393c(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }
}
