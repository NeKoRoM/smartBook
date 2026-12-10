package androidx.compose.material3;

import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
@Stable
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0003\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\"B?\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R(\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0013\u0010\u001f\"\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material3/DatePickerStateImpl;", "Landroidx/compose/material3/BaseDatePickerStateImpl;", "Landroidx/compose/material3/DatePickerState;", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/DisplayMode;", "initialDisplayMode", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", CommonUrlParts.LOCALE, "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/internal/CalendarDate;", "e", "Landroidx/compose/runtime/MutableState;", "_selectedDate", "f", "_displayMode", "dateMillis", "j", "()Ljava/lang/Long;", "g", "(Ljava/lang/Long;)V", "selectedDateMillis", "displayMode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DatePickerStateImpl extends BaseDatePickerStateImpl implements DatePickerState {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private MutableState _selectedDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private MutableState _displayMode;

    private DatePickerStateImpl(Long l2, Long l3, IntRange intRange, int i3, SelectableDates selectableDates, Locale locale) {
        CalendarDate calendarDateMo13736b;
        super(l3, intRange, selectableDates, locale);
        if (l2 != null) {
            calendarDateMo13736b = getCalendarModel().mo13736b(l2.longValue());
            if (!intRange.m151882m(calendarDateMo13736b.getYear())) {
                throw new IllegalArgumentException(("The provided initial date's year (" + calendarDateMo13736b.getYear() + ") is out of the years range of " + intRange + '.').toString());
            }
        } else {
            calendarDateMo13736b = null;
        }
        this._selectedDate = SnapshotStateKt__SnapshotStateKt.m15856e(calendarDateMo13736b, null, 2, null);
        this._displayMode = SnapshotStateKt__SnapshotStateKt.m15856e(DisplayMode.m11625c(i3), null, 2, null);
    }

    public /* synthetic */ DatePickerStateImpl(Long l2, Long l3, IntRange intRange, int i3, SelectableDates selectableDates, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l2, l3, intRange, i3, selectableDates, locale);
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: d */
    public void mo11529d(int i3) {
        Long lMo11533j = mo11533j();
        if (lMo11533j != null) {
            m10883a(getCalendarModel().mo13741g(lMo11533j.longValue()).getStartUtcTimeMillis());
        }
        this._displayMode.setValue(DisplayMode.m11625c(i3));
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: e */
    public int mo11530e() {
        return ((DisplayMode) this._displayMode.getValue()).getValue();
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: g */
    public void mo11532g(Long l2) {
        if (l2 == null) {
            this._selectedDate.setValue(null);
            return;
        }
        CalendarDate calendarDateMo13736b = getCalendarModel().mo13736b(l2.longValue());
        if (getYearRange().m151882m(calendarDateMo13736b.getYear())) {
            this._selectedDate.setValue(calendarDateMo13736b);
            return;
        }
        throw new IllegalArgumentException(("The provided date's year (" + calendarDateMo13736b.getYear() + ") is out of the years range of " + getYearRange() + '.').toString());
    }

    @Override // androidx.compose.material3.DatePickerState
    /* JADX INFO: renamed from: j */
    public Long mo11533j() {
        CalendarDate calendarDate = (CalendarDate) this._selectedDate.getValue();
        if (calendarDate != null) {
            return Long.valueOf(calendarDate.getUtcTimeMillis());
        }
        return null;
    }
}
