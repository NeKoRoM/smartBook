package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.core.util.Pair;
import com.google.android.material.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
class DateStrings {
    /* JADX INFO: renamed from: a */
    static Pair m76340a(Long l2, Long l3) {
        return m76341b(l2, l3, null);
    }

    /* JADX INFO: renamed from: b */
    static Pair m76341b(Long l2, Long l3, SimpleDateFormat simpleDateFormat) {
        if (l2 == null && l3 == null) {
            return Pair.m27659a(null, null);
        }
        if (l2 == null) {
            return Pair.m27659a(null, m76343d(l3.longValue(), simpleDateFormat));
        }
        if (l3 == null) {
            return Pair.m27659a(m76343d(l2.longValue(), simpleDateFormat), null);
        }
        Calendar calendarM76505p = UtcDates.m76505p();
        Calendar calendarM76507r = UtcDates.m76507r();
        calendarM76507r.setTimeInMillis(l2.longValue());
        Calendar calendarM76507r2 = UtcDates.m76507r();
        calendarM76507r2.setTimeInMillis(l3.longValue());
        if (simpleDateFormat != null) {
            return Pair.m27659a(simpleDateFormat.format(new Date(l2.longValue())), simpleDateFormat.format(new Date(l3.longValue())));
        }
        if (calendarM76507r.get(1) == calendarM76507r2.get(1)) {
            return calendarM76507r.get(1) == calendarM76505p.get(1) ? Pair.m27659a(m76346g(l2.longValue(), Locale.getDefault()), m76346g(l3.longValue(), Locale.getDefault())) : Pair.m27659a(m76346g(l2.longValue(), Locale.getDefault()), m76353n(l3.longValue(), Locale.getDefault()));
        }
        return Pair.m27659a(m76353n(l2.longValue(), Locale.getDefault()), m76353n(l3.longValue(), Locale.getDefault()));
    }

    /* JADX INFO: renamed from: c */
    static String m76342c(long j3) {
        return m76343d(j3, null);
    }

    /* JADX INFO: renamed from: d */
    static String m76343d(long j3, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j3));
        }
        return m76356q(j3) ? m76345f(j3) : m76352m(j3);
    }

    /* JADX INFO: renamed from: e */
    static String m76344e(Context context, long j3, boolean z2, boolean z3, boolean z4) {
        String strM76349j = m76349j(j3);
        if (z2) {
            strM76349j = String.format(context.getString(R.string.f81529Y), strM76349j);
        }
        if (z3) {
            return String.format(context.getString(R.string.f81525U), strM76349j);
        }
        return z4 ? String.format(context.getString(R.string.f81513I), strM76349j) : strM76349j;
    }

    /* JADX INFO: renamed from: f */
    static String m76345f(long j3) {
        return m76346g(j3, Locale.getDefault());
    }

    /* JADX INFO: renamed from: g */
    static String m76346g(long j3, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? UtcDates.m76492c(locale).format(new Date(j3)) : UtcDates.m76501l(locale).format(new Date(j3));
    }

    /* JADX INFO: renamed from: h */
    static String m76347h(long j3) {
        return m76348i(j3, Locale.getDefault());
    }

    /* JADX INFO: renamed from: i */
    static String m76348i(long j3, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? UtcDates.m76502m(locale).format(new Date(j3)) : UtcDates.m76499j(locale).format(new Date(j3));
    }

    /* JADX INFO: renamed from: j */
    static String m76349j(long j3) {
        return m76356q(j3) ? m76347h(j3) : m76354o(j3);
    }

    /* JADX INFO: renamed from: k */
    static String m76350k(Context context, int i3) {
        return UtcDates.m76505p().get(1) == i3 ? String.format(context.getString(R.string.f81518N), Integer.valueOf(i3)) : String.format(context.getString(R.string.f81519O), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: l */
    static String m76351l(long j3) {
        return Build.VERSION.SDK_INT >= 24 ? UtcDates.m76510u(Locale.getDefault()).format(new Date(j3)) : DateUtils.formatDateTime(null, j3, 8228);
    }

    /* JADX INFO: renamed from: m */
    static String m76352m(long j3) {
        return m76353n(j3, Locale.getDefault());
    }

    /* JADX INFO: renamed from: n */
    static String m76353n(long j3, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? UtcDates.m76509t(locale).format(new Date(j3)) : UtcDates.m76500k(locale).format(new Date(j3));
    }

    /* JADX INFO: renamed from: o */
    static String m76354o(long j3) {
        return m76355p(j3, Locale.getDefault());
    }

    /* JADX INFO: renamed from: p */
    static String m76355p(long j3, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? UtcDates.m76511v(locale).format(new Date(j3)) : UtcDates.m76499j(locale).format(new Date(j3));
    }

    /* JADX INFO: renamed from: q */
    private static boolean m76356q(long j3) {
        Calendar calendarM76505p = UtcDates.m76505p();
        Calendar calendarM76507r = UtcDates.m76507r();
        calendarM76507r.setTimeInMillis(j3);
        return calendarM76505p.get(1) == calendarM76507r.get(1);
    }
}
