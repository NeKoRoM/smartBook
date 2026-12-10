package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Stable
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001aR\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material/DefaultCheckboxColors;", "Landroidx/compose/material/CheckboxColors;", "Landroidx/compose/ui/graphics/Color;", "checkedCheckmarkColor", "uncheckedCheckmarkColor", "checkedBoxColor", "uncheckedBoxColor", "disabledCheckedBoxColor", "disabledUncheckedBoxColor", "disabledIndeterminateBoxColor", "checkedBorderColor", "uncheckedBorderColor", "disabledBorderColor", "disabledIndeterminateBorderColor", "<init>", "(JJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/state/ToggleableState;", "state", "Landroidx/compose/runtime/State;", "a", "(Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "", "enabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "c", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultCheckboxColors implements CheckboxColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long checkedCheckmarkColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long uncheckedCheckmarkColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long checkedBoxColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long uncheckedBoxColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long disabledCheckedBoxColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long disabledUncheckedBoxColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long disabledIndeterminateBoxColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long checkedBorderColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long uncheckedBorderColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long disabledBorderColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long disabledIndeterminateBorderColor;

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12864a;

        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[ToggleableState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleableState.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleableState.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12864a = iArr;
        }
    }

    private DefaultCheckboxColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.checkedCheckmarkColor = j3;
        this.uncheckedCheckmarkColor = j4;
        this.checkedBoxColor = j5;
        this.uncheckedBoxColor = j6;
        this.disabledCheckedBoxColor = j7;
        this.disabledUncheckedBoxColor = j8;
        this.disabledIndeterminateBoxColor = j9;
        this.checkedBorderColor = j10;
        this.uncheckedBorderColor = j11;
        this.disabledBorderColor = j12;
        this.disabledIndeterminateBorderColor = j13;
    }

    public /* synthetic */ DefaultCheckboxColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13);
    }

    @Override // androidx.compose.material.CheckboxColors
    /* JADX INFO: renamed from: a */
    public State mo9349a(ToggleableState toggleableState, Composer composer, int i3) {
        composer.mo14936q(544656267);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(544656267, i3, -1, "androidx.compose.material.DefaultCheckboxColors.checkmarkColor (Checkbox.kt:413)");
        }
        ToggleableState toggleableState2 = ToggleableState.Off;
        State stateM3128a = SingleValueAnimationKt.m3128a(toggleableState == toggleableState2 ? this.uncheckedCheckmarkColor : this.checkedCheckmarkColor, AnimationSpecKt.m3258n(toggleableState == toggleableState2 ? 100 : 50, 0, null, 6, null), null, null, composer, 0, 12);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM3128a;
    }

    @Override // androidx.compose.material.CheckboxColors
    /* JADX INFO: renamed from: b */
    public State mo9350b(boolean z2, ToggleableState toggleableState, Composer composer, int i3) {
        long j3;
        State stateM15832o;
        composer.mo14936q(840901029);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(840901029, i3, -1, "androidx.compose.material.DefaultCheckboxColors.boxColor (Checkbox.kt:425)");
        }
        if (z2) {
            int i4 = WhenMappings.f12864a[toggleableState.ordinal()];
            if (i4 == 1 || i4 == 2) {
                j3 = this.checkedBoxColor;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j3 = this.uncheckedBoxColor;
            }
        } else {
            int i5 = WhenMappings.f12864a[toggleableState.ordinal()];
            if (i5 == 1) {
                j3 = this.disabledCheckedBoxColor;
            } else if (i5 == 2) {
                j3 = this.disabledIndeterminateBoxColor;
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j3 = this.disabledUncheckedBoxColor;
            }
        }
        long j4 = j3;
        if (z2) {
            composer.mo14936q(507315190);
            stateM15832o = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(toggleableState == ToggleableState.Off ? 100 : 50, 0, null, 6, null), null, null, composer, 0, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(507495734);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j4), composer, 0);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.CheckboxColors
    /* JADX INFO: renamed from: c */
    public State mo9351c(boolean z2, ToggleableState toggleableState, Composer composer, int i3) {
        long j3;
        State stateM15832o;
        composer.mo14936q(-1568341342);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1568341342, i3, -1, "androidx.compose.material.DefaultCheckboxColors.borderColor (Checkbox.kt:450)");
        }
        if (z2) {
            int i4 = WhenMappings.f12864a[toggleableState.ordinal()];
            if (i4 == 1 || i4 == 2) {
                j3 = this.checkedBorderColor;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j3 = this.uncheckedBorderColor;
            }
        } else {
            int i5 = WhenMappings.f12864a[toggleableState.ordinal()];
            if (i5 == 1) {
                j3 = this.disabledBorderColor;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j3 = this.disabledBorderColor;
            } else {
                j3 = this.disabledIndeterminateBorderColor;
            }
        }
        long j4 = j3;
        if (z2) {
            composer.mo14936q(-840809961);
            stateM15832o = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(toggleableState == ToggleableState.Off ? 100 : 50, 0, null, 6, null), null, null, composer, 0, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(-840629417);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j4), composer, 0);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }
}
