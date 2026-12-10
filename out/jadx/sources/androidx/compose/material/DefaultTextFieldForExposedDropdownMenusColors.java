package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b)\b\u0003\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0010\u0010\u000fJ-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0012\u0010\fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0013\u0010\u000fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u001a\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001cR\u001a\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u001a\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u001a\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u001a\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u001a\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u001a\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u001a\u0010*\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u001a\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u0010\u001cR\u001a\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b-\u0010\u001cR\u001a\u00100\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u0010\u001cR\u001a\u00102\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b1\u0010\u001cR\u001a\u00104\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b3\u0010\u001cR\u001a\u00106\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u0010\u001cR\u001a\u00108\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b7\u0010\u001cR\u001a\u0010:\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b9\u0010\u001cR\u001a\u0010<\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b;\u0010\u001cR\u001a\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b=\u0010\u001cR\u001a\u0010@\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B²\u0006\f\u0010A\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/DefaultTextFieldForExposedDropdownMenusColors;", "Landroidx/compose/material/TextFieldColors;", "", "enabled", "isError", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "i", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "e", "a", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "f", "error", "g", "c", "h", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "textColor", "disabledTextColor", "cursorColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "j", "disabledLeadingIconColor", CampaignEx.JSON_KEY_AD_K, "errorLeadingIconColor", "l", "trailingIconColor", "m", "focusedTrailingIconColor", C13832nb.f102296q, "disabledTrailingIconColor", "o", "errorTrailingIconColor", TtmlNode.TAG_P, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, CampaignEx.JSON_KEY_AD_Q, "focusedLabelColor", "r", "unfocusedLabelColor", "s", "disabledLabelColor", "t", "errorLabelColor", "u", "placeholderColor", "v", "disabledPlaceholderColor", "focused", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DefaultTextFieldForExposedDropdownMenusColors implements TextFieldColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long textColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long disabledTextColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long cursorColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long errorCursorColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long focusedIndicatorColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long unfocusedIndicatorColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long errorIndicatorColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long disabledIndicatorColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long leadingIconColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long disabledLeadingIconColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long errorLeadingIconColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long trailingIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long focusedTrailingIconColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long disabledTrailingIconColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long errorTrailingIconColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final long focusedLabelColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final long unfocusedLabelColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long disabledLabelColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long errorLabelColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final long placeholderColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final long disabledPlaceholderColor;

    /* JADX INFO: renamed from: j */
    private static final boolean m9517j(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m9518k(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m9519l(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: a */
    public State mo9508a(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-1206593285);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1206593285, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.backgroundColor (ExposedDropdownMenu.android.kt:643)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(this.backgroundColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: b */
    public State mo9509b(boolean z2, boolean z3, Composer composer, int i3) {
        long j3;
        composer.mo14936q(1834640354);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1834640354, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.leadingIconColor (ExposedDropdownMenu.android.kt:581)");
        }
        if (z2) {
            j3 = z3 ? this.errorLeadingIconColor : this.leadingIconColor;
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

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: c */
    public State mo9510c(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-855386788);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-855386788, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.textColor (ExposedDropdownMenu.android.kt:670)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.textColor : this.disabledTextColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: d */
    public /* synthetic */ State mo9511d(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        return AbstractC1123b.m10502a(this, z2, z3, interactionSource, composer, i3);
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: e */
    public State mo9512e(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        State stateM15832o;
        composer.mo14936q(-1956761869);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1956761869, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.indicatorColor (ExposedDropdownMenu.android.kt:626)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        if (!z2) {
            j3 = this.disabledIndicatorColor;
        } else if (z3) {
            j3 = this.errorIndicatorColor;
        } else {
            j3 = m9517j(stateM4962a) ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
        }
        long j4 = j3;
        if (z2) {
            composer.mo14936q(-887996185);
            stateM15832o = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(-887893327);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j4), composer, 0);
            composer.mo14933n();
        }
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
        if (other == null || DefaultTextFieldForExposedDropdownMenusColors.class != other.getClass()) {
            return false;
        }
        DefaultTextFieldForExposedDropdownMenusColors defaultTextFieldForExposedDropdownMenusColors = (DefaultTextFieldForExposedDropdownMenusColors) other;
        return Color.m17828n(this.textColor, defaultTextFieldForExposedDropdownMenusColors.textColor) && Color.m17828n(this.disabledTextColor, defaultTextFieldForExposedDropdownMenusColors.disabledTextColor) && Color.m17828n(this.cursorColor, defaultTextFieldForExposedDropdownMenusColors.cursorColor) && Color.m17828n(this.errorCursorColor, defaultTextFieldForExposedDropdownMenusColors.errorCursorColor) && Color.m17828n(this.focusedIndicatorColor, defaultTextFieldForExposedDropdownMenusColors.focusedIndicatorColor) && Color.m17828n(this.unfocusedIndicatorColor, defaultTextFieldForExposedDropdownMenusColors.unfocusedIndicatorColor) && Color.m17828n(this.errorIndicatorColor, defaultTextFieldForExposedDropdownMenusColors.errorIndicatorColor) && Color.m17828n(this.disabledIndicatorColor, defaultTextFieldForExposedDropdownMenusColors.disabledIndicatorColor) && Color.m17828n(this.leadingIconColor, defaultTextFieldForExposedDropdownMenusColors.leadingIconColor) && Color.m17828n(this.disabledLeadingIconColor, defaultTextFieldForExposedDropdownMenusColors.disabledLeadingIconColor) && Color.m17828n(this.errorLeadingIconColor, defaultTextFieldForExposedDropdownMenusColors.errorLeadingIconColor) && Color.m17828n(this.trailingIconColor, defaultTextFieldForExposedDropdownMenusColors.trailingIconColor) && Color.m17828n(this.focusedTrailingIconColor, defaultTextFieldForExposedDropdownMenusColors.focusedTrailingIconColor) && Color.m17828n(this.disabledTrailingIconColor, defaultTextFieldForExposedDropdownMenusColors.disabledTrailingIconColor) && Color.m17828n(this.errorTrailingIconColor, defaultTextFieldForExposedDropdownMenusColors.errorTrailingIconColor) && Color.m17828n(this.backgroundColor, defaultTextFieldForExposedDropdownMenusColors.backgroundColor) && Color.m17828n(this.focusedLabelColor, defaultTextFieldForExposedDropdownMenusColors.focusedLabelColor) && Color.m17828n(this.unfocusedLabelColor, defaultTextFieldForExposedDropdownMenusColors.unfocusedLabelColor) && Color.m17828n(this.disabledLabelColor, defaultTextFieldForExposedDropdownMenusColors.disabledLabelColor) && Color.m17828n(this.errorLabelColor, defaultTextFieldForExposedDropdownMenusColors.errorLabelColor) && Color.m17828n(this.placeholderColor, defaultTextFieldForExposedDropdownMenusColors.placeholderColor) && Color.m17828n(this.disabledPlaceholderColor, defaultTextFieldForExposedDropdownMenusColors.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: f */
    public State mo9513f(boolean z2, Composer composer, int i3) {
        composer.mo14936q(1682014002);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1682014002, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.placeholderColor (ExposedDropdownMenu.android.kt:648)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.placeholderColor : this.disabledPlaceholderColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: g */
    public State mo9514g(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-1110039826);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1110039826, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.labelColor (ExposedDropdownMenu.android.kt:657)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        if (!z2) {
            j3 = this.disabledLabelColor;
        } else if (z3) {
            j3 = this.errorLabelColor;
        } else {
            j3 = m9518k(stateM4962a) ? this.focusedLabelColor : this.unfocusedLabelColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: h */
    public State mo9515h(boolean z2, Composer composer, int i3) {
        composer.mo14936q(603205843);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(603205843, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.cursorColor (ExposedDropdownMenu.android.kt:675)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.errorCursorColor : this.cursorColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((Color.m17834t(this.textColor) * 31) + Color.m17834t(this.disabledTextColor)) * 31) + Color.m17834t(this.cursorColor)) * 31) + Color.m17834t(this.errorCursorColor)) * 31) + Color.m17834t(this.focusedIndicatorColor)) * 31) + Color.m17834t(this.unfocusedIndicatorColor)) * 31) + Color.m17834t(this.errorIndicatorColor)) * 31) + Color.m17834t(this.disabledIndicatorColor)) * 31) + Color.m17834t(this.leadingIconColor)) * 31) + Color.m17834t(this.disabledLeadingIconColor)) * 31) + Color.m17834t(this.errorLeadingIconColor)) * 31) + Color.m17834t(this.trailingIconColor)) * 31) + Color.m17834t(this.focusedTrailingIconColor)) * 31) + Color.m17834t(this.disabledTrailingIconColor)) * 31) + Color.m17834t(this.errorTrailingIconColor)) * 31) + Color.m17834t(this.backgroundColor)) * 31) + Color.m17834t(this.focusedLabelColor)) * 31) + Color.m17834t(this.unfocusedLabelColor)) * 31) + Color.m17834t(this.disabledLabelColor)) * 31) + Color.m17834t(this.errorLabelColor)) * 31) + Color.m17834t(this.placeholderColor)) * 31) + Color.m17834t(this.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: i */
    public State mo9516i(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        composer.mo14936q(1172839089);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1172839089, i3, -1, "androidx.compose.material.DefaultTextFieldForExposedDropdownMenusColors.trailingIconColor (ExposedDropdownMenu.android.kt:608)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        if (!z2) {
            j3 = this.disabledTrailingIconColor;
        } else if (z3) {
            j3 = this.errorTrailingIconColor;
        } else {
            j3 = m9519l(stateM4962a) ? this.focusedTrailingIconColor : this.trailingIconColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }
}
