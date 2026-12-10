package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;

/* JADX INFO: loaded from: classes12.dex */
@JacksonStdImpl
public class StringDeserializer extends StdScalarDeserializer<String> {

    /* JADX INFO: renamed from: g */
    public static final StringDeserializer f70760g = new StringDeserializer();

    public StringDeserializer() {
        super(String.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return "";
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Textual;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public String deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        String strMo61987F0;
        if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
            return jsonParser.mo62018j0();
        }
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_ARRAY) {
            return (String) mo63645p(jsonParser, deserializationContext);
        }
        if (jsonTokenMo62014i != JsonToken.VALUE_EMBEDDED_OBJECT) {
            if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
                return deserializationContext.m63021F(jsonParser, this, this.f70716b);
            }
            return (!jsonTokenMo62014i.m62070e() || (strMo61987F0 = jsonParser.mo61987F0()) == null) ? (String) deserializationContext.m63069j0(this.f70716b, jsonParser) : strMo61987F0;
        }
        Object objMo62040w = jsonParser.mo62040w();
        if (objMo62040w == null) {
            return null;
        }
        return objMo62040w instanceof byte[] ? deserializationContext.m63047S().m61850k((byte[]) objMo62040w, false) : objMo62040w.toString();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public String deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return deserialize(jsonParser, deserializationContext);
    }
}
