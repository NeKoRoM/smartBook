package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.LogicalType;

/* JADX INFO: loaded from: classes9.dex */
public class JsonNodeDeserializer extends BaseNodeDeserializer<JsonNode> {

    /* JADX INFO: renamed from: h */
    private static final JsonNodeDeserializer f70648h = new JsonNodeDeserializer();

    /* JADX INFO: loaded from: classes.dex */
    static final class ArrayDeserializer extends BaseNodeDeserializer<ArrayNode> {

        /* JADX INFO: renamed from: h */
        protected static final ArrayDeserializer f70649h = new ArrayDeserializer();

        protected ArrayDeserializer() {
            super(ArrayNode.class, Boolean.TRUE);
        }

        /* JADX INFO: renamed from: K0 */
        public static ArrayDeserializer m64131K0() {
            return f70649h;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public ArrayNode deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
            if (!jsonParser.mo61999W0()) {
                return (ArrayNode) deserializationContext.m63069j0(ArrayNode.class, jsonParser);
            }
            JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
            ArrayNode arrayNodeM64887a = jsonNodeFactoryM63057X.m64887a();
            m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, new BaseNodeDeserializer.ContainerStack(), arrayNodeM64887a);
            return arrayNodeM64887a;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public ArrayNode deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, ArrayNode arrayNode) throws MismatchedInputException {
            if (!jsonParser.mo61999W0()) {
                return (ArrayNode) deserializationContext.m63069j0(ArrayNode.class, jsonParser);
            }
            m64061z0(jsonParser, deserializationContext, deserializationContext.m63057X(), new BaseNodeDeserializer.ContainerStack(), arrayNode);
            return arrayNode;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ObjectDeserializer extends BaseNodeDeserializer<ObjectNode> {

        /* JADX INFO: renamed from: h */
        protected static final ObjectDeserializer f70650h = new ObjectDeserializer();

        protected ObjectDeserializer() {
            super(ObjectNode.class, Boolean.TRUE);
        }

        /* JADX INFO: renamed from: K0 */
        public static ObjectDeserializer m64134K0() {
            return f70650h;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public ObjectNode deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
            JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
            if (jsonParser.mo62000X0()) {
                ObjectNode objectNodeM64898n = jsonNodeFactoryM63057X.m64898n();
                m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, new BaseNodeDeserializer.ContainerStack(), objectNodeM64898n);
                return objectNodeM64898n;
            }
            if (jsonParser.mo61993L0(JsonToken.FIELD_NAME)) {
                return m64052A0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, new BaseNodeDeserializer.ContainerStack());
            }
            return jsonParser.mo61993L0(JsonToken.END_OBJECT) ? jsonNodeFactoryM63057X.m64898n() : (ObjectNode) deserializationContext.m63069j0(ObjectNode.class, jsonParser);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public ObjectNode deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectNode objectNode) {
            return (jsonParser.mo62000X0() || jsonParser.mo61993L0(JsonToken.FIELD_NAME)) ? (ObjectNode) m64059H0(jsonParser, deserializationContext, objectNode, new BaseNodeDeserializer.ContainerStack()) : (ObjectNode) deserializationContext.m63069j0(ObjectNode.class, jsonParser);
        }
    }

    protected JsonNodeDeserializer() {
        super(JsonNode.class, null);
    }

    /* JADX INFO: renamed from: J0 */
    public static JsonDeserializer m64128J0(Class cls) {
        if (cls == ObjectNode.class) {
            return ObjectDeserializer.m64134K0();
        }
        return cls == ArrayNode.class ? ArrayDeserializer.m64131K0() : f70648h;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public JsonNode deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        BaseNodeDeserializer.ContainerStack containerStack = new BaseNodeDeserializer.ContainerStack();
        JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 1) {
            return m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64898n());
        }
        if (iMo62017j == 2) {
            return jsonNodeFactoryM63057X.m64898n();
        }
        if (iMo62017j != 3) {
            return iMo62017j != 5 ? m64060y0(jsonParser, deserializationContext) : m64052A0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack);
        }
        return m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64887a());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public JsonNode getNullValue(DeserializationContext deserializationContext) {
        return deserializationContext.m63057X().m64891e();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return super.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, com.fasterxml.jackson.databind.deser.NullValueProvider
    public Object getAbsentValue(DeserializationContext deserializationContext) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ boolean isCachable() {
        return super.isCachable();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ LogicalType logicalType() {
        return super.logicalType();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return super.supportsUpdate(deserializationConfig);
    }
}
