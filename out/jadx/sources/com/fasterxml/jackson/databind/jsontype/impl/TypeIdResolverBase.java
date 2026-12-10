package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TypeIdResolverBase implements TypeIdResolver {

    /* JADX INFO: renamed from: a */
    protected final TypeFactory f71083a;

    /* JADX INFO: renamed from: b */
    protected final JavaType f71084b;

    protected TypeIdResolverBase(JavaType javaType, TypeFactory typeFactory) {
        this.f71084b = javaType;
        this.f71083a = typeFactory;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: b */
    public String mo64793b() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: c */
    public JavaType mo64794c(DatabindContext databindContext, String str) {
        throw new IllegalStateException("Sub-class " + getClass().getName() + " MUST implement `typeFromId(DatabindContext,String)");
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: d */
    public void mo64795d(JavaType javaType) {
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeIdResolver
    /* JADX INFO: renamed from: f */
    public String mo64797f() {
        return mo64796e(null, this.f71084b.m63133s());
    }
}
