package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.Annotations;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class SetterlessProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    protected final AnnotatedMethod f70588q;

    /* JADX INFO: renamed from: r */
    protected final Method f70589r;

    protected SetterlessProperty(SetterlessProperty setterlessProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(setterlessProperty, jsonDeserializer, nullValueProvider);
        this.f70588q = setterlessProperty.f70588q;
        this.f70589r = setterlessProperty.f70589r;
    }

    protected SetterlessProperty(SetterlessProperty setterlessProperty, PropertyName propertyName) {
        super(setterlessProperty, propertyName);
        this.f70588q = setterlessProperty.f70588q;
        this.f70589r = setterlessProperty.f70589r;
    }

    public SetterlessProperty(BeanPropertyDefinition beanPropertyDefinition, JavaType javaType, TypeDeserializer typeDeserializer, Annotations annotations, AnnotatedMethod annotatedMethod) {
        super(beanPropertyDefinition, javaType, typeDeserializer, annotations);
        this.f70588q = annotatedMethod;
        this.f70589r = annotatedMethod.mo64412b();
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public final void mo63769F(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should never call `set()` on setterless property ('" + getName() + "')");
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) {
        mo63769F(obj, obj2);
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new SetterlessProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new SetterlessProperty(this, this.f70467i, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: O */
    public SettableBeanProperty mo63773O(JsonDeserializer jsonDeserializer) {
        JsonDeserializer jsonDeserializer2 = this.f70467i;
        if (jsonDeserializer2 == jsonDeserializer) {
            return this;
        }
        NullValueProvider nullValueProvider = this.f70469k;
        if (jsonDeserializer2 == nullValueProvider) {
            nullValueProvider = jsonDeserializer;
        }
        return new SetterlessProperty(this, jsonDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f70588q;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public final void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return;
        }
        if (this.f70468j != null) {
            deserializationContext.mo62987r(getType(), String.format("Problem deserializing 'setterless' property (\"%s\"): no way to handle typed deser with setterless yet", getName()));
        }
        try {
            Object objInvoke = this.f70589r.invoke(obj, null);
            if (objInvoke == null) {
                deserializationContext.mo62987r(getType(), String.format("Problem deserializing 'setterless' property '%s': get method returned null", getName()));
            }
            this.f70467i.deserialize(jsonParser, deserializationContext, objInvoke);
        } catch (Exception e3) {
            m63843g(jsonParser, e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        mo63775n(jsonParser, deserializationContext, obj);
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        this.f70588q.m64483i(deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }
}
