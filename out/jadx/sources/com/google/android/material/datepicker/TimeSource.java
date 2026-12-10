package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes14.dex */
class TimeSource {

    /* JADX INFO: renamed from: c */
    private static final TimeSource f83313c = new TimeSource(null, null);

    /* JADX INFO: renamed from: a */
    private final Long f83314a;

    /* JADX INFO: renamed from: b */
    private final TimeZone f83315b;

    private TimeSource(Long l2, TimeZone timeZone) {
        this.f83314a = l2;
        this.f83315b = timeZone;
    }

    /* JADX INFO: renamed from: c */
    static TimeSource m76487c() {
        return f83313c;
    }

    /* JADX INFO: renamed from: a */
    Calendar m76488a() {
        return m76489b(this.f83315b);
    }

    /* JADX INFO: renamed from: b */
    Calendar m76489b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l2 = this.f83314a;
        if (l2 != null) {
            calendar.setTimeInMillis(l2.longValue());
        }
        return calendar;
    }
}
