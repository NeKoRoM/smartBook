package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0015\u0010\u0013J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001eR\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m150671d2 = {"Landroidx/compose/material/DefaultSelectableChipColors;", "Landroidx/compose/material/SelectableChipColors;", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "leadingIconColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "<init>", "(JJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "selected", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "e", "f", "g", "h", "i", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalMaterialApi
final class DefaultSelectableChipColors implements SelectableChipColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long leadingIconColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long disabledBackgroundColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long disabledContentColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long disabledLeadingIconColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long selectedBackgroundColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long selectedContentColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long selectedLeadingIconColor;

    private DefaultSelectableChipColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        this.backgroundColor = j3;
        this.contentColor = j4;
        this.leadingIconColor = j5;
        this.disabledBackgroundColor = j6;
        this.disabledContentColor = j7;
        this.disabledLeadingIconColor = j8;
        this.selectedBackgroundColor = j9;
        this.selectedContentColor = j10;
        this.selectedLeadingIconColor = j11;
    }

    public /* synthetic */ DefaultSelectableChipColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11);
    }

    @Override // androidx.compose.material.SelectableChipColors
    /* JADX INFO: renamed from: b */
    public State mo9498b(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(189838188);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(189838188, i3, -1, "androidx.compose.material.DefaultSelectableChipColors.leadingIconColor (Chip.kt:680)");
        }
        if (z2) {
            j3 = !z3 ? this.leadingIconColor : this.selectedLeadingIconColor;
        } else {
            j3 = this.disabledLeadingIconColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.SelectableChipColors
    /* JADX INFO: renamed from: c */
    public State mo9499c(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(2025240134);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2025240134, i3, -1, "androidx.compose.material.DefaultSelectableChipColors.contentColor (Chip.kt:670)");
        }
        if (z2) {
            j3 = !z3 ? this.contentColor : this.selectedContentColor;
        } else {
            j3 = this.disabledContentColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.SelectableChipColors
    /* JADX INFO: renamed from: d */
    public State mo9500d(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-403836585);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-403836585, i3, -1, "androidx.compose.material.DefaultSelectableChipColors.backgroundColor (Chip.kt:660)");
        }
        if (z2) {
            j3 = !z3 ? this.backgroundColor : this.selectedBackgroundColor;
        } else {
            j3 = this.disabledBackgroundColor;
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
        if (other == null || DefaultSelectableChipColors.class != other.getClass()) {
            return false;
        }
        DefaultSelectableChipColors defaultSelectableChipColors = (DefaultSelectableChipColors) other;
        return Color.m17828n(this.backgroundColor, defaultSelectableChipColors.backgroundColor) && Color.m17828n(this.contentColor, defaultSelectableChipColors.contentColor) && Color.m17828n(this.leadingIconColor, defaultSelectableChipColors.leadingIconColor) && Color.m17828n(this.disabledBackgroundColor, defaultSelectableChipColors.disabledBackgroundColor) && Color.m17828n(this.disabledContentColor, defaultSelectableChipColors.disabledContentColor) && Color.m17828n(this.disabledLeadingIconColor, defaultSelectableChipColors.disabledLeadingIconColor) && Color.m17828n(this.selectedBackgroundColor, defaultSelectableChipColors.selectedBackgroundColor) && Color.m17828n(this.selectedContentColor, defaultSelectableChipColors.selectedContentColor) && Color.m17828n(this.selectedLeadingIconColor, defaultSelectableChipColors.selectedLeadingIconColor);
    }

    public int hashCode() {
        return (((((((((((((((Color.m17834t(this.backgroundColor) * 31) + Color.m17834t(this.contentColor)) * 31) + Color.m17834t(this.leadingIconColor)) * 31) + Color.m17834t(this.disabledBackgroundColor)) * 31) + Color.m17834t(this.disabledContentColor)) * 31) + Color.m17834t(this.disabledLeadingIconColor)) * 31) + Color.m17834t(this.selectedBackgroundColor)) * 31) + Color.m17834t(this.selectedContentColor)) * 31) + Color.m17834t(this.selectedLeadingIconColor);
    }
}
