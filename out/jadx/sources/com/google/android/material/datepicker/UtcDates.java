package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import com.google.android.material.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
class UtcDates {

    /* JADX INFO: renamed from: a */
    static AtomicReference f83316a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    static long m76490a(long j3) {
        Calendar calendarM76507r = m76507r();
        calendarM76507r.setTimeInMillis(j3);
        return m76495f(calendarM76507r).getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    private static int m76491b(String str, String str2, int i3, int i4) {
        while (i4 >= 0 && i4 < str.length() && str2.indexOf(str.charAt(i4)) == -1) {
            if (str.charAt(i4) == '\'') {
                do {
                    i4 += i3;
                    if (i4 < 0 || i4 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i4) != '\'');
            }
            i4 += i3;
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    static DateFormat m76492c(Locale locale) {
        return m76493d("MMMd", locale);
    }

    /* JADX INFO: renamed from: d */
    private static DateFormat m76493d(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m76506q());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: e */
    static String m76494e(String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    /* JADX INFO: renamed from: f */
    static Calendar m76495f(Calendar calendar) {
        Calendar calendarM76508s = m76508s(calendar);
        Calendar calendarM76507r = m76507r();
        calendarM76507r.set(calendarM76508s.get(1), calendarM76508s.get(2), calendarM76508s.get(5));
        return calendarM76507r;
    }

    /* JADX INFO: renamed from: g */
    static SimpleDateFormat m76496g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(m76494e(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(m76504o());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: h */
    static String m76497h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(R.string.f81528X);
        String string2 = resources.getString(R.string.f81527W);
        String string3 = resources.getString(R.string.f81526V);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D).replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, string3).replace("M", string2).replace("y", string);
    }

    /* JADX INFO: renamed from: i */
    private static java.text.DateFormat m76498i(int i3, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i3, locale);
        dateInstance.setTimeZone(m76504o());
        return dateInstance;
    }

    /* JADX INFO: renamed from: j */
    static java.text.DateFormat m76499j(Locale locale) {
        return m76498i(0, locale);
    }

    /* JADX INFO: renamed from: k */
    static java.text.DateFormat m76500k(Locale locale) {
        return m76498i(2, locale);
    }

    /* JADX INFO: renamed from: l */
    static java.text.DateFormat m76501l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m76500k(locale);
        simpleDateFormat.applyPattern(m76512w(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: m */
    static DateFormat m76502m(Locale locale) {
        return m76493d("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: n */
    static TimeSource m76503n() {
        TimeSource timeSource = (TimeSource) f83316a.get();
        return timeSource == null ? TimeSource.m76487c() : timeSource;
    }

    /* JADX INFO: renamed from: o */
    private static TimeZone m76504o() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: p */
    static Calendar m76505p() {
        Calendar calendarM76488a = m76503n().m76488a();
        calendarM76488a.set(11, 0);
        calendarM76488a.set(12, 0);
        calendarM76488a.set(13, 0);
        calendarM76488a.set(14, 0);
        calendarM76488a.setTimeZone(m76504o());
        return calendarM76488a;
    }

    /* JADX INFO: renamed from: q */
    private static android.icu.util.TimeZone m76506q() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: r */
    static Calendar m76507r() {
        return m76508s(null);
    }

    /* JADX INFO: renamed from: s */
    static Calendar m76508s(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m76504o());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    /* JADX INFO: renamed from: t */
    static DateFormat m76509t(Locale locale) {
        return m76493d("yMMMd", locale);
    }

    /* JADX INFO: renamed from: u */
    static DateFormat m76510u(Locale locale) {
        return m76493d("yMMMM", locale);
    }

    /* JADX INFO: renamed from: v */
    static DateFormat m76511v(Locale locale) {
        return m76493d("yMMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: w */
    private static String m76512w(String str) {
        int iM76491b = m76491b(str, "yY", 1, 0);
        if (iM76491b >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int iM76491b2 = m76491b(str, "EMd", 1, iM76491b);
        if (iM76491b2 < str.length()) {
            str2 = "EMd" + StringUtils.COMMA;
        }
        return str.replace(str.substring(m76491b(str, str2, -1, iM76491b) + 1, iM76491b2), " ").trim();
    }
}
