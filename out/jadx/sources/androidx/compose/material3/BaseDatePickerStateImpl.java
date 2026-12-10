package androidx.compose.material3;

import androidx.compose.material3.internal.CalendarModel;
import androidx.compose.material3.internal.CalendarModel_androidKt;
import androidx.compose.material3.internal.CalendarMonth;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
@Stable
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b\r\u0010!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material3/BaseDatePickerStateImpl;", "", "", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", CommonUrlParts.LOCALE, "<init>", "(Ljava/lang/Long;Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Ljava/util/Locale;)V", "a", "Lkotlin/ranges/IntRange;", "c", "()Lkotlin/ranges/IntRange;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/SelectableDates;", "()Landroidx/compose/material3/SelectableDates;", "Landroidx/compose/material3/internal/CalendarModel;", "Landroidx/compose/material3/internal/CalendarModel;", "l", "()Landroidx/compose/material3/internal/CalendarModel;", "calendarModel", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/material3/internal/CalendarMonth;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "_displayedMonth", "monthMillis", "f", "()J", "(J)V", "displayedMonthMillis", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class BaseDatePickerStateImpl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IntRange yearRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SelectableDates selectableDates;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CalendarModel calendarModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private MutableState _displayedMonth;

    public BaseDatePickerStateImpl(Long l2, IntRange intRange, SelectableDates selectableDates, Locale locale) {
        CalendarMonth calendarMonthMo13742h;
        this.yearRange = intRange;
        this.selectableDates = selectableDates;
        CalendarModel calendarModelM13754a = CalendarModel_androidKt.m13754a(locale);
        this.calendarModel = calendarModelM13754a;
        if (l2 != null) {
            calendarMonthMo13742h = calendarModelM13754a.mo13741g(l2.longValue());
            if (!intRange.m151882m(calendarMonthMo13742h.getYear())) {
                throw new IllegalArgumentException(("The initial display month's year (" + calendarMonthMo13742h.getYear() + ") is out of the years range of " + intRange + '.').toString());
            }
        } else {
            calendarMonthMo13742h = calendarModelM13754a.mo13742h(calendarModelM13754a.mo13743i());
        }
        this._displayedMonth = SnapshotStateKt__SnapshotStateKt.m15856e(calendarMonthMo13742h, null, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m10883a(long j3) {
        CalendarMonth calendarMonthMo13741g = this.calendarModel.mo13741g(j3);
        if (this.yearRange.m151882m(calendarMonthMo13741g.getYear())) {
            this._displayedMonth.setValue(calendarMonthMo13741g);
            return;
        }
        throw new IllegalArgumentException(("The display month's year (" + calendarMonthMo13741g.getYear() + ") is out of the years range of " + this.yearRange + '.').toString());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SelectableDates getSelectableDates() {
        return this.selectableDates;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final IntRange getYearRange() {
        return this.yearRange;
    }

    /* JADX INFO: renamed from: f */
    public final long m10886f() {
        return ((CalendarMonth) this._displayedMonth.getValue()).getStartUtcTimeMillis();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final CalendarModel getCalendarModel() {
        return this.calendarModel;
    }
}
