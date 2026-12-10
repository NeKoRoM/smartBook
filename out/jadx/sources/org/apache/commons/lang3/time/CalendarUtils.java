package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class CalendarUtils {

    /* JADX INFO: renamed from: b */
    public static final CalendarUtils f185786b = new CalendarUtils(Calendar.getInstance());

    /* JADX INFO: renamed from: a */
    private final Calendar f185787a;

    public CalendarUtils(Calendar calendar) {
        Objects.requireNonNull(calendar, "calendar");
        this.f185787a = calendar;
    }
}
