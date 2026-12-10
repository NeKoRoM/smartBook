package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.util.EnumSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public class EnumSetSerializer extends AsArraySerializerBase<EnumSet<? extends Enum<?>>> {
    public EnumSetSerializer(JavaType javaType) {
        super(EnumSet.class, javaType, true, (TypeSerializer) null, (JsonSerializer) null);
    }

    public EnumSetSerializer(EnumSetSerializer enumSetSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        super(enumSetSerializer, beanProperty, typeSerializer, jsonSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public EnumSetSerializer mo65038x(TypeSerializer typeSerializer) {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo65039y(EnumSet enumSet) {
        return enumSet.size() == 1;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public boolean mo63177d(SerializerProvider serializerProvider, EnumSet enumSet) {
        return enumSet.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void mo63179f(EnumSet enumSet, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        int size = enumSet.size();
        if (size == 1 && ((this.f71301h == null && serializerProvider.m63399q0(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f71301h == Boolean.TRUE)) {
            mo65084C(enumSet, jsonGenerator, serializerProvider);
            return;
        }
        jsonGenerator.mo61973y1(enumSet, size);
        mo65084C(enumSet, jsonGenerator, serializerProvider);
        jsonGenerator.mo61962s0();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo65084C(EnumSet enumSet, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        JsonSerializer jsonSerializerM63367J = this.f71303j;
        Iterator it = enumSet.iterator();
        while (it.hasNext()) {
            Enum r2 = (Enum) it.next();
            if (jsonSerializerM63367J == null) {
                jsonSerializerM63367J = serializerProvider.m63367J(r2.getDeclaringClass(), this.f71299f);
            }
            jsonSerializerM63367J.mo63179f(r2, jsonGenerator, serializerProvider);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public EnumSetSerializer mo65085D(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, Boolean bool) {
        return new EnumSetSerializer(this, beanProperty, typeSerializer, jsonSerializer, bool);
    }
}
