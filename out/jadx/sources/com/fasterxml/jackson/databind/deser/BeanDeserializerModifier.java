package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BeanDeserializerModifier {
    /* JADX INFO: renamed from: a */
    public JsonDeserializer m63741a(DeserializationConfig deserializationConfig, ArrayType arrayType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: b */
    public JsonDeserializer m63742b(DeserializationConfig deserializationConfig, CollectionType collectionType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: c */
    public JsonDeserializer m63743c(DeserializationConfig deserializationConfig, CollectionLikeType collectionLikeType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: d */
    public JsonDeserializer mo63744d(DeserializationConfig deserializationConfig, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: e */
    public JsonDeserializer m63745e(DeserializationConfig deserializationConfig, JavaType javaType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: f */
    public KeyDeserializer m63746f(DeserializationConfig deserializationConfig, JavaType javaType, KeyDeserializer keyDeserializer) {
        return keyDeserializer;
    }

    /* JADX INFO: renamed from: g */
    public JsonDeserializer m63747g(DeserializationConfig deserializationConfig, MapType mapType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: h */
    public JsonDeserializer m63748h(DeserializationConfig deserializationConfig, MapLikeType mapLikeType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: i */
    public JsonDeserializer m63749i(DeserializationConfig deserializationConfig, ReferenceType referenceType, BeanDescription beanDescription, JsonDeserializer jsonDeserializer) {
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: j */
    public BeanDeserializerBuilder m63750j(DeserializationConfig deserializationConfig, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder) {
        return beanDeserializerBuilder;
    }

    /* JADX INFO: renamed from: k */
    public List m63751k(DeserializationConfig deserializationConfig, BeanDescription beanDescription, List list) {
        return list;
    }
}
