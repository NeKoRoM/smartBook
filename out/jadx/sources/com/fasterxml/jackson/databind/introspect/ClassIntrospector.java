package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfig;

/* JADX INFO: loaded from: classes13.dex */
public abstract class ClassIntrospector {

    /* JADX INFO: loaded from: classes3.dex */
    public interface MixInResolver {
        /* JADX INFO: renamed from: a */
        Class mo63541a(Class cls);
    }

    protected ClassIntrospector() {
    }

    /* JADX INFO: renamed from: a */
    public abstract BeanDescription mo64532a(MapperConfig mapperConfig, JavaType javaType, MixInResolver mixInResolver);

    /* JADX INFO: renamed from: b */
    public abstract BeanDescription mo64533b(DeserializationConfig deserializationConfig, JavaType javaType, MixInResolver mixInResolver);

    /* JADX INFO: renamed from: c */
    public abstract BeanDescription mo64534c(DeserializationConfig deserializationConfig, JavaType javaType, MixInResolver mixInResolver);

    /* JADX INFO: renamed from: d */
    public abstract BeanDescription mo64535d(DeserializationConfig deserializationConfig, JavaType javaType, MixInResolver mixInResolver, BeanDescription beanDescription);

    /* JADX INFO: renamed from: e */
    public abstract BeanDescription mo64536e(SerializationConfig serializationConfig, JavaType javaType, MixInResolver mixInResolver);
}
