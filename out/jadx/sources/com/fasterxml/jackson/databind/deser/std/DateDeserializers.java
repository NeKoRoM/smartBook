package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.lang.reflect.Constructor;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes11.dex */
public class DateDeserializers {

    /* JADX INFO: renamed from: a */
    private static final HashSet f70613a;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.std.DateDeserializers$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C94911 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70614a;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70614a = iArr;
            try {
                iArr[CoercionAction.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70614a[CoercionAction.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70614a[CoercionAction.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @JacksonStdImpl
    public static class CalendarDeserializer extends DateBasedDeserializer<Calendar> {

        /* JADX INFO: renamed from: i */
        protected final Constructor f70615i;

        public CalendarDeserializer() {
            super(Calendar.class);
            this.f70615i = null;
        }

        public CalendarDeserializer(CalendarDeserializer calendarDeserializer, DateFormat dateFormat, String str) {
            super(calendarDeserializer, dateFormat, str);
            this.f70615i = calendarDeserializer.f70615i;
        }

        public CalendarDeserializer(Class cls) {
            super(cls);
            this.f70615i = ClassUtil.m65539q(cls, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public CalendarDeserializer mo64079y0(DateFormat dateFormat, String str) {
            return new CalendarDeserializer(this, dateFormat, str);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.ContextualDeserializer
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
            return super.mo63554a(deserializationContext, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ LogicalType logicalType() {
            return super.logicalType();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Calendar deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            Date dateMo64081L = mo64081L(jsonParser, deserializationContext);
            if (dateMo64081L == null) {
                return null;
            }
            Constructor constructor = this.f70615i;
            if (constructor == null) {
                return deserializationContext.m63013B(dateMo64081L);
            }
            try {
                Calendar calendar = (Calendar) constructor.newInstance(null);
                calendar.setTimeInMillis(dateMo64081L.getTime());
                TimeZone timeZoneM63060Z = deserializationContext.m63060Z();
                if (timeZoneM63060Z != null) {
                    calendar.setTimeZone(timeZoneM63060Z);
                }
                return calendar;
            } catch (Exception e3) {
                return (Calendar) deserializationContext.m63062b0(handledType(), dateMo64081L, e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    protected static abstract class DateBasedDeserializer<T> extends StdScalarDeserializer<T> implements ContextualDeserializer {

        /* JADX INFO: renamed from: g */
        protected final DateFormat f70616g;

        /* JADX INFO: renamed from: h */
        protected final String f70617h;

        protected DateBasedDeserializer(DateBasedDeserializer dateBasedDeserializer, DateFormat dateFormat, String str) {
            super(dateBasedDeserializer.f70716b);
            this.f70616g = dateFormat;
            this.f70617h = str;
        }

        protected DateBasedDeserializer(Class cls) {
            super(cls);
            this.f70616g = null;
            this.f70617h = null;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
        /* JADX INFO: renamed from: L */
        protected Date mo64081L(JsonParser jsonParser, DeserializationContext deserializationContext) {
            Date date;
            if (this.f70616g == null || !jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
                return super.mo64081L(jsonParser, deserializationContext);
            }
            String strTrim = jsonParser.mo62018j0().trim();
            if (strTrim.isEmpty()) {
                if (C94911.f70614a[m64261i(deserializationContext, strTrim).ordinal()] != 1) {
                    return null;
                }
                return new Date(0L);
            }
            synchronized (this.f70616g) {
                try {
                    try {
                        date = this.f70616g.parse(strTrim);
                    } catch (ParseException unused) {
                        return (Date) deserializationContext.m63076q0(handledType(), strTrim, "expected format \"%s\"", this.f70617h);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return date;
        }

        /* JADX INFO: renamed from: a */
        public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
            DateFormat dateFormat;
            DateFormat dateFormatM65653y;
            JsonFormat.Value valueM64273o0 = m64273o0(deserializationContext, beanProperty, handledType());
            if (valueM64273o0 != null) {
                TimeZone timeZoneM61774k = valueM64273o0.m61774k();
                Boolean boolM61770f = valueM64273o0.m61770f();
                if (valueM64273o0.m61777o()) {
                    String strM61772i = valueM64273o0.m61772i();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strM61772i, valueM64273o0.m61776n() ? valueM64273o0.m61771g() : deserializationContext.m63055W());
                    if (timeZoneM61774k == null) {
                        timeZoneM61774k = deserializationContext.m63060Z();
                    }
                    simpleDateFormat.setTimeZone(timeZoneM61774k);
                    if (boolM61770f != null) {
                        simpleDateFormat.setLenient(boolM61770f.booleanValue());
                    }
                    return mo64079y0(simpleDateFormat, strM61772i);
                }
                if (timeZoneM61774k != null) {
                    DateFormat dateFormatM63512m = deserializationContext.mo62982m().m63512m();
                    if (dateFormatM63512m.getClass() == StdDateFormat.class) {
                        StdDateFormat stdDateFormatM65654z = ((StdDateFormat) dateFormatM63512m).m65641A(timeZoneM61774k).m65654z(valueM64273o0.m61776n() ? valueM64273o0.m61771g() : deserializationContext.m63055W());
                        dateFormatM65653y = stdDateFormatM65654z;
                        if (boolM61770f != null) {
                            dateFormatM65653y = stdDateFormatM65654z.m65653y(boolM61770f);
                        }
                    } else {
                        DateFormat dateFormat2 = (DateFormat) dateFormatM63512m.clone();
                        dateFormat2.setTimeZone(timeZoneM61774k);
                        dateFormatM65653y = dateFormat2;
                        if (boolM61770f != null) {
                            dateFormat2.setLenient(boolM61770f.booleanValue());
                            dateFormatM65653y = dateFormat2;
                        }
                    }
                    return mo64079y0(dateFormatM65653y, this.f70617h);
                }
                if (boolM61770f != null) {
                    DateFormat dateFormatM63512m2 = deserializationContext.mo62982m().m63512m();
                    String strM65652x = this.f70617h;
                    if (dateFormatM63512m2.getClass() == StdDateFormat.class) {
                        StdDateFormat stdDateFormatM65653y = ((StdDateFormat) dateFormatM63512m2).m65653y(boolM61770f);
                        strM65652x = stdDateFormatM65653y.m65652x();
                        dateFormat = stdDateFormatM65653y;
                    } else {
                        DateFormat dateFormat3 = (DateFormat) dateFormatM63512m2.clone();
                        dateFormat3.setLenient(boolM61770f.booleanValue());
                        boolean z2 = dateFormat3 instanceof SimpleDateFormat;
                        dateFormat = dateFormat3;
                        if (z2) {
                            ((SimpleDateFormat) dateFormat3).toPattern();
                            dateFormat = dateFormat3;
                        }
                    }
                    if (strM65652x == null) {
                        strM65652x = "[unknown]";
                    }
                    return mo64079y0(dateFormat, strM65652x);
                }
            }
            return this;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public LogicalType logicalType() {
            return LogicalType.DateTime;
        }

        /* JADX INFO: renamed from: y0 */
        protected abstract DateBasedDeserializer mo64079y0(DateFormat dateFormat, String str);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @JacksonStdImpl
    public static class DateDeserializer extends DateBasedDeserializer<Date> {

        /* JADX INFO: renamed from: i */
        public static final DateDeserializer f70618i = new DateDeserializer();

        public DateDeserializer() {
            super(Date.class);
        }

        public DateDeserializer(DateDeserializer dateDeserializer, DateFormat dateFormat, String str) {
            super(dateDeserializer, dateFormat, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public DateDeserializer mo64079y0(DateFormat dateFormat, String str) {
            return new DateDeserializer(this, dateFormat, str);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.ContextualDeserializer
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
            return super.mo63554a(deserializationContext, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return new Date(0L);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ LogicalType logicalType() {
            return super.logicalType();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Date deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return mo64081L(jsonParser, deserializationContext);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class SqlDateDeserializer extends DateBasedDeserializer<java.sql.Date> {
        public SqlDateDeserializer(SqlDateDeserializer sqlDateDeserializer, DateFormat dateFormat, String str) {
            super(sqlDateDeserializer, dateFormat, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public SqlDateDeserializer mo64079y0(DateFormat dateFormat, String str) {
            return new SqlDateDeserializer(this, dateFormat, str);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.ContextualDeserializer
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
            return super.mo63554a(deserializationContext, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return new java.sql.Date(0L);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ LogicalType logicalType() {
            return super.logicalType();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public java.sql.Date deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            Date dateMo64081L = mo64081L(jsonParser, deserializationContext);
            if (dateMo64081L == null) {
                return null;
            }
            return new java.sql.Date(dateMo64081L.getTime());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class TimestampDeserializer extends DateBasedDeserializer<Timestamp> {
        public TimestampDeserializer(TimestampDeserializer timestampDeserializer, DateFormat dateFormat, String str) {
            super(timestampDeserializer, dateFormat, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer
        /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
        public TimestampDeserializer mo64079y0(DateFormat dateFormat, String str) {
            return new TimestampDeserializer(this, dateFormat, str);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.ContextualDeserializer
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
            return super.mo63554a(deserializationContext, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object getEmptyValue(DeserializationContext deserializationContext) {
            return new Timestamp(0L);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.DateDeserializers.DateBasedDeserializer, com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ LogicalType logicalType() {
            return super.logicalType();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
        public Timestamp deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            Date dateMo64081L = mo64081L(jsonParser, deserializationContext);
            if (dateMo64081L == null) {
                return null;
            }
            return new Timestamp(dateMo64081L.getTime());
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f70613a = hashSet;
        hashSet.add("java.util.Calendar");
        hashSet.add("java.util.GregorianCalendar");
        hashSet.add("java.util.Date");
    }

    /* JADX INFO: renamed from: a */
    public static JsonDeserializer m64077a(Class cls, String str) {
        if (!f70613a.contains(str)) {
            return null;
        }
        if (cls == Calendar.class) {
            return new CalendarDeserializer();
        }
        if (cls == Date.class) {
            return DateDeserializer.f70618i;
        }
        if (cls == GregorianCalendar.class) {
            return new CalendarDeserializer(GregorianCalendar.class);
        }
        return null;
    }
}
