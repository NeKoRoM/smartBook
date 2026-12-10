package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001bR\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m150671d2 = {"Landroidx/compose/material/DefaultSwitchColors;", "Landroidx/compose/material/SwitchColors;", "Landroidx/compose/ui/graphics/Color;", "checkedThumbColor", "checkedTrackColor", "uncheckedThumbColor", "uncheckedTrackColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "checked", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "a", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultSwitchColors implements SwitchColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long checkedThumbColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long checkedTrackColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long uncheckedThumbColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long uncheckedTrackColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long disabledCheckedThumbColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long disabledCheckedTrackColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long disabledUncheckedThumbColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long disabledUncheckedTrackColor;

    private DefaultSwitchColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.checkedThumbColor = j3;
        this.checkedTrackColor = j4;
        this.uncheckedThumbColor = j5;
        this.uncheckedTrackColor = j6;
        this.disabledCheckedThumbColor = j7;
        this.disabledCheckedTrackColor = j8;
        this.disabledUncheckedThumbColor = j9;
        this.disabledUncheckedTrackColor = j10;
    }

    public /* synthetic */ DefaultSwitchColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10);
    }

    @Override // androidx.compose.material.SwitchColors
    /* JADX INFO: renamed from: a */
    public State mo9504a(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-1176343362);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1176343362, i3, -1, "androidx.compose.material.DefaultSwitchColors.trackColor (Switch.kt:382)");
        }
        if (z2) {
            j3 = z3 ? this.checkedTrackColor : this.uncheckedTrackColor;
        } else {
            j3 = z3 ? this.disabledCheckedTrackColor : this.disabledUncheckedTrackColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.SwitchColors
    /* JADX INFO: renamed from: b */
    public State mo9505b(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-66424183);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-66424183, i3, -1, "androidx.compose.material.DefaultSwitchColors.thumbColor (Switch.kt:371)");
        }
        if (z2) {
            j3 = z3 ? this.checkedThumbColor : this.uncheckedThumbColor;
        } else {
            j3 = z3 ? this.disabledCheckedThumbColor : this.disabledUncheckedThumbColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DefaultSwitchColors.class != other.getClass()) {
            return false;
        }
        DefaultSwitchColors defaultSwitchColors = (DefaultSwitchColors) other;
        return Color.m17828n(this.checkedThumbColor, defaultSwitchColors.checkedThumbColor) && Color.m17828n(this.checkedTrackColor, defaultSwitchColors.checkedTrackColor) && Color.m17828n(this.uncheckedThumbColor, defaultSwitchColors.uncheckedThumbColor) && Color.m17828n(this.uncheckedTrackColor, defaultSwitchColors.uncheckedTrackColor) && Color.m17828n(this.disabledCheckedThumbColor, defaultSwitchColors.disabledCheckedThumbColor) && Color.m17828n(this.disabledCheckedTrackColor, defaultSwitchColors.disabledCheckedTrackColor) && Color.m17828n(this.disabledUncheckedThumbColor, defaultSwitchColors.disabledUncheckedThumbColor) && Color.m17828n(this.disabledUncheckedTrackColor, defaultSwitchColors.disabledUncheckedTrackColor);
    }

    public int hashCode() {
        return (((((((((((((Color.m17834t(this.checkedThumbColor) * 31) + Color.m17834t(this.checkedTrackColor)) * 31) + Color.m17834t(this.uncheckedThumbColor)) * 31) + Color.m17834t(this.uncheckedTrackColor)) * 31) + Color.m17834t(this.disabledCheckedThumbColor)) * 31) + Color.m17834t(this.disabledCheckedTrackColor)) * 31) + Color.m17834t(this.disabledUncheckedThumbColor)) * 31) + Color.m17834t(this.disabledUncheckedTrackColor);
    }
}
