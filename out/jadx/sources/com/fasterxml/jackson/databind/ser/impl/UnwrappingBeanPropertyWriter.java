package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.p195io.SerializedString;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class UnwrappingBeanPropertyWriter extends BeanPropertyWriter implements Serializable {

    /* JADX INFO: renamed from: w */
    protected final NameTransformer f71291w;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter$1 */
    /* JADX INFO: loaded from: classes9.dex */
    class C95241 extends JsonFormatVisitorWrapper.Base {
    }

    public UnwrappingBeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, NameTransformer nameTransformer) {
        super(beanPropertyWriter);
        this.f71291w = nameTransformer;
    }

    protected UnwrappingBeanPropertyWriter(UnwrappingBeanPropertyWriter unwrappingBeanPropertyWriter, NameTransformer nameTransformer, SerializedString serializedString) {
        super(unwrappingBeanPropertyWriter, serializedString);
        this.f71291w = nameTransformer;
    }

    /* JADX INFO: renamed from: E */
    protected UnwrappingBeanPropertyWriter m65150E(NameTransformer nameTransformer, SerializedString serializedString) {
        return new UnwrappingBeanPropertyWriter(this, nameTransformer, serializedString);
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public UnwrappingBeanPropertyWriter mo64982x(NameTransformer nameTransformer) {
        return m65150E(NameTransformer.m65603a(nameTransformer, this.f71291w), new SerializedString(nameTransformer.mo65605c(this.f71187d.getValue())));
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
    /* JADX INFO: renamed from: g */
    public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object objM64976r = m64976r(obj);
        if (objM64976r == null) {
            return;
        }
        JsonSerializer jsonSerializerMo64969j = this.f71196n;
        if (jsonSerializerMo64969j == null) {
            Class<?> cls = objM64976r.getClass();
            PropertySerializerMap propertySerializerMap = this.f71199q;
            JsonSerializer jsonSerializerMo65125j = propertySerializerMap.mo65125j(cls);
            jsonSerializerMo64969j = jsonSerializerMo65125j == null ? mo64969j(propertySerializerMap, cls, serializerProvider) : jsonSerializerMo65125j;
        }
        Object obj2 = this.f71201s;
        if (obj2 != null) {
            if (BeanPropertyWriter.f71186v == obj2) {
                if (jsonSerializerMo64969j.mo63177d(serializerProvider, objM64976r)) {
                    return;
                }
            } else if (obj2.equals(objM64976r)) {
                return;
            }
        }
        if (objM64976r == obj && m64970k(obj, jsonGenerator, serializerProvider, jsonSerializerMo64969j)) {
            return;
        }
        if (!jsonSerializerMo64969j.mo63178e()) {
            jsonGenerator.mo61974z0(this.f71187d);
        }
        TypeSerializer typeSerializer = this.f71198p;
        if (typeSerializer == null) {
            jsonSerializerMo64969j.mo63179f(objM64976r, jsonGenerator, serializerProvider);
        } else {
            jsonSerializerMo64969j.mo63180g(objM64976r, jsonGenerator, serializerProvider, typeSerializer);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    /* JADX INFO: renamed from: j */
    protected JsonSerializer mo64969j(PropertySerializerMap propertySerializerMap, Class cls, SerializerProvider serializerProvider) {
        JavaType javaType = this.f71191i;
        JsonSerializer jsonSerializerM63379V = javaType != null ? serializerProvider.m63379V(serializerProvider.m63360C(javaType, cls), this) : serializerProvider.m63381X(cls, this);
        NameTransformer nameTransformerM65603a = this.f71291w;
        if (jsonSerializerM63379V.mo63178e() && (jsonSerializerM63379V instanceof UnwrappingBeanSerializer)) {
            nameTransformerM65603a = NameTransformer.m65603a(nameTransformerM65603a, ((UnwrappingBeanSerializer) jsonSerializerM63379V).f71292o);
        }
        JsonSerializer jsonSerializerMo63181i = jsonSerializerM63379V.mo63181i(nameTransformerM65603a);
        this.f71199q = this.f71199q.mo65124i(cls, jsonSerializerMo63181i);
        return jsonSerializerMo63181i;
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    /* JADX INFO: renamed from: o */
    public void mo64973o(JsonSerializer jsonSerializer) {
        if (jsonSerializer != null) {
            NameTransformer nameTransformerM65603a = this.f71291w;
            if (jsonSerializer.mo63178e() && (jsonSerializer instanceof UnwrappingBeanSerializer)) {
                nameTransformerM65603a = NameTransformer.m65603a(nameTransformerM65603a, ((UnwrappingBeanSerializer) jsonSerializer).f71292o);
            }
            jsonSerializer = jsonSerializer.mo63181i(nameTransformerM65603a);
        }
        super.mo64973o(jsonSerializer);
    }
}
