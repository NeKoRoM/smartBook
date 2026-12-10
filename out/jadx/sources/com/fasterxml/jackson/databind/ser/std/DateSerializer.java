package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
@JacksonStdImpl
public class DateSerializer extends DateTimeSerializerBase<Date> {

    /* JADX INFO: renamed from: h */
    public static final DateSerializer f71319h = new DateSerializer();

    public DateSerializer() {
        this(null, null);
    }

    public DateSerializer(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    /* JADX INFO: renamed from: A */
    protected long m65189A(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (m65192x(serializerProvider)) {
            jsonGenerator.mo61913K0(m65189A(date));
        } else {
            m65193y(date, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public DateSerializer mo65181z(Boolean bool, DateFormat dateFormat) {
        return new DateSerializer(bool, dateFormat);
    }
}
