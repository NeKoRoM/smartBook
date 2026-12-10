package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.p058a;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.a.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C5516a {

    /* JADX INFO: renamed from: a */
    private static final TimeZone f62330a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a */
    private static int m55789a(String str, int i3) {
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                return i3;
            }
            i3++;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: a */
    private static int m55790a(String str, int i3, int i4) throws NumberFormatException {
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

    /* JADX WARN: Code duplicated, block: B:85:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01c0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01df, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static Date m55791a(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        String message;
        int i3;
        int i4;
        int i5;
        int iM55790a;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i6 = index + 4;
            int iM55790a2 = m55790a(str, index, i6);
            if (m55792a(str, i6, '-')) {
                i6 = index + 5;
            }
            int i7 = i6 + 2;
            int iM55790a3 = m55790a(str, i6, i7);
            if (m55792a(str, i7, '-')) {
                i7 = i6 + 3;
            }
            int i8 = i7 + 2;
            int iM55790a4 = m55790a(str, i7, i8);
            boolean zM55792a = m55792a(str, i8, 'T');
            if (!zM55792a && str.length() <= i8) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM55790a2, iM55790a3 - 1, iM55790a4);
                parsePosition.setIndex(i8);
                return gregorianCalendar.getTime();
            }
            if (zM55792a) {
                int i9 = i7 + 5;
                int iM55790a5 = m55790a(str, i7 + 3, i9);
                if (m55792a(str, i9, ':')) {
                    i9 = i7 + 6;
                }
                int i10 = i9 + 2;
                int iM55790a6 = m55790a(str, i9, i10);
                if (m55792a(str, i10, ':')) {
                    i10 = i9 + 3;
                }
                if (str.length() <= i10 || (cCharAt = str.charAt(i10)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i4 = iM55790a6;
                    i5 = 0;
                    iM55790a = 0;
                    i8 = i10;
                    i3 = iM55790a5;
                } else {
                    int i11 = i10 + 2;
                    iM55790a = m55790a(str, i10, i11);
                    if (iM55790a > 59 && iM55790a < 63) {
                        iM55790a = 59;
                    }
                    if (m55792a(str, i11, '.')) {
                        int i12 = i10 + 3;
                        int iM55789a = m55789a(str, i10 + 4);
                        int iMin = Math.min(iM55789a, i10 + 6);
                        int iM55790a7 = m55790a(str, i12, iMin);
                        int i13 = iMin - i12;
                        if (i13 == 1) {
                            iM55790a7 *= 100;
                        } else if (i13 == 2) {
                            iM55790a7 *= 10;
                        }
                        i3 = iM55790a5;
                        i8 = iM55789a;
                        i4 = iM55790a6;
                        i5 = iM55790a7;
                    } else {
                        i3 = iM55790a5;
                        i8 = i11;
                        i4 = iM55790a6;
                        i5 = 0;
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
                iM55790a = 0;
            }
            if (str.length() <= i8) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 == 'Z') {
                timeZone = f62330a;
                length = i8 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i8);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i8 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = f62330a;
                } else {
                    String strConcat = "GMT".concat(strSubstring);
                    TimeZone timeZone2 = TimeZone.getTimeZone(strConcat);
                    String id = timeZone2.getID();
                    if (!id.equals(strConcat) && !id.replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "").equals(strConcat)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + strConcat + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iM55790a2);
            gregorianCalendar2.set(2, iM55790a3 - 1);
            gregorianCalendar2.set(5, iM55790a4);
            gregorianCalendar2.set(11, i3);
            gregorianCalendar2.set(12, i4);
            gregorianCalendar2.set(13, iM55790a);
            gregorianCalendar2.set(14, i5);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (IllegalArgumentException e3) {
            e = e3;
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e5) {
            e = e5;
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            message = e.getMessage();
            if (message != null) {
                message = "(" + e.getClass().getName() + ")";
            } else {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m55792a(String str, int i3, char c3) {
        return i3 < str.length() && str.charAt(i3) == c3;
    }
}
