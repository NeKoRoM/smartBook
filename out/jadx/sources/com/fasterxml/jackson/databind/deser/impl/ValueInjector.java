package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;

/* JADX INFO: loaded from: classes3.dex */
public class ValueInjector extends BeanProperty.Std {

    /* JADX INFO: renamed from: h */
    protected final Object f70595h;

    public ValueInjector(PropertyName propertyName, JavaType javaType, AnnotatedMember annotatedMember, Object obj) {
        super(propertyName, javaType, null, annotatedMember, PropertyMetadata.f70160k);
        this.f70595h = obj;
    }

    /* JADX INFO: renamed from: f */
    public Object m64034f(DeserializationContext deserializationContext, Object obj) {
        return deserializationContext.m63031K(this.f70595h, this, obj);
    }

    /* JADX INFO: renamed from: g */
    public void m64035g(DeserializationContext deserializationContext, Object obj) {
        this.f69989g.mo64453p(obj, m64034f(deserializationContext, obj));
    }
}
