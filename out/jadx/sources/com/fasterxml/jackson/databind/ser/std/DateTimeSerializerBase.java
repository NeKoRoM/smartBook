package com.fasterxml.jackson.databind.ser.std;

import androidx.compose.animation.core.AbstractC0565k;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DateTimeSerializerBase<T> extends StdScalarSerializer<T> implements ContextualSerializer {

    /* JADX INFO: renamed from: d */
    protected final Boolean f71320d;

    /* JADX INFO: renamed from: f */
    protected final DateFormat f71321f;

    /* JADX INFO: renamed from: g */
    protected final AtomicReference f71322g;

    protected DateTimeSerializerBase(Class cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f71320d = bool;
        this.f71321f = dateFormat;
        this.f71322g = dateFormat == null ? null : new AtomicReference();
    }

    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, mo63176c());
        if (valueM65314r == null) {
            return this;
        }
        JsonFormat.Shape shapeM61773j = valueM65314r.m61773j();
        if (shapeM61773j.m61763a()) {
            return mo65181z(Boolean.TRUE, null);
        }
        if (valueM65314r.m61777o()) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(valueM65314r.m61772i(), valueM65314r.m61776n() ? valueM65314r.m61771g() : serializerProvider.m63391i0());
            simpleDateFormat.setTimeZone(valueM65314r.m61779q() ? valueM65314r.m61774k() : serializerProvider.m63392j0());
            return mo65181z(Boolean.FALSE, simpleDateFormat);
        }
        boolean zM61776n = valueM65314r.m61776n();
        boolean zM61779q = valueM65314r.m61779q();
        boolean z2 = shapeM61773j == JsonFormat.Shape.STRING;
        if (!zM61776n && !zM61779q && !z2) {
            return this;
        }
        DateFormat dateFormatM63512m = serializerProvider.mo62982m().m63512m();
        if (dateFormatM63512m instanceof StdDateFormat) {
            StdDateFormat stdDateFormatM65641A = (StdDateFormat) dateFormatM63512m;
            if (valueM65314r.m61776n()) {
                stdDateFormatM65641A = stdDateFormatM65641A.m65654z(valueM65314r.m61771g());
            }
            if (valueM65314r.m61779q()) {
                stdDateFormatM65641A = stdDateFormatM65641A.m65641A(valueM65314r.m61774k());
            }
            return mo65181z(Boolean.FALSE, stdDateFormatM65641A);
        }
        if (!(dateFormatM63512m instanceof SimpleDateFormat)) {
            serializerProvider.m62988s(mo63176c(), String.format("Configured `DateFormat` (%s) not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`", dateFormatM63512m.getClass().getName()));
        }
        SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormatM63512m;
        SimpleDateFormat simpleDateFormat3 = zM61776n ? new SimpleDateFormat(simpleDateFormat2.toPattern(), valueM65314r.m61771g()) : (SimpleDateFormat) simpleDateFormat2.clone();
        TimeZone timeZoneM61774k = valueM65314r.m61774k();
        if (timeZoneM61774k != null && !timeZoneM61774k.equals(simpleDateFormat3.getTimeZone())) {
            simpleDateFormat3.setTimeZone(timeZoneM61774k);
        }
        return mo65181z(Boolean.FALSE, simpleDateFormat3);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: d */
    public boolean mo63177d(SerializerProvider serializerProvider, Object obj) {
        return false;
    }

    /* JADX INFO: renamed from: x */
    protected boolean m65192x(SerializerProvider serializerProvider) {
        Boolean bool = this.f71320d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f71321f != null) {
            return false;
        }
        if (serializerProvider != null) {
            return serializerProvider.m63399q0(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        }
        throw new IllegalArgumentException("Null SerializerProvider passed for " + mo63176c().getName());
    }

    /* JADX INFO: renamed from: y */
    protected void m65193y(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (this.f71321f == null) {
            serializerProvider.m63363F(date, jsonGenerator);
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f71322g.getAndSet(null);
        if (dateFormat == null) {
            dateFormat = (DateFormat) this.f71321f.clone();
        }
        jsonGenerator.mo61914K1(dateFormat.format(date));
        AbstractC0565k.m3758a(this.f71322g, null, dateFormat);
    }

    /* JADX INFO: renamed from: z */
    public abstract DateTimeSerializerBase mo65181z(Boolean bool, DateFormat dateFormat);
}
