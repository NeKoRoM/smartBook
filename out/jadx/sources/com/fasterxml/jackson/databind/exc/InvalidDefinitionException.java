package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;

/* JADX INFO: loaded from: classes13.dex */
public class InvalidDefinitionException extends JsonMappingException {

    /* JADX INFO: renamed from: f */
    protected final JavaType f70772f;

    /* JADX INFO: renamed from: g */
    protected transient BeanDescription f70773g;

    /* JADX INFO: renamed from: h */
    protected transient BeanPropertyDefinition f70774h;

    protected InvalidDefinitionException(JsonGenerator jsonGenerator, String str, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition) {
        super(jsonGenerator, str);
        this.f70772f = beanDescription == null ? null : beanDescription.m62966z();
        this.f70773g = beanDescription;
        this.f70774h = beanPropertyDefinition;
    }

    protected InvalidDefinitionException(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        super(jsonGenerator, str);
        this.f70772f = javaType;
        this.f70773g = null;
        this.f70774h = null;
    }

    protected InvalidDefinitionException(JsonParser jsonParser, String str, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition) {
        super(jsonParser, str);
        this.f70772f = beanDescription == null ? null : beanDescription.m62966z();
        this.f70773g = beanDescription;
        this.f70774h = beanPropertyDefinition;
    }

    protected InvalidDefinitionException(JsonParser jsonParser, String str, JavaType javaType) {
        super(jsonParser, str);
        this.f70772f = javaType;
        this.f70773g = null;
        this.f70774h = null;
    }

    /* JADX INFO: renamed from: v */
    public static InvalidDefinitionException m64361v(JsonGenerator jsonGenerator, String str, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition) {
        return new InvalidDefinitionException(jsonGenerator, str, beanDescription, beanPropertyDefinition);
    }

    /* JADX INFO: renamed from: w */
    public static InvalidDefinitionException m64362w(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        return new InvalidDefinitionException(jsonGenerator, str, javaType);
    }

    /* JADX INFO: renamed from: x */
    public static InvalidDefinitionException m64363x(JsonParser jsonParser, String str, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition) {
        return new InvalidDefinitionException(jsonParser, str, beanDescription, beanPropertyDefinition);
    }

    /* JADX INFO: renamed from: y */
    public static InvalidDefinitionException m64364y(JsonParser jsonParser, String str, JavaType javaType) {
        return new InvalidDefinitionException(jsonParser, str, javaType);
    }
}
