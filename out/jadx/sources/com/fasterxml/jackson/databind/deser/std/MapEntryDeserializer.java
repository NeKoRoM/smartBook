package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@JacksonStdImpl
public class MapEntryDeserializer extends ContainerDeserializerBase<Map.Entry<Object, Object>> implements ContextualDeserializer {

    /* JADX INFO: renamed from: k */
    protected final KeyDeserializer f70668k;

    /* JADX INFO: renamed from: l */
    protected final JsonDeserializer f70669l;

    /* JADX INFO: renamed from: m */
    protected final TypeDeserializer f70670m;

    public MapEntryDeserializer(JavaType javaType, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer) {
        super(javaType);
        if (javaType.mo63123g() == 2) {
            this.f70668k = keyDeserializer;
            this.f70669l = jsonDeserializer;
            this.f70670m = typeDeserializer;
        } else {
            throw new IllegalArgumentException("Missing generic type information for " + javaType);
        }
    }

    protected MapEntryDeserializer(MapEntryDeserializer mapEntryDeserializer, KeyDeserializer keyDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer) {
        super(mapEntryDeserializer);
        this.f70668k = keyDeserializer;
        this.f70669l = jsonDeserializer;
        this.f70670m = typeDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public Map.Entry deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object objDeserialize;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        } else if (jsonTokenMo62014i != JsonToken.FIELD_NAME && jsonTokenMo62014i != JsonToken.END_OBJECT) {
            return jsonTokenMo62014i == JsonToken.START_ARRAY ? (Map.Entry) mo63645p(jsonParser, deserializationContext) : (Map.Entry) deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
        }
        if (jsonTokenMo62014i != JsonToken.FIELD_NAME) {
            return jsonTokenMo62014i == JsonToken.END_OBJECT ? (Map.Entry) deserializationContext.m63028I0(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]) : (Map.Entry) deserializationContext.m63069j0(handledType(), jsonParser);
        }
        KeyDeserializer keyDeserializer = this.f70668k;
        JsonDeserializer jsonDeserializer = this.f70669l;
        TypeDeserializer typeDeserializer = this.f70670m;
        String strMo62011h = jsonParser.mo62011h();
        Object objMo63183a = keyDeserializer.mo63183a(strMo62011h, deserializationContext);
        try {
            if (jsonParser.mo62019j1() == JsonToken.VALUE_NULL) {
                objDeserialize = jsonDeserializer.getNullValue(deserializationContext);
            } else {
                objDeserialize = typeDeserializer == null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonDeserializer.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
            }
        } catch (Exception e3) {
            m64076z0(deserializationContext, e3, Map.Entry.class, strMo62011h);
            objDeserialize = null;
        }
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        if (jsonTokenMo62019j1 == JsonToken.END_OBJECT) {
            return new AbstractMap.SimpleEntry(objMo63183a, objDeserialize);
        }
        if (jsonTokenMo62019j1 == JsonToken.FIELD_NAME) {
            deserializationContext.m63028I0(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", jsonParser.mo62011h());
        } else {
            deserializationContext.m63028I0(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + jsonTokenMo62019j1, new Object[0]);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Map.Entry deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Map.Entry entry) {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    /* JADX INFO: renamed from: C0 */
    protected MapEntryDeserializer m64155C0(KeyDeserializer keyDeserializer, TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer) {
        return (this.f70668k == keyDeserializer && this.f70669l == jsonDeserializer && this.f70670m == typeDeserializer) ? this : new MapEntryDeserializer(this, keyDeserializer, jsonDeserializer, typeDeserializer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.fasterxml.jackson.databind.KeyDeserializer] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer] */
    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) throws InvalidDefinitionException {
        ?? M63762a;
        Object obj = this.f70668k;
        if (obj == null) {
            M63762a = deserializationContext.m63033L(this.f70609g.mo63122f(0), beanProperty);
        } else {
            boolean z2 = obj instanceof ContextualKeyDeserializer;
            M63762a = obj;
            if (z2) {
                M63762a = ((ContextualKeyDeserializer) obj).m63762a(deserializationContext, beanProperty);
            }
        }
        JsonDeserializer jsonDeserializerM64267l0 = m64267l0(deserializationContext, beanProperty, this.f70669l);
        JavaType javaTypeMo63122f = this.f70609g.mo63122f(1);
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializerM64267l0 == null ? deserializationContext.m63029J(javaTypeMo63122f, beanProperty) : deserializationContext.m63066f0(jsonDeserializerM64267l0, beanProperty, javaTypeMo63122f);
        TypeDeserializer typeDeserializerMo64786g = this.f70670m;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        return m64155C0(M63762a, typeDeserializerMo64786g, jsonDeserializerM63029J);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64784e(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Map;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70669l;
    }
}
