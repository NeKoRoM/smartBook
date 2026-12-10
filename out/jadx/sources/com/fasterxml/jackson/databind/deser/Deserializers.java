package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

/* JADX INFO: loaded from: classes5.dex */
public interface Deserializers {

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Base implements Deserializers {
        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: a */
        public JsonDeserializer mo63816a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: b */
        public JsonDeserializer mo63817b(CollectionType collectionType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: c */
        public JsonDeserializer mo63818c(ArrayType arrayType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: d */
        public JsonDeserializer mo63819d(ReferenceType referenceType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: e */
        public JsonDeserializer mo63820e(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: f */
        public JsonDeserializer mo63821f(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: g */
        public JsonDeserializer mo63822g(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: i */
        public JsonDeserializer mo63823i(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.Deserializers
        /* JADX INFO: renamed from: j */
        public JsonDeserializer mo63824j(MapType mapType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    JsonDeserializer mo63816a(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription);

    /* JADX INFO: renamed from: b */
    JsonDeserializer mo63817b(CollectionType collectionType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    /* JADX INFO: renamed from: c */
    JsonDeserializer mo63818c(ArrayType arrayType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    /* JADX INFO: renamed from: d */
    JsonDeserializer mo63819d(ReferenceType referenceType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    /* JADX INFO: renamed from: e */
    JsonDeserializer mo63820e(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription);

    /* JADX INFO: renamed from: f */
    JsonDeserializer mo63821f(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    /* JADX INFO: renamed from: g */
    JsonDeserializer mo63822g(Class cls, DeserializationConfig deserializationConfig, BeanDescription beanDescription);

    /* JADX INFO: renamed from: i */
    JsonDeserializer mo63823i(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    /* JADX INFO: renamed from: j */
    JsonDeserializer mo63824j(MapType mapType, DeserializationConfig deserializationConfig, BeanDescription beanDescription, KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);
}
