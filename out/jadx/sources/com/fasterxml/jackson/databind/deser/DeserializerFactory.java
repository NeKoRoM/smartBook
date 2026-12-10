package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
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

/* JADX INFO: loaded from: classes2.dex */
public abstract class DeserializerFactory {

    /* JADX INFO: renamed from: b */
    protected static final Deserializers[] f70451b = new Deserializers[0];

    /* JADX INFO: renamed from: a */
    public abstract JsonDeserializer mo63583a(DeserializationContext deserializationContext, ArrayType arrayType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: b */
    public abstract JsonDeserializer mo63728b(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: c */
    public abstract JsonDeserializer mo63729c(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription, Class cls);

    /* JADX INFO: renamed from: d */
    public abstract JsonDeserializer mo63587d(DeserializationContext deserializationContext, CollectionType collectionType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: e */
    public abstract JsonDeserializer mo63589e(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: f */
    public abstract JsonDeserializer mo63591f(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: g */
    public abstract KeyDeserializer mo63593g(DeserializationContext deserializationContext, JavaType javaType);

    /* JADX INFO: renamed from: i */
    public abstract JsonDeserializer mo63595i(DeserializationContext deserializationContext, MapType mapType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: j */
    public abstract JsonDeserializer mo63597j(DeserializationContext deserializationContext, MapLikeType mapLikeType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: k */
    public abstract JsonDeserializer mo63599k(DeserializationContext deserializationContext, ReferenceType referenceType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: m */
    public abstract JsonDeserializer mo63602m(DeserializationConfig deserializationConfig, JavaType javaType, BeanDescription beanDescription);

    /* JADX INFO: renamed from: n */
    public abstract TypeDeserializer mo63604n(DeserializationConfig deserializationConfig, JavaType javaType);

    /* JADX INFO: renamed from: o */
    public abstract JavaType mo63606o(DeserializationConfig deserializationConfig, JavaType javaType);

    /* JADX INFO: renamed from: p */
    public abstract DeserializerFactory mo63607p(AbstractTypeResolver abstractTypeResolver);

    /* JADX INFO: renamed from: q */
    public abstract DeserializerFactory mo63608q(Deserializers deserializers);

    /* JADX INFO: renamed from: r */
    public abstract DeserializerFactory mo63609r(KeyDeserializers keyDeserializers);

    /* JADX INFO: renamed from: s */
    public abstract DeserializerFactory mo63610s(BeanDeserializerModifier beanDeserializerModifier);

    /* JADX INFO: renamed from: t */
    public abstract DeserializerFactory mo63611t(ValueInstantiators valueInstantiators);
}
