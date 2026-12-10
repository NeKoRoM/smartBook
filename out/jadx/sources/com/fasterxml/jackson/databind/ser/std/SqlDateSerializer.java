package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.sql.Date;
import java.text.DateFormat;

/* JADX INFO: loaded from: classes10.dex */
@JacksonStdImpl
public class SqlDateSerializer extends DateTimeSerializerBase<Date> {
    protected SqlDateSerializer(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    /* JADX INFO: renamed from: A */
    protected long m65263A(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Date date, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        if (m65192x(serializerProvider)) {
            jsonGenerator.mo61913K0(m65263A(date));
        } else if (this.f71321f == null) {
            jsonGenerator.mo61914K1(date.toString());
        } else {
            m65193y(date, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public SqlDateSerializer mo65181z(Boolean bool, DateFormat dateFormat) {
        return new SqlDateSerializer(bool, dateFormat);
    }
}
