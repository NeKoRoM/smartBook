package androidx.compose.material3;

import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0003\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001)BI\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010\"\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R*\u0010%\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0019\u0010&\"\u0004\b'\u0010(\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m150671d2 = {"Landroidx/compose/material3/DateRangePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DateRangePickerState;", "", "initialSelectedStartDateMillis", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/DisplayMode;", "initialDisplayMode", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", CommonUrlParts.LOCALE, "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "startDateMillis", "endDateMillis", "", "i", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/internal/CalendarDate;", "e", "Landroidx/compose/runtime/MutableState;", "_selectedStartDate", "f", "_selectedEndDate", "g", "_displayMode", CampaignEx.JSON_KEY_AD_K, "()Ljava/lang/Long;", "selectedStartDateMillis", "h", "selectedEndDateMillis", "displayMode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
final class DateRangePickerStateImpl extends BaseDatePickerStateImpl implements DateRangePickerState {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private MutableState _selectedStartDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private MutableState _selectedEndDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private MutableState _displayMode;

    private DateRangePickerStateImpl(Long l2, Long l3, Long l4, IntRange intRange, int i3, SelectableDates selectableDates, Locale locale) {
        super(l4, intRange, selectableDates, locale);
        this._selectedStartDate = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this._selectedEndDate = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        mo11603i(l2, l3);
        this._displayMode = SnapshotStateKt__SnapshotStateKt.m15856e(DisplayMode.m11625c(i3), null, 2, null);
    }

    public /* synthetic */ DateRangePickerStateImpl(Long l2, Long l3, Long l4, IntRange intRange, int i3, SelectableDates selectableDates, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, l3, l4, intRange, i3, selectableDates, locale);
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* JADX INFO: renamed from: d */
    public void mo11599d(int i3) {
        Long lMo11604k = mo11604k();
        if (lMo11604k != null) {
            m10883a(getCalendarModel().mo13741g(lMo11604k.longValue()).getStartUtcTimeMillis());
        }
        this._displayMode.setValue(DisplayMode.m11625c(i3));
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* JADX INFO: renamed from: e */
    public int mo11600e() {
        return ((DisplayMode) this._displayMode.getValue()).getValue();
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* JADX INFO: renamed from: h */
    public Long mo11602h() {
        CalendarDate calendarDate = (CalendarDate) this._selectedEndDate.getValue();
        if (calendarDate != null) {
            return Long.valueOf(calendarDate.getUtcTimeMillis());
        }
        return null;
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* JADX INFO: renamed from: i */
    public void mo11603i(Long startDateMillis, Long endDateMillis) {
        CalendarDate calendarDateMo13736b = startDateMillis != null ? getCalendarModel().mo13736b(startDateMillis.longValue()) : null;
        CalendarDate calendarDateMo13736b2 = endDateMillis != null ? getCalendarModel().mo13736b(endDateMillis.longValue()) : null;
        if (calendarDateMo13736b != null && !getYearRange().m151882m(calendarDateMo13736b.getYear())) {
            throw new IllegalArgumentException(("The provided start date year (" + calendarDateMo13736b.getYear() + ") is out of the years range of " + getYearRange() + '.').toString());
        }
        if (calendarDateMo13736b2 != null && !getYearRange().m151882m(calendarDateMo13736b2.getYear())) {
            throw new IllegalArgumentException(("The provided end date year (" + calendarDateMo13736b2.getYear() + ") is out of the years range of " + getYearRange() + '.').toString());
        }
        if (calendarDateMo13736b2 != null) {
            if (calendarDateMo13736b == null) {
                throw new IllegalArgumentException("An end date was provided without a start date.");
            }
            if (calendarDateMo13736b.getUtcTimeMillis() > calendarDateMo13736b2.getUtcTimeMillis()) {
                throw new IllegalArgumentException("The provided end date appears before the start date.");
            }
        }
        this._selectedStartDate.setValue(calendarDateMo13736b);
        this._selectedEndDate.setValue(calendarDateMo13736b2);
    }

    @Override // androidx.compose.material3.DateRangePickerState
    /* JADX INFO: renamed from: k */
    public Long mo11604k() {
        CalendarDate calendarDate = (CalendarDate) this._selectedStartDate.getValue();
        if (calendarDate != null) {
            return Long.valueOf(calendarDate.getUtcTimeMillis());
        }
        return null;
    }
}
