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
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/material/DefaultChipColors;", "Landroidx/compose/material/ChipColors;", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/runtime/State;", "a", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalMaterialApi
final class DefaultChipColors implements ChipColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long leadingIconContentColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long disabledBackgroundColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long disabledContentColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long disabledLeadingIconContentColor;

    private DefaultChipColors(long j3, long j4, long j5, long j6, long j7, long j8) {
        this.backgroundColor = j3;
        this.contentColor = j4;
        this.leadingIconContentColor = j5;
        this.disabledBackgroundColor = j6;
        this.disabledContentColor = j7;
        this.disabledLeadingIconContentColor = j8;
    }

    public /* synthetic */ DefaultChipColors(long j3, long j4, long j5, long j6, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8);
    }

    @Override // androidx.compose.material.ChipColors
    /* JADX INFO: renamed from: a */
    public State mo9379a(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-1593588247);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1593588247, i3, -1, "androidx.compose.material.DefaultChipColors.backgroundColor (Chip.kt:598)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.backgroundColor : this.disabledBackgroundColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.ChipColors
    /* JADX INFO: renamed from: b */
    public State mo9380b(boolean z2, Composer composer, int i3) {
        composer.mo14936q(483145880);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(483145880, i3, -1, "androidx.compose.material.DefaultChipColors.contentColor (Chip.kt:603)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.contentColor : this.disabledContentColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.ChipColors
    /* JADX INFO: renamed from: c */
    public State mo9381c(boolean z2, Composer composer, int i3) {
        composer.mo14936q(1955749013);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1955749013, i3, -1, "androidx.compose.material.DefaultChipColors.leadingIconContentColor (Chip.kt:608)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.leadingIconContentColor : this.disabledLeadingIconContentColor), composer, 0);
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
        if (other == null || DefaultChipColors.class != other.getClass()) {
            return false;
        }
        DefaultChipColors defaultChipColors = (DefaultChipColors) other;
        return Color.m17828n(this.backgroundColor, defaultChipColors.backgroundColor) && Color.m17828n(this.contentColor, defaultChipColors.contentColor) && Color.m17828n(this.leadingIconContentColor, defaultChipColors.leadingIconContentColor) && Color.m17828n(this.disabledBackgroundColor, defaultChipColors.disabledBackgroundColor) && Color.m17828n(this.disabledContentColor, defaultChipColors.disabledContentColor) && Color.m17828n(this.disabledLeadingIconContentColor, defaultChipColors.disabledLeadingIconContentColor);
    }

    public int hashCode() {
        return (((((((((Color.m17834t(this.backgroundColor) * 31) + Color.m17834t(this.contentColor)) * 31) + Color.m17834t(this.leadingIconContentColor)) * 31) + Color.m17834t(this.disabledBackgroundColor)) * 31) + Color.m17834t(this.disabledContentColor)) * 31) + Color.m17834t(this.disabledLeadingIconContentColor);
    }
}
