package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes12.dex */
public class CreatorProperty extends SettableBeanProperty {

    /* JADX INFO: renamed from: q */
    protected final AnnotatedParameter f70437q;

    /* JADX INFO: renamed from: r */
    protected final JacksonInject.Value f70438r;

    /* JADX INFO: renamed from: s */
    protected SettableBeanProperty f70439s;

    /* JADX INFO: renamed from: t */
    protected final int f70440t;

    /* JADX INFO: renamed from: u */
    protected boolean f70441u;

    protected CreatorProperty(PropertyName propertyName, JavaType javaType, PropertyName propertyName2, TypeDeserializer typeDeserializer, Annotations annotations, AnnotatedParameter annotatedParameter, int i3, JacksonInject.Value value, PropertyMetadata propertyMetadata) {
        super(propertyName, javaType, propertyName2, typeDeserializer, annotations, propertyMetadata);
        this.f70437q = annotatedParameter;
        this.f70440t = i3;
        this.f70438r = value;
        this.f70439s = null;
    }

    protected CreatorProperty(CreatorProperty creatorProperty, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider) {
        super(creatorProperty, jsonDeserializer, nullValueProvider);
        this.f70437q = creatorProperty.f70437q;
        this.f70438r = creatorProperty.f70438r;
        this.f70439s = creatorProperty.f70439s;
        this.f70440t = creatorProperty.f70440t;
        this.f70441u = creatorProperty.f70441u;
    }

    protected CreatorProperty(CreatorProperty creatorProperty, PropertyName propertyName) {
        super(creatorProperty, propertyName);
        this.f70437q = creatorProperty.f70437q;
        this.f70438r = creatorProperty.f70438r;
        this.f70439s = creatorProperty.f70439s;
        this.f70440t = creatorProperty.f70440t;
        this.f70441u = creatorProperty.f70441u;
    }

    /* JADX INFO: renamed from: P */
    private void m63763P(JsonParser jsonParser, DeserializationContext deserializationContext) throws InvalidDefinitionException {
        String str = "No fallback setter/field defined for creator property " + ClassUtil.m65503V(getName());
        if (deserializationContext == null) {
            throw InvalidDefinitionException.m64364y(jsonParser, str, getType());
        }
        deserializationContext.mo62987r(getType(), str);
    }

    /* JADX INFO: renamed from: Q */
    private final void m63764Q() throws InvalidDefinitionException {
        if (this.f70439s == null) {
            m63763P(null, null);
        }
    }

    /* JADX INFO: renamed from: R */
    public static CreatorProperty m63765R(PropertyName propertyName, JavaType javaType, PropertyName propertyName2, TypeDeserializer typeDeserializer, Annotations annotations, AnnotatedParameter annotatedParameter, int i3, JacksonInject.Value value, PropertyMetadata propertyMetadata) {
        return new CreatorProperty(propertyName, javaType, propertyName2, typeDeserializer, annotations, annotatedParameter, i3, value, propertyMetadata);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: C */
    public boolean mo63766C() {
        return this.f70441u;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: D */
    public boolean mo63767D() {
        JacksonInject.Value value = this.f70438r;
        return (value == null || value.m61748i(true)) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: E */
    public void mo63768E() {
        this.f70441u = true;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public void mo63769F(Object obj, Object obj2) throws InvalidDefinitionException {
        m63764Q();
        this.f70439s.mo63769F(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) throws InvalidDefinitionException {
        m63764Q();
        return this.f70439s.mo63770G(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: L */
    public SettableBeanProperty mo63771L(PropertyName propertyName) {
        return new CreatorProperty(this, propertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: M */
    public SettableBeanProperty mo63772M(NullValueProvider nullValueProvider) {
        return new CreatorProperty(this, this.f70467i, nullValueProvider);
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
        return new CreatorProperty(this, jsonDeserializer, nullValueProvider);
    }

    /* JADX INFO: renamed from: S */
    public void m63774S(SettableBeanProperty settableBeanProperty) {
        this.f70439s = settableBeanProperty;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty, com.fasterxml.jackson.databind.BeanProperty
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62967a() {
        return this.f70437q;
    }

    @Override // com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase, com.fasterxml.jackson.databind.BeanProperty
    public PropertyMetadata getMetadata() {
        PropertyMetadata metadata = super.getMetadata();
        SettableBeanProperty settableBeanProperty = this.f70439s;
        return settableBeanProperty != null ? metadata.m63324j(settableBeanProperty.getMetadata().m63319d()) : metadata;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws InvalidDefinitionException {
        m63764Q();
        this.f70439s.mo63769F(obj, m63847m(jsonParser, deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws InvalidDefinitionException {
        m63764Q();
        return this.f70439s.mo63770G(obj, m63847m(jsonParser, deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        SettableBeanProperty settableBeanProperty = this.f70439s;
        if (settableBeanProperty != null) {
            settableBeanProperty.mo63777q(deserializationConfig);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: r */
    public int mo63778r() {
        return this.f70440t;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: t */
    public Object mo63779t() {
        JacksonInject.Value value = this.f70438r;
        if (value == null) {
            return null;
        }
        return value.m61745e();
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty
    public String toString() {
        return "[creator property, name " + ClassUtil.m65503V(getName()) + "; inject id '" + mo63779t() + "']";
    }
}
