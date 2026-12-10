package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.AbstractC9490a;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.exc.InvalidNullException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public class NullsFailProvider implements NullValueProvider, Serializable {

    /* JADX INFO: renamed from: b */
    protected final PropertyName f70550b;

    /* JADX INFO: renamed from: c */
    protected final JavaType f70551c;

    protected NullsFailProvider(PropertyName propertyName, JavaType javaType) {
        this.f70550b = propertyName;
        this.f70551c = javaType;
    }

    /* JADX INFO: renamed from: a */
    public static NullsFailProvider m63991a(BeanProperty beanProperty) {
        return m63992b(beanProperty, beanProperty.getType());
    }

    /* JADX INFO: renamed from: b */
    public static NullsFailProvider m63992b(BeanProperty beanProperty, JavaType javaType) {
        return new NullsFailProvider(beanProperty.mo62968b(), javaType);
    }

    /* JADX INFO: renamed from: c */
    public static NullsFailProvider m63993c(JavaType javaType) {
        return new NullsFailProvider(null, javaType);
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public /* synthetic */ Object getAbsentValue(DeserializationContext deserializationContext) {
        return AbstractC9490a.m63897a(this, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public Object getNullValue(DeserializationContext deserializationContext) throws InvalidNullException {
        throw InvalidNullException.m64366y(deserializationContext, this.f70550b, this.f70551c);
    }
}
