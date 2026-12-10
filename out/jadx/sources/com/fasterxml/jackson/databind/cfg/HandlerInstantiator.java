package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.Converter;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HandlerInstantiator {
    /* JADX INFO: renamed from: a */
    public Converter m63479a(MapperConfig mapperConfig, Annotated annotated, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract JsonDeserializer m63480b(DeserializationConfig deserializationConfig, Annotated annotated, Class cls);

    /* JADX INFO: renamed from: c */
    public Object m63481c(SerializationConfig serializationConfig, BeanPropertyDefinition beanPropertyDefinition, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract KeyDeserializer m63482d(DeserializationConfig deserializationConfig, Annotated annotated, Class cls);

    /* JADX INFO: renamed from: e */
    public PropertyNamingStrategy m63483e(MapperConfig mapperConfig, Annotated annotated, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public ObjectIdGenerator m63484f(MapperConfig mapperConfig, Annotated annotated, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public ObjectIdResolver m63485g(MapperConfig mapperConfig, Annotated annotated, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract JsonSerializer m63486h(SerializationConfig serializationConfig, Annotated annotated, Class cls);

    /* JADX INFO: renamed from: i */
    public abstract TypeIdResolver m63487i(MapperConfig mapperConfig, Annotated annotated, Class cls);

    /* JADX INFO: renamed from: j */
    public abstract TypeResolverBuilder m63488j(MapperConfig mapperConfig, Annotated annotated, Class cls);

    /* JADX INFO: renamed from: k */
    public ValueInstantiator m63489k(MapperConfig mapperConfig, Annotated annotated, Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public VirtualBeanPropertyWriter m63490l(MapperConfig mapperConfig, Class cls) {
        return null;
    }
}
