package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes2.dex */
public final class InnerClassProperty extends SettableBeanProperty.Delegating {

    /* JADX INFO: renamed from: r */
    protected final transient Constructor f70531r;

    public InnerClassProperty(SettableBeanProperty settableBeanProperty, Constructor constructor) {
        super(settableBeanProperty);
        this.f70531r = constructor;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating
    /* JADX INFO: renamed from: Q */
    protected SettableBeanProperty mo63857Q(SettableBeanProperty settableBeanProperty) {
        return settableBeanProperty == this.f70474q ? this : new InnerClassProperty(settableBeanProperty, this.f70531r);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object objNewInstance;
        Object objDeserializeWithType;
        if (jsonParser.mo62014i() == JsonToken.VALUE_NULL) {
            objDeserializeWithType = this.f70467i.getNullValue(deserializationContext);
        } else {
            TypeDeserializer typeDeserializer = this.f70468j;
            if (typeDeserializer != null) {
                objDeserializeWithType = this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            } else {
                try {
                    objNewInstance = this.f70531r.newInstance(obj);
                } catch (Exception e3) {
                    ClassUtil.m65533m0(e3, String.format("Failed to instantiate class %s, problem: %s", this.f70531r.getDeclaringClass().getName(), e3.getMessage()));
                    objNewInstance = null;
                }
                this.f70467i.deserialize(jsonParser, deserializationContext, objNewInstance);
                objDeserializeWithType = objNewInstance;
            }
        }
        mo63769F(obj, objDeserializeWithType);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        return mo63770G(obj, m63847m(jsonParser, deserializationContext));
    }
}
