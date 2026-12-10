package androidx.compose.material3;

import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.material3.internal.CalendarMonth;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/material3/SelectedRangeInfo;", "", "Landroidx/compose/ui/unit/IntOffset;", "gridStartCoordinates", "gridEndCoordinates", "", "firstIsSelectionStart", "lastIsSelectionEnd", "<init>", "(JJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SelectedRangeInfo {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long gridStartCoordinates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long gridEndCoordinates;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean firstIsSelectionStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean lastIsSelectionEnd;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/material3/SelectedRangeInfo$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/internal/CalendarMonth;", "month", "Landroidx/compose/material3/internal/CalendarDate;", "startDate", "endDate", "Landroidx/compose/material3/SelectedRangeInfo;", "a", "(Landroidx/compose/material3/internal/CalendarMonth;Landroidx/compose/material3/internal/CalendarDate;Landroidx/compose/material3/internal/CalendarDate;)Landroidx/compose/material3/SelectedRangeInfo;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SelectedRangeInfo m12672a(CalendarMonth month, CalendarDate startDate, CalendarDate endDate) {
            int daysFromStartOfWeekToFirstOfMonth;
            int numberOfDays;
            if (startDate.getUtcTimeMillis() > month.getEndUtcTimeMillis() || endDate.getUtcTimeMillis() < month.getStartUtcTimeMillis()) {
                return null;
            }
            boolean z2 = startDate.getUtcTimeMillis() >= month.getStartUtcTimeMillis();
            boolean z3 = endDate.getUtcTimeMillis() <= month.getEndUtcTimeMillis();
            int daysFromStartOfWeekToFirstOfMonth2 = z2 ? (month.getDaysFromStartOfWeekToFirstOfMonth() + startDate.getDayOfMonth()) - 1 : month.getDaysFromStartOfWeekToFirstOfMonth();
            if (z3) {
                daysFromStartOfWeekToFirstOfMonth = month.getDaysFromStartOfWeekToFirstOfMonth();
                numberOfDays = endDate.getDayOfMonth();
            } else {
                daysFromStartOfWeekToFirstOfMonth = month.getDaysFromStartOfWeekToFirstOfMonth();
                numberOfDays = month.getNumberOfDays();
            }
            int i3 = (daysFromStartOfWeekToFirstOfMonth + numberOfDays) - 1;
            return new SelectedRangeInfo(IntOffsetKt.m23610a(daysFromStartOfWeekToFirstOfMonth2 % 7, daysFromStartOfWeekToFirstOfMonth2 / 7), IntOffsetKt.m23610a(i3 % 7, i3 / 7), z2, z3, null);
        }
    }

    private SelectedRangeInfo(long j3, long j4, boolean z2, boolean z3) {
        this.gridStartCoordinates = j3;
        this.gridEndCoordinates = j4;
        this.firstIsSelectionStart = z2;
        this.lastIsSelectionEnd = z3;
    }

    public /* synthetic */ SelectedRangeInfo(long j3, long j4, boolean z2, boolean z3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, z2, z3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFirstIsSelectionStart() {
        return this.firstIsSelectionStart;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getGridEndCoordinates() {
        return this.gridEndCoordinates;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getGridStartCoordinates() {
        return this.gridStartCoordinates;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getLastIsSelectionEnd() {
        return this.lastIsSelectionEnd;
    }
}
