package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public class SimpleAbstractTypeResolver extends AbstractTypeResolver implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final HashMap f71091b;

    @Override // com.fasterxml.jackson.databind.AbstractTypeResolver
    /* JADX INFO: renamed from: a */
    public JavaType mo62856a(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class cls = (Class) this.f71091b.get(new ClassKey(javaType.m63133s()));
        if (cls == null) {
            return null;
        }
        return deserializationConfig.m63496B().m65424H(javaType, cls);
    }

    @Override // com.fasterxml.jackson.databind.AbstractTypeResolver
    /* JADX INFO: renamed from: b */
    public JavaType mo62857b(DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        return null;
    }
}
