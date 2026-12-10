package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class StdNodeBasedDeserializer<T> extends StdDeserializer<T> implements ResolvableDeserializer {

    /* JADX INFO: renamed from: g */
    protected JsonDeserializer f70732g;

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) {
        this.f70732g = deserializationContext.m63039O(deserializationContext.m63017D(JsonNode.class));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m64306y0((JsonNode) this.f70732g.deserialize(jsonParser, deserializationContext), deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return m64306y0((JsonNode) this.f70732g.deserializeWithType(jsonParser, deserializationContext, typeDeserializer), deserializationContext);
    }

    /* JADX INFO: renamed from: y0 */
    public abstract Object m64306y0(JsonNode jsonNode, DeserializationContext deserializationContext);
}
