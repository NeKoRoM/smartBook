package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m150671d2 = {"Landroidx/compose/material/DefaultSliderColors;", "Landroidx/compose/material/SliderColors;", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/runtime/State;", "c", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "a", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "j", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultSliderColors implements SliderColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long thumbColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long disabledThumbColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long activeTrackColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long inactiveTrackColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long disabledActiveTrackColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long disabledInactiveTrackColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long activeTickColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long inactiveTickColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long disabledActiveTickColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long disabledInactiveTickColor;

    private DefaultSliderColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        this.thumbColor = j3;
        this.disabledThumbColor = j4;
        this.activeTrackColor = j5;
        this.inactiveTrackColor = j6;
        this.disabledActiveTrackColor = j7;
        this.disabledInactiveTrackColor = j8;
        this.activeTickColor = j9;
        this.inactiveTickColor = j10;
        this.disabledActiveTickColor = j11;
        this.disabledInactiveTickColor = j12;
    }

    public /* synthetic */ DefaultSliderColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12);
    }

    @Override // androidx.compose.material.SliderColors
    /* JADX INFO: renamed from: a */
    public State mo9501a(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(1575395620);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1575395620, i3, -1, "androidx.compose.material.DefaultSliderColors.trackColor (Slider.kt:1100)");
        }
        if (z2) {
            j3 = z3 ? this.activeTrackColor : this.inactiveTrackColor;
        } else {
            j3 = z3 ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.SliderColors
    /* JADX INFO: renamed from: b */
    public State mo9502b(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-1491563694);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1491563694, i3, -1, "androidx.compose.material.DefaultSliderColors.tickColor (Slider.kt:1111)");
        }
        if (z2) {
            j3 = z3 ? this.activeTickColor : this.inactiveTickColor;
        } else {
            j3 = z3 ? this.disabledActiveTickColor : this.disabledInactiveTickColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.SliderColors
    /* JADX INFO: renamed from: c */
    public State mo9503c(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-1733795637);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1733795637, i3, -1, "androidx.compose.material.DefaultSliderColors.thumbColor (Slider.kt:1095)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.thumbColor : this.disabledThumbColor), composer, 0);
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
        if (other == null || DefaultSliderColors.class != other.getClass()) {
            return false;
        }
        DefaultSliderColors defaultSliderColors = (DefaultSliderColors) other;
        return Color.m17828n(this.thumbColor, defaultSliderColors.thumbColor) && Color.m17828n(this.disabledThumbColor, defaultSliderColors.disabledThumbColor) && Color.m17828n(this.activeTrackColor, defaultSliderColors.activeTrackColor) && Color.m17828n(this.inactiveTrackColor, defaultSliderColors.inactiveTrackColor) && Color.m17828n(this.disabledActiveTrackColor, defaultSliderColors.disabledActiveTrackColor) && Color.m17828n(this.disabledInactiveTrackColor, defaultSliderColors.disabledInactiveTrackColor) && Color.m17828n(this.activeTickColor, defaultSliderColors.activeTickColor) && Color.m17828n(this.inactiveTickColor, defaultSliderColors.inactiveTickColor) && Color.m17828n(this.disabledActiveTickColor, defaultSliderColors.disabledActiveTickColor) && Color.m17828n(this.disabledInactiveTickColor, defaultSliderColors.disabledInactiveTickColor);
    }

    public int hashCode() {
        return (((((((((((((((((Color.m17834t(this.thumbColor) * 31) + Color.m17834t(this.disabledThumbColor)) * 31) + Color.m17834t(this.activeTrackColor)) * 31) + Color.m17834t(this.inactiveTrackColor)) * 31) + Color.m17834t(this.disabledActiveTrackColor)) * 31) + Color.m17834t(this.disabledInactiveTrackColor)) * 31) + Color.m17834t(this.activeTickColor)) * 31) + Color.m17834t(this.inactiveTickColor)) * 31) + Color.m17834t(this.disabledActiveTickColor)) * 31) + Color.m17834t(this.disabledInactiveTickColor);
    }
}
