package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0001¢\u0006\u0004\b%\u0010&J-\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020$2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH\u0001¢\u0006\u0004\b(\u0010)J-\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020$2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0001¢\u0006\u0004\b+\u0010)J%\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020$2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u001f2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u00104\u001a\u0004\b5\u00106R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u00104\u001a\u0004\b7\u00106R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b8\u00106R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u00106R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b=\u00104\u001a\u0004\b>\u00106R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b?\u00106R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\b@\u00106R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\bA\u00106R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\bB\u00106R\u001d\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\bD\u00106R\u001d\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\bE\u00106R\u001d\u0010\u000f\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\bF\u00106R\u001d\u0010\u0010\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\bG\u00106R\u001d\u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bI\u00106R\u001d\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u00106R\u001d\u0010\u0013\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u00104\u001a\u0004\bM\u00106R\u001d\u0010\u0014\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bN\u00104\u001a\u0004\bO\u00106R\u001d\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bP\u00104\u001a\u0004\bQ\u00106R\u001d\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u00106R\u001d\u0010\u0017\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bT\u00104\u001a\u0004\bC\u00106R\u001d\u0010\u0018\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bU\u00104\u001a\u0004\b;\u00106R\u001d\u0010\u0019\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bV\u00104\u001a\u0004\bW\u00106R\u001d\u0010\u001a\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bX\u00104\u001a\u0004\b=\u00106R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b9\u0010[\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m150671d2 = {"Landroidx/compose/material3/DatePickerColors;", "", "Landroidx/compose/ui/graphics/Color;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContainerColor", "dayInSelectionRangeContentColor", "dividerColor", "Landroidx/compose/material3/TextFieldColors;", "dateTextFieldColors", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "isToday", "selected", "inRange", "enabled", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animate", "a", "(ZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "currentYear", C13832nb.f102296q, "m", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", "()J", "j", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "l", "e", "i", "f", "h", "getYearContentColor-0d7_KjU", "getDisabledYearContentColor-0d7_KjU", "getCurrentYearContentColor-0d7_KjU", "getSelectedYearContentColor-0d7_KjU", CampaignEx.JSON_KEY_AD_K, "getDisabledSelectedYearContentColor-0d7_KjU", "getSelectedYearContainerColor-0d7_KjU", "getDisabledSelectedYearContainerColor-0d7_KjU", "getDayContentColor-0d7_KjU", "o", "getDisabledDayContentColor-0d7_KjU", TtmlNode.TAG_P, "getSelectedDayContentColor-0d7_KjU", CampaignEx.JSON_KEY_AD_Q, "getDisabledSelectedDayContentColor-0d7_KjU", "r", "getSelectedDayContainerColor-0d7_KjU", "s", "getDisabledSelectedDayContainerColor-0d7_KjU", "t", "getTodayContentColor-0d7_KjU", "u", "v", "w", "getDayInSelectionRangeContentColor-0d7_KjU", "x", "y", "Landroidx/compose/material3/TextFieldColors;", "()Landroidx/compose/material3/TextFieldColors;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@SourceDebugExtension
public final class DatePickerColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long titleContentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long headlineContentColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long weekdayContentColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long subheadContentColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long navigationContentColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long yearContentColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long disabledYearContentColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long currentYearContentColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long selectedYearContentColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long disabledSelectedYearContentColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long selectedYearContainerColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long disabledSelectedYearContainerColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long dayContentColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long disabledDayContentColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final long selectedDayContentColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final long disabledSelectedDayContentColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final long selectedDayContainerColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long disabledSelectedDayContainerColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long todayContentColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final long todayDateBorderColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final long dayInSelectionRangeContainerColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final long dayInSelectionRangeContentColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final long dividerColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final TextFieldColors dateTextFieldColors;

    private DatePickerColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, TextFieldColors textFieldColors) {
        this.containerColor = j3;
        this.titleContentColor = j4;
        this.headlineContentColor = j5;
        this.weekdayContentColor = j6;
        this.subheadContentColor = j7;
        this.navigationContentColor = j8;
        this.yearContentColor = j9;
        this.disabledYearContentColor = j10;
        this.currentYearContentColor = j11;
        this.selectedYearContentColor = j12;
        this.disabledSelectedYearContentColor = j13;
        this.selectedYearContainerColor = j14;
        this.disabledSelectedYearContainerColor = j15;
        this.dayContentColor = j16;
        this.disabledDayContentColor = j17;
        this.selectedDayContentColor = j18;
        this.disabledSelectedDayContentColor = j19;
        this.selectedDayContainerColor = j20;
        this.disabledSelectedDayContainerColor = j21;
        this.todayContentColor = j22;
        this.todayDateBorderColor = j23;
        this.dayInSelectionRangeContainerColor = j24;
        this.dayInSelectionRangeContentColor = j25;
        this.dividerColor = j26;
        this.dateTextFieldColors = textFieldColors;
    }

    public /* synthetic */ DatePickerColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, TextFieldColors textFieldColors, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, textFieldColors);
    }

    /* JADX INFO: renamed from: a */
    public final State m11382a(boolean z2, boolean z3, boolean z4, Composer composer, int i3) {
        long jM17841e;
        State stateM15832o;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1240482658, i3, -1, "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:929)");
        }
        if (z2) {
            jM17841e = z3 ? this.selectedDayContainerColor : this.disabledSelectedDayContainerColor;
        } else {
            jM17841e = Color.INSTANCE.m17841e();
        }
        long j3 = jM17841e;
        if (z4) {
            composer.mo14936q(-217548653);
            stateM15832o = SingleValueAnimationKt.m3128a(j3, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(-217433457);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(j3), composer, 0);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o;
    }

    /* JADX INFO: renamed from: b */
    public final State m11383b(boolean z2, boolean z3, boolean z4, boolean z5, Composer composer, int i3) {
        long j3;
        State stateM3128a;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1233694918, i3, -1, "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:897)");
        }
        if (z3 && z5) {
            j3 = this.selectedDayContentColor;
        } else if (z3 && !z5) {
            j3 = this.disabledSelectedDayContentColor;
        } else if (z4 && z5) {
            j3 = this.dayInSelectionRangeContentColor;
        } else if (z4 && !z5) {
            j3 = this.disabledDayContentColor;
        } else if (z2) {
            j3 = this.todayContentColor;
        } else {
            j3 = z5 ? this.dayContentColor : this.disabledDayContentColor;
        }
        long j4 = j3;
        if (z4) {
            composer.mo14936q(-828488761);
            stateM3128a = SnapshotStateKt.m15832o(Color.m17822h(j4), composer, 0);
            composer.mo14933n();
        } else {
            composer.mo14936q(-828426947);
            stateM3128a = SingleValueAnimationKt.m3128a(j4, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer, 0, 12);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3128a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextFieldColors getDateTextFieldColors() {
        return this.dateTextFieldColors;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getDayInSelectionRangeContainerColor() {
        return this.dayInSelectionRangeContainerColor;
    }

    public boolean equals(Object other) {
        if (!(other instanceof DatePickerColors)) {
            return false;
        }
        DatePickerColors datePickerColors = (DatePickerColors) other;
        return Color.m17828n(this.containerColor, datePickerColors.containerColor) && Color.m17828n(this.titleContentColor, datePickerColors.titleContentColor) && Color.m17828n(this.headlineContentColor, datePickerColors.headlineContentColor) && Color.m17828n(this.weekdayContentColor, datePickerColors.weekdayContentColor) && Color.m17828n(this.subheadContentColor, datePickerColors.subheadContentColor) && Color.m17828n(this.yearContentColor, datePickerColors.yearContentColor) && Color.m17828n(this.disabledYearContentColor, datePickerColors.disabledYearContentColor) && Color.m17828n(this.currentYearContentColor, datePickerColors.currentYearContentColor) && Color.m17828n(this.selectedYearContentColor, datePickerColors.selectedYearContentColor) && Color.m17828n(this.disabledSelectedYearContentColor, datePickerColors.disabledSelectedYearContentColor) && Color.m17828n(this.selectedYearContainerColor, datePickerColors.selectedYearContainerColor) && Color.m17828n(this.disabledSelectedYearContainerColor, datePickerColors.disabledSelectedYearContainerColor) && Color.m17828n(this.dayContentColor, datePickerColors.dayContentColor) && Color.m17828n(this.disabledDayContentColor, datePickerColors.disabledDayContentColor) && Color.m17828n(this.selectedDayContentColor, datePickerColors.selectedDayContentColor) && Color.m17828n(this.disabledSelectedDayContentColor, datePickerColors.disabledSelectedDayContentColor) && Color.m17828n(this.selectedDayContainerColor, datePickerColors.selectedDayContainerColor) && Color.m17828n(this.disabledSelectedDayContainerColor, datePickerColors.disabledSelectedDayContainerColor) && Color.m17828n(this.todayContentColor, datePickerColors.todayContentColor) && Color.m17828n(this.todayDateBorderColor, datePickerColors.todayDateBorderColor) && Color.m17828n(this.dayInSelectionRangeContainerColor, datePickerColors.dayInSelectionRangeContainerColor) && Color.m17828n(this.dayInSelectionRangeContentColor, datePickerColors.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getDividerColor() {
        return this.dividerColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getHeadlineContentColor() {
        return this.headlineContentColor;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getNavigationContentColor() {
        return this.navigationContentColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((Color.m17834t(this.containerColor) * 31) + Color.m17834t(this.titleContentColor)) * 31) + Color.m17834t(this.headlineContentColor)) * 31) + Color.m17834t(this.weekdayContentColor)) * 31) + Color.m17834t(this.subheadContentColor)) * 31) + Color.m17834t(this.yearContentColor)) * 31) + Color.m17834t(this.disabledYearContentColor)) * 31) + Color.m17834t(this.currentYearContentColor)) * 31) + Color.m17834t(this.selectedYearContentColor)) * 31) + Color.m17834t(this.disabledSelectedYearContentColor)) * 31) + Color.m17834t(this.selectedYearContainerColor)) * 31) + Color.m17834t(this.disabledSelectedYearContainerColor)) * 31) + Color.m17834t(this.dayContentColor)) * 31) + Color.m17834t(this.disabledDayContentColor)) * 31) + Color.m17834t(this.selectedDayContentColor)) * 31) + Color.m17834t(this.disabledSelectedDayContentColor)) * 31) + Color.m17834t(this.selectedDayContainerColor)) * 31) + Color.m17834t(this.disabledSelectedDayContainerColor)) * 31) + Color.m17834t(this.todayContentColor)) * 31) + Color.m17834t(this.todayDateBorderColor)) * 31) + Color.m17834t(this.dayInSelectionRangeContainerColor)) * 31) + Color.m17834t(this.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSubheadContentColor() {
        return this.subheadContentColor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getTitleContentColor() {
        return this.titleContentColor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getTodayDateBorderColor() {
        return this.todayDateBorderColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getWeekdayContentColor() {
        return this.weekdayContentColor;
    }

    /* JADX INFO: renamed from: m */
    public final State m11394m(boolean z2, boolean z3, Composer composer, int i3) {
        long jM17841e;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1306331107, i3, -1, "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:978)");
        }
        if (z2) {
            jM17841e = z3 ? this.selectedYearContainerColor : this.disabledSelectedYearContainerColor;
        } else {
            jM17841e = Color.INSTANCE.m17841e();
        }
        State stateM3128a = SingleValueAnimationKt.m3128a(jM17841e, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3128a;
    }

    /* JADX INFO: renamed from: n */
    public final State m11395n(boolean z2, boolean z3, boolean z4, Composer composer, int i3) {
        long j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(874111097, i3, -1, "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:955)");
        }
        if (z3 && z4) {
            j3 = this.selectedYearContentColor;
        } else if (z3 && !z4) {
            j3 = this.disabledSelectedYearContentColor;
        } else if (z2) {
            j3 = this.currentYearContentColor;
        } else {
            j3 = z4 ? this.yearContentColor : this.disabledYearContentColor;
        }
        State stateM3128a = SingleValueAnimationKt.m3128a(j3, AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer, 0, 12);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3128a;
    }
}
