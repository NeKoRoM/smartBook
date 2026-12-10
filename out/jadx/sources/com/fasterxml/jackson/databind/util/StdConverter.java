package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* JADX INFO: loaded from: classes11.dex */
public abstract class StdConverter<IN, OUT> implements Converter<IN, OUT> {
    @Override // com.fasterxml.jackson.databind.util.Converter
    /* JADX INFO: renamed from: a */
    public JavaType mo63984a(TypeFactory typeFactory) {
        return m65632c(typeFactory).mo63122f(0);
    }

    @Override // com.fasterxml.jackson.databind.util.Converter
    /* JADX INFO: renamed from: b */
    public JavaType mo63985b(TypeFactory typeFactory) {
        return m65632c(typeFactory).mo63122f(1);
    }

    /* JADX INFO: renamed from: c */
    protected JavaType m65632c(TypeFactory typeFactory) {
        JavaType javaTypeMo63125j = typeFactory.m65427K(getClass()).mo63125j(Converter.class);
        if (javaTypeMo63125j != null && javaTypeMo63125j.mo63123g() >= 2) {
            return javaTypeMo63125j;
        }
        throw new IllegalStateException("Cannot find OUT type parameter for Converter of type " + getClass().getName());
    }
}
