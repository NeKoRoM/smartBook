package org.apache.commons.lang3.time;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class FastDateFormat extends Format implements DateParser, DatePrinter {

    /* JADX INFO: renamed from: d */
    private static final FormatCache f185815d = new FormatCache<FastDateFormat>() { // from class: org.apache.commons.lang3.time.FastDateFormat.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.lang3.time.FormatCache
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FastDateFormat mo163522a(String str, TimeZone timeZone, Locale locale) {
            return new FastDateFormat(str, timeZone, locale);
        }
    };

    /* JADX INFO: renamed from: b */
    private final FastDatePrinter f185816b;

    /* JADX INFO: renamed from: c */
    private final FastDateParser f185817c;

    protected FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    protected FastDateFormat(String str, TimeZone timeZone, Locale locale, Date date) {
        this.f185816b = new FastDatePrinter(str, timeZone, locale);
        this.f185817c = new FastDateParser(str, timeZone, locale, date);
    }

    /* JADX INFO: renamed from: a */
    public static FastDateFormat m163520a(String str) {
        return (FastDateFormat) f185815d.m163582b(str, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static FastDateFormat m163521b(String str, Locale locale) {
        return (FastDateFormat) f185815d.m163582b(str, null, locale);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FastDateFormat) {
            return this.f185816b.equals(((FastDateFormat) obj).f185816b);
        }
        return false;
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(this.f185816b.m163565j(obj));
        return stringBuffer;
    }

    public int hashCode() {
        return this.f185816b.hashCode();
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.f185817c.m163541s(str, parsePosition);
    }

    public String toString() {
        return "FastDateFormat[" + this.f185816b.m163569o() + StringUtils.COMMA + this.f185816b.m163568n() + StringUtils.COMMA + this.f185816b.m163570p().getID() + C14170v8.i.f104248e;
    }
}
