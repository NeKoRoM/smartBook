package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.BeanAsArraySerializer;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BeanSerializer extends BeanSerializerBase {
    public BeanSerializer(JavaType javaType, BeanSerializerBuilder beanSerializerBuilder, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(javaType, beanSerializerBuilder, beanPropertyWriterArr, beanPropertyWriterArr2);
    }

    protected BeanSerializer(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter, Object obj) {
        super(beanSerializerBase, objectIdWriter, obj);
    }

    protected BeanSerializer(BeanSerializerBase beanSerializerBase, Set set, Set set2) {
        super(beanSerializerBase, set, set2);
    }

    protected BeanSerializer(BeanSerializerBase beanSerializerBase, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(beanSerializerBase, beanPropertyWriterArr, beanPropertyWriterArr2);
    }

    /* JADX INFO: renamed from: K */
    public static BeanSerializer m64985K(JavaType javaType, BeanSerializerBuilder beanSerializerBuilder) {
        return new BeanSerializer(javaType, beanSerializerBuilder, BeanSerializerBase.f71306n, null);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: B */
    protected BeanSerializerBase mo64986B() {
        return (this.f71313k == null && this.f71310h == null && this.f71311i == null) ? new BeanAsArraySerializer(this) : this;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: G */
    protected BeanSerializerBase mo64987G(Set set, Set set2) {
        return new BeanSerializer(this, set, set2);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: H */
    public BeanSerializerBase mo64988H(Object obj) {
        return new BeanSerializer(this, this.f71313k, obj);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: I */
    public BeanSerializerBase mo64989I(ObjectIdWriter objectIdWriter) {
        return new BeanSerializer(this, objectIdWriter, this.f71311i);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase
    /* JADX INFO: renamed from: J */
    protected BeanSerializerBase mo64990J(BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        return new BeanSerializer(this, beanPropertyWriterArr, beanPropertyWriterArr2);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public final void mo63179f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (this.f71313k != null) {
            jsonGenerator.mo61966v(obj);
            m65173z(obj, jsonGenerator, serializerProvider, true);
            return;
        }
        jsonGenerator.mo61904B1(obj);
        if (this.f71311i != null) {
            m65170F(obj, jsonGenerator, serializerProvider);
        } else {
            m65169E(obj, jsonGenerator, serializerProvider);
        }
        jsonGenerator.mo61968w0();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: i */
    public JsonSerializer mo63181i(NameTransformer nameTransformer) {
        return new UnwrappingBeanSerializer(this, nameTransformer);
    }

    public String toString() {
        return "BeanSerializer for " + mo63176c().getName();
    }
}
