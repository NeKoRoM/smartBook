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
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes13.dex */
public final class FieldProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    protected final AnnotatedField f70528q;

    /* JADX INFO: renamed from: r */
    protected final transient Field f70529r;

    /* JADX INFO: renamed from: s */
    protected final boolean f70530s;

    protected FieldProperty(FieldProperty fieldProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(fieldProperty, jsonDeserializer, nullValueProvider);
        this.f70528q = fieldProperty.f70528q;
        this.f70529r = fieldProperty.f70529r;
        this.f70530s = NullsConstantProvider.m63988b(nullValueProvider);
    }

    protected FieldProperty(FieldProperty fieldProperty, PropertyName propertyName) {
        super(fieldProperty, propertyName);
        this.f70528q = fieldProperty.f70528q;
        this.f70529r = fieldProperty.f70529r;
        this.f70530s = fieldProperty.f70530s;
    }

    public FieldProperty(BeanPropertyDefinition beanPropertyDefinition, JavaType javaType, TypeDeserializer typeDeserializer, Annotations annotations, AnnotatedField annotatedField) {
        super(beanPropertyDefinition, javaType, typeDeserializer, annotations);
        this.f70528q = annotatedField;
        this.f70529r = annotatedField.mo64412b();
        this.f70530s = NullsConstantProvider.m63988b(this.f70469k);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public void mo63769F(Object obj, Object obj2) throws IOException {
        try {
            this.f70529r.set(obj, obj2);
        } catch (Exception e3) {
            m63845j(e3, obj2);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) throws IOException {
        try {
            this.f70529r.set(obj, obj2);
        } catch (Exception e3) {
            m63845j(e3, obj2);
        }
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new FieldProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new FieldProperty(this, this.f70467i, nullValueProvider);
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
        return new FieldProperty(this, jsonDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f70528q;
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
                } else if (this.f70530s) {
                    return;
                } else {
                    objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
                }
            } else {
                objDeserializeWithType = this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            }
        } else if (this.f70530s) {
            return;
        } else {
            objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
        }
        try {
            this.f70529r.set(obj, objDeserializeWithType);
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
                    if (this.f70530s) {
                        return obj;
                    }
                    objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
                }
            } else {
                objDeserializeWithType = this.f70467i.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            }
        } else {
            if (this.f70530s) {
                return obj;
            }
            objDeserializeWithType = this.f70469k.getNullValue(deserializationContext);
        }
        try {
            this.f70529r.set(obj, objDeserializeWithType);
        } catch (Exception e3) {
            m63844i(jsonParser, e3, objDeserializeWithType);
        }
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        ClassUtil.m65520g(this.f70529r, deserializationConfig.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }
}
