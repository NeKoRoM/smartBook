package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;

/* JADX INFO: loaded from: classes12.dex */
public final class ObjectIdValueProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    protected final ObjectIdReader f70561q;

    public ObjectIdValueProperty(ObjectIdReader objectIdReader, PropertyMetadata propertyMetadata) {
        super(objectIdReader.f70553c, objectIdReader.m63996c(), propertyMetadata, objectIdReader.m63995b());
        this.f70561q = objectIdReader;
    }

    protected ObjectIdValueProperty(ObjectIdValueProperty objectIdValueProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(objectIdValueProperty, jsonDeserializer, nullValueProvider);
        this.f70561q = objectIdValueProperty.f70561q;
    }

    protected ObjectIdValueProperty(ObjectIdValueProperty objectIdValueProperty, PropertyName propertyName) {
        super(objectIdValueProperty, propertyName);
        this.f70561q = objectIdValueProperty.f70561q;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public void mo63769F(Object obj, Object obj2) {
        mo63770G(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) {
        SettableBeanProperty settableBeanProperty = this.f70561q.f70557h;
        if (settableBeanProperty != null) {
            return settableBeanProperty.mo63770G(obj, obj2);
        }
        throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new ObjectIdValueProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new ObjectIdValueProperty(this, this.f70467i, nullValueProvider);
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
        return new ObjectIdValueProperty(this, jsonDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        mo63776o(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return null;
        }
        Object objDeserialize = this.f70467i.deserialize(jsonParser, deserializationContext);
        ObjectIdReader objectIdReader = this.f70561q;
        deserializationContext.mo63037N(objDeserialize, objectIdReader.f70554d, objectIdReader.f70555f).m64021b(obj);
        SettableBeanProperty settableBeanProperty = this.f70561q.f70557h;
        return settableBeanProperty != null ? settableBeanProperty.mo63770G(obj, objDeserialize) : obj;
    }
}
