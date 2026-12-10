package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import java.util.Calendar;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes12.dex */
public class CoreXMLSerializers extends Serializers.Base {

    /* JADX INFO: loaded from: classes13.dex */
    public static class XMLGregorianCalendarSerializer extends StdSerializer<XMLGregorianCalendar> implements ContextualSerializer {

        /* JADX INFO: renamed from: f */
        static final XMLGregorianCalendarSerializer f70787f = new XMLGregorianCalendarSerializer();

        /* JADX INFO: renamed from: d */
        final JsonSerializer f70788d;

        public XMLGregorianCalendarSerializer() {
            this(CalendarSerializer.f71318h);
        }

        protected XMLGregorianCalendarSerializer(JsonSerializer jsonSerializer) {
            super(XMLGregorianCalendar.class);
            this.f70788d = jsonSerializer;
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void mo63180g(XMLGregorianCalendar xMLGregorianCalendar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
            WritableTypeId writableTypeIdMo64810g = typeSerializer.mo64810g(jsonGenerator, typeSerializer.m64809f(xMLGregorianCalendar, XMLGregorianCalendar.class, JsonToken.VALUE_STRING));
            mo63179f(xMLGregorianCalendar, jsonGenerator, serializerProvider);
            typeSerializer.mo64811h(jsonGenerator, writableTypeIdMo64810g);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
        /* JADX INFO: renamed from: b */
        public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) {
            JsonSerializer jsonSerializerM63394l0 = serializerProvider.m63394l0(this.f70788d, beanProperty);
            return jsonSerializerM63394l0 != this.f70788d ? new XMLGregorianCalendarSerializer(jsonSerializerM63394l0) : this;
        }

        /* JADX INFO: renamed from: x */
        protected Calendar m64377x(XMLGregorianCalendar xMLGregorianCalendar) {
            if (xMLGregorianCalendar == null) {
                return null;
            }
            return xMLGregorianCalendar.toGregorianCalendar();
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public boolean mo63177d(SerializerProvider serializerProvider, XMLGregorianCalendar xMLGregorianCalendar) {
            return this.f70788d.mo63177d(serializerProvider, m64377x(xMLGregorianCalendar));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public void mo63179f(XMLGregorianCalendar xMLGregorianCalendar, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            this.f70788d.mo63179f(m64377x(xMLGregorianCalendar), jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64374b(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription) {
        Class clsM63133s = javaType.m63133s();
        if (Duration.class.isAssignableFrom(clsM63133s) || QName.class.isAssignableFrom(clsM63133s)) {
            return ToStringSerializer.f71406d;
        }
        if (XMLGregorianCalendar.class.isAssignableFrom(clsM63133s)) {
            return XMLGregorianCalendarSerializer.f70787f;
        }
        return null;
    }
}
