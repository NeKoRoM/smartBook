package com.fasterxml.jackson.databind.util;

import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class ISO8601Utils {

    /* JADX INFO: renamed from: a */
    private static final TimeZone f71536a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a */
    private static boolean m65586a(String str, int i3, char c3) {
        return i3 < str.length() && str.charAt(i3) == c3;
    }

    /* JADX INFO: renamed from: b */
    public static String m65587b(Date date) {
        return m65588c(date, false, f71536a);
    }

    /* JADX INFO: renamed from: c */
    public static String m65588c(Date date, boolean z2, TimeZone timeZone) {
        return m65589d(date, z2, timeZone, Locale.US);
    }

    /* JADX INFO: renamed from: d */
    public static String m65589d(Date date, boolean z2, TimeZone timeZone, Locale locale) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder(30);
        sb.append(String.format("%04d-%02d-%02dT%02d:%02d:%02d", Integer.valueOf(gregorianCalendar.get(1)), Integer.valueOf(gregorianCalendar.get(2) + 1), Integer.valueOf(gregorianCalendar.get(5)), Integer.valueOf(gregorianCalendar.get(11)), Integer.valueOf(gregorianCalendar.get(12)), Integer.valueOf(gregorianCalendar.get(13))));
        if (z2) {
            sb.append(String.format(".%03d", Integer.valueOf(gregorianCalendar.get(14))));
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i3 = offset / MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
            sb.append(String.format("%c%02d:%02d", Character.valueOf(offset < 0 ? '-' : '+'), Integer.valueOf(Math.abs(i3 / 60)), Integer.valueOf(Math.abs(i3 % 60))));
        } else {
            sb.append('Z');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private static int m65590e(String str, int i3) {
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                return i3;
            }
            i3++;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: f */
    public static Date m65591f(String str, ParsePosition parsePosition) throws ParseException {
        int i3;
        int i4;
        int i5;
        int iM65592g;
        int length;
        TimeZone timeZone;
        char cCharAt;
        Objects.requireNonNull(str);
        try {
            int index = parsePosition.getIndex();
            int i6 = index + 4;
            int iM65592g2 = m65592g(str, index, i6);
            if (m65586a(str, i6, '-')) {
                i6 = index + 5;
            }
            int i7 = i6 + 2;
            int iM65592g3 = m65592g(str, i6, i7);
            if (m65586a(str, i7, '-')) {
                i7 = i6 + 3;
            }
            int i8 = i7 + 2;
            int iM65592g4 = m65592g(str, i7, i8);
            boolean zM65586a = m65586a(str, i8, 'T');
            if (!zM65586a && str.length() <= i8) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM65592g2, iM65592g3 - 1, iM65592g4);
                parsePosition.setIndex(i8);
                return gregorianCalendar.getTime();
            }
            if (zM65586a) {
                int i9 = i7 + 5;
                int iM65592g5 = m65592g(str, i7 + 3, i9);
                if (m65586a(str, i9, ':')) {
                    i9 = i7 + 6;
                }
                int i10 = i9 + 2;
                int iM65592g6 = m65592g(str, i9, i10);
                if (m65586a(str, i10, ':')) {
                    i10 = i9 + 3;
                }
                if (str.length() <= i10 || (cCharAt = str.charAt(i10)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i4 = iM65592g6;
                    i5 = 0;
                    iM65592g = 0;
                    i8 = i10;
                    i3 = iM65592g5;
                } else {
                    int i11 = i10 + 2;
                    iM65592g = m65592g(str, i10, i11);
                    if (iM65592g > 59 && iM65592g < 63) {
                        iM65592g = 59;
                    }
                    if (m65586a(str, i11, '.')) {
                        int i12 = i10 + 3;
                        int iM65590e = m65590e(str, i10 + 4);
                        int iMin = Math.min(iM65590e, i10 + 6);
                        int iM65592g7 = m65592g(str, i12, iMin);
                        int i13 = iMin - i12;
                        if (i13 == 1) {
                            iM65592g7 *= 100;
                        } else if (i13 == 2) {
                            iM65592g7 *= 10;
                        }
                        i3 = iM65592g5;
                        i8 = iM65590e;
                        i4 = iM65592g6;
                        i5 = iM65592g7;
                    } else {
                        i3 = iM65592g5;
                        i8 = i11;
                        i4 = iM65592g6;
                        i5 = 0;
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
                iM65592g = 0;
            }
            if (str.length() <= i8) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 == 'Z') {
                timeZone = f71536a;
                length = i8 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i8);
                length = i8 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = f71536a;
                } else {
                    String str2 = "GMT" + strSubstring;
                    TimeZone timeZone2 = TimeZone.getTimeZone(str2);
                    String id = timeZone2.getID();
                    if (!id.equals(str2) && !id.replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "").equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iM65592g2);
            gregorianCalendar2.set(2, iM65592g3 - 1);
            gregorianCalendar2.set(5, iM65592g4);
            gregorianCalendar2.set(11, i3);
            gregorianCalendar2.set(12, i4);
            gregorianCalendar2.set(13, iM65592g);
            gregorianCalendar2.set(14, i5);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (Exception e3) {
            String str3 = '\"' + str + '\"';
            String message = e3.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e3.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date " + str3 + ": " + message, parsePosition.getIndex());
            parseException.initCause(e3);
            throw parseException;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m65592g(String str, int i3, int i4) {
        int i5;
        int i6;
        if (i3 < 0 || i4 > str.length() || i3 > i4) {
            throw new NumberFormatException(str);
        }
        if (i3 < i4) {
            i6 = i3 + 1;
            int iDigit = Character.digit(str.charAt(i3), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i3, i4));
            }
            i5 = -iDigit;
        } else {
            i5 = 0;
            i6 = i3;
        }
        while (i6 < i4) {
            int i7 = i6 + 1;
            int iDigit2 = Character.digit(str.charAt(i6), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i3, i4));
            }
            i5 = (i5 * 10) - iDigit2;
            i6 = i7;
        }
        return -i5;
    }
}
