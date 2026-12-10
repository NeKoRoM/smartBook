package ru.sberbank.mobile.clickstream.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class AnalyticsTimeFormatUtils {

    /* JADX INFO: renamed from: a */
    private static final Locale f188016a = new Locale("RU");

    /* JADX INFO: renamed from: a */
    public static String m165876a(Date date) {
        StringBuilder sb = new StringBuilder(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", f188016a).format(date));
        sb.insert(sb.length() - 2, io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER);
        return sb.toString();
    }
}
