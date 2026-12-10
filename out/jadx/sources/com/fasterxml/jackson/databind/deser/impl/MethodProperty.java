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
public final class MethodProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    protected final AnnotatedMethod f70542q;

    /* JADX INFO: renamed from: r */
    protected final transient Method f70543r;

    /* JADX INFO: renamed from: s */
    protected final boolean f70544s;

    protected MethodProperty(MethodProperty methodProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(methodProperty, jsonDeserializer, nullValueProvider);
        this.f70542q = methodProperty.f70542q;
        this.f70543r = methodProperty.f70543r;
        this.f70544s = NullsConstantProvider.m63988b(nullValueProvider);
    }

    protected MethodProperty(MethodProperty methodProperty, PropertyName propertyName) {
        super(methodProperty, propertyName);
        this.f70542q = methodProperty.f70542q;
        this.f70543r = methodProperty.f70543r;
        this.f70544s = methodProperty.f70544s;
    }

    public MethodProperty(BeanPropertyDefinition beanPropertyDefinition, JavaType javaType, TypeDeserializer typeDeserializer, Annotations annotations, AnnotatedMethod annotatedMethod) {
        super(beanPropertyDefinition, javaType, typeDeserializer, annotations);
        this.f70542q = annotatedMethod;
        this.f70543r = annotatedMethod.mo64412b();
        this.f70544s = NullsConstantProvider.m63988b(this.f70469k);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public final void mo63769F(Object obj, Object obj2) throws IOException {
        try {
            this.f70543r.invoke(obj, obj2);
        } catch (Exception e3) {
            m63845j(e3, obj2);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) throws IOException {
        try {
            Object objInvoke = this.f70543r.invoke(obj, obj2);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e3) {
            m63845j(e3, obj2);
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new MethodProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new MethodProperty(this, this.f70467i, nullValueProvider);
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
        return new MethodProperty(this, jsonDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f70542q;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object objDeserializeWithType;
        if (!jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            TypeDeserializer typeDeserializer = this.f70468j;
            if (typeDeserializer == null) {
                Object objDeserialize = this.f70467i.deserialize(jsonParser, deserializationContext);
                if (objDeserialize != null) {
                    objDeserializeWithType = objDeserialize;
                } else if (this.f70544s) {
                    return;
                } else {
                    objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
                }
            } else {
                objDeserializeWithType = this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            }
        } else if (this.f70544s) {
            return;
        } else {
            objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
        }
        try {
            this.f70543r.invoke(obj, objDeserializeWithType);
        } catch (Exception e3) {
            m63844i(jsonParser, e3, objDeserializeWithType);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object objDeserializeWithType;
        if (!jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            TypeDeserializer typeDeserializer = this.f70468j;
            if (typeDeserializer == null) {
                Object objDeserialize = this.f70467i.deserialize(jsonParser, deserializationContext);
                if (objDeserialize != null) {
                    objDeserializeWithType = objDeserialize;
                } else {
                    if (this.f70544s) {
                        return obj;
                    }
                    objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
                }
            } else {
                objDeserializeWithType = this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            }
        } else {
            if (this.f70544s) {
                return obj;
            }
            objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
        }
        try {
            Object objInvoke = this.f70543r.invoke(obj, objDeserializeWithType);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e3) {
            m63844i(jsonParser, e3, objDeserializeWithType);
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        this.f70542q.m64483i(deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }
}
