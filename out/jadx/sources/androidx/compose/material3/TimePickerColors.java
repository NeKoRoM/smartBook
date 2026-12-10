package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b$\u0010#R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b'\u0010#R\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b(\u0010#R\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b)\u0010#R\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b*\u0010#R\u001d\u0010\u000b\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u001d\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#R\u001d\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010#R\u001d\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010#R\u001d\u0010\u000f\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#R\u001d\u0010\u0010\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b6\u0010#\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00067"}, m150671d2 = {"Landroidx/compose/material3/TimePickerColors;", "", "Landroidx/compose/ui/graphics/Color;", "clockDialColor", "selectorColor", "containerColor", "periodSelectorBorderColor", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "<init>", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "selected", "e", "(Z)J", "f", "g", "h", "a", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "getContainerColor-0d7_KjU", "getClockDialSelectedContentColor-0d7_KjU", "getClockDialUnselectedContentColor-0d7_KjU", "getPeriodSelectorSelectedContainerColor-0d7_KjU", "getPeriodSelectorUnselectedContainerColor-0d7_KjU", "i", "getPeriodSelectorSelectedContentColor-0d7_KjU", "j", "getPeriodSelectorUnselectedContentColor-0d7_KjU", CampaignEx.JSON_KEY_AD_K, "getTimeSelectorSelectedContainerColor-0d7_KjU", "l", "getTimeSelectorUnselectedContainerColor-0d7_KjU", "m", "getTimeSelectorSelectedContentColor-0d7_KjU", C13832nb.f102296q, "getTimeSelectorUnselectedContentColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@SourceDebugExtension
public final class TimePickerColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long clockDialColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long selectorColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long periodSelectorBorderColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long clockDialSelectedContentColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long clockDialUnselectedContentColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long periodSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long periodSelectorUnselectedContainerColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long periodSelectorSelectedContentColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final long periodSelectorUnselectedContentColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final long timeSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final long timeSelectorUnselectedContainerColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final long timeSelectorSelectedContentColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final long timeSelectorUnselectedContentColor;

    private TimePickerColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.clockDialColor = j3;
        this.selectorColor = j4;
        this.containerColor = j5;
        this.periodSelectorBorderColor = j6;
        this.clockDialSelectedContentColor = j7;
        this.clockDialUnselectedContentColor = j8;
        this.periodSelectorSelectedContainerColor = j9;
        this.periodSelectorUnselectedContainerColor = j10;
        this.periodSelectorSelectedContentColor = j11;
        this.periodSelectorUnselectedContentColor = j12;
        this.timeSelectorSelectedContainerColor = j13;
        this.timeSelectorUnselectedContainerColor = j14;
        this.timeSelectorSelectedContentColor = j15;
        this.timeSelectorUnselectedContentColor = j16;
    }

    public /* synthetic */ TimePickerColors(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16);
    }

    /* JADX INFO: renamed from: a */
    public final long m13205a(boolean selected) {
        return selected ? this.clockDialSelectedContentColor : this.clockDialUnselectedContentColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getClockDialColor() {
        return this.clockDialColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getPeriodSelectorBorderColor() {
        return this.periodSelectorBorderColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSelectorColor() {
        return this.selectorColor;
    }

    /* JADX INFO: renamed from: e */
    public final long m13209e(boolean selected) {
        return selected ? this.periodSelectorSelectedContainerColor : this.periodSelectorUnselectedContainerColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || TimePickerColors.class != other.getClass()) {
            return false;
        }
        TimePickerColors timePickerColors = (TimePickerColors) other;
        return Color.m17828n(this.clockDialColor, timePickerColors.clockDialColor) && Color.m17828n(this.selectorColor, timePickerColors.selectorColor) && Color.m17828n(this.containerColor, timePickerColors.containerColor) && Color.m17828n(this.periodSelectorBorderColor, timePickerColors.periodSelectorBorderColor) && Color.m17828n(this.periodSelectorSelectedContainerColor, timePickerColors.periodSelectorSelectedContainerColor) && Color.m17828n(this.periodSelectorUnselectedContainerColor, timePickerColors.periodSelectorUnselectedContainerColor) && Color.m17828n(this.periodSelectorSelectedContentColor, timePickerColors.periodSelectorSelectedContentColor) && Color.m17828n(this.periodSelectorUnselectedContentColor, timePickerColors.periodSelectorUnselectedContentColor) && Color.m17828n(this.timeSelectorSelectedContainerColor, timePickerColors.timeSelectorSelectedContainerColor) && Color.m17828n(this.timeSelectorUnselectedContainerColor, timePickerColors.timeSelectorUnselectedContainerColor) && Color.m17828n(this.timeSelectorSelectedContentColor, timePickerColors.timeSelectorSelectedContentColor) && Color.m17828n(this.timeSelectorUnselectedContentColor, timePickerColors.timeSelectorUnselectedContentColor);
    }

    /* JADX INFO: renamed from: f */
    public final long m13210f(boolean selected) {
        return selected ? this.periodSelectorSelectedContentColor : this.periodSelectorUnselectedContentColor;
    }

    /* JADX INFO: renamed from: g */
    public final long m13211g(boolean selected) {
        return selected ? this.timeSelectorSelectedContainerColor : this.timeSelectorUnselectedContainerColor;
    }

    /* JADX INFO: renamed from: h */
    public final long m13212h(boolean selected) {
        return selected ? this.timeSelectorSelectedContentColor : this.timeSelectorUnselectedContentColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((Color.m17834t(this.clockDialColor) * 31) + Color.m17834t(this.selectorColor)) * 31) + Color.m17834t(this.containerColor)) * 31) + Color.m17834t(this.periodSelectorBorderColor)) * 31) + Color.m17834t(this.periodSelectorSelectedContainerColor)) * 31) + Color.m17834t(this.periodSelectorUnselectedContainerColor)) * 31) + Color.m17834t(this.periodSelectorSelectedContentColor)) * 31) + Color.m17834t(this.periodSelectorUnselectedContentColor)) * 31) + Color.m17834t(this.timeSelectorSelectedContainerColor)) * 31) + Color.m17834t(this.timeSelectorUnselectedContainerColor)) * 31) + Color.m17834t(this.timeSelectorSelectedContentColor)) * 31) + Color.m17834t(this.timeSelectorUnselectedContentColor);
    }
}
