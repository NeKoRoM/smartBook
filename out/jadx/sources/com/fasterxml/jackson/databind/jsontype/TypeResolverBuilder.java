package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface TypeResolverBuilder<T extends TypeResolverBuilder<T>> {
    /* JADX INFO: renamed from: a */
    TypeResolverBuilder mo64798a(boolean z2);

    /* JADX INFO: renamed from: b */
    TypeDeserializer mo63267b(DeserializationConfig deserializationConfig, JavaType javaType, Collection collection);

    /* JADX INFO: renamed from: c */
    TypeResolverBuilder mo64799c(JsonTypeInfo.EnumC9478Id enumC9478Id, TypeIdResolver typeIdResolver);

    /* JADX INFO: renamed from: d */
    TypeResolverBuilder mo64800d(String str);

    /* JADX INFO: renamed from: e */
    TypeResolverBuilder mo64801e(Class cls);

    /* JADX INFO: renamed from: f */
    TypeSerializer mo63268f(SerializationConfig serializationConfig, JavaType javaType, Collection collection);

    /* JADX INFO: renamed from: g */
    TypeResolverBuilder mo64802g(JsonTypeInfo.EnumC9477As enumC9477As);

    /* JADX INFO: renamed from: i */
    TypeResolverBuilder mo63271x(Class cls);

    /* JADX INFO: renamed from: j */
    Class mo64803j();
}
