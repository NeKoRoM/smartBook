package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes11.dex */
public class CoreXMLDeserializers extends Deserializers.Base {

    /* JADX INFO: renamed from: b */
    static final DatatypeFactory f70785b;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Std extends FromStringDeserializer<Object> {

        /* JADX INFO: renamed from: g */
        protected final int f70786g;

        public Std(Class cls, int i3) {
            super(cls);
            this.f70786g = i3;
        }

        /* JADX INFO: renamed from: G0 */
        protected XMLGregorianCalendar m64373G0(DeserializationContext deserializationContext, Date date) {
            if (date == null) {
                return null;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(date);
            TimeZone timeZoneM63060Z = deserializationContext.m63060Z();
            if (timeZoneM63060Z != null) {
                gregorianCalendar.setTimeZone(timeZoneM63060Z);
            }
            return CoreXMLDeserializers.f70785b.newXMLGregorianCalendar(gregorianCalendar);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return (this.f70786g == 2 && jsonParser.mo61993L0(JsonToken.VALUE_NUMBER_INT)) ? m64373G0(deserializationContext, mo64081L(jsonParser, deserializationContext)) : super.deserialize(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        /* JADX INFO: renamed from: y0 */
        protected Object mo64119y0(String str, DeserializationContext deserializationContext) {
            int i3 = this.f70786g;
            if (i3 == 1) {
                return CoreXMLDeserializers.f70785b.newDuration(str);
            }
            if (i3 == 2) {
                try {
                    return m64373G0(deserializationContext, m64236M(str, deserializationContext));
                } catch (JsonMappingException unused) {
                    return CoreXMLDeserializers.f70785b.newXMLGregorianCalendar(str);
                }
            }
            if (i3 == 3) {
                return QName.valueOf(str);
            }
            throw new IllegalStateException();
        }
    }

    static {
        try {
            f70785b = DatatypeFactory.newInstance();
        } catch (DatatypeConfigurationException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63816a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Class clsM63133s = javaType.m63133s();
        if (clsM63133s == QName.class) {
            return new Std(clsM63133s, 3);
        }
        if (clsM63133s == XMLGregorianCalendar.class) {
            return new Std(clsM63133s, 2);
        }
        if (clsM63133s == Duration.class) {
            return new Std(clsM63133s, 1);
        }
        return null;
    }
}
