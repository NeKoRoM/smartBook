package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ReferenceTypeDeserializer<T> extends StdDeserializer<T> implements ContextualDeserializer {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70707g;

    /* JADX INFO: renamed from: h */
    protected final ValueInstantiator f70708h;

    /* JADX INFO: renamed from: i */
    protected final TypeDeserializer f70709i;

    /* JADX INFO: renamed from: j */
    protected final JsonDeserializer f70710j;

    public ReferenceTypeDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        super(javaType);
        this.f70708h = valueInstantiator;
        this.f70707g = javaType;
        this.f70710j = jsonDeserializer;
        this.f70709i = typeDeserializer;
    }

    /* JADX INFO: renamed from: A0 */
    public abstract Object mo64043A0(Object obj, Object obj2);

    /* JADX INFO: renamed from: B0 */
    protected abstract ReferenceTypeDeserializer mo64044B0(TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer);

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializer = this.f70710j;
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializer == null ? deserializationContext.m63029J(this.f70707g.mo62771b(), beanProperty) : deserializationContext.m63066f0(jsonDeserializer, beanProperty, this.f70707g.mo62771b());
        TypeDeserializer typeDeserializerMo64786g = this.f70709i;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        return (jsonDeserializerM63029J == this.f70710j && typeDeserializerMo64786g == this.f70709i) ? this : mo64044B0(typeDeserializerMo64786g, jsonDeserializerM63029J);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        ValueInstantiator valueInstantiator = this.f70708h;
        if (valueInstantiator != null) {
            return deserialize(jsonParser, deserializationContext, valueInstantiator.mo63894z(deserializationContext));
        }
        TypeDeserializer typeDeserializer = this.f70709i;
        return mo64051z0(typeDeserializer == null ? this.f70710j.deserialize(jsonParser, deserializationContext) : this.f70710j.deserializeWithType(jsonParser, deserializationContext, typeDeserializer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object objDeserialize;
        if (this.f70710j.supportsUpdate(deserializationContext.mo62982m()).equals(Boolean.FALSE) || this.f70709i != null) {
            TypeDeserializer typeDeserializer = this.f70709i;
            objDeserialize = typeDeserializer == null ? this.f70710j.deserialize(jsonParser, deserializationContext) : this.f70710j.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
        } else {
            Object objMo64050y0 = mo64050y0(obj);
            if (objMo64050y0 == null) {
                TypeDeserializer typeDeserializer2 = this.f70709i;
                return mo64051z0(typeDeserializer2 == null ? this.f70710j.deserialize(jsonParser, deserializationContext) : this.f70710j.deserializeWithType(jsonParser, deserializationContext, typeDeserializer2));
            }
            objDeserialize = this.f70710j.deserialize(jsonParser, deserializationContext, objMo64050y0);
        }
        return mo64043A0(obj, objDeserialize);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        if (jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            return getNullValue(deserializationContext);
        }
        TypeDeserializer typeDeserializer2 = this.f70709i;
        return typeDeserializer2 == null ? deserialize(jsonParser, deserializationContext) : mo64051z0(typeDeserializer2.mo64782c(jsonParser, deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return getNullValue(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider
    public abstract Object getNullValue(DeserializationContext deserializationContext);

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        JsonDeserializer jsonDeserializer = this.f70710j;
        return jsonDeserializer != null ? jsonDeserializer.logicalType() : super.logicalType();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: q0 */
    public ValueInstantiator mo63687q0() {
        return this.f70708h;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: r0 */
    public JavaType mo63688r0() {
        return this.f70707g;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        JsonDeserializer jsonDeserializer = this.f70710j;
        if (jsonDeserializer == null) {
            return null;
        }
        return jsonDeserializer.supportsUpdate(deserializationConfig);
    }

    /* JADX INFO: renamed from: y0 */
    public abstract Object mo64050y0(Object obj);

    /* JADX INFO: renamed from: z0 */
    public abstract Object mo64051z0(Object obj);
}
