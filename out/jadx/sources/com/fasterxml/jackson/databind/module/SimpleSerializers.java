package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public class SimpleSerializers extends Serializers.Base implements Serializable {

    /* JADX INFO: renamed from: b */
    protected HashMap f71110b;

    /* JADX INFO: renamed from: c */
    protected HashMap f71111c;

    /* JADX INFO: renamed from: d */
    protected boolean f71112d;

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64374b(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription) {
        JsonSerializer jsonSerializerM64869i;
        JsonSerializer jsonSerializer;
        Class clsM63133s = javaType.m63133s();
        ClassKey classKey = new ClassKey(clsM63133s);
        if (clsM63133s.isInterface()) {
            HashMap map = this.f71111c;
            if (map != null && (jsonSerializer = (JsonSerializer) map.get(classKey)) != null) {
                return jsonSerializer;
            }
        } else {
            HashMap map2 = this.f71110b;
            if (map2 != null) {
                JsonSerializer jsonSerializer2 = (JsonSerializer) map2.get(classKey);
                if (jsonSerializer2 != null) {
                    return jsonSerializer2;
                }
                if (this.f71112d && javaType.m63103H()) {
                    classKey.m65340b(Enum.class);
                    JsonSerializer jsonSerializer3 = (JsonSerializer) this.f71110b.get(classKey);
                    if (jsonSerializer3 != null) {
                        return jsonSerializer3;
                    }
                }
                for (Class superclass = clsM63133s; superclass != null; superclass = superclass.getSuperclass()) {
                    classKey.m65340b(superclass);
                    JsonSerializer jsonSerializer4 = (JsonSerializer) this.f71110b.get(classKey);
                    if (jsonSerializer4 != null) {
                        return jsonSerializer4;
                    }
                }
            }
        }
        if (this.f71111c == null) {
            return null;
        }
        JsonSerializer jsonSerializerM64869i2 = m64869i(clsM63133s, classKey);
        if (jsonSerializerM64869i2 != null) {
            return jsonSerializerM64869i2;
        }
        if (clsM63133s.isInterface()) {
            return null;
        }
        do {
            clsM63133s = clsM63133s.getSuperclass();
            if (clsM63133s == null) {
                return null;
            }
            jsonSerializerM64869i = m64869i(clsM63133s, classKey);
        } while (jsonSerializerM64869i == null);
        return jsonSerializerM64869i;
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: c */
    public JsonSerializer mo64864c(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, BeanDescription beanDescription, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return mo64374b(serializationConfig, collectionLikeType, beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: d */
    public JsonSerializer mo64865d(SerializationConfig serializationConfig, MapLikeType mapLikeType, BeanDescription beanDescription, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JsonSerializer jsonSerializer2) {
        return mo64374b(serializationConfig, mapLikeType, beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: e */
    public JsonSerializer mo64866e(SerializationConfig serializationConfig, MapType mapType, BeanDescription beanDescription, JsonSerializer jsonSerializer, TypeSerializer typeSerializer, JsonSerializer jsonSerializer2) {
        return mo64374b(serializationConfig, mapType, beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: f */
    public JsonSerializer mo64867f(SerializationConfig serializationConfig, ArrayType arrayType, BeanDescription beanDescription, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return mo64374b(serializationConfig, arrayType, beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.ser.Serializers.Base, com.fasterxml.jackson.databind.ser.Serializers
    /* JADX INFO: renamed from: g */
    public JsonSerializer mo64868g(SerializationConfig serializationConfig, CollectionType collectionType, BeanDescription beanDescription, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        return mo64374b(serializationConfig, collectionType, beanDescription);
    }

    /* JADX INFO: renamed from: i */
    protected JsonSerializer m64869i(Class cls, ClassKey classKey) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            classKey.m65340b(cls2);
            JsonSerializer jsonSerializer = (JsonSerializer) this.f71111c.get(classKey);
            if (jsonSerializer != null) {
                return jsonSerializer;
            }
            JsonSerializer jsonSerializerM64869i = m64869i(cls2, classKey);
            if (jsonSerializerM64869i != null) {
                return jsonSerializerM64869i;
            }
        }
        return null;
    }
}
