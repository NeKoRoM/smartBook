package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.p195io.NumberInput;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class StdDateFormat extends DateFormat {

    /* JADX INFO: renamed from: i */
    protected static final Pattern f71575i = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* JADX INFO: renamed from: j */
    protected static final Pattern f71576j;

    /* JADX INFO: renamed from: k */
    protected static final String[] f71577k;

    /* JADX INFO: renamed from: l */
    protected static final TimeZone f71578l;

    /* JADX INFO: renamed from: m */
    protected static final Locale f71579m;

    /* JADX INFO: renamed from: n */
    protected static final DateFormat f71580n;

    /* JADX INFO: renamed from: o */
    public static final StdDateFormat f71581o;

    /* JADX INFO: renamed from: p */
    protected static final Calendar f71582p;

    /* JADX INFO: renamed from: b */
    protected transient TimeZone f71583b;

    /* JADX INFO: renamed from: c */
    protected final Locale f71584c;

    /* JADX INFO: renamed from: d */
    protected Boolean f71585d;

    /* JADX INFO: renamed from: f */
    private transient Calendar f71586f;

    /* JADX INFO: renamed from: g */
    private transient DateFormat f71587g;

    /* JADX INFO: renamed from: h */
    private boolean f71588h;

    static {
        try {
            f71576j = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f71577k = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f71578l = timeZone;
            Locale locale = Locale.US;
            f71579m = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f71580n = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            f71581o = new StdDateFormat();
            f71582p = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public StdDateFormat() {
        this.f71588h = true;
        this.f71584c = f71579m;
    }

    protected StdDateFormat(TimeZone timeZone, Locale locale, Boolean bool, boolean z2) {
        this.f71583b = timeZone;
        this.f71584c = locale;
        this.f71585d = bool;
        this.f71588h = z2;
    }

    /* JADX INFO: renamed from: b */
    private static final DateFormat m65633b(DateFormat dateFormat, String str, TimeZone timeZone, Locale locale, Boolean bool) {
        DateFormat simpleDateFormat;
        if (locale.equals(f71579m)) {
            simpleDateFormat = (DateFormat) dateFormat.clone();
            if (timeZone != null) {
                simpleDateFormat.setTimeZone(timeZone);
            }
        } else {
            simpleDateFormat = new SimpleDateFormat(str, locale);
            if (timeZone == null) {
                timeZone = f71578l;
            }
            simpleDateFormat.setTimeZone(timeZone);
        }
        if (bool != null) {
            simpleDateFormat.setLenient(bool.booleanValue());
        }
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: c */
    protected static boolean m65634c(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    /* JADX INFO: renamed from: i */
    private static int m65635i(String str, int i3) {
        return ((str.charAt(i3) - '0') * 10) + (str.charAt(i3 + 1) - '0');
    }

    /* JADX INFO: renamed from: m */
    private static int m65636m(String str, int i3) {
        return ((str.charAt(i3) - '0') * 1000) + ((str.charAt(i3 + 1) - '0') * 100) + ((str.charAt(i3 + 2) - '0') * 10) + (str.charAt(i3 + 3) - '0');
    }

    /* JADX INFO: renamed from: p */
    private Date m65637p(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return new Date(NumberInput.m62300k(str));
        } catch (NumberFormatException unused) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", str), parsePosition.getErrorIndex());
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m65638s(StringBuffer stringBuffer, int i3) {
        int i4 = i3 / 10;
        if (i4 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i4 + 48));
            i3 -= i4 * 10;
        }
        stringBuffer.append((char) (i3 + 48));
    }

    /* JADX INFO: renamed from: t */
    private static void m65639t(StringBuffer stringBuffer, int i3) {
        int i4 = i3 / 100;
        if (i4 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i4 + 48));
            i3 -= i4 * 100;
        }
        m65638s(stringBuffer, i3);
    }

    /* JADX INFO: renamed from: u */
    private static void m65640u(StringBuffer stringBuffer, int i3) {
        int i4 = i3 / 100;
        if (i4 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i4 > 99) {
                stringBuffer.append(i4);
            } else {
                m65638s(stringBuffer, i4);
            }
            i3 -= i4 * 100;
        }
        m65638s(stringBuffer, i3);
    }

    /* JADX INFO: renamed from: A */
    public StdDateFormat m65641A(TimeZone timeZone) {
        if (timeZone == null) {
            timeZone = f71578l;
        }
        TimeZone timeZone2 = this.f71583b;
        return (timeZone == timeZone2 || timeZone.equals(timeZone2)) ? this : new StdDateFormat(timeZone, this.f71584c, this.f71585d, this.f71588h);
    }

    /* JADX INFO: renamed from: a */
    protected void m65642a() {
        this.f71587g = null;
    }

    /* JADX INFO: renamed from: d */
    protected void m65643d(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar calendarM65645f = m65645f(timeZone);
        calendarM65645f.setTime(date);
        int i3 = calendarM65645f.get(1);
        if (calendarM65645f.get(0) == 0) {
            m65644e(stringBuffer, i3);
        } else {
            if (i3 > 9999) {
                stringBuffer.append('+');
            }
            m65640u(stringBuffer, i3);
        }
        stringBuffer.append('-');
        m65638s(stringBuffer, calendarM65645f.get(2) + 1);
        stringBuffer.append('-');
        m65638s(stringBuffer, calendarM65645f.get(5));
        stringBuffer.append('T');
        m65638s(stringBuffer, calendarM65645f.get(11));
        stringBuffer.append(':');
        m65638s(stringBuffer, calendarM65645f.get(12));
        stringBuffer.append(':');
        m65638s(stringBuffer, calendarM65645f.get(13));
        stringBuffer.append('.');
        m65639t(stringBuffer, calendarM65645f.get(14));
        int offset = timeZone.getOffset(calendarM65645f.getTimeInMillis());
        if (offset == 0) {
            if (this.f71588h) {
                stringBuffer.append("+00:00");
                return;
            } else {
                stringBuffer.append("+0000");
                return;
            }
        }
        int i4 = offset / MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        int iAbs = Math.abs(i4 / 60);
        int iAbs2 = Math.abs(i4 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        m65638s(stringBuffer, iAbs);
        if (this.f71588h) {
            stringBuffer.append(':');
        }
        m65638s(stringBuffer, iAbs2);
    }

    /* JADX INFO: renamed from: e */
    protected void m65644e(StringBuffer stringBuffer, int i3) {
        if (i3 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            m65640u(stringBuffer, i3 - 1);
        }
    }

    @Override // java.text.DateFormat
    public boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX INFO: renamed from: f */
    protected Calendar m65645f(TimeZone timeZone) {
        Calendar calendar = this.f71586f;
        if (calendar == null) {
            calendar = (Calendar) f71582p.clone();
            this.f71586f = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f71583b;
        if (timeZone == null) {
            timeZone = f71578l;
        }
        m65643d(timeZone, this.f71584c, date, stringBuffer);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public TimeZone getTimeZone() {
        return this.f71583b;
    }

    @Override // java.text.DateFormat
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public boolean isLenient() {
        Boolean bool = this.f71585d;
        return bool == null || bool.booleanValue();
    }

    /* JADX INFO: renamed from: n */
    protected Date m65646n(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int iCharAt = 0;
        int length = str.length();
        TimeZone timeZone = f71578l;
        if (this.f71583b != null && 'Z' != str.charAt(length - 1)) {
            timeZone = this.f71583b;
        }
        Calendar calendarM65645f = m65645f(timeZone);
        calendarM65645f.clear();
        if (length > 10) {
            Matcher matcher = f71576j.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i3 = iEnd - iStart;
                if (i3 > 1) {
                    int iM65635i = m65635i(str, iStart + 1) * 3600;
                    if (i3 >= 5) {
                        iM65635i += m65635i(str, iEnd - 2) * 60;
                    }
                    calendarM65645f.set(15, str.charAt(iStart) == '-' ? iM65635i * (-1000) : iM65635i * 1000);
                    calendarM65645f.set(16, 0);
                }
                calendarM65645f.set(m65636m(str, 0), m65635i(str, 5) - 1, m65635i(str, 8), m65635i(str, 11), m65635i(str, 14), (length <= 16 || str.charAt(16) != ':') ? 0 : m65635i(str, 17));
                int iStart2 = matcher.start(1);
                int i4 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i4 >= iEnd2) {
                    calendarM65645f.set(14, 0);
                } else {
                    int i5 = iEnd2 - i4;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 != 3 && i5 > 9) {
                                    throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", str, matcher.group(1).substring(1)), i4);
                                }
                                iCharAt = str.charAt(3 + iStart2) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + 2) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i4) - '0') * 100;
                    }
                    calendarM65645f.set(14, iCharAt);
                }
                return calendarM65645f.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        } else {
            if (f71575i.matcher(str).matches()) {
                calendarM65645f.set(m65636m(str, 0), m65635i(str, 5) - 1, m65635i(str, 8), 0, 0, 0);
                calendarM65645f.set(14, 0);
                return calendarM65645f.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this.f71585d), 0);
    }

    /* JADX INFO: renamed from: o */
    protected Date m65647o(String str, ParsePosition parsePosition) {
        if (m65649r(str)) {
            return m65650v(str, parsePosition);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        return (length >= 0 || !(str.charAt(0) == '-' || NumberInput.m62290a(str, false))) ? m65651w(str, parsePosition) : m65637p(str, parsePosition);
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateM65647o = m65647o(strTrim, parsePosition);
        if (dateM65647o != null) {
            return dateM65647o;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : f71577k) {
            if (sb.length() > 0) {
                sb.append("\", \"");
            } else {
                sb.append('\"');
            }
            sb.append(str2);
        }
        sb.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", strTrim, sb.toString()), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return m65647o(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }

    @Override // java.text.DateFormat, java.text.Format
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public StdDateFormat clone() {
        return new StdDateFormat(this.f71583b, this.f71584c, this.f71585d, this.f71588h);
    }

    /* JADX INFO: renamed from: r */
    protected boolean m65649r(String str) {
        return str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5));
    }

    @Override // java.text.DateFormat
    public void setLenient(boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (m65634c(boolValueOf, this.f71585d)) {
            return;
        }
        this.f71585d = boolValueOf;
        m65642a();
    }

    @Override // java.text.DateFormat
    public void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f71583b)) {
            return;
        }
        m65642a();
        this.f71583b = timeZone;
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", getClass().getName(), this.f71583b, this.f71584c, this.f71585d);
    }

    /* JADX INFO: renamed from: v */
    protected Date m65650v(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return m65646n(str, parsePosition);
        } catch (IllegalArgumentException e3) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", str, e3.getMessage()), parsePosition.getErrorIndex());
        }
    }

    /* JADX INFO: renamed from: w */
    protected Date m65651w(String str, ParsePosition parsePosition) {
        if (this.f71587g == null) {
            this.f71587g = m65633b(f71580n, "EEE, dd MMM yyyy HH:mm:ss zzz", this.f71583b, this.f71584c, this.f71585d);
        }
        return this.f71587g.parse(str, parsePosition);
    }

    /* JADX INFO: renamed from: x */
    public String m65652x() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("[one of: '");
        sb.append("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        sb.append("', '");
        sb.append("EEE, dd MMM yyyy HH:mm:ss zzz");
        sb.append("' (");
        sb.append(Boolean.FALSE.equals(this.f71585d) ? "strict" : "lenient");
        sb.append(")]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: y */
    public StdDateFormat m65653y(Boolean bool) {
        return m65634c(bool, this.f71585d) ? this : new StdDateFormat(this.f71583b, this.f71584c, bool, this.f71588h);
    }

    /* JADX INFO: renamed from: z */
    public StdDateFormat m65654z(Locale locale) {
        return locale.equals(this.f71584c) ? this : new StdDateFormat(this.f71583b, locale, this.f71585d, this.f71588h);
    }
}
