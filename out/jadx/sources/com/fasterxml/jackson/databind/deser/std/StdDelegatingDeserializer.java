package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;

/* JADX INFO: loaded from: classes12.dex */
public class StdDelegatingDeserializer<T> extends StdDeserializer<T> implements ContextualDeserializer, ResolvableDeserializer {

    /* JADX INFO: renamed from: g */
    protected final Converter f70711g;

    /* JADX INFO: renamed from: h */
    protected final JavaType f70712h;

    /* JADX INFO: renamed from: i */
    protected final JsonDeserializer f70713i;

    public StdDelegatingDeserializer(Converter converter) {
        super(Object.class);
        this.f70711g = converter;
        this.f70712h = null;
        this.f70713i = null;
    }

    public StdDelegatingDeserializer(Converter converter, JavaType javaType, JsonDeserializer jsonDeserializer) {
        super(javaType);
        this.f70711g = converter;
        this.f70712h = javaType;
        this.f70713i = jsonDeserializer;
    }

    /* JADX INFO: renamed from: A0 */
    protected StdDelegatingDeserializer m64220A0(Converter converter, JavaType javaType, JsonDeserializer jsonDeserializer) {
        ClassUtil.m65535n0(StdDelegatingDeserializer.class, this, "withDelegate");
        return new StdDelegatingDeserializer(converter, javaType, jsonDeserializer);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializer = this.f70713i;
        if (jsonDeserializer != null) {
            JsonDeserializer jsonDeserializerM63066f0 = deserializationContext.m63066f0(jsonDeserializer, beanProperty, this.f70712h);
            return jsonDeserializerM63066f0 != this.f70713i ? m64220A0(this.f70711g, this.f70712h, jsonDeserializerM63066f0) : this;
        }
        JavaType javaTypeMo63984a = this.f70711g.mo63984a(deserializationContext.mo62983n());
        return m64220A0(this.f70711g, javaTypeMo63984a, deserializationContext.m63029J(javaTypeMo63984a, beanProperty));
    }

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) {
        NullValueProvider nullValueProvider = this.f70713i;
        if (nullValueProvider == null || !(nullValueProvider instanceof ResolvableDeserializer)) {
            return;
        }
        ((ResolvableDeserializer) nullValueProvider).mo63682b(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        Object objDeserialize = this.f70713i.deserialize(jsonParser, deserializationContext);
        if (objDeserialize == null) {
            return null;
        }
        return m64222z0(objDeserialize);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        return this.f70712h.m63133s().isAssignableFrom(obj.getClass()) ? this.f70713i.deserialize(jsonParser, deserializationContext, obj) : m64221y0(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        Object objDeserialize = this.f70713i.deserialize(jsonParser, deserializationContext);
        if (objDeserialize == null) {
            return null;
        }
        return m64222z0(objDeserialize);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer getDelegatee() {
        return this.f70713i;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Class handledType() {
        return this.f70713i.handledType();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return this.f70713i.logicalType();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this.f70713i.supportsUpdate(deserializationConfig);
    }

    /* JADX INFO: renamed from: y0 */
    protected Object m64221y0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)" + obj.getClass().getName(), this.f70712h));
    }

    /* JADX INFO: renamed from: z0 */
    protected Object m64222z0(Object obj) {
        return this.f70711g.convert(obj);
    }
}
