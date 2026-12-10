package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BeanSerializerModifier {
    /* JADX INFO: renamed from: a */
    public List m65027a(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        return list;
    }

    /* JADX INFO: renamed from: b */
    public JsonSerializer m65028b(SerializationConfig serializationConfig, ArrayType arrayType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: c */
    public JsonSerializer m65029c(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: d */
    public JsonSerializer m65030d(SerializationConfig serializationConfig, CollectionType collectionType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: e */
    public JsonSerializer m65031e(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: f */
    public JsonSerializer m65032f(SerializationConfig serializationConfig, JavaType javaType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: g */
    public JsonSerializer m65033g(SerializationConfig serializationConfig, MapLikeType mapLikeType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: h */
    public JsonSerializer m65034h(SerializationConfig serializationConfig, MapType mapType, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: i */
    public JsonSerializer m65035i(SerializationConfig serializationConfig, BeanDescription beanDescription, JsonSerializer jsonSerializer) {
        return jsonSerializer;
    }

    /* JADX INFO: renamed from: j */
    public List m65036j(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        return list;
    }

    /* JADX INFO: renamed from: k */
    public BeanSerializerBuilder m65037k(SerializationConfig serializationConfig, BeanDescription beanDescription, BeanSerializerBuilder beanSerializerBuilder) {
        return beanSerializerBuilder;
    }
}
