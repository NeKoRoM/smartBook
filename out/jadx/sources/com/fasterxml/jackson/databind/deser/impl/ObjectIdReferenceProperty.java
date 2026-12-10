package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;

/* JADX INFO: loaded from: classes9.dex */
public class ObjectIdReferenceProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    private final SettableBeanProperty f70558q;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class PropertyReferring extends ReadableObjectId.Referring {

        /* JADX INFO: renamed from: c */
        private final ObjectIdReferenceProperty f70559c;

        /* JADX INFO: renamed from: d */
        public final Object f70560d;

        public PropertyReferring(ObjectIdReferenceProperty objectIdReferenceProperty, UnresolvedForwardReference unresolvedForwardReference, Class cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f70559c = objectIdReferenceProperty;
            this.f70560d = obj;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.Referring
        /* JADX INFO: renamed from: c */
        public void mo63655c(Object obj, Object obj2) {
            if (m64030d(obj)) {
                this.f70559c.mo63769F(this.f70560d, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public ObjectIdReferenceProperty(SettableBeanProperty settableBeanProperty, ObjectIdInfo objectIdInfo) {
        super(settableBeanProperty);
        this.f70558q = settableBeanProperty;
        this.f70471m = objectIdInfo;
    }

    public ObjectIdReferenceProperty(ObjectIdReferenceProperty objectIdReferenceProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(objectIdReferenceProperty, jsonDeserializer, nullValueProvider);
        this.f70558q = objectIdReferenceProperty.f70558q;
        this.f70471m = objectIdReferenceProperty.f70471m;
    }

    public ObjectIdReferenceProperty(ObjectIdReferenceProperty objectIdReferenceProperty, PropertyName propertyName) {
        super(objectIdReferenceProperty, propertyName);
        this.f70558q = objectIdReferenceProperty.f70558q;
        this.f70471m = objectIdReferenceProperty.f70471m;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public void mo63769F(Object obj, Object obj2) {
        this.f70558q.mo63769F(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) {
        return this.f70558q.mo63770G(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new ObjectIdReferenceProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new ObjectIdReferenceProperty(this, this.f70467i, nullValueProvider);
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
        return new ObjectIdReferenceProperty(this, jsonDeserializer, nullValueProvider);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f70558q.mo62967a();
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        mo63776o(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        try {
            return mo63770G(obj, m63847m(jsonParser, deserializationContext));
        } catch (UnresolvedForwardReference e3) {
            if (this.f70471m == null && this.f70467i.getObjectIdReader() == null) {
                throw JsonMappingException.m63144m(jsonParser, "Unresolved forward reference but no identity info", e3);
            }
            e3.m63860x().m64020a(new PropertyReferring(this, e3, this.f70464f.m63133s(), obj));
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        SettableBeanProperty settableBeanProperty = this.f70558q;
        if (settableBeanProperty != null) {
            settableBeanProperty.mo63777q(deserializationConfig);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: r */
    public int mo63778r() {
        return this.f70558q.mo63778r();
    }
}
