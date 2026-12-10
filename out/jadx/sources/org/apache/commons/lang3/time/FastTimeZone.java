package org.apache.commons.lang3.time;

import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class FastTimeZone {

    /* JADX INFO: renamed from: a */
    private static final Pattern f185897a = Pattern.compile("^(?:(?i)GMT)?([+-])?(\\d\\d?)?(:?(\\d\\d?))?$");

    /* JADX INFO: renamed from: b */
    private static final TimeZone f185898b = new GmtTimeZone(false, 0, 0);

    /* JADX INFO: renamed from: a */
    public static TimeZone m163578a() {
        return f185898b;
    }

    /* JADX INFO: renamed from: b */
    public static TimeZone m163579b(String str) {
        if ("Z".equals(str) || "UTC".equals(str)) {
            return f185898b;
        }
        Matcher matcher = f185897a.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        int iM163580c = m163580c(matcher.group(2));
        int iM163580c2 = m163580c(matcher.group(4));
        return (iM163580c == 0 && iM163580c2 == 0) ? f185898b : new GmtTimeZone(m163581d(matcher.group(1)), iM163580c, iM163580c2);
    }

    /* JADX INFO: renamed from: c */
    private static int m163580c(String str) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m163581d(String str) {
        return str != null && str.charAt(0) == '-';
    }
}
