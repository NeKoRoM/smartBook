package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/material3/RadioButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "selected", "Landroidx/compose/runtime/State;", "a", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getSelectedColor-0d7_KjU", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getUnselectedColor-0d7_KjU", "c", "getDisabledSelectedColor-0d7_KjU", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDisabledUnselectedColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RadioButtonColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long selectedColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long unselectedColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long disabledSelectedColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long disabledUnselectedColor;

    private RadioButtonColors(long j3, long j4, long j5, long j6) {
        this.selectedColor = j3;
        this.unselectedColor = j4;
        this.disabledSelectedColor = j5;
        this.disabledUnselectedColor = j6;
    }

    public /* synthetic */ RadioButtonColors(long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6);
    }

    /* JADX INFO: renamed from: a */
    public final State m12466a(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        State stateM15832o;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1840145292, i3, -1, "androidx.compose.material3.RadioButtonColors.radioColor (RadioButton.kt:228)");
        }
        if (z2 && z3) {
            j3 = this.selectedColor;
        } else if (!z2 || z3) {
            j3 = (z2 || !z3) ? this.disabledUnselectedColor : this.disabledSelectedColor;
        } else {
            j3 = this.unselectedColor;
        }
        long j4 = j3;
        if (z2) {
            composer.mo14936q(350067971);
            stateM15832o = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(350170674);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j4), composer, 0);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof RadioButtonColors)) {
            return false;
        }
        RadioButtonColors radioButtonColors = (RadioButtonColors) other;
        return Color.m17828n(this.selectedColor, radioButtonColors.selectedColor) && Color.m17828n(this.unselectedColor, radioButtonColors.unselectedColor) && Color.m17828n(this.disabledSelectedColor, radioButtonColors.disabledSelectedColor) && Color.m17828n(this.disabledUnselectedColor, radioButtonColors.disabledUnselectedColor);
    }

    public int hashCode() {
        return (((((Color.m17834t(this.selectedColor) * 31) + Color.m17834t(this.unselectedColor)) * 31) + Color.m17834t(this.disabledSelectedColor)) * 31) + Color.m17834t(this.disabledUnselectedColor);
    }
}
