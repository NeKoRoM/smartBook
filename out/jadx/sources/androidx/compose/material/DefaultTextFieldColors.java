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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0003\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b\"\u0010#J-\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b$\u0010#J-\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b%\u0010#J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b(\u0010'J-\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b*\u0010#J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b+\u0010'J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b,\u0010'J\u001a\u0010/\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u00104R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u00104R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u00104R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u00104R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b%\u00104R\u001a\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u00104R\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u00104R\u001a\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u00104R\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u00104R\u001a\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00104R\u001a\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b6\u00104R\u001a\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b7\u00104R\u001a\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u00104R\u001a\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b9\u00104R\u001a\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b:\u00104R\u001a\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b;\u00104R\u001a\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b<\u00104R\u001a\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b=\u00104R\u001a\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b>\u00104R\u001a\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u00104R\u001a\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b@\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/DefaultTextFieldColors;", "Landroidx/compose/material/TextFieldColors;", "Landroidx/compose/ui/graphics/Color;", "textColor", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "isError", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "i", "e", "a", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "f", "error", "g", "c", "h", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", "u", "focused", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DefaultTextFieldColors implements TextFieldColors {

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
    private final long disabledTrailingIconColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long errorTrailingIconColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long focusedLabelColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final long unfocusedLabelColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final long disabledLabelColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long errorLabelColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long placeholderColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final long disabledPlaceholderColor;

    private DefaultTextFieldColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        this.textColor = j3;
        this.disabledTextColor = j4;
        this.cursorColor = j5;
        this.errorCursorColor = j6;
        this.focusedIndicatorColor = j7;
        this.unfocusedIndicatorColor = j8;
        this.errorIndicatorColor = j9;
        this.disabledIndicatorColor = j10;
        this.leadingIconColor = j11;
        this.disabledLeadingIconColor = j12;
        this.errorLeadingIconColor = j13;
        this.trailingIconColor = j14;
        this.disabledTrailingIconColor = j15;
        this.errorTrailingIconColor = j16;
        this.backgroundColor = j17;
        this.focusedLabelColor = j18;
        this.unfocusedLabelColor = j19;
        this.disabledLabelColor = j20;
        this.errorLabelColor = j21;
        this.placeholderColor = j22;
        this.disabledPlaceholderColor = j23;
    }

    public /* synthetic */ DefaultTextFieldColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23);
    }

    /* JADX INFO: renamed from: j */
    private static final boolean m9506j(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m9507k(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: a */
    public State mo9508a(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-1423938813);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1423938813, i3, -1, "androidx.compose.material.DefaultTextFieldColors.backgroundColor (TextFieldDefaults.kt:881)");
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
        composer.mo14936q(1016171324);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1016171324, i3, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:807)");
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
        composer.mo14936q(9804418);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(9804418, i3, -1, "androidx.compose.material.DefaultTextFieldColors.textColor (TextFieldDefaults.kt:908)");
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
    public State mo9511d(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        composer.mo14936q(-1519634405);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1519634405, i3, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:822)");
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
    /* JADX INFO: renamed from: e */
    public State mo9512e(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        State stateM15832o;
        composer.mo14936q(998675979);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(998675979, i3, -1, "androidx.compose.material.DefaultTextFieldColors.indicatorColor (TextFieldDefaults.kt:864)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        if (!z2) {
            j3 = this.disabledIndicatorColor;
        } else if (z3) {
            j3 = this.errorIndicatorColor;
        } else {
            j3 = m9506j(stateM4962a) ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
        }
        long j4 = j3;
        if (z2) {
            composer.mo14936q(1613846559);
            stateM15832o = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(1613949417);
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
        if (other == null || DefaultTextFieldColors.class != other.getClass()) {
            return false;
        }
        DefaultTextFieldColors defaultTextFieldColors = (DefaultTextFieldColors) other;
        return Color.m17828n(this.textColor, defaultTextFieldColors.textColor) && Color.m17828n(this.disabledTextColor, defaultTextFieldColors.disabledTextColor) && Color.m17828n(this.cursorColor, defaultTextFieldColors.cursorColor) && Color.m17828n(this.errorCursorColor, defaultTextFieldColors.errorCursorColor) && Color.m17828n(this.focusedIndicatorColor, defaultTextFieldColors.focusedIndicatorColor) && Color.m17828n(this.unfocusedIndicatorColor, defaultTextFieldColors.unfocusedIndicatorColor) && Color.m17828n(this.errorIndicatorColor, defaultTextFieldColors.errorIndicatorColor) && Color.m17828n(this.disabledIndicatorColor, defaultTextFieldColors.disabledIndicatorColor) && Color.m17828n(this.leadingIconColor, defaultTextFieldColors.leadingIconColor) && Color.m17828n(this.disabledLeadingIconColor, defaultTextFieldColors.disabledLeadingIconColor) && Color.m17828n(this.errorLeadingIconColor, defaultTextFieldColors.errorLeadingIconColor) && Color.m17828n(this.trailingIconColor, defaultTextFieldColors.trailingIconColor) && Color.m17828n(this.disabledTrailingIconColor, defaultTextFieldColors.disabledTrailingIconColor) && Color.m17828n(this.errorTrailingIconColor, defaultTextFieldColors.errorTrailingIconColor) && Color.m17828n(this.backgroundColor, defaultTextFieldColors.backgroundColor) && Color.m17828n(this.focusedLabelColor, defaultTextFieldColors.focusedLabelColor) && Color.m17828n(this.unfocusedLabelColor, defaultTextFieldColors.unfocusedLabelColor) && Color.m17828n(this.disabledLabelColor, defaultTextFieldColors.disabledLabelColor) && Color.m17828n(this.errorLabelColor, defaultTextFieldColors.errorLabelColor) && Color.m17828n(this.placeholderColor, defaultTextFieldColors.placeholderColor) && Color.m17828n(this.disabledPlaceholderColor, defaultTextFieldColors.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: f */
    public State mo9513f(boolean z2, Composer composer, int i3) {
        composer.mo14936q(264799724);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(264799724, i3, -1, "androidx.compose.material.DefaultTextFieldColors.placeholderColor (TextFieldDefaults.kt:886)");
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
        composer.mo14936q(727091888);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(727091888, i3, -1, "androidx.compose.material.DefaultTextFieldColors.labelColor (TextFieldDefaults.kt:895)");
        }
        State stateM4962a = FocusInteractionKt.m4962a(interactionSource, composer, (i3 >> 6) & 14);
        if (!z2) {
            j3 = this.disabledLabelColor;
        } else if (z3) {
            j3 = this.errorLabelColor;
        } else {
            j3 = m9507k(stateM4962a) ? this.focusedLabelColor : this.unfocusedLabelColor;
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
        composer.mo14936q(-1446422485);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1446422485, i3, -1, "androidx.compose.material.DefaultTextFieldColors.cursorColor (TextFieldDefaults.kt:913)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.errorCursorColor : this.cursorColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Color.m17834t(this.textColor) * 31) + Color.m17834t(this.disabledTextColor)) * 31) + Color.m17834t(this.cursorColor)) * 31) + Color.m17834t(this.errorCursorColor)) * 31) + Color.m17834t(this.focusedIndicatorColor)) * 31) + Color.m17834t(this.unfocusedIndicatorColor)) * 31) + Color.m17834t(this.errorIndicatorColor)) * 31) + Color.m17834t(this.disabledIndicatorColor)) * 31) + Color.m17834t(this.leadingIconColor)) * 31) + Color.m17834t(this.disabledLeadingIconColor)) * 31) + Color.m17834t(this.errorLeadingIconColor)) * 31) + Color.m17834t(this.trailingIconColor)) * 31) + Color.m17834t(this.disabledTrailingIconColor)) * 31) + Color.m17834t(this.errorTrailingIconColor)) * 31) + Color.m17834t(this.backgroundColor)) * 31) + Color.m17834t(this.focusedLabelColor)) * 31) + Color.m17834t(this.unfocusedLabelColor)) * 31) + Color.m17834t(this.disabledLabelColor)) * 31) + Color.m17834t(this.errorLabelColor)) * 31) + Color.m17834t(this.placeholderColor)) * 31) + Color.m17834t(this.disabledPlaceholderColor);
    }

    @Override // androidx.compose.material.TextFieldColors
    /* JADX INFO: renamed from: i */
    public State mo9516i(boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        long j3;
        composer.mo14936q(1383318157);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1383318157, i3, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:849)");
        }
        if (z2) {
            j3 = z3 ? this.errorTrailingIconColor : this.trailingIconColor;
        } else {
            j3 = this.disabledTrailingIconColor;
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }
}
