package io.ktor.util.date;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0002*\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"", "timestamp", "Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;)Lio/ktor/util/date/GMTDate;", "", "seconds", "minutes", "hours", "dayOfMonth", "Lio/ktor/util/date/Month;", "month", "year", "a", "(IIIILio/ktor/util/date/Month;I)Lio/ktor/util/date/GMTDate;", "Ljava/util/Calendar;", "e", "(Ljava/util/Calendar;Ljava/lang/Long;)Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "Ljava/util/TimeZone;", "GMT_TIMEZONE", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DateJvmKt {

    /* JADX INFO: renamed from: a */
    private static final TimeZone f169292a = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: a */
    public static final GMTDate m148198a(int i3, int i4, int i5, int i6, Month month, int i7) {
        Intrinsics.m151744j(month, "month");
        Calendar calendar = Calendar.getInstance(f169292a, Locale.ROOT);
        Intrinsics.m151741g(calendar);
        calendar.set(1, i7);
        calendar.set(2, month.ordinal());
        calendar.set(5, i6);
        calendar.set(11, i5);
        calendar.set(12, i4);
        calendar.set(13, i3);
        calendar.set(14, 0);
        return m148202e(calendar, null);
    }

    /* JADX INFO: renamed from: b */
    public static final GMTDate m148199b(Long l2) {
        Calendar calendar = Calendar.getInstance(f169292a, Locale.ROOT);
        Intrinsics.m151741g(calendar);
        return m148202e(calendar, l2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ GMTDate m148200c(Long l2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l2 = null;
        }
        return m148199b(l2);
    }

    /* JADX INFO: renamed from: d */
    public static final long m148201d() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public static final GMTDate m148202e(Calendar calendar, Long l2) {
        Intrinsics.m151744j(calendar, "<this>");
        if (l2 != null) {
            calendar.setTimeInMillis(l2.longValue());
        }
        return new GMTDate(calendar.get(13), calendar.get(12), calendar.get(11), WeekDay.INSTANCE.m148221a((calendar.get(7) + 5) % 7), calendar.get(5), calendar.get(6), Month.INSTANCE.m148218a(calendar.get(2)), calendar.get(1), calendar.getTimeInMillis());
    }
}
