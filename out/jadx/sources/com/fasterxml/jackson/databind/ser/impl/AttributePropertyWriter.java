package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.Annotations;

/* JADX INFO: loaded from: classes3.dex */
public class AttributePropertyWriter extends VirtualBeanPropertyWriter {

    /* JADX INFO: renamed from: w */
    protected final String f71227w;

    protected AttributePropertyWriter(String str, BeanPropertyDefinition beanPropertyDefinition, Annotations annotations, JavaType javaType) {
        this(str, beanPropertyDefinition, annotations, javaType, beanPropertyDefinition.mo64559h());
    }

    protected AttributePropertyWriter(String str, BeanPropertyDefinition beanPropertyDefinition, Annotations annotations, JavaType javaType, JsonInclude.Value value) {
        super(beanPropertyDefinition, annotations, javaType, null, null, null, value, null);
        this.f71227w = str;
    }

    /* JADX INFO: renamed from: I */
    public static AttributePropertyWriter m65076I(String str, BeanPropertyDefinition beanPropertyDefinition, Annotations annotations, JavaType javaType) {
        return new AttributePropertyWriter(str, beanPropertyDefinition, annotations, javaType);
    }

    @Override // com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter
    /* JADX INFO: renamed from: G */
    protected Object mo65074G(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        return serializerProvider.m63384a0(this.f71227w);
    }

    @Override // com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter
    /* JADX INFO: renamed from: H */
    public VirtualBeanPropertyWriter mo65075H(MapperConfig mapperConfig, AnnotatedClass annotatedClass, BeanPropertyDefinition beanPropertyDefinition, JavaType javaType) {
        throw new IllegalStateException("Should not be called on this type");
    }
}
