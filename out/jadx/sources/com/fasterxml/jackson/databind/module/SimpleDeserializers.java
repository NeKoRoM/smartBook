package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleDeserializers extends Deserializers.Base implements Serializable {

    /* JADX INFO: renamed from: b */
    protected HashMap f71092b = null;

    /* JADX INFO: renamed from: c */
    protected boolean f71093c = false;

    /* JADX INFO: renamed from: k */
    private final JsonDeserializer m64860k(JavaType javaType) {
        HashMap map = this.f71092b;
        if (map == null) {
            return null;
        }
        return (JsonDeserializer) map.get(new ClassKey(javaType.m63133s()));
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63816a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        return m64860k(javaType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: b */
    public JsonDeserializer mo63817b(CollectionType collectionType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(collectionType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: c */
    public JsonDeserializer mo63818c(ArrayType arrayType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(arrayType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: d */
    public JsonDeserializer mo63819d(ReferenceType referenceType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(referenceType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: e */
    public JsonDeserializer mo63820e(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        HashMap map = this.f71092b;
        if (map == null) {
            return null;
        }
        JsonDeserializer jsonDeserializer = (JsonDeserializer) map.get(new ClassKey(cls));
        return (jsonDeserializer == null && this.f71093c && cls.isEnum()) ? (JsonDeserializer) this.f71092b.get(new ClassKey(Enum.class)) : jsonDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: f */
    public JsonDeserializer mo63821f(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(mapLikeType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: g */
    public JsonDeserializer mo63822g(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        HashMap map = this.f71092b;
        if (map == null) {
            return null;
        }
        return (JsonDeserializer) map.get(new ClassKey(cls));
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: i */
    public JsonDeserializer mo63823i(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(collectionLikeType);
    }

    @Override // com.fasterxml.jackson.databind.deser.Deserializers.Base, com.fasterxml.jackson.databind.deser.Deserializers
    /* JADX INFO: renamed from: j */
    public JsonDeserializer mo63824j(MapType mapType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return m64860k(mapType);
    }

    /* JADX INFO: renamed from: m */
    public void m64861m(Class cls, JsonDeserializer jsonDeserializer) {
        ClassKey classKey = new ClassKey(cls);
        if (this.f71092b == null) {
            this.f71092b = new HashMap();
        }
        this.f71092b.put(classKey, jsonDeserializer);
        if (cls == Enum.class) {
            this.f71093c = true;
        }
    }
}
