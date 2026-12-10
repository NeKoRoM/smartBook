package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap;
import com.fasterxml.jackson.databind.util.Annotations;
import java.io.Serializable;

/* JADX INFO: loaded from: classes11.dex */
public abstract class VirtualBeanPropertyWriter extends BeanPropertyWriter implements Serializable {
    protected VirtualBeanPropertyWriter(BeanPropertyDefinition beanPropertyDefinition, Annotations annotations, JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JavaType javaType2, JsonInclude.Value value, Class[] clsArr) {
        super(beanPropertyDefinition, beanPropertyDefinition.mo64571u(), annotations, javaType, jsonSerializer, typeSerializer, javaType2, m65072E(value), m65073F(value), clsArr);
    }

    /* JADX INFO: renamed from: E */
    protected static boolean m65072E(JsonInclude.Value value) {
        JsonInclude.Include includeM61803i;
        return (value == null || (includeM61803i = value.m61803i()) == JsonInclude.Include.ALWAYS || includeM61803i == JsonInclude.Include.USE_DEFAULTS) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    protected static Object m65073F(JsonInclude.Value value) {
        if (value == null) {
            return Boolean.FALSE;
        }
        JsonInclude.Include includeM61803i = value.m61803i();
        if (includeM61803i == JsonInclude.Include.ALWAYS || includeM61803i == JsonInclude.Include.NON_NULL || includeM61803i == JsonInclude.Include.USE_DEFAULTS) {
            return null;
        }
        return BeanPropertyWriter.f71186v;
    }

    /* JADX INFO: renamed from: G */
    protected abstract Object mo65074G(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider);

    /* JADX INFO: renamed from: H */
    public abstract VirtualBeanPropertyWriter mo65075H(MapperConfig mapperConfig, AnnotatedClass annotatedClass, BeanPropertyDefinition beanPropertyDefinition, JavaType javaType);

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: g */
    public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objMo65074G = mo65074G(obj, jsonGenerator, serializerProvider);
        if (objMo65074G == null) {
            if (this.f71197o != null) {
                jsonGenerator.mo61974z0(this.f71187d);
                this.f71197o.mo63179f(null, jsonGenerator, serializerProvider);
                return;
            }
            return;
        }
        JsonSerializer jsonSerializerMo64969j = this.f71196n;
        if (jsonSerializerMo64969j == null) {
            Class<?> cls = objMo65074G.getClass();
            PropertySerializerMap propertySerializerMap = this.f71199q;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            jsonSerializerMo64969j = jsonSerializerMo65125j == null ? mo64969j(propertySerializerMap, cls, serializerProvider) : jsonSerializerMo65125j;
        }
        Object obj2 = this.f71201s;
        if (obj2 != null) {
            if (BeanPropertyWriter.f71186v == obj2) {
                if (jsonSerializerMo64969j.mo63177d(serializerProvider, objMo65074G)) {
                    return;
                }
            } else if (obj2.equals(objMo65074G)) {
                return;
            }
        }
        if (objMo65074G == obj && m64970k(obj, jsonGenerator, serializerProvider, jsonSerializerMo64969j)) {
            return;
        }
        jsonGenerator.mo61974z0(this.f71187d);
        TypeSerializer typeSerializer = this.f71198p;
        if (typeSerializer == null) {
            jsonSerializerMo64969j.mo63179f(objMo65074G, jsonGenerator, serializerProvider);
        } else {
            jsonSerializerMo64969j.mo63180g(objMo65074G, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    /* JADX INFO: renamed from: y */
    public void mo64983y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objMo65074G = mo65074G(obj, jsonGenerator, serializerProvider);
        if (objMo65074G == null) {
            JsonSerializer jsonSerializer = this.f71197o;
            if (jsonSerializer != null) {
                jsonSerializer.mo63179f(null, jsonGenerator, serializerProvider);
                return;
            } else {
                jsonGenerator.mo61906D0();
                return;
            }
        }
        JsonSerializer jsonSerializerMo64969j = this.f71196n;
        if (jsonSerializerMo64969j == null) {
            Class<?> cls = objMo65074G.getClass();
            PropertySerializerMap propertySerializerMap = this.f71199q;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            jsonSerializerMo64969j = jsonSerializerMo65125j == null ? mo64969j(propertySerializerMap, cls, serializerProvider) : jsonSerializerMo65125j;
        }
        Object obj2 = this.f71201s;
        if (obj2 != null) {
            if (BeanPropertyWriter.f71186v == obj2) {
                if (jsonSerializerMo64969j.mo63177d(serializerProvider, objMo65074G)) {
                    m64984z(obj, jsonGenerator, serializerProvider);
                    return;
                }
            } else if (obj2.equals(objMo65074G)) {
                m64984z(obj, jsonGenerator, serializerProvider);
                return;
            }
        }
        if (objMo65074G == obj && m64970k(obj, jsonGenerator, serializerProvider, jsonSerializerMo64969j)) {
            return;
        }
        TypeSerializer typeSerializer = this.f71198p;
        if (typeSerializer == null) {
            jsonSerializerMo64969j.mo63179f(objMo65074G, jsonGenerator, serializerProvider);
        } else {
            jsonSerializerMo64969j.mo63180g(objMo65074G, jsonGenerator, serializerProvider, typeSerializer);
        }
    }
}
